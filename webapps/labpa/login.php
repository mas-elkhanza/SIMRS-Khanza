<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    amankanHalaman();
    
    $usere      = isset($_GET['usere'])?trim($_GET['usere']):NULL;
    $passwordte = isset($_GET['passwordte'])?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=HomeAdmin";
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
            $_SESSION['ses_admin']="admin";
            $url = "index.php?act=List&iyem=".encrypt_decrypt(json_encode(array("no_rawat"=>validTeks4((isset($_GET['no_rawat'])?$_GET['no_rawat']:""),20),"tanggal"=>validTeks4((isset($_GET['tanggal'])?$_GET['tanggal']:""),14),"jam"=>validTeks4((isset($_GET['jam'])?$_GET['jam']:""),14),"kd_jenis_prw"=>validTeks4((isset($_GET['kd_jenis_prw'])?$_GET['kd_jenis_prw']:""),20))),"e");			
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
                unset($_SESSION["ses_admin"]);
            }
            $url = "index.php?act=HomeAdmin";
        }
    }
    header("Location:".$url);
?>
