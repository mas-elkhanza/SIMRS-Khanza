<?php
    ob_start();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    session_start();
    require_once('../conf/conf.php');
    if(!isset($_SESSION["ses_pasien"],$_SESSION["kd_poli"],$_SESSION["kd_dokter"],$_SESSION["tgl_registrasi"],$_SESSION["no_reg"])){
        exit();
    }
    
    switch (URUTNOREG) {
        case "poli" : 
            echo "<p class='col-pink'>".getOne("select count(no_rawat) from reg_periksa where stts = 'Belum' and kd_poli='".cleankar2($_SESSION["kd_poli"])."' and tgl_registrasi='".cleankar2($_SESSION["tgl_registrasi"])."' and no_reg < '".cleankar2($_SESSION["no_reg"])."' ")." Antrian Lagi</p>";
            break;
        case "dokter" : 
            echo "<p class='col-pink'>".getOne("select count(no_rawat) from reg_periksa where stts = 'Belum' and kd_dokter='".cleankar2($_SESSION["kd_dokter"])."' and tgl_registrasi='".cleankar2($_SESSION["tgl_registrasi"])."' and no_reg < '".cleankar2($_SESSION["no_reg"])."'")." Antrian Lagi</p>";
            break;
        case "dokter + poli" : 
            echo "<p class='col-pink'>".getOne("select count(no_rawat) from reg_periksa where stts = 'Belum' and kd_poli='".cleankar2($_SESSION["kd_poli"])."' and kd_dokter='".cleankar2($_SESSION["kd_dokter"])."' and tgl_registrasi='".cleankar2($_SESSION["tgl_registrasi"])."' and no_reg < '".cleankar2($_SESSION["no_reg"])."'")." Antrian Lagi</p>";
            break;
        default : 
            echo "<p class='col-pink'>".getOne("select count(no_rawat) from reg_periksa where stts = 'Belum' and kd_dokter='".cleankar2($_SESSION["kd_dokter"])."' and tgl_registrasi='".cleankar2($_SESSION["tgl_registrasi"])."' and no_reg < '".cleankar2($_SESSION["no_reg"])."'")." Antrian Lagi</p>";
            break;
    }
?>
