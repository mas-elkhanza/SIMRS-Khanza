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
            $_SESSION['ses_admin_casemix']="admin";
            $codernik= validTeks4((isset($_GET['codernik'])?$_GET['codernik']:""),30);
            $page    = isset($_GET['page'])?$_GET['page']:"";
            if(($page=="KlaimBaruOtomatis")){
                $url = "index.php?act=KlaimBaruOtomatis&iyem=".encrypt_decrypt(json_encode(array("codernik"=>$codernik)),"e");	
            }else if(($page=="KlaimBaruManual")){
                $url = "index.php?act=KlaimBaruManual&action=no&iyem=".encrypt_decrypt(json_encode(array("codernik"=>$codernik)),"e");	
            }else if(($page=="KlaimBaruManual2")){
                $url = "index.php?act=KlaimBaruManual2&action=no&iyem=".encrypt_decrypt(json_encode(array("codernik"=>$codernik)),"e");	
            }                 		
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
                unset($_SESSION["ses_admin_casemix"]);
            }
            $url = "index.php?act=HomeAdmin";
        }
    }
    header("Location:".$url);
?>
