<?php
    header("X-Robots-Tag: noindex", true);
    ob_start("ob_gzhandler",1048576);
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    date_default_timezone_set('Asia/Jakarta');
    require_once('conf/command.php');
    require_once('conf/conf.php');
    amankanHalaman();
    header("Expires: Tue, 01 Jan 2000 00:00:00 GMT");
    header("Last-Modified: " . gmdate("D, d M Y H:i:s") . " GMT");
    header("Cache-Control: no-store, no-cache, must-revalidate, max-age=0");
    header("Cache-Control: post-check=0, pre-check=0", false);
    header("Pragma: no-cache");
    
    if(!isset($_SESSION["nama_instansi"])){
        $querypengaturan                    = bukaquery("select setting.nama_instansi,setting.alamat_instansi,setting.kabupaten,setting.propinsi,setting.kontak,setting.email,setting.kode_ppk,setting.kode_ppkinhealth,setting.kode_ppkkemenkes,setting.logo from setting");
        while($pengaturan = mysqli_fetch_array($querypengaturan)) {
            $_SESSION["nama_instansi"]      = $pengaturan["nama_instansi"];
            $_SESSION["alamat_instansi"]    = $pengaturan["alamat_instansi"];
            $_SESSION["kabupaten"]          = $pengaturan["kabupaten"];
            $_SESSION["propinsi"]           = $pengaturan["propinsi"];
            $_SESSION["kontak"]             = $pengaturan["kontak"];
            $_SESSION["email"]              = $pengaturan["email"];
            $_SESSION["kode_ppk"]           = $pengaturan["kode_ppk"];
            $_SESSION["kode_ppkinhealth"]   = $pengaturan["kode_ppkinhealth"];
            $_SESSION["kode_ppkkemenkes"]   = $pengaturan["kode_ppkkemenkes"];
            $_SESSION["photo"]              = base64_encode($pengaturan["logo"]);
        }
    }
    
    if(!isset($_SESSION["ses_eksekutif"])){
        include_once "./pages/login.php";
    }else{
        include_once "./pages/homeuser.php";
    }
?>
