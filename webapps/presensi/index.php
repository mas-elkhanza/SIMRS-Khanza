<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 header("X-Frame-Options: SAMEORIGIN");
 header("X-Content-Type-Options: nosniff");
 session_start();
 require_once('conf/command.php');
 require_once('../conf/conf.php');
 header("Expires: Mon, 26 Jul 1997 05:00:00 GMT"); // date in the past
 header("Last-Modified: " . gmdate("D, d M Y H:i:s") . " GMT"); // always modified
 header("Cache-Control: no-store, no-cache, must-revalidate"); // HTTP/1.1
 header("Cache-Control: post-check=0, pre-check=0", false);
 header("Pragma: no-cache"); // HTTP/1.0
 $setting=  mysqli_fetch_array(bukaquery("select setting.nama_instansi,setting.alamat_instansi,setting.kabupaten,setting.propinsi,setting.kontak,setting.email from setting"));
 $halaman = validTeks(isset($_GET["page"])?$_GET["page"]:NULL);
 if($halaman=="Keluar"){
     unset($_SESSION["ses_admin_presensi"]);
     session_destroy();
     exit(header("Location:index.php"));
 }
 $pesanlogin = "";
 if(($halaman=="Login")&&isset($_POST["BtnLogin"])){
     $capcay     = isset($_SESSION["Capcay_presensi"])?$_SESSION["Capcay_presensi"]:NULL;
     unset($_SESSION["Capcay_presensi"]);
     $usere      = validTeks4(trim(isset($_POST["usere"])?$_POST["usere"]:""),30);
     $passwordte = validTeks4(trim(isset($_POST["passwordte"])?$_POST["passwordte"]:""),30);
     if(empty($capcay)||($capcay!==preg_replace('/[^0-9]/','',(string)(isset($_POST["inputcaptcha"])?$_POST["inputcaptcha"]:"")))){
         $pesanlogin = "Angka captcha salah..!!";
     }else if((!empty($usere))&&(!empty($passwordte))&&((getOne("select count(admin.usere) from admin where admin.usere=aes_encrypt('$usere','nur') and admin.passworde=aes_encrypt('$passwordte','windi')")>0)||
             (getOne("select count(user.id_user) from user where user.id_user=aes_encrypt('$usere','nur') and user.password=aes_encrypt('$passwordte','windi') and user.presensi_harian='true'")>0))){
         session_regenerate_id(true);
         $_SESSION["ses_admin_presensi"]=encrypt_decrypt($usere,"e");
         exit(header("Location:index.php?page=Cari"));
     }else{
         $pesanlogin = "User/password salah atau tidak memiliki hak akses Presensi Harian..!!";
     }
 }
?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title><?php title();?></title>
    <script src="js/jquery.min.js"></script>
    <script src="js/webcam.min.js"></script>
    <link rel="stylesheet" href="css/bootstrap.min.css" />
    <style type="text/css">
        #results { padding: 0px; background:#EEFFEE; width: 490; height: 390 }
    </style>
    <link href="css/default.css" rel="stylesheet" type="text/css" />
    <script type="text/javascript" src="conf/validator.js"></script>
</head>
<!--This template was created by www.flash-templates-today.com
Flash-Templates-Today.com - Gives a possibility to obtain a ready free flash template, free css template and other kind of website template!-->
<body>
<!-- begin #container -->
<div id="container">
    <!-- begin #header -->
    <div id="header">
    	<div class="headerBackground">
            <h1><?php echo $setting["nama_instansi"]; ?><br/>SISTEM INFORMASI PRESENSI PEGAWAI</h1>
            <h3><?php echo $setting["alamat_instansi"].", ".$setting["kabupaten"].", ".$setting["propinsi"].". ".$setting["kontak"].", E-mail : ".$setting["email"] ?></h3>
        </div>
        <div id="navcontainer">
            <?php tampilMenu();?>
         </div>
    </div>
    <!-- end #header -->
    <!-- begin #sidebar1 -->

    <!-- end #sidebar1 -->
    <!-- begin #mainContent -->
    <div id="mainContent">
		
	<div class="t">
        <div class="b">
        <div class="l">
        <div class="r">
        <div class="bl">
        <div class="br">
        <div class="tl">
        <div class="tr">
        <div class="y">
        <?php
           if($halaman=="Input"){
               include "inputdata.php";
           }elseif($halaman=="TampilDatang"){
               include "tampildatang.php";
           }elseif($halaman=="TampilPulang"){
               include "tampilpulang.php";
           }elseif($halaman=="GantiKeterangan"){
               include (cekSessiPresensi()?"ubah.php":"login.php");
           }elseif(($halaman=="Cari")||($halaman=="Login")){
               include (cekSessiPresensi()?"cari.php":"login.php");
           }else{
               include "inputdata.php";
           }
        ?>
        </div>
        </div>
        </div>
        </div>
        </div>
        </div>
        </div>
        </div>
        </div>
        </div>
    <!-- end #mainContent -->
    <!-- This clearing element should immediately follow the #mainContent div in order to force the #container div to contain all child floats --><br class="clearfloat" />
    <!-- begin #footer -->
    <div id="footer">
        <p>
        <?php bawah();?>
        </p>
    </div>
    <!-- end #footer -->
</div>
<!-- end #container -->
</body>
</html>


