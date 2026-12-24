<?php
    /*
     * Port dari KhanzaHMSServicePCare (frmUtama.java), dijalankan satu kali per siklus (bawaan 10 menit).
     * Urutan sama dengan Java:
     *   1. pendaftaran      : pcare_pendaftaran status 'Gagal'  -> POST /pendaftaran, bila 201 dibuatkan pemeriksaan_ralan
     *                         (bila belum ada) lalu ditandai 'Terkirim' dan noUrut diisi
     *   2. kunjungan baru   : pcare_pendaftaran 'Terkirim' yang belum punya pcare_kunjungan_umum -> POST /kunjungan/V1
     *   3. kunjungan ulang  : pcare_kunjungan_umum status 'Gagal' -> POST /kunjungan/V1 lagi
     *   4. obat             : detail_pemberian_obat yang sudah dimapping (maping_obat_pcare) -> POST /obat/kunjungan
     *   5. tindakan         : rawat_jl_dr/pr/drpr dan rawat_inap_dr/pr/drpr yang sudah dimapping -> POST /tindakan
     * Balasan PCare yang sukses (201) terenkripsi; dibuka dengan bridging/bpjs_enc.php.
     *
     * Perbedaan dengan Java (disengaja):
     *  - SQL memakai prepared statement; JSON dibentuk dengan escape yang benar (kutip/garis miring pada keluhan aman);
     *    angka yang tidak valid dikirim 0 (Java menghasilkan JSON rusak). Tanda tangan dan header memakai satu cap waktu.
     *  - Kegagalan jaringan / 5xx / 408 saat mengirim kunjungan disimpan sebagai status 'Gagal' (Java menyimpannya 'Terkirim'
     *    dengan nomor kunjungan basi sehingga tidak pernah dicoba lagi).
     *  - Data terakhir dipilih dari pemeriksaan TERBARU (Java: urutan "tgl, jam desc" memilih tanggal terawal).
     *  - Kunjungan dilewati bila mapping poli PCare tidak ada (Java tetap mengirim kode poli RS).
     *  - Teks panjang dipotong sesuai lebar kolom (Valid.MaxTeks di Java tidak memotong).
     *  - Tindakan: di Java pengecekan "sudah terkirim" memakai kolom "jam" yang tidak ada pada query tindakan sehingga
     *    bagian ini tidak pernah sampai mengirim. Di PHP diperbaiki (memakai jam_rawat). Dapat dimatikan dengan
     *    "kirim_tindakan" => false di pengaturan layanan pcare.
     *  - Lingkar perut rawat inap tetap 40 seperti Java (tabel pemeriksaan_ranap tidak punya kolom itu).
     *  - kdTkp pendaftaran dikirim "10"/"20"/"50" (Java mengirim teks lengkap "10 Rawat Jalan"; aplikasi utama Khanza mengirim 2 karakter).
     *  - Kode prognosa: urutan pengecekan frasa "dubia ..." diperbaiki (di Java kode 04 dan 05 tidak pernah terpakai).
     */

    class PcAngka { public $s; function __construct($s){ $this->s = $s; } }

    // Angka valid untuk JSON (apa adanya, mis. 65.5), selain itu bernilai $default.
    function pc_n($v, $default = "0"){
        $v = trim((string)$v);
        if(preg_match('/^-?\d+(\.\d+)?$/', $v)){ return new PcAngka($v); }
        if(preg_match('/^-?\.\d+$/', $v)){ return new PcAngka(str_replace(".", "0.", $v)); }
        return new PcAngka($default);
    }

    function pc_json($a){
        $o = array();
        foreach($a as $k => $v){
            if($v instanceof PcAngka){ $x = $v->s; }
            else if($v===null){ $x = "null"; }
            else if($v===true){ $x = "true"; }
            else if($v===false){ $x = "false"; }
            else if(is_int($v)){ $x = (string)$v; }
            else{ $x = json_encode((string)$v, JSON_UNESCAPED_UNICODE|JSON_UNESCAPED_SLASHES|JSON_INVALID_UTF8_SUBSTITUTE); }
            $o[] = json_encode((string)$k).":".$x;
        }
        return "{".implode(",", $o)."}";
    }

    function pc_potong($s, $maks){
        $s = (string)$s;
        return (mb_strlen($s, "UTF-8") > $maks) ? mb_substr($s, 0, $maks, "UTF-8") : $s;
    }

    function pc_tgl_dmy($ymd){
        return (preg_match('/^(\d{4})-(\d{2})-(\d{2})/', (string)$ymd, $m)) ? $m[3]."-".$m[2]."-".$m[1] : "";
    }

    function pc_ada($teks, $kata){ return strpos(strtolower((string)$teks), $kata)!==false; }

    // INSERT/UPDATE ke tabel PCare (latin1). Bila kolom menolak karakter di luar latin1 (error 1366), diulang dengan
    // karakter yang tidak bisa disimpan dibuang agar data yang sudah diterima BPJS tetap tercatat.
    function pc_simpan($db, $sql, $tipe, $param){
        $h = br_query($db, $sql, $tipe, $param);
        if($h[0]){ return true; }
        if($h[1]===1366){
            foreach($param as $i => $p){
                if(is_string($p)){
                    $b = @iconv("UTF-8", "ISO-8859-1//TRANSLIT//IGNORE", $p);
                    $param[$i] = ($b===false) ? preg_replace('/[^\x20-\x7E]/', "?", $p) : mb_convert_encoding($b, "UTF-8", "ISO-8859-1");
                }
            }
            $h = br_query($db, $sql, $tipe, $param);
            if($h[0]){ return true; }
        }
        br_log("pcare", "GALAT", "simpan gagal ($h[1]) ".preg_replace('/\s+/', " ", substr($sql, 0, 60)));
        return false;
    }

    // Kumpulan data kunjungan dari rekam medis (setara setNoRm2 di Java). Mengembalikan array data, atau null + $alasan.
    function pc_kumpul($db, $no_rawat, &$alasan){
        $reg = br_rows($db, "select reg_periksa.kd_poli,reg_periksa.kd_dokter,reg_periksa.no_rkm_medis,reg_periksa.status_lanjut,reg_periksa.tgl_registrasi from reg_periksa where reg_periksa.no_rawat=?", "s", array($no_rawat));
        if(!$reg){ $alasan = "registrasi tidak ditemukan"; return null; }
        $reg = $reg[0];
        $d = array("tgl_registrasi"=>$reg["tgl_registrasi"], "no_rkm_medis"=>$reg["no_rkm_medis"], "ralan"=>($reg["status_lanjut"]==="Ralan"));

        $dg = br_rows($db, "select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit,diagnosa_pasien.prioritas from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? order by diagnosa_pasien.prioritas", "s", array($no_rawat));
        foreach(array(1,2,3) as $p){ $d["diag$p"] = ""; $d["nmdiag$p"] = ""; }
        foreach($dg as $r){
            $p = (int)$r["prioritas"];
            if($p>=1 && $p<=3){ $d["diag$p"] = (string)$r["kd_penyakit"]; $d["nmdiag$p"] = (string)$r["nm_penyakit"]; }
        }

        $ob = br_rows($db, "select databarang.nama_brng,sum(detail_pemberian_obat.jml) as jml,jenis.nama from detail_pemberian_obat inner join databarang on detail_pemberian_obat.kode_brng=databarang.kode_brng inner join jenis on jenis.kdjns=databarang.kdjns where detail_pemberian_obat.no_rawat=? group by databarang.nama_brng,jenis.nama", "s", array($no_rawat));
        $terapi = ""; $bmhp = "";
        foreach($ob as $r){
            $jenis = strtolower((string)$r["nama"]);
            $baris = $r["nama_brng"]." ".(0+$r["jml"]).", ";
            if(strpos($jenis, "obat")!==false){ $terapi = $baris.$terapi; }
            else if(strpos($jenis, "bmhp")!==false || strpos($jenis, "bhp")!==false){ $bmhp = $baris.$bmhp; }
        }
        $d["terapi_obat"] = ($terapi==="") ? "Tidak Ada" : $terapi;
        $d["bmhp"] = ($bmhp==="") ? "Tidak Ada" : $bmhp;

        $d["sistole"] = "0"; $d["diastole"] = "0"; $d["hr"] = "0"; $d["rr"] = "0"; $d["tinggi"] = "0"; $d["berat"] = "0";
        $d["lingkar"] = "0"; $d["keluhan"] = "0"; $d["sadar_kd"] = ""; $d["sadar_nm"] = ""; $d["suhu"] = "0"; $d["non_obat"] = "Tidak Ada";
        $d["prog_kd"] = "02"; $d["prog_nm"] = "Bonam (Baik)";
        $d["am_kd"] = "00"; $d["am_nm"] = "Tidak Ada"; $d["au_kd"] = "00"; $d["au_nm"] = "Tidak Ada"; $d["ao_kd"] = "00"; $d["ao_nm"] = "Tidak Ada";
        $d["tgl_pulang"] = $reg["tgl_registrasi"];

        if($d["ralan"]){
            $p = br_rows($db, "select pemeriksaan_ralan.tensi,pemeriksaan_ralan.nadi,pemeriksaan_ralan.respirasi,pemeriksaan_ralan.tinggi,pemeriksaan_ralan.berat,pemeriksaan_ralan.kesadaran,pemeriksaan_ralan.keluhan,pemeriksaan_ralan.lingkar_perut,pemeriksaan_ralan.penilaian,pemeriksaan_ralan.alergi,pemeriksaan_ralan.suhu_tubuh,pemeriksaan_ralan.pemeriksaan,pemeriksaan_ralan.instruksi from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat=? order by pemeriksaan_ralan.tgl_perawatan desc,pemeriksaan_ralan.jam_rawat desc limit 1", "s", array($no_rawat));
            $lingkar_ranap = false;
        }else{
            $k = br_rows($db, "select if(kamar_inap.tgl_keluar='0000-00-00',CURRENT_DATE(),kamar_inap.tgl_keluar) as tgl_keluar from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc,kamar_inap.jam_masuk desc limit 1", "s", array($no_rawat));
            if($k && $k[0]["tgl_keluar"]!==null && $k[0]["tgl_keluar"]!==""){ $d["tgl_pulang"] = $k[0]["tgl_keluar"]; }
            $p = br_rows($db, "select pemeriksaan_ranap.tensi,pemeriksaan_ranap.nadi,pemeriksaan_ranap.respirasi,pemeriksaan_ranap.tinggi,pemeriksaan_ranap.berat,pemeriksaan_ranap.kesadaran,pemeriksaan_ranap.keluhan,pemeriksaan_ranap.penilaian,pemeriksaan_ranap.alergi,pemeriksaan_ranap.suhu_tubuh,pemeriksaan_ranap.pemeriksaan,pemeriksaan_ranap.instruksi from pemeriksaan_ranap where pemeriksaan_ranap.no_rawat=? order by pemeriksaan_ranap.tgl_perawatan desc,pemeriksaan_ranap.jam_rawat desc limit 1", "s", array($no_rawat));
            $lingkar_ranap = true;
        }
        if($p){
            $p = $p[0];
            $tensi = explode("/", (string)$p["tensi"]);
            $d["sistole"] = (isset($tensi[0]) && $tensi[0]!=="") ? $tensi[0] : "0";
            $d["diastole"] = (isset($tensi[1]) && $tensi[1]!=="") ? $tensi[1] : "0";
            $d["hr"] = (string)$p["nadi"]; $d["rr"] = (string)$p["respirasi"];
            $d["tinggi"] = (string)$p["tinggi"]; $d["berat"] = (string)$p["berat"];
            $d["lingkar"] = $lingkar_ranap ? "40" : (string)$p["lingkar_perut"];
            $d["keluhan"] = (string)$p["keluhan"].(((string)$p["pemeriksaan"]==="") ? "" : ", ".$p["pemeriksaan"]);
            $d["sadar_nm"] = (string)$p["kesadaran"];
            $d["suhu"] = (string)$p["suhu_tubuh"];
            $d["non_obat"] = ((string)$p["instruksi"]==="") ? "Tidak Ada" : (string)$p["instruksi"];
            $peta_sadar = array("Compos Mentis"=>"01", "Somnolence"=>"02", "Sopor"=>"03", "Coma"=>"04");
            $d["sadar_kd"] = isset($peta_sadar[$d["sadar_nm"]]) ? $peta_sadar[$d["sadar_nm"]] : "";

            // Urutan diperbaiki dibanding Java: frasa "dubia ..." diperiksa lebih dulu, karena di Java "dubia ad malam" selalu
            // terbaca sebagai "malam" (kode 03) sehingga kode 04 dan 05 tidak pernah terpakai.
            $n = strtolower(trim((string)$p["penilaian"]));
            if(strpos($n,"dubia ad malam")!==false || $n==="tidak tentu" || $n==="ragu"){ $d["prog_kd"]="05"; $d["prog_nm"]="Dubia Ad Malam (Tidak tentu/Ragu-ragu, Cenderung Sembuh/Baik)"; }
            else if(strpos($n,"dubia ad sanam")!==false || strpos($n,"dubia ad bolam")!==false || strpos($n,"dubia ad bonam")!==false || strpos($n,"cenderung sembuh")!==false){ $d["prog_kd"]="04"; $d["prog_nm"]="Dubia Ad Sanam/Bolam (Tidak tentu/Ragu-ragu, Cenderung Sembuh/Baik)"; }
            else if(strpos($n,"sanam")!==false || strpos($n,"sembuh")!==false){ $d["prog_kd"]="01"; $d["prog_nm"]="Sanam (Sembuh)"; }
            else if(strpos($n,"bonam")!==false || strpos($n,"baik")!==false){ $d["prog_kd"]="02"; $d["prog_nm"]="Bonam (Baik)"; }
            else if(strpos($n,"malam")!==false || strpos($n,"buruk")!==false || strpos($n,"jelek")!==false){ $d["prog_kd"]="03"; $d["prog_nm"]="Malam (Buruk/Jelek)"; }

            $a = strtolower((string)$p["alergi"]);
            if(strpos($a,"seafood")!==false){ $d["am_kd"]="01"; $d["am_nm"]="Seafood"; }
            else if(strpos($a,"gandum")!==false){ $d["am_kd"]="02"; $d["am_nm"]="Gandum"; }
            else if(strpos($a,"susu sapi")!==false){ $d["am_kd"]="03"; $d["am_nm"]="Susu Sapi"; }
            else if(strpos($a,"kacangan")!==false){ $d["am_kd"]="04"; $d["am_nm"]="Kacang-Kacangan"; }
            else if(strpos($a,"makanan lain")!==false){ $d["am_kd"]="05"; $d["am_nm"]="Makanan Lain"; }
            if(strpos($a,"udara panas")!==false){ $d["au_kd"]="01"; $d["au_nm"]="Udara Panas"; }
            else if(strpos($a,"udara dingin")!==false){ $d["au_kd"]="02"; $d["au_nm"]="Udara Dingin"; }
            else if(strpos($a,"udara kotor")!==false){ $d["au_kd"]="03"; $d["au_nm"]="Udara Kotor"; }
            $at = trim($a);
            if(strpos($a,"antibiotik")!==false){ $d["ao_kd"]="01"; $d["ao_nm"]="Antibiotik"; }
            else if(strpos($at,"antiinflamasi")!==false || strpos($at,"anti inflamasi")!==false){ $d["ao_kd"]="02"; $d["ao_nm"]="Antiinflamasi"; }
            else if(strpos($at,"nonsteroid")!==false || strpos($at,"non steroid")!==false){ $d["ao_kd"]="03"; $d["ao_nm"]="Non Steroid"; }
            else if(strpos($a,"aspirin")!==false){ $d["ao_kd"]="04"; $d["ao_nm"]="Aspirin"; }
            else if(strpos($a,"kortikosteroid")!==false){ $d["ao_kd"]="05"; $d["ao_nm"]="Kortikosteroid"; }
            else if(strpos($a,"insulin")!==false){ $d["ao_kd"]="06"; $d["ao_nm"]="Insulin"; }
            else if(strpos($a,"obat-obatan lain")!==false || strpos($a,"obat lain")!==false){ $d["ao_kd"]="07"; $d["ao_nm"]="Obat-Obatan Lain"; }
        }

        $kosong = array("", "0");
        if(in_array($d["tinggi"], $kosong, true) || in_array($d["berat"], $kosong, true) || in_array($d["sistole"], $kosong, true) || in_array($d["keluhan"], $kosong, true)
           || in_array($d["diastole"], $kosong, true) || in_array($d["rr"], $kosong, true) || in_array($d["hr"], $kosong, true) || $d["sadar_kd"]==="" || $d["sadar_nm"]===""
           || in_array($d["suhu"], $kosong, true)){
            $alasan = "data pemeriksaan fisik belum lengkap (tensi, nadi, respirasi, tinggi, berat, keluhan, kesadaran Compos Mentis/Somnolence/Sopor/Coma, suhu)";
            return null;
        }
        if($d["diag1"]===""){ $alasan = "diagnosa utama belum ada"; return null; }

        $dok = br_rows($db, "select maping_dokter_pcare.kd_dokter_pcare,maping_dokter_pcare.nm_dokter_pcare from maping_dokter_pcare where maping_dokter_pcare.kd_dokter=?", "s", array($reg["kd_dokter"]));
        if(!$dok || (string)$dok[0]["kd_dokter_pcare"]==="" || (string)$dok[0]["nm_dokter_pcare"]===""){ $alasan = "mapping tenaga medis PCare belum ada"; return null; }
        $d["kd_dokter"] = (string)$dok[0]["kd_dokter_pcare"]; $d["nm_dokter"] = (string)$dok[0]["nm_dokter_pcare"];

        $pol = br_rows($db, "select maping_poliklinik_pcare.kd_poli_pcare,maping_poliklinik_pcare.nm_poli_pcare from maping_poliklinik_pcare where maping_poliklinik_pcare.kd_poli_rs=?", "s", array($reg["kd_poli"]));
        if(!$pol || (string)$pol[0]["kd_poli_pcare"]===""){ $alasan = "mapping poli PCare belum ada"; return null; }
        $d["kd_poli"] = (string)$pol[0]["kd_poli_pcare"]; $d["nm_poli"] = (string)$pol[0]["nm_poli_pcare"];
        return $d;
    }

    function pc_badan_kunjungan($ptd, $d){
        return pc_json(array(
            "noKunjungan"=>null, "noKartu"=>$ptd["noKartu"], "tglDaftar"=>pc_tgl_dmy($d["tgl_registrasi"]), "kdPoli"=>$d["kd_poli"],
            "keluhan"=>($d["keluhan"]==="" ? "Tidak Ada" : $d["keluhan"]), "kdSadar"=>$d["sadar_kd"],
            "sistole"=>pc_n($d["sistole"]), "diastole"=>pc_n($d["diastole"]), "beratBadan"=>pc_n($d["berat"]), "tinggiBadan"=>pc_n($d["tinggi"]),
            "respRate"=>pc_n($d["rr"]), "heartRate"=>pc_n($d["hr"]), "lingkarPerut"=>pc_n($d["lingkar"]),
            "kdStatusPulang"=>"3", "tglPulang"=>pc_tgl_dmy($d["tgl_pulang"]), "kdDokter"=>$d["kd_dokter"],
            "kdDiag1"=>$d["diag1"], "kdDiag2"=>($d["diag2"]==="" ? null : $d["diag2"]), "kdDiag3"=>($d["diag3"]==="" ? null : $d["diag3"]),
            "kdPoliRujukInternal"=>null, "rujukLanjut"=>null, "kdTacc"=>-1, "alasanTacc"=>null,
            "anamnesa"=>($d["keluhan"]==="" ? "Tidak Ada" : $d["keluhan"]),
            "alergiMakan"=>$d["am_kd"], "alergiUdara"=>$d["au_kd"], "alergiObat"=>$d["ao_kd"], "kdPrognosa"=>$d["prog_kd"],
            "terapiObat"=>($d["terapi_obat"]==="" ? "Tidak Ada" : $d["terapi_obat"]),
            "terapiNonObat"=>($d["non_obat"]==="" ? "Tidak Ada" : $d["non_obat"]),
            "bmhp"=>($d["bmhp"]==="" ? "Tidak Ada" : $d["bmhp"]),
            "suhu"=>$d["suhu"]
        ));
    }

    function br_job_pcare($ctx){
        $db = $ctx["db"]; $lay = $ctx["lay"]; $cfg = $ctx["cfg"]; $kering = ($cfg["mode"]!=="kirim");
        $n = array("pendaftaran"=>0, "kunjungan"=>0, "ulang"=>0, "obat"=>0, "tindakan"=>0, "gagal"=>0, "dilewati"=>0);
        $nm = "pcare";
        foreach(array("url","consid","secret","user_key","user","pass") as $k){
            if(!isset($lay[$k]) || $lay[$k]===""){
                br_log($nm, "GALAT", "pengaturan '$k' belum diisi di conf/bridging_config.php");
                $n["gagal"]++;
                return $n;
            }
        }
        require_once(__DIR__."/../bpjs_enc.php");
        $url = rtrim($lay["url"], "/");
        $kirim_tindakan = !isset($lay["kirim_tindakan"]) || !empty($lay["kirim_tindakan"]);

        // Mengirim satu permintaan. Mode kering: hanya mencatat dan mengembalikan null.
        // Hasil: array(kode, pesan, isi) ; kode "0" = gagal terhubung, "-1" = balasan 201 tidak bisa dibuka.
        $kirim = function($jalur, $badan, $label, $tipe) use ($url, $lay, $cfg, $kering, $nm){
            if($kering){
                br_log($nm, "KERING", "AKAN KIRIM ".$jalur." ".$label);
                return null;
            }
            $h = br_header_mobilejkn($lay);
            $ts = $h["X-timestamp"];
            $h["Content-Type"] = $tipe;
            list($http, $isi, $err) = br_post($url.$jalur, $h, $badan, $cfg);
            if($http===0){
                br_log($nm, "GALAT", $jalur." ".$label." gagal terhubung: ".$err);
                return array("0", $err, null);
            }
            $j = json_decode($isi, true);
            $meta = array();
            if(is_array($j)){
                if(isset($j["metaData"]) && is_array($j["metaData"])){ $meta = $j["metaData"]; }
                else if(isset($j["metadata"]) && is_array($j["metadata"])){ $meta = $j["metadata"]; }
            }
            $kode = isset($meta["code"]) ? (string)$meta["code"] : (string)$http;
            $pesan = isset($meta["message"]) ? (string)$meta["message"] : "";
            $dek = null;
            if($kode==="201"){
                $teks = (is_array($j) && isset($j["response"]) && is_string($j["response"])) ? br_bpjs_buka($j["response"], $lay["consid"], $lay["secret"], $ts) : null;
                $dek = ($teks===null) ? null : json_decode($teks, true);
                if($dek===null){
                    br_log($nm, "GALAT", $jalur." ".$label." respon 201 tetapi isi balasan tidak bisa dibuka (cek secret key)");
                    return array("-1", "balasan tidak bisa dibuka", null);
                }
            }
            br_log($nm, $kode==="201" ? "OK" : "TOLAK", $jalur." ".$label." respon PCare ".$kode." ".$pesan);
            return array($kode, $pesan, $dek);
        };
        $lewati = function($no_rawat, $alasan) use ($nm, &$n){
            $n["dilewati"]++;
            if(!br_ingat_ada($nm, "lewat:".$no_rawat.":".$alasan)){
                br_ingat_simpan($nm, "lewat:".$no_rawat.":".$alasan);
                br_log($nm, "LEWAT", "no_rawat=".$no_rawat." dilewati: ".$alasan);
            }
        };
        $transport = function($kode){ return $kode==="0" || $kode==="408" || (ctype_digit($kode) && (int)$kode>=500); };

        /* ---------------- 1. pendaftaran yang berstatus Gagal ---------------- */
        $dft = br_rows($db, "select pcare_pendaftaran.no_rawat,pcare_pendaftaran.tglDaftar,pcare_pendaftaran.kdProviderPeserta,pcare_pendaftaran.noKartu,pcare_pendaftaran.lingkar_perut,pcare_pendaftaran.kdPoli,pcare_pendaftaran.keluhan,pcare_pendaftaran.kunjSakit,pcare_pendaftaran.sistole,pcare_pendaftaran.diastole,pcare_pendaftaran.beratBadan,pcare_pendaftaran.tinggiBadan,pcare_pendaftaran.respRate,pcare_pendaftaran.heartRate,pcare_pendaftaran.kdTkp,reg_periksa.kd_dokter from pcare_pendaftaran inner join reg_periksa on reg_periksa.no_rawat=pcare_pendaftaran.no_rawat where pcare_pendaftaran.status='Gagal' order by pcare_pendaftaran.no_rawat");
        foreach($dft as $r){
            $n["pendaftaran"]++;
            $badan = pc_json(array(
                "kdProviderPeserta"=>$r["kdProviderPeserta"], "tglDaftar"=>pc_tgl_dmy($r["tglDaftar"]), "noKartu"=>$r["noKartu"], "kdPoli"=>$r["kdPoli"],
                "keluhan"=>$r["keluhan"], "kunjSakit"=>($r["kunjSakit"]==="Kunjungan Sakit"), "sistole"=>pc_n($r["sistole"]), "diastole"=>pc_n($r["diastole"]),
                "beratBadan"=>pc_n($r["beratBadan"]), "tinggiBadan"=>pc_n($r["tinggiBadan"]), "respRate"=>pc_n($r["respRate"]),
                "lingkarPerut"=>pc_n($r["lingkar_perut"]), "heartRate"=>pc_n($r["heartRate"]), "rujukBalik"=>0, "kdTkp"=>substr((string)$r["kdTkp"], 0, 2)
            ));
            $h = $kirim("/pendaftaran", $badan, "no_rawat=".$r["no_rawat"], "text/plain");
            if($h===null){ continue; }
            if($h[0]!=="201"){ $n["gagal"]++; continue; }
            $no_urut = (is_array($h[2]) && isset($h[2]["message"])) ? (string)$h[2]["message"] : "";
            $sudah = (int)br_satu($db, "select count(pemeriksaan_ralan.no_rawat) from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat=?", "s", array($r["no_rawat"]), "0");
            if($sudah<=0){
                pc_simpan($db, "insert into pemeriksaan_ralan(no_rawat,tgl_perawatan,jam_rawat,suhu_tubuh,tensi,nadi,respirasi,tinggi,berat,spo2,gcs,kesadaran,keluhan,pemeriksaan,alergi,lingkar_perut,rtl,penilaian,instruksi,evaluasi,nip) values(?,?,current_time(),'',?,?,?,?,?,'','','Compos Mentis',?,'','',?,'','','','',?)", "ssssssssss",
                    array($r["no_rawat"], $r["tglDaftar"], $r["sistole"]."/".$r["diastole"], $r["heartRate"], $r["respRate"], $r["tinggiBadan"], $r["beratBadan"], pc_potong($r["keluhan"], 2000), $r["lingkar_perut"], $r["kd_dokter"]));
            }
            pc_simpan($db, "update pcare_pendaftaran set noUrut=?,status='Terkirim' where no_rawat=?", "ss", array(substr($no_urut, 0, 5), $r["no_rawat"]));
        }

        /* ---------------- 2 dan 3. kunjungan ---------------- */
        $kolom_kunj = "no_rawat,noKunjungan,tglDaftar,no_rkm_medis,nm_pasien,noKartu,kdPoli,nmPoli,keluhan,kdSadar,nmSadar,sistole,diastole,beratBadan,tinggiBadan,respRate,heartRate,lingkarPerut,terapi,kdStatusPulang,nmStatusPulang,tglPulang,kdDokter,nmDokter,kdDiag1,nmDiag1,kdDiag2,nmDiag2,kdDiag3,nmDiag3,status,KdAlergiMakanan,NmAlergiMakanan,KdAlergiUdara,NmAlergiUdara,KdAlergiObat,NmAlergiObat,KdPrognosa,NmPrognosa,terapi_non_obat,bmhp";
        $param_kunj = function($no_rawat, $nokunj, $ptd, $d){
            return array($no_rawat, $nokunj, $d["tgl_registrasi"], $d["no_rkm_medis"], $ptd["nm_pasien"], $ptd["noKartu"], $d["kd_poli"], $d["nm_poli"], pc_potong($d["keluhan"], 400),
                $d["sadar_kd"], $d["sadar_nm"], pc_potong($d["sistole"], 3), pc_potong($d["diastole"], 3), pc_potong($d["berat"], 5), pc_potong($d["tinggi"], 5), pc_potong($d["rr"], 3), pc_potong($d["hr"], 3),
                pc_potong($d["lingkar"], 5), pc_potong($d["terapi_obat"], 2000), "3", "Berobat Jalan", $d["tgl_pulang"], $d["kd_dokter"], pc_potong($d["nm_dokter"], 50),
                $d["diag1"], pc_potong($d["nmdiag1"], 400), $d["diag2"], pc_potong($d["nmdiag2"], 400), $d["diag3"], pc_potong($d["nmdiag3"], 400));
        };
        $simpan_kunj = function($no_rawat, $nokunj, $status, $ptd, $d) use ($db, $kolom_kunj, $param_kunj){
            $p = $param_kunj($no_rawat, $nokunj, $ptd, $d);
            $p[] = $status;
            foreach(array($d["am_kd"], $d["am_nm"], $d["au_kd"], $d["au_nm"], $d["ao_kd"], $d["ao_nm"], $d["prog_kd"], $d["prog_nm"], pc_potong($d["non_obat"], 2000), pc_potong($d["bmhp"], 2000)) as $x){ $p[] = $x; }
            return pc_simpan($db, "insert into pcare_kunjungan_umum($kolom_kunj) values(".implode(",", array_fill(0, 41, "?")).")", str_repeat("s", 41), $p);
        };
        // Nomor kunjungan = field "message" terakhir dalam balasan.
        $nomor_kunjungan = function($isi){
            $nk = "";
            if(is_array($isi)){
                foreach($isi as $x){ if(is_array($x) && isset($x["message"])){ $nk = (string)$x["message"]; } }
            }
            return $nk;
        };

        $baru = br_rows($db, "select pcare_pendaftaran.no_rawat,pcare_pendaftaran.no_rkm_medis,pcare_pendaftaran.nm_pasien,pcare_pendaftaran.noKartu from pcare_pendaftaran where pcare_pendaftaran.status='Terkirim' and not exists (select 1 from pcare_kunjungan_umum where pcare_kunjungan_umum.no_rawat=pcare_pendaftaran.no_rawat) order by pcare_pendaftaran.no_rawat");
        foreach($baru as $ptd){
            $alasan = "";
            $d = pc_kumpul($db, $ptd["no_rawat"], $alasan);
            if($d===null){ $lewati($ptd["no_rawat"], $alasan); continue; }
            $n["kunjungan"]++;
            $h = $kirim("/kunjungan/V1", pc_badan_kunjungan($ptd, $d), "no_rawat=".$ptd["no_rawat"], "text/plain");
            if($h===null){ continue; }
            if($h[0]==="201"){
                $nk = $nomor_kunjungan($h[2]);
                if($nk===""){ br_log($nm, "GALAT", "no_rawat=".$ptd["no_rawat"]." kunjungan diterima PCare tetapi nomor kunjungan tidak ada di balasan"); $n["gagal"]++; continue; }
                if(!$simpan_kunj($ptd["no_rawat"], $nk, "Terkirim", $ptd, $d)){
                    br_log($nm, "GALAT", "no_rawat=".$ptd["no_rawat"]." SUDAH diterima PCare dengan noKunjungan=".$nk." tetapi gagal disimpan; isi manual di pcare_kunjungan_umum");
                }
            }else if($transport($h[0])){
                $simpan_kunj($ptd["no_rawat"], "", "Gagal", $ptd, $d);
                br_log($nm, "INFO", "no_rawat=".$ptd["no_rawat"]." disimpan lokal berstatus Gagal, dikirim ulang di siklus berikut");
                $n["gagal"]++;
            }else{
                $n["gagal"]++;
            }
        }

        $ulang = br_rows($db, "select pcare_kunjungan_umum.no_rawat,pcare_kunjungan_umum.no_rkm_medis,pcare_kunjungan_umum.nm_pasien,pcare_kunjungan_umum.noKartu from pcare_kunjungan_umum where pcare_kunjungan_umum.status='Gagal' order by pcare_kunjungan_umum.no_rawat");
        foreach($ulang as $ptd){
            $alasan = "";
            $d = pc_kumpul($db, $ptd["no_rawat"], $alasan);
            if($d===null){ $lewati($ptd["no_rawat"], $alasan); continue; }
            $n["ulang"]++;
            $h = $kirim("/kunjungan/V1", pc_badan_kunjungan($ptd, $d), "no_rawat=".$ptd["no_rawat"]." (ulang)", "text/plain");
            if($h===null){ continue; }
            if($h[0]==="201"){
                $nk = $nomor_kunjungan($h[2]);
                if($nk===""){ br_log($nm, "GALAT", "no_rawat=".$ptd["no_rawat"]." kunjungan diterima PCare tetapi nomor kunjungan tidak ada di balasan"); $n["gagal"]++; continue; }
                pc_simpan($db, "update pcare_kunjungan_umum set noKunjungan=?,status='Terkirim' where no_rawat=?", "ss", array($nk, $ptd["no_rawat"]));
            }else{
                $n["gagal"]++;
            }
        }

        /* ---------------- 4. obat ---------------- */
        $obat = br_rows($db, "select pcare_kunjungan_umum.no_rawat,pcare_kunjungan_umum.noKunjungan,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng,detail_pemberian_obat.jml,maping_obat_pcare.kode_brng_pcare,detail_pemberian_obat.no_batch,detail_pemberian_obat.no_faktur ".
            "from pcare_kunjungan_umum inner join detail_pemberian_obat on detail_pemberian_obat.no_rawat=pcare_kunjungan_umum.no_rawat inner join maping_obat_pcare on maping_obat_pcare.kode_brng=detail_pemberian_obat.kode_brng ".
            "where pcare_kunjungan_umum.status='Terkirim' and pcare_kunjungan_umum.noKunjungan<>'' and not exists (select 1 from pcare_obat_diberikan where pcare_obat_diberikan.no_rawat=pcare_kunjungan_umum.no_rawat and pcare_obat_diberikan.tgl_perawatan=detail_pemberian_obat.tgl_perawatan and pcare_obat_diberikan.jam=detail_pemberian_obat.jam and pcare_obat_diberikan.kode_brng=detail_pemberian_obat.kode_brng) ".
            "order by pcare_kunjungan_umum.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam");
        $terkirim_obat = array();
        foreach($obat as $r){
            $kunci = $r["no_rawat"]."|".$r["tgl_perawatan"]."|".$r["jam"]."|".$r["kode_brng"];
            if(isset($terkirim_obat[$kunci])){ continue; }
            $aturan = strtolower(br_satu($db, "select aturan from aturan_pakai where tgl_perawatan=? and jam=? and no_rawat=? and kode_brng=?", "ssss", array($r["tgl_perawatan"], $r["jam"], $r["no_rawat"], $r["kode_brng"]), ""));
            $bagi = explode("x", $aturan);
            $signa1 = "1"; $signa2 = "1";
            if(isset($bagi[0])){ $t = preg_replace('/[^0-9.]+/', "", $bagi[0]); if($t!==""){ $signa1 = $t; } }
            if(isset($bagi[1])){ $t = preg_replace('/[^0-9.]+/', "", $bagi[1]); if($t!==""){ $signa2 = $t; } }
            $badan = pc_json(array(
                "kdObatSK"=>0, "noKunjungan"=>$r["noKunjungan"], "racikan"=>false, "kdRacikan"=>null, "obatDPHO"=>true, "kdObat"=>$r["kode_brng_pcare"],
                "signa1"=>pc_n($signa1, "1"), "signa2"=>pc_n($signa2, "1"), "jmlObat"=>pc_n($r["jml"]), "jmlPermintaan"=>pc_n($r["jml"]), "nmObatNonDPHO"=>"-"
            ));
            $n["obat"]++;
            $h = $kirim("/obat/kunjungan", $badan, "no_rawat=".$r["no_rawat"]." kode_brng=".$r["kode_brng"], "text/plain");
            if($h===null){ continue; }
            if($h[0]!=="201"){ $n["gagal"]++; continue; }
            $sk = "";
            if(is_array($h[2])){
                foreach($h[2] as $x){ if(is_array($x) && isset($x["field"]) && $x["field"]==="kdObatSK" && isset($x["message"])){ $sk = (string)$x["message"]; } }
            }
            if(pc_simpan($db, "insert into pcare_obat_diberikan(no_rawat,noKunjungan,kdObatSK,tgl_perawatan,jam,kode_brng,no_batch,no_faktur) values(?,?,?,?,?,?,?,?)", "ssssssss",
                array($r["no_rawat"], $r["noKunjungan"], substr($sk, 0, 10), $r["tgl_perawatan"], $r["jam"], $r["kode_brng"], $r["no_batch"], $r["no_faktur"]))){
                $terkirim_obat[$kunci] = true;
            }
        }

        /* ---------------- 5. tindakan ---------------- */
        if($kirim_tindakan){
            // tabel tindakan, tabel catatan PCare, tabel mapping, ekspresi tarif dokter dan paramedis
            $jenis = array(
                array("rawat_jl_dr",     "pcare_tindakan_ralan_diberikan", "maping_tindakan_pcare",       "t.tarif_tindakandr", "0"),
                array("rawat_jl_pr",     "pcare_tindakan_ralan_diberikan", "maping_tindakan_pcare",       "0",                  "t.tarif_tindakanpr"),
                array("rawat_jl_drpr",   "pcare_tindakan_ralan_diberikan", "maping_tindakan_pcare",       "t.tarif_tindakandr", "t.tarif_tindakanpr"),
                array("rawat_inap_dr",   "pcare_tindakan_ranap_diberikan", "maping_tindakan_ranap_pcare", "t.tarif_tindakandr", "0"),
                array("rawat_inap_pr",   "pcare_tindakan_ranap_diberikan", "maping_tindakan_ranap_pcare", "0",                  "t.tarif_tindakanpr"),
                array("rawat_inap_drpr", "pcare_tindakan_ranap_diberikan", "maping_tindakan_ranap_pcare", "t.tarif_tindakandr", "t.tarif_tindakanpr")
            );
            foreach($jenis as $jn){
                list($tb, $tp, $tm, $edr, $epr) = $jn;
                $baris = br_rows($db, "select k.no_rawat,k.noKunjungan,t.kd_jenis_prw,t.tgl_perawatan,t.jam_rawat,t.material,t.bhp,$edr as tdr,$epr as tpr,t.kso,t.menejemen,t.biaya_rawat,m.kd_tindakan_pcare ".
                    "from pcare_kunjungan_umum k inner join $tb t on t.no_rawat=k.no_rawat inner join $tm m on m.kd_jenis_prw=t.kd_jenis_prw ".
                    "where k.status='Terkirim' and k.noKunjungan<>'' and not exists (select 1 from $tp x where x.no_rawat=k.no_rawat and x.tgl_perawatan=t.tgl_perawatan and x.jam=t.jam_rawat and x.kd_jenis_prw=t.kd_jenis_prw) ".
                    "order by k.no_rawat,t.tgl_perawatan,t.jam_rawat");
                foreach($baris as $r){
                    $badan = pc_json(array("kdTindakanSK"=>0, "noKunjungan"=>$r["noKunjungan"], "kdTindakan"=>$r["kd_tindakan_pcare"], "biaya"=>0, "keterangan"=>null, "hasil"=>0));
                    $n["tindakan"]++;
                    $h = $kirim("/tindakan", $badan, "no_rawat=".$r["no_rawat"]." kd_jenis_prw=".$r["kd_jenis_prw"], "application/json");
                    if($h===null){ continue; }
                    if($h[0]!=="201"){ $n["gagal"]++; continue; }
                    $sk = (is_array($h[2]) && isset($h[2]["message"])) ? (string)$h[2]["message"] : "";
                    pc_simpan($db, "insert into $tp(no_rawat,noKunjungan,kdTindakanSK,tgl_perawatan,jam,kd_jenis_prw,material,bhp,tarif_tindakandr,tarif_tindakanpr,kso,menejemen,biaya_rawat) values(?,?,?,?,?,?,?,?,?,?,?,?,?)", "sssssssssssss",
                        array($r["no_rawat"], $r["noKunjungan"], substr($sk, 0, 15), $r["tgl_perawatan"], $r["jam_rawat"], $r["kd_jenis_prw"], $r["material"], $r["bhp"], $r["tdr"], $r["tpr"], $r["kso"], $r["menejemen"], $r["biaya_rawat"]));
                }
            }
        }
        return $n;
    }
?>
