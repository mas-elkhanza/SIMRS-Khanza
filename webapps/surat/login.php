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
            $_SESSION['ses_admin_suratsurat']="admin";
            $url = "index.php?act=List&iyem=".encrypt_decrypt(json_encode(array("tgl1"=>validTeks(isset($_GET['tgl1'])?$_GET['tgl1']:""),"tgl2"=>validTeks(isset($_GET['tgl2'])?$_GET['tgl2']:""),"ruang"=>validTeks(str_replace("_"," ",isset($_GET['ruang'])?$_GET['ruang']:"")),"sttssurat"=>validTeks(str_replace("_"," ",isset($_GET['sttssurat'])?$_GET['sttssurat']:"")),"sttsbalas"=>validTeks(str_replace("_"," ",isset($_GET['sttsbalas'])?$_GET['sttsbalas']:"")),"keyword"=>validTeks(str_replace("_"," ",isset($_GET['keyword'])?$_GET['keyword']:"")))),"e");			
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
                    unset($_SESSION["ses_admin_suratsurat"]);
                }
                $url = "index.php?act=HomeAdmin";
        }          
    }
    header("Location:".$url);  
?>
