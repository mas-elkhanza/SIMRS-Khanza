<?php
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    include_once "../conf/conf.php";
    amankanHalaman();
    bukaIyemHalaman();
    include_once "conf/command.php";
    $act=isset($_GET['act'])?$_GET['act']:NULL;
    if ($act=="login"){
        $capcay = isset($_SESSION["Capcay_berkasrawat"])?$_SESSION["Capcay_berkasrawat"]:NULL;
        unset($_SESSION["Capcay_berkasrawat"]);
        if(empty($capcay)||($capcay!==preg_replace('/[^0-9]/','',(string)(isset($_POST["inputcaptcha"])?$_POST["inputcaptcha"]:"")))){
            exit(header("Location:index.php"));
        }
        $usere      = validTeks4(trim(isset($_POST['usere'])?$_POST['usere']:""),30);
        $passwordte = validTeks4(trim(isset($_POST['passwordte'])?$_POST['passwordte']:""),30);
        
        $sql = "SELECT password_asuransi.kd_pj FROM password_asuransi WHERE password_asuransi.usere=aes_encrypt('".$usere."','nur') AND password_asuransi.passworde=aes_encrypt('".$passwordte."','windi')";
        $hasil=bukaquery($sql);
        if($baris = mysqli_fetch_array($hasil)) {
            if(isset($_COOKIE[session_name()])&&($_COOKIE[session_name()]===session_id())){ session_regenerate_id(true); }
            $_SESSION["ses_vedika"]="admin";
            $_SESSION["carabayar"]=encrypt_decrypt($baris[0],"e");
            header("Location:index.php?act=ListVedika");
        }else{
            $_SESSION["ses_vedika"]=null;
            unset($_SESSION["ses_vedika"]);
            $_SESSION["carabayar"]=null;
            unset($_SESSION["carabayar"]); 
            session_destroy();
            header("Location:index.php");
        }
    }
    
?>
