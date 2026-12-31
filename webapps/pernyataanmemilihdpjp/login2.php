<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    amankanHalaman();
    bukaIyemHalaman();
    
    $cari    = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
    $cari    = json_decode(encrypt_decrypt($cari,"d"),true);
    $url     = "index.php?act=Home";
    if (isset($cari["usere"])) {
        if(($cari["usere"]===USERHYBRIDWEB)&&cekPassHybrid($cari["passwordte"])){
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            ini_set("session.use_strict_mode","1");
            if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
                ini_set("session.cookie_secure","1");
            }
            session_start();
            $nopernyataan=validTeks(isset($cari['nopernyataan'])?$cari['nopernyataan']:""); 
            if(isset($_COOKIE[session_name()])&&($_COOKIE[session_name()]===session_id())){ session_regenerate_id(true); }
            $_SESSION['ses_admin_pernyataanmemilihdpjp']="admin";
            $url = "index.php?act=Kamera2&iyem=".encrypt_decrypt("{\"usere\":\"".USERHYBRIDWEB."\",\"passwordte\":\"".buatPassHybrid()."\",\"nopernyataan\":\"".$nopernyataan."\"}","e");
        }
    }
    header("Location:".iyemUrl($url));
?>
