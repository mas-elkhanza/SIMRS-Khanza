<?php
    /* Menampilkan satu berkas gambar hasil pemeriksaan. Hanya untuk dokter yang berhak atas kunjungannya. */
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    require_once(__DIR__."/../conf/conf.php");
    require_once(__DIR__."/../conf/dokter_lib.php");
    require_once(__DIR__."/../conf/gambar.php");
    header("X-Robots-Tag: noindex");

    function dk_gambar_tolak($kode, $pesan){
        http_response_code($kode);
        header("Content-Type: text/plain; charset=utf-8");
        header("Cache-Control: no-store");
        echo $pesan;
        exit;
    }

    if(!isset($_SESSION["ses_dokter"]) || !dk_sesi_periksa(true)){
        dk_gambar_tolak(401, "Silahkan login kembali.");
    }
    $prm   = dk_param();
    $jenis = isset($prm["j"]) ? (string)$prm["j"] : "";
    $nr    = isset($prm["nr"]) ? (string)$prm["nr"] : "";
    $berkas = isset($prm["f"]) ? (string)$prm["f"] : "";
    $peta  = dk_gambar_jenis();
    if(!isset($peta[$jenis]) || $nr==="" || $berkas===""){
        dk_gambar_tolak(404, "Gambar tidak ditemukan.");
    }
    if(dk_pasien($nr, true)===null){
        dk_gambar_tolak(403, "Anda tidak berhak melihat gambar ini.");
    }
    list($tabel, $kolom, $folder) = $peta[$jenis];
    // nama berkas harus benar-benar tercatat untuk kunjungan ini
    if(dk_one("select count(*) from ".$tabel." where no_rawat=? and ".$kolom."=?", "ss", array($nr, $berkas), 0)<1){
        dk_gambar_tolak(404, "Gambar tidak ditemukan.");
    }
    $ext = dk_gambar_ekstensi($berkas);
    if(!dk_gambar_boleh($jenis, $ext)){
        dk_gambar_tolak(415, "Jenis berkas tidak didukung.");
    }
    $jalur = dk_gambar_jalur($folder, $berkas);
    if($jalur===""){
        dk_gambar_tolak(404, "Berkas gambar tidak ada di server.");
    }
    $tipe = array("jpg"=>"image/jpeg", "jpeg"=>"image/jpeg", "png"=>"image/png", "gif"=>"image/gif", "webp"=>"image/webp", "bmp"=>"image/bmp", "pdf"=>"application/pdf");
    header("Content-Type: ".$tipe[$ext]);
    header("X-Content-Type-Options: nosniff");
    if($ext!=="pdf"){
        header("Content-Security-Policy: default-src 'none'; img-src 'self' data:; style-src 'unsafe-inline'; sandbox");
    }
    header("Content-Disposition: inline; filename=\"gambar.".$ext."\"");
    header("Cache-Control: private, max-age=600");
    header("Content-Length: ".filesize($jalur));
    readfile($jalur);
