<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    amankanHalaman();
    
    $usere      = isset($_GET['usere'])?trim($_GET['usere']):NULL;
    $passwordte = isset($_GET['passwordte'])?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=Kontak";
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
            $_SESSION['ses_admin_kepegawaian']="admin";
            $url = "index.php?act=DetailBerkasPegawai&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nik"=>validTeks(str_replace("_"," ",isset($_GET['nik'])?$_GET['nik']:"")),"kategori"=>validTeks(str_replace("_"," ",isset($_GET['kategori'])?$_GET['kategori']:"")))),"e");			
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
                unset($_SESSION["ses_admin_kepegawaian"]);
            }
            $url = "index.php?act=Kontak";
        }
    }
    header("Location:".$url);
?>
