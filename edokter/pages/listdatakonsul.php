<?php
    require_once(__DIR__.'/../conf/conf.php');
    
    if(session_status() == PHP_SESSION_NONE){
        ini_set("session.cookie_httponly","1");
        ini_set("session.cookie_samesite","Lax");
        ini_set("session.use_strict_mode","1");
        if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
            ini_set("session.cookie_secure","1");
        }
        session_start();
    }
    amankanHalaman();
    if(!isset($_SESSION["ses_dokter"])){
        exit();
    }
    
    $halaman             = isset($_GET["act"])?$_GET["act"]:NULL;
    $kdDokter            = validTeks4(encrypt_decrypt($_SESSION["ses_dokter"], "d"), 20);
    $activeMenuDokter    = (($halaman == "KonsultasiDokter")||($halaman == "BalasKonsultasiDokter")) ? "class='active'" : "";
    $activeMenuPerawat   = (($halaman == "KonsultasiPerawat")||($halaman == "BalasKonsultasiPerawat")) ? "class='active'" : "";
    $activeMenuRadiologi = (($halaman == "HasilRadiologi")||($halaman == "BacaanRadiologi")) ? "class='active'" : "";
    $datakonsul          = 0;
    if (getOne("SELECT exists(SELECT 1 FROM konsultasi_medik WHERE NOT EXISTS (SELECT 1 FROM jawaban_konsultasi_medik WHERE jawaban_konsultasi_medik.no_permintaan = konsultasi_medik.no_permintaan) AND konsultasi_medik.kd_dokter_dikonsuli='".$kdDokter."')")>0){
        echo "<li $activeMenuDokter>
                <a href=\"index.php?act=KonsultasiDokter\">
                    <i class=\"material-icons\">medical_services</i>
                    <span>Konsultasi Dokter</span>
                </a>
              </li>";
        $datakonsul++;
    }
    
    if (getOne("SELECT exists(SELECT 1 FROM konsultasi_perawat WHERE NOT EXISTS (SELECT 1 FROM jawaban_konsultasi_perawat WHERE jawaban_konsultasi_perawat.no_permintaan = konsultasi_perawat.no_permintaan) AND konsultasi_perawat.kd_dokter_dikonsuli='".$kdDokter."')")>0){
        echo "<li $activeMenuPerawat>
                <a href=\"index.php?act=KonsultasiPerawat\">
                    <i class=\"material-icons\">book</i>
                    <span>Konsultasi Perawat</span>
                </a>
              </li>";
        $datakonsul++;
    }

    if (getOne("SELECT 1 FROM periksa_radiologi left join hasil_radiologi on hasil_radiologi.no_rawat=periksa_radiologi.no_rawat AND hasil_radiologi.tgl_periksa=periksa_radiologi.tgl_periksa AND hasil_radiologi.jam=periksa_radiologi.jam WHERE hasil_radiologi.no_rawat is null AND periksa_radiologi.kd_dokter='".$kdDokter."' ORDER BY periksa_radiologi.no_rawat DESC LIMIT 1")>0){
        echo "<li $activeMenuRadiologi>
                <a href=\"index.php?act=HasilRadiologi\">
                    <i class=\"material-icons\">collections_bookmark</i>
                    <span>Bacaan Radiologi</span>
                </a>
              </li>";
        $datakonsul++;
    }
    
    if($datakonsul>0 && isset($_GET['bell']) && $_GET['bell']=='1'){
        echo "<audio autoplay='true' src='pages/bell.wav'></audio>";
    }
?>