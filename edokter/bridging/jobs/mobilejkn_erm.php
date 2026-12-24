<?php
    /*
     * Port dari KhanzaHMSServiceMobileJKNERM (frmUtama.java). Dijalankan tiap 5 menit (sama seperti Java).
     * Tiga bagian:
     *   1. Pembatalan antrean pasien JKN: referensi_mobilejkn_bpjs_batal berstatus 'Belum' -> /antrean/batal, lalu task 99.
     *   2. Pasien JKN yang sudah Checkin (referensi_mobilejkn_bpjs): task 1..7, farmasi dan task 99 lewat /antrean/updatewaktu.
     *   3. Pasien onsite / non-JKN (reg_periksa yang tidak ada di referensi_mobilejkn_bpjs): /antrean/add (non-BPJS), task 1..7, 99.
     * Seperti Java, status task dibaca sekali per pasien per siklus, jadi satu task maju per siklus (5 menit).
     * Task 1 dan 2 memakai waktu rekaan (validasi/jam registrasi dikurangi beberapa menit) persis seperti Java.
     * Perbedaan dengan Java: lihat PANDUAN_BRIDGING.md (prepared statement, SSL, satu cap waktu, ingatan harian untuk /add dan farmasi,
     * batas atas tanggal batal sampai akhir hari, NOT EXISTS pengganti NOT IN).
     */
    function br_job_mobilejkn_erm($ctx){
        $db = $ctx["db"]; $lay = $ctx["lay"]; $cfg = $ctx["cfg"]; $kering = ($cfg["mode"]!=="kirim");
        $n = array("diperiksa"=>0, "batal"=>0, "add"=>0, "task"=>0, "farmasi"=>0, "gagal"=>0, "dilewati"=>0);
        $nm = "mobilejkn_erm";
        foreach(array("url","consid","secret","user_key") as $k){
            if(!isset($lay[$k]) || $lay[$k]===""){
                br_log($nm, "GALAT", "pengaturan '$k' belum diisi di conf/bridging_config.php");
                $n["gagal"]++;
                return $n;
            }
        }
        $url = rtrim($lay["url"], "/");
        $kodebpjs = br_satu($db, "select password_asuransi.kd_pj from password_asuransi limit 1");
        $tgl2 = date("Y-m-d");
        $tgl1 = date("Y-m-d", strtotime("-".(int)$cfg["tanggal_mundur_hari"]." day"));

        $kirim = function($jalur, $badan, $label) use ($url, $lay, $cfg, $kering, $nm){
            if($kering){
                br_log($nm, "KERING", "AKAN KIRIM ".$jalur." ".$label);
                return array(true, "200", "mode kering");
            }
            list($http, $isi, $err) = br_post($url.$jalur, br_header_apimobilejkn($lay), json_encode($badan, JSON_UNESCAPED_UNICODE|JSON_UNESCAPED_SLASHES), $cfg);
            list($kode, $pesan) = br_metadata($isi);
            if($kode===""){
                br_log($nm, "GALAT", $jalur." ".$label." HTTP ".$http." ".$err." ".$pesan);
                return array(false, (string)$http, $err!=="" ? $err : $pesan);
            }
            br_log($nm, $kode==="200" ? "OK" : "TOLAK", $jalur." ".$label." respon BPJS ".$kode." ".$pesan);
            return array($kode==="200", $kode, $pesan);
        };

        // Mencatat task lalu mengirim /antrean/updatewaktu; bila BPJS menolak, catatan task dihapus agar dicoba lagi.
        $task = function($no_rawat, $kodebooking, $taskid, $datajam) use ($db, $kirim, $kering, &$n){
            $datajam = preg_replace('/\.\d+$/', '', (string)$datajam); // buang pecahan detik hasil SUBDATE
            $boleh = $kering ? true : br_sisip($db, "insert into referensi_mobilejkn_bpjs_taskid values(?,?,?)", "sss", array($no_rawat, (string)$taskid, $datajam));
            if(!$boleh){ return false; }
            $h = $kirim("/antrean/updatewaktu", array(
                "kodebooking"=>$kodebooking, "taskid"=>(string)$taskid, "waktu"=>(string)(strtotime($datajam)*1000)
            ), "task ".$taskid." no_rawat=".$no_rawat);
            $n["task"]++;
            if(!$h[0]){
                $n["gagal"]++;
                if(!$kering){ br_hapus($db, "delete from referensi_mobilejkn_bpjs_taskid where taskid=? and no_rawat=?", "ss", array((string)$taskid, $no_rawat)); }
            }
            return $h[0];
        };

        $modulus = function($no_rawat, $pembagi){
            $d = substr($no_rawat, 13, 1);
            return (ctype_digit($d) ? (int)$d : 0) % $pembagi;
        };

        $flag = function($no_rawat) use ($db){
            $f = array();
            foreach(br_rows($db, "select referensi_mobilejkn_bpjs_taskid.taskid from referensi_mobilejkn_bpjs_taskid where referensi_mobilejkn_bpjs_taskid.no_rawat=?", "s", array($no_rawat)) as $t){
                $f[$t["taskid"]] = true;
            }
            return $f;
        };

        // Task 4 sampai 99 sama untuk pasien JKN dan onsite; hanya $kodebooking yang berbeda.
        $task_lanjutan = function($f, $no_rawat, $kodebooking) use ($db, $kirim, $task, $kering, $nm, &$n){
            if(!empty($f["3"]) && empty($f["4"])){
                $dj = br_satu($db, "select concat(pemeriksaan_ralan.tgl_perawatan,' ',pemeriksaan_ralan.jam_rawat) from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat=? order by pemeriksaan_ralan.tgl_perawatan,pemeriksaan_ralan.jam_rawat limit 1", "s", array($no_rawat));
                if($dj===""){
                    $dj = br_satu($db, "select if(mutasi_berkas.diterima='0000-00-00 00:00:00','',mutasi_berkas.diterima) from mutasi_berkas where mutasi_berkas.no_rawat=?", "s", array($no_rawat));
                }
                if($dj!==""){ $task($no_rawat, $kodebooking, 4, $dj); }
            }
            if(!empty($f["4"]) && empty($f["5"])){
                $dj = br_satu($db, "select if(mutasi_berkas.kembali='0000-00-00 00:00:00','',mutasi_berkas.kembali) from mutasi_berkas where mutasi_berkas.no_rawat=?", "s", array($no_rawat));
                if($dj===""){
                    $dj = br_satu($db, "select now() from reg_periksa where reg_periksa.stts='Sudah' and reg_periksa.no_rawat=?", "s", array($no_rawat));
                }
                if($dj!==""){ $task($no_rawat, $kodebooking, 5, $dj); }
            }
            if(!empty($f["5"]) && empty($f["6"])){
                $noresep = br_satu($db, "select resep_obat.no_resep from resep_obat where resep_obat.no_rawat=? order by resep_obat.no_resep limit 1", "s", array($no_rawat));
                if($noresep!=="" && !br_ingat_ada($nm, "farmasi:".$no_rawat)){
                    $racik = (int)br_satu($db, "select count(resep_dokter_racikan.no_resep) from resep_dokter_racikan where resep_dokter_racikan.no_resep=?", "s", array($noresep), "0");
                    $h = $kirim("/antrean/farmasi/add", array(
                        "kodebooking"=>$kodebooking, "jenisresep"=>($racik>0 ? "Racikan" : "Non Racikan"),
                        "nomorantrean"=>(int)substr($noresep, -4), "keterangan"=>"Resep dibuat secara elektronik di poli"
                    ), "no_rawat=".$no_rawat);
                    $n["farmasi"]++;
                    if($h[0]){ if(!$kering){ br_ingat_simpan($nm, "farmasi:".$no_rawat); } }
                    else{ $n["gagal"]++; }
                }
                $dj = br_satu($db, "select concat(resep_obat.tgl_perawatan,' ',resep_obat.jam) from resep_obat where resep_obat.tgl_perawatan<>'0000-00-00' and resep_obat.status='ralan' and resep_obat.no_rawat=? order by resep_obat.tgl_perawatan,resep_obat.jam limit 1", "s", array($no_rawat));
                if($dj!==""){ $task($no_rawat, $kodebooking, 6, $dj); }
            }
            if(!empty($f["6"]) && empty($f["7"])){
                $dj = br_satu($db, "select concat(resep_obat.tgl_penyerahan,' ',resep_obat.jam_penyerahan) from resep_obat where resep_obat.status='ralan' and resep_obat.no_rawat=? and concat(resep_obat.tgl_penyerahan,' ',resep_obat.jam_penyerahan)<>'0000-00-00 00:00:00' order by resep_obat.tgl_penyerahan,resep_obat.jam_penyerahan limit 1", "s", array($no_rawat));
                if($dj!==""){ $task($no_rawat, $kodebooking, 7, $dj); }
            }
            if(empty($f["99"])){
                $dj = br_satu($db, "select now() from reg_periksa where reg_periksa.stts='Batal' and reg_periksa.no_rawat=?", "s", array($no_rawat));
                if($dj!==""){ $task($no_rawat, $kodebooking, 99, $dj); }
            }
        };

        /* ---------------------------------------------------------- 1. pembatalan antrean pasien JKN */
        $batas_awal = ($tgl1===$tgl2) ? date("Y-m-d", strtotime($tgl2." -6 day")) : $tgl1;
        $akhir = date("Y-m-d", strtotime($tgl2." +1 day")); // sampai akhir hari ini (Java: hanya sampai 00:00 sehingga batal hari ini tertunda sehari)
        foreach(br_rows($db, "select * from referensi_mobilejkn_bpjs_batal where referensi_mobilejkn_bpjs_batal.statuskirim='Belum' and referensi_mobilejkn_bpjs_batal.tanggalbatal >= ? and referensi_mobilejkn_bpjs_batal.tanggalbatal < ? order by referensi_mobilejkn_bpjs_batal.tanggalbatal", "ss", array($batas_awal, $akhir)) as $b){
            $h = $kirim("/antrean/batal", array("kodebooking"=>$b["nobooking"], "keterangan"=>(string)$b["keterangan"]), "no_rawat=".$b["no_rawat_batal"]);
            $n["batal"]++;
            if($h[0]){
                if(!$kering){ br_hapus($db, "update referensi_mobilejkn_bpjs_batal set statuskirim='Sudah' where nobooking=?", "s", array($b["nobooking"])); }
                if((string)$b["tanggalbatal"]!=="" && (string)$b["no_rawat_batal"]!==""){
                    $task($b["no_rawat_batal"], $b["nobooking"], 99, $b["tanggalbatal"]);
                }
            }else{
                $n["gagal"]++;
            }
        }

        /* ---------------------------------------------------------- 2. pasien JKN (Checkin) */
        $jkn = br_rows($db,
            "select referensi_mobilejkn_bpjs.nobooking,referensi_mobilejkn_bpjs.no_rawat,referensi_mobilejkn_bpjs.validasi ".
            "from referensi_mobilejkn_bpjs inner join reg_periksa on referensi_mobilejkn_bpjs.no_rawat=reg_periksa.no_rawat ".
            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli ".
            "inner join dokter on reg_periksa.kd_dokter=dokter.kd_dokter ".
            "where referensi_mobilejkn_bpjs.status='Checkin' and referensi_mobilejkn_bpjs.tanggalperiksa between ? and ? order by referensi_mobilejkn_bpjs.tanggalperiksa", "ss", array($tgl1, $tgl2));
        foreach($jkn as $r){
            $n["diperiksa"]++;
            $no = $r["no_rawat"]; $kb = $r["nobooking"];
            $f = $flag($no);
            if(empty($f["1"])){
                $dj = br_satu($db, "select subdate(referensi_mobilejkn_bpjs.validasi, interval ? minute) from referensi_mobilejkn_bpjs where referensi_mobilejkn_bpjs.no_rawat=?", "is", array(33+$modulus($no, 7), $no));
                if($dj!==""){ $task($no, $kb, 1, $dj); }
            }
            if(!empty($f["1"]) && empty($f["2"])){
                $dj = br_satu($db, "select subdate(referensi_mobilejkn_bpjs.validasi, interval ? minute) from referensi_mobilejkn_bpjs where referensi_mobilejkn_bpjs.no_rawat=?", "is", array(18+$modulus($no, 4), $no));
                if($dj!==""){ $task($no, $kb, 2, $dj); }
            }
            if(!empty($f["2"]) && empty($f["3"])){
                $dj = br_satu($db, "select referensi_mobilejkn_bpjs.validasi from referensi_mobilejkn_bpjs where referensi_mobilejkn_bpjs.no_rawat=?", "s", array($no));
                if($dj!==""){ $task($no, $kb, 3, $dj); }
            }
            $task_lanjutan($f, $no, $kb);
        }

        /* ---------------------------------------------------------- 3. pasien onsite / non-JKN */
        $onsite = br_rows($db,
            "select reg_periksa.no_reg,reg_periksa.no_rawat,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.kd_dokter,dokter.nm_dokter,reg_periksa.kd_poli,poliklinik.nm_poli,reg_periksa.stts_daftar,reg_periksa.no_rkm_medis,reg_periksa.kd_pj ".
            "from reg_periksa inner join dokter on reg_periksa.kd_dokter=dokter.kd_dokter inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli ".
            "where reg_periksa.tgl_registrasi between ? and ? and not exists (select 1 from referensi_mobilejkn_bpjs where referensi_mobilejkn_bpjs.no_rawat=reg_periksa.no_rawat and referensi_mobilejkn_bpjs.tanggalperiksa between ? and ?) ".
            "order by concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg)", "ssss", array($tgl1, $tgl2, $tgl1, $tgl2));
        foreach($onsite as $r){
            $n["diperiksa"]++;
            $no = $r["no_rawat"];
            $hari = br_hari_khanza($r["tgl_registrasi"]);
            $jadwal = br_rows($db, "select jam_mulai,jam_selesai,kuota from jadwal where jadwal.hari_kerja=? and jadwal.kd_dokter=? and jadwal.kd_poli=? limit 1", "sss", array($hari, $r["kd_dokter"], $r["kd_poli"]));
            if(!$jadwal){
                br_log($nm, "LEWAT", "jadwal poli/dokter tidak ditemukan no_rawat=".$no);
                $n["dilewati"]++;
                continue;
            }
            $jd = $jadwal[0];
            $kodedokter = br_satu($db, "select maping_dokter_dpjpvclaim.kd_dokter_bpjs from maping_dokter_dpjpvclaim where maping_dokter_dpjpvclaim.kd_dokter=?", "s", array($r["kd_dokter"]));
            $kodepoli   = br_satu($db, "select maping_poli_bpjs.kd_poli_bpjs from maping_poli_bpjs where maping_poli_bpjs.kd_poli_rs=?", "s", array($r["kd_poli"]));
            if($kodedokter==="" || $kodepoli===""){
                br_log($nm, "LEWAT", "mapping poli/dokter tidak ditemukan no_rawat=".$no);
                $n["dilewati"]++;
                continue;
            }
            $f = $flag($no);
            if(empty($f["1"])){
                if($r["kd_pj"]!==$kodebpjs && !br_ingat_ada($nm, "add:".$no)){
                    $noreg  = (int)$r["no_reg"];
                    $kuota  = (int)$jd["kuota"];
                    $estimasi = (strtotime($r["tgl_registrasi"]." ".$jd["jam_mulai"]) + $noreg*5*60)*1000;
                    $baru = str_replace(array("Baru","Lama","-"), array("1","0","0"), (string)$r["stts_daftar"]);
                    $h = $kirim("/antrean/add", array(
                        "kodebooking"=>$no, "jenispasien"=>"NON JKN", "nomorkartu"=>"-", "nik"=>"-", "nohp"=>"-",
                        "kodepoli"=>$kodepoli, "namapoli"=>$r["nm_poli"], "pasienbaru"=>(int)$baru, "norm"=>$r["no_rkm_medis"],
                        "tanggalperiksa"=>$r["tgl_registrasi"], "kodedokter"=>ctype_digit($kodedokter) ? (int)$kodedokter : $kodedokter,
                        "namadokter"=>$r["nm_dokter"], "jampraktek"=>substr($jd["jam_mulai"], 0, 5)."-".substr($jd["jam_selesai"], 0, 5),
                        "jeniskunjungan"=>3, "nomorreferensi"=>"-", "nomorantrean"=>$r["no_reg"], "angkaantrean"=>$noreg,
                        "estimasidilayani"=>$estimasi, "sisakuotajkn"=>$kuota-$noreg, "kuotajkn"=>$kuota,
                        "sisakuotanonjkn"=>$kuota-$noreg, "kuotanonjkn"=>$kuota,
                        "keterangan"=>"Peserta harap 30 menit lebih awal guna pencatatan administrasi."
                    ), "no_rawat=".$no);
                    $n["add"]++;
                    if($h[0]){ if(!$kering){ br_ingat_simpan($nm, "add:".$no); } }
                    else{ $n["gagal"]++; }
                }
                $dj = br_satu($db, "select subdate(concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg), interval ? minute) from reg_periksa where reg_periksa.no_rawat=?", "is", array(38+$modulus($no, 9), $no));
                if($dj!==""){ $task($no, $no, 1, $dj); }
            }
            if(!empty($f["1"]) && empty($f["2"])){
                $dj = br_satu($db, "select subdate(concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg), interval ? minute) from reg_periksa where reg_periksa.no_rawat=?", "is", array(13+$modulus($no, 6), $no));
                if($dj!==""){ $task($no, $no, 2, $dj); }
            }
            if(!empty($f["2"]) && empty($f["3"])){
                $dj = br_satu($db, "select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?", "s", array($no));
                if($dj!==""){ $task($no, $no, 3, $dj); }
            }
            $task_lanjutan($f, $no, $no);
        }
        return $n;
    }
?>
