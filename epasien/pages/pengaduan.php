<?php
    ob_start();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once('../conf/conf.php');
    amankanHalaman();
    if(!isset($_SESSION["ses_pasien"])){
        exit();
    }
    $pesan      = isset($_POST['pesan'])?trim($_POST['pesan']):NULL;
    $pesan      = cleankar2($pesan);
    $sekarang   = date("Y-m-d");
    $max        = getOne("select ifnull(MAX(CONVERT(RIGHT(id,6),signed)),0)+1 from pengaduan where id like '".str_replace("-","",$sekarang)."%'");
    $no_urut    = str_replace("-","",$sekarang).sprintf("%06s", $max);
   
    if($pesan != "") {
        Tambah4("pengaduan","'$no_urut','".date("Y-m-d H:i:s")."','".cleankar(encrypt_decrypt($_SESSION["ses_pasien"],"d"))."','$pesan'");
    }
?>
