<?php
    ob_start();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once('../conf/conf.php');
    amankanHalaman();
    if(!isset($_SESSION["ses_pasien"],$_SESSION["kd_poli"],$_SESSION["kd_dokter"],$_SESSION["tgl_registrasi"],$_SESSION["no_reg"])){
        exit();
    }
    
    $kd_poli        = validTeks($_SESSION["kd_poli"]);
    $kd_dokter      = validTeks($_SESSION["kd_dokter"]);
    $tgl_registrasi = validTeks($_SESSION["tgl_registrasi"]);
    $no_reg         = validTeks($_SESSION["no_reg"]);
    switch (URUTNOREG) {
        case "poli" : 
            $kondisi = "reg_periksa.kd_poli='$kd_poli'";
            break;
        case "dokter + poli" : 
            $kondisi = "reg_periksa.kd_poli='$kd_poli' and reg_periksa.kd_dokter='$kd_dokter'";
            break;
        default : 
            $kondisi = "reg_periksa.kd_dokter='$kd_dokter'";
            break;
    }
    echo "<p class='col-pink'>".getOne("select count(reg_periksa.no_rawat) from reg_periksa where reg_periksa.stts='Belum' and $kondisi and reg_periksa.tgl_registrasi='$tgl_registrasi' and reg_periksa.no_reg<'$no_reg'")." Antrian Lagi</p>";
?>
