<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    amankanHalaman();
    bukaIyemHalaman();
    
    $usere      = isset($_GET['usere'])?trim($_GET['usere']):NULL;
    $passwordte = isset($_GET['passwordte'])?trim($_GET['passwordte']):NULL;
    if (isset($_GET['act'])&&($_GET['act']=="login")){
        if((USERHYBRIDWEB===$usere)&&(cekPassHybrid($passwordte))){
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            ini_set("session.use_strict_mode","1");
            if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
                ini_set("session.cookie_secure","1");
            }
            session_start();
            if(isset($_COOKIE[session_name()])&&($_COOKIE[session_name()]===session_id())){ session_regenerate_id(true); }
            $_SESSION['ses_admin_berkas_rawat']="admin";
            $url = "index.php?act=Detail2NonHapus&action=TAMBAH&iyem=".encrypt_decrypt("{\"no_rawat\":\"".validTeks4((isset($_GET['no_rawat'])?$_GET['no_rawat']:""),20)."\"}","e");			
        }else{
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            ini_set("session.use_strict_mode","1");
            if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
                ini_set("session.cookie_secure","1");
            }
            session_start();
            session_destroy();
            if (cekSessiAdmin()){
                unset($_SESSION["ses_admin_berkas_rawat"]);
            }
            $url = "index.php?act=HomeAdmin";
        }
        header("Location:".iyemUrl($url));
    }
?>
