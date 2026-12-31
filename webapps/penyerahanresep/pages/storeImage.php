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
    if(!isset($_SESSION['ses_admin_penyerahanresep'])){
        exit(header("Location:../index.php"));
    }
    $noresep = validTeks4((isset($_POST['noresep'])?$_POST['noresep']:""),20);
    $img            = isset($_POST["image"])?$_POST["image"]:"";
    $folderPath     = "upload/";
    $image_parts    = explode(";base64,", $img);
    $image_base64   = isset($image_parts[1])?base64_decode($image_parts[1],true):false;
    if(($image_base64===false)||(substr($image_base64,0,3)!=="\xFF\xD8\xFF")){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Gambar belum diambil atau tidak valid, silahkan ulangi ..!!</font></center>");
    }
    $fileName       = namaFileAcak("jpeg");
    $file           = $folderPath . $fileName;

    $urlKembali = '../login.php?iyem='.encrypt_decrypt('{"usere":"'.USERHYBRIDWEB.'","passwordte":"'.buatPassHybrid().'"}','e');
    $htmlHead   = "<head><link rel='icon' href='../../favicon.ico' type='image/x-icon'/><title>SIMKES Khanza</title><link rel='stylesheet' href='../css/bootstrap.min.css'/><style>#results { padding:0px; background:#EEFFEE; width:490; height:390 }</style></head>";

    try {
        Tambah3("bukti_penyerahan_resep_obat","'".$noresep."','pages/upload/$fileName'");
        if(@file_put_contents($file, $image_base64)===false){
            Hapus2("bukti_penyerahan_resep_obat","photo='pages/upload/$fileName'");
            exit($htmlHead."<body><center>Gagal menyimpan gambar, silahkan ulangi ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>");
        }
        Ubah2("resep_obat","tgl_penyerahan=current_date(),jam_penyerahan=current_time() where no_resep='$noresep'");
        echo $htmlHead."<body><center>Proses Penyerahan Resep Selesai ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
    } catch (mysqli_sql_exception $e) {
        if($e->getCode() == 1062){
            echo $htmlHead."<body><center>Gagal, kemungkinan sudah dilakukan penyerahan resep sebelumnya ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
        } else {
            echo $htmlHead."<body><center>Gagal, silahkan ulangi ..!! <br><a href='".$urlKembali."' class='btn btn-secondary'>Kembali</a></center></body>";
        }
    }
?>