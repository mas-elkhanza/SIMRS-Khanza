<?php
    /*
     * Gambar hasil pemeriksaan (radiologi, USG, EKG, Echo, endoskopi, PA, berkas digital, dll.).
     * Berkas gambar disimpan Khanza di folder web (mis. webapps/radiologi/pages/upload/xxx.jpg).
     * Gambar TIDAK dibuka lewat tautan langsung ke folder itu, tetapi lewat pages/dk_gambar.php
     * yang memeriksa hak dokter atas kunjungan tersebut dan mencocokkan nama berkas dengan isi database.
     *
     * Letak folder dasar dicari otomatis: <induk edokter>/webapps atau <induk edokter>.
     * Bila letaknya lain, buat conf/gambar_config.php berisi:  define('DK_GAMBAR_DASAR', '/jalur/ke/webapps');
     */
    if(is_file(__DIR__."/gambar_config.php")){
        include_once(__DIR__."/gambar_config.php");
    }

    // kunci => [tabel, kolom berkas, subfolder, label, kolom kunci tambahan (untuk tampilan)]
    function dk_gambar_jenis(){
        return array(
            "rad"        => array("gambar_radiologi", "lokasi_gambar", "radiologi", "Radiologi"),
            "usg"        => array("hasil_pemeriksaan_usg_gambar", "photo", "hasilpemeriksaanusg", "USG"),
            "usg_abd"    => array("hasil_pemeriksaan_usg_abdomen_gambar", "photo", "hasilpemeriksaanusgabdomen", "USG Abdomen"),
            "usg_gyn"    => array("hasil_pemeriksaan_usg_gynecologi_gambar", "photo", "hasilpemeriksaanusggynecologi", "USG Ginekologi"),
            "usg_uro"    => array("hasil_pemeriksaan_usg_urologi_gambar", "photo", "hasilpemeriksaanusgurologi", "USG Urologi"),
            "usg_neo"    => array("hasil_pemeriksaan_usg_neonatus_gambar", "photo", "hasilpemeriksaanusgneonatus", "USG Neonatus"),
            "usg_testis" => array("hasil_pemeriksaan_usg_testis_gambar", "photo", "hasilpemeriksaanusgtestis", "USG Testis"),
            "usg_mammae" => array("hasil_pemeriksaan_usg_mammae_gambar", "photo", "hasilpemeriksaanusgmammae", "USG Mammae"),
            "usg_kepala" => array("hasil_pemeriksaan_usg_kepala_gambar", "photo", "hasilpemeriksaanusgkepala", "USG Kepala"),
            "ekg"        => array("hasil_pemeriksaan_ekg_gambar", "photo", "hasilpemeriksaanekg", "EKG"),
            "echo"       => array("hasil_pemeriksaan_echo_gambar", "photo", "hasilpemeriksaanecho", "Echo"),
            "echo_ped"   => array("hasil_pemeriksaan_echo_pediatrik_gambar", "photo", "hasilpemeriksaanechopediatrik", "Echo Pediatrik"),
            "treadmill"  => array("hasil_pemeriksaan_treadmill_gambar", "photo", "hasilpemeriksaantreadmill", "Treadmill"),
            "spirometri" => array("hasil_pemeriksaan_spirometri_gambar", "photo", "hasilpemeriksaanspirometri", "Spirometri"),
            "oct"        => array("hasil_pemeriksaan_oct_gambar", "photo", "hasilpemeriksaanoct", "OCT"),
            "slit"       => array("hasil_pemeriksaan_slit_lamp_gambar", "photo", "hasilpemeriksaanslitlamp", "Slit Lamp"),
            "endo_hid"   => array("hasil_endoskopi_hidung_gambar", "photo", "hasilpemeriksaanendoskopihidung", "Endoskopi Hidung"),
            "endo_tel"   => array("hasil_endoskopi_telinga_gambar", "photo", "hasilpemeriksaanendoskopitelinga", "Endoskopi Telinga"),
            "endo_far"   => array("hasil_endoskopi_faring_laring_gambar", "photo", "hasilpemeriksaanendoskopifaringlaring", "Endoskopi Faring Laring"),
            "labpa"      => array("detail_periksa_labpa_gambar", "photo", "labpa", "Lab Patologi Anatomi"),
            "berkas"     => array("berkas_digital_perawatan", "lokasi_file", "berkasrawat", "Berkas Digital")
        );
    }

    // Folder dasar tempat subfolder radiologi, berkasrawat, dst berada. Mengembalikan "" bila tidak ditemukan.
    function dk_gambar_dasar(){
        static $dasar = null;
        if($dasar!==null){
            return $dasar;
        }
        $calon = array();
        if(defined("DK_GAMBAR_DASAR")){
            $calon[] = DK_GAMBAR_DASAR;
        }
        $induk   = dirname(__DIR__, 2);
        $calon[] = $induk."/webapps";
        $calon[] = $induk;
        $dasar   = "";
        foreach($calon as $c){
            $rp = realpath($c);
            if($rp!==false && (is_dir($rp."/radiologi") || is_dir($rp."/berkasrawat") || is_dir($rp."/hasilpemeriksaanusg"))){
                $dasar = $rp;
                break;
            }
        }
        return $dasar;
    }

    // Jalur berkas aman di dalam folder dasar/subfolder. Mengembalikan "" bila tidak aman atau tidak ada.
    function dk_gambar_jalur($subfolder, $berkas){
        $dasar = dk_gambar_dasar();
        if($dasar==="" || $berkas==="" || strlen($berkas)>600){
            return "";
        }
        if(strpos($berkas, "\0")!==false || strpos($berkas, "\\")!==false || strpos($berkas, "..")!==false || $berkas[0]==="/" || preg_match('#^[A-Za-z][A-Za-z0-9+.-]*:#', $berkas)){
            return "";
        }
        $akar = realpath($dasar."/".$subfolder);
        if($akar===false){
            return "";
        }
        $p = realpath($akar."/".$berkas);
        if($p===false || strpos($p, $akar.DIRECTORY_SEPARATOR)!==0 || !is_file($p)){
            return "";
        }
        return $p;
    }

    function dk_gambar_ekstensi($berkas){
        return strtolower(pathinfo($berkas, PATHINFO_EXTENSION));
    }

    function dk_gambar_boleh($jenis, $ext){
        $gambar = array("jpg", "jpeg", "png", "gif", "webp", "bmp");
        if(in_array($ext, $gambar, true)){
            return true;
        }
        return ($jenis==="berkas" && $ext==="pdf");
    }

    // Daftar gambar milik semua kunjungan $daftar_rawat (array no_rawat), dikelompokkan per jenis.
    // Setiap item: jenis, label, berkas, no_rawat, ket (tanggal/keterangan), ext
    function dk_gambar_daftar($daftar_rawat){
        $hasil = array();
        if(count($daftar_rawat)===0){
            return $hasil;
        }
        $jenis = dk_gambar_jenis();
        $ada   = array();
        $nama  = array();
        foreach($jenis as $j){
            $nama[] = $j[0];
        }
        $in = implode(",", array_fill(0, count($nama), "?"));
        foreach(dk_rows("select table_name as t from information_schema.tables where table_schema=database() and table_name in (".$in.")", str_repeat("s", count($nama)), $nama) as $r){
            $ada[strtolower($r["t"])] = true;
        }
        $ph  = implode(",", array_fill(0, count($daftar_rawat), "?"));
        $tp  = str_repeat("s", count($daftar_rawat));
        foreach($jenis as $kunci => $j){
            if(!isset($ada[$j[0]])){
                continue;
            }
            $ket = "''";
            $urut = "";
            if($kunci==="rad"){
                $ket  = "concat(tgl_periksa,' ',jam)";
                $urut = " order by tgl_periksa desc,jam desc";
            }elseif($kunci==="labpa"){
                $ket  = "concat(tgl_periksa,' ',jam)";
                $urut = " order by tgl_periksa desc,jam desc";
            }elseif($kunci==="berkas"){
                $ket  = "ifnull((select nama from master_berkas_digital where master_berkas_digital.kode=berkas_digital_perawatan.kode),'')";
            }
            $baris = dk_rows("select no_rawat,".$j[1]." as berkas,".$ket." as ket from ".$j[0]." where no_rawat in (".$ph.")".$urut." limit 200", $tp, $daftar_rawat);
            foreach($baris as $b){
                if($b["berkas"]===null || $b["berkas"]===""){
                    continue;
                }
                $ext = dk_gambar_ekstensi($b["berkas"]);
                if(!dk_gambar_boleh($kunci, $ext)){
                    continue;
                }
                $hasil[] = array("jenis"=>$kunci, "label"=>$j[3], "berkas"=>$b["berkas"], "no_rawat"=>$b["no_rawat"], "ket"=>$b["ket"], "ext"=>$ext,
                                 "ada"=>(dk_gambar_jalur($j[2], $b["berkas"])!==""));
            }
        }
        return $hasil;
    }

    function dk_gambar_url($jenis, $no_rawat, $berkas){
        return "pages/dk_gambar.php?iyem=".rawurlencode(encrypt_decrypt(json_encode(array("j"=>$jenis, "nr"=>$no_rawat, "f"=>$berkas)), "e"));
    }
?>
