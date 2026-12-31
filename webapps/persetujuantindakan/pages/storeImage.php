<?php
    require_once('../../conf/conf.php');
    amankanHalaman();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    if(!isset($_SESSION['ses_admin_persetujuantindakan'])){
        exit(header("Location:../index.php"));
    }
    $nopernyataan           = validTeks4((isset($_POST["nopernyataan"])?$_POST["nopernyataan"]:""),20);
    $tindakan_konfirmasi          = "false";
    $diagnosa_konfirmasi          = "false";
    $indikasi_tindakan_konfirmasi = "false";
    $tata_cara_konfirmasi         = "false";
    $tujuan_konfirmasi            = "false";
    $risiko_konfirmasi            = "false";
    $komplikasi_konfirmasi        = "false";
    $prognosis_konfirmasi         = "false";
    $alternatif_konfirmasi        = "false";
    $lain_lain_konfirmasi         = "false";
    $biaya_konfirmasi             = "false";
    
    if(isset($_POST["tindakan_konfirmasi"])) {
        $tindakan_konfirmasi = "true";
    }
    if(isset($_POST["diagnosa_konfirmasi"])) {
        $diagnosa_konfirmasi = "true";
    }
    if(isset($_POST["indikasi_tindakan_konfirmasi"])) {
        $indikasi_tindakan_konfirmasi = "true";
    }
    if(isset($_POST["tata_cara_konfirmasi"])) {
        $tata_cara_konfirmasi = "true";
    }
    if(isset($_POST["tujuan_konfirmasi"])) {
        $tujuan_konfirmasi = "true";
    }
    if(isset($_POST["risiko_konfirmasi"])) {
        $risiko_konfirmasi = "true";
    }
    if(isset($_POST["komplikasi_konfirmasi"])) {
        $komplikasi_konfirmasi = "true";
    }
    if(isset($_POST["prognosis_konfirmasi"])) {
        $prognosis_konfirmasi = "true";
    }
    if(isset($_POST["alternatif_konfirmasi"])) {
        $alternatif_konfirmasi = "true";
    }
    if(isset($_POST["lain_lain_konfirmasi"])) {
        $lain_lain_konfirmasi = "true";
    }
    if(isset($_POST["biaya_konfirmasi"])) {
        $biaya_konfirmasi = "true";
    }
    
    $pilihansetuju  = validTeks4((isset($_POST["pilihansetuju"])?$_POST["pilihansetuju"]:""),20);
    $img            = isset($_POST["image"])?$_POST["image"]:"";
    $folderPath     = "upload/";
    $image_parts    = explode(";base64,", $img);
    $image_base64   = isset($image_parts[1])?base64_decode($image_parts[1],true):false;
    if(($image_base64===false)||(substr($image_base64,0,3)!=="\xFF\xD8\xFF")){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Gambar belum diambil atau tidak valid, silahkan ulangi ..!!</font></center>");
    }
    $fileName       = namaFileAcak("jpeg");
    $file           = $folderPath . $fileName;

    $urlLanjutkan = '../login2.php?iyem='.encrypt_decrypt('{"usere":"'.USERHYBRIDWEB.'","passwordte":"'.buatPassHybrid().'","nopernyataan":"'.$nopernyataan.'"}','e');
    $htmlHead = "<head><link rel='icon' href='../../favicon.ico' type='image/x-icon'/><title>SIMKES Khanza</title><link rel='stylesheet' href='../css/bootstrap.min.css'/><style>#results { padding:0px; background:#EEFFEE; width:490; height:390 }</style></head>";

    try {
        Tambah3("bukti_persetujuan_penolakan_tindakan_penerimainformasi","'".$nopernyataan."','pages/upload/$fileName'");
        if(@file_put_contents($file, $image_base64)===false){
            Hapus2("bukti_persetujuan_penolakan_tindakan_penerimainformasi","photo='pages/upload/$fileName'");
            exit($htmlHead."<body><center>Gagal menyimpan gambar, silahkan ulangi ..!! <br><a href='".$urlLanjutkan."' class='btn btn-secondary'>Kembali</a></center></body>");
        }
        Ubah2("persetujuan_penolakan_tindakan","diagnosa_konfirmasi='$diagnosa_konfirmasi',tindakan_konfirmasi='$tindakan_konfirmasi',indikasi_tindakan_konfirmasi='$indikasi_tindakan_konfirmasi',
               tata_cara_konfirmasi='$tata_cara_konfirmasi',tujuan_konfirmasi='$tujuan_konfirmasi',risiko_konfirmasi='$risiko_konfirmasi',komplikasi_konfirmasi='$komplikasi_konfirmasi',
               prognosis_konfirmasi='$prognosis_konfirmasi',alternatif_konfirmasi='$alternatif_konfirmasi',biaya_konfirmasi='$biaya_konfirmasi',lain_lain_konfirmasi='$lain_lain_konfirmasi',
               pernyataan='$pilihansetuju' where no_pernyataan='$nopernyataan'");
        echo $htmlHead."<body><center>Proses pengambilan persetujuan Pembuat Pernyataan/Penerima Informasi sudah selesai ..!! <br/>Silahkan lanjutkan untuk Pengambilan Saksi 1 Keluarga<br/><a href='".$urlLanjutkan."' class='btn btn-secondary'>Lanjutkan</a></center></body>";
    } catch (mysqli_sql_exception $e) {
        if($e->getCode() == 1062){
            echo $htmlHead."<body><center>Gagal, kemungkinan sudah dilakukan pengambilan persetujuan sebelumnya ..!! <br><a href='".$urlLanjutkan."' class='btn btn-secondary'>Kembali</a></center></body>";
        } else {
            echo $htmlHead."<body><center>Gagal, silahkan ulangi ..!! <br><a href='".$urlLanjutkan."' class='btn btn-secondary'>Kembali</a></center></body>";
        }
    }
?>