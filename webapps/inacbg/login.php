<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    
    $usere      = trim(isset($_GET['usere']))?trim($_GET['usere']):NULL;
    $passwordte = trim(isset($_GET['passwordte']))?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=HomeAdmin";
    if (isset($_GET['act'])&&($_GET['act']=="login")){
        if((USERHYBRIDWEB===$usere)&&(PASHYBRIDWEB===$passwordte)){
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            session_start();
            $_SESSION['ses_admin_casemix']="admin";
            $codernik= validTeks4((isset($_GET['codernik'])?$_GET['codernik']:""),30);
            $page    = isset($_GET['page'])?$_GET['page']:"";
            if(($page=="KlaimBaruOtomatis")){
                $url = "index.php?act=KlaimBaruOtomatis&codernik=".$codernik;	
            }else if(($page=="KlaimBaruManual")){
                $url = "index.php?act=KlaimBaruManual&action=no&codernik=".$codernik;	
            }else if(($page=="KlaimBaruManual2")){
                $url = "index.php?act=KlaimBaruManual2&action=no&codernik=".$codernik;	
            }                 		
        }else{
            ini_set("session.cookie_httponly","1");
            ini_set("session.cookie_samesite","Lax");
            session_start();
            session_destroy();
            if (cekSessiAdmin()){
                unset($_SESSION["ses_admin_casemix"]);
            }
            $url = "index.php?act=HomeAdmin";
        }
    }
    header("Location:".$url);
?>
