<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    
    $usere      = trim(isset($_GET['usere']))?trim($_GET['usere']):NULL;
    $passwordte = trim(isset($_GET['passwordte']))?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=Home";
    if (isset($_GET['act'])&&($_GET['act']=="login")){
        if((USERHYBRIDWEB===$usere)&&(PASHYBRIDWEB===$passwordte)){
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            session_start();
            $_SESSION['ses_admin_penagihanpiutang']= "admin";
            $_SESSION['notagihan']= validTeks(isset($_GET['notagihan'])?$_GET['notagihan']:"");
            $url = "index.php?act=Kamera";			
        }else{
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            session_start();
            session_destroy();
            if (cekSessiAdmin()){
                unset($_SESSION["ses_admin_penagihanpiutang"]);
            }
            $url = "index.php?act=Home";
        }
    }
    header("Location:".$url);
    
?>
