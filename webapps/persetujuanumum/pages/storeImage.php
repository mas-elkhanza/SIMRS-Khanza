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
    if(!isset($_SESSION['ses_admin_persetujuanumum'])){
        exit(header("Location:../index.php"));
    }
    $nosurat           = validTeks4((isset($_POST["nosurat"])?$_POST["nosurat"]:""),20);
    $pengobatan_kepada = validTeks4((isset($_POST["pengobatan_kepada"])?$_POST["pengobatan_kepada"]:""),20);
    $nilai_kepercayaan = validTeks4((isset($_POST["nilai_kepercayaan"])?$_POST["nilai_kepercayaan"]:""),50);

    $img        = isset($_POST["image"])?$_POST["image"]:"";
    $folderPath = "upload/";
    $image_parts     = explode(";base64,", $img);
    $image_base64    = isset($image_parts[1])?base64_decode($image_parts[1],true):false;
    if(($image_base64===false)||(substr($image_base64,0,3)!=="\xFF\xD8\xFF")){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Gambar belum diambil atau tidak valid, silahkan ulangi ..!!</font></center>");
    }
    $fileName        = namaFileAcak("jpeg");
    $file            = $folderPath . $fileName;

    $urlKembali = '../login.php?iyem='.encrypt_decrypt('{"usere":"'.USERHYBRIDWEB.'","passwordte":"'.buatPassHybrid().'"}','e');
    $htmlHead = "<head><link rel='icon' href='../../favicon.ico' type='image/x-icon'/><title>SIMKES Khanza</title><link rel='stylesheet' href='../css/bootstrap.min.css'/><style>#results { padding:0px; background:#EEFFEE; width:490; height:390 }</style></head>";
    try {
        Tambah3("surat_persetujuan_umum_pembuat_pernyataan","'".$nosurat."','pages/upload/$fileName'");
        if(@file_put_contents($file, $image_base64)===false){
            Hapus2("surat_persetujuan_umum_pembuat_pernyataan","photo='pages/upload/$fileName'");
            exit($htmlHead."<body><center>Gagal menyimpan gambar, silahkan ulangi ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>");
        }
        Ubah2("surat_persetujuan_umum","pengobatan_kepada='$pengobatan_kepada',nilai_kepercayaan='$nilai_kepercayaan' where no_surat='$nosurat'");
        echo $htmlHead."<body><center>Proses Pengambilan Persetujuan Umum Pasien/Keluarga Pasien Sudah Selesai ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
    } catch (mysqli_sql_exception $e) {
        if($e->getCode() == 1062){
            echo $htmlHead."<body><center>Gagal, kemungkinan sudah dilakukan pengambilan persetujuan sebelumnya ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
        } else {
            echo $htmlHead."<body><center>Gagal, silahkan ulangi ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
        }
    }
?>