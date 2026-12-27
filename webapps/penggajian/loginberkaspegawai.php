<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    
    $usere      = trim(isset($_GET['usere']))?trim($_GET['usere']):NULL;
    $passwordte = trim(isset($_GET['passwordte']))?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=Kontak";
    if (isset($_GET['act'])&&($_GET['act']=="login")){
        if((USERHYBRIDWEB===$usere)&&(PASHYBRIDWEB===$passwordte)){
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            session_start();
            $_SESSION['ses_admin_kepegawaian']="admin";
            $url = "index.php?act=DetailBerkasPegawai&action=TAMBAH&nik=".validTeks(isset($_GET['nik'])?$_GET['nik']:"")."&kategori=".validTeks(isset($_GET['kategori'])?$_GET['kategori']:"")."";			
        }else{
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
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
