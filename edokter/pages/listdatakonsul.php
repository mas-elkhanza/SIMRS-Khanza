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
    //memakai getOne2 agar query yang gagal tidak memindahkan halaman yang sedang diisi dokter
    try {
        if (getOne2("SELECT exists(SELECT 1 FROM konsultasi_medik WHERE NOT EXISTS (SELECT 1 FROM jawaban_konsultasi_medik WHERE jawaban_konsultasi_medik.no_permintaan = konsultasi_medik.no_permintaan) AND konsultasi_medik.kd_dokter_dikonsuli='".$kdDokter."')")>0){
            echo "<li $activeMenuDokter>
                    <a href=\"index.php?act=KonsultasiDokter\">
                        <i class=\"material-icons\">medical_services</i>
                        <span>Konsultasi Dokter</span>
                    </a>
                  </li>";
            $datakonsul++;
        }

        if (getOne2("SELECT exists(SELECT 1 FROM konsultasi_perawat WHERE NOT EXISTS (SELECT 1 FROM jawaban_konsultasi_perawat WHERE jawaban_konsultasi_perawat.no_permintaan = konsultasi_perawat.no_permintaan) AND konsultasi_perawat.kd_dokter_dikonsuli='".$kdDokter."')")>0){
            echo "<li $activeMenuPerawat>
                    <a href=\"index.php?act=KonsultasiPerawat\">
                        <i class=\"material-icons\">book</i>
                        <span>Konsultasi Perawat</span>
                    </a>
                  </li>";
            $datakonsul++;
        }

        if (getOne2("SELECT 1 FROM periksa_radiologi left join hasil_radiologi on hasil_radiologi.no_rawat=periksa_radiologi.no_rawat AND hasil_radiologi.tgl_periksa=periksa_radiologi.tgl_periksa AND hasil_radiologi.jam=periksa_radiologi.jam WHERE hasil_radiologi.no_rawat is null AND periksa_radiologi.kd_dokter='".$kdDokter."' ORDER BY periksa_radiologi.no_rawat DESC LIMIT 1")>0){
            echo "<li $activeMenuRadiologi>
                    <a href=\"index.php?act=HasilRadiologi\">
                        <i class=\"material-icons\">collections_bookmark</i>
                        <span>Bacaan Radiologi</span>
                    </a>
                  </li>";
            $datakonsul++;
        }

        //menu kesan saran lab, resume dan laporan operasi tidak ikut membunyikan bel
        if (getOne2("SELECT 1 FROM periksa_lab WHERE periksa_lab.kategori in ('PK','MB') AND periksa_lab.tgl_periksa>=adddate(current_date(),-7) AND periksa_lab.kd_dokter='".$kdDokter."' ".
                   "AND NOT EXISTS (SELECT 1 FROM saran_kesan_lab WHERE saran_kesan_lab.no_rawat=periksa_lab.no_rawat AND saran_kesan_lab.tgl_periksa=periksa_lab.tgl_periksa AND saran_kesan_lab.jam=periksa_lab.jam) LIMIT 1")>0){
            echo "<li ".((($halaman == "KesanSaranLab")||($halaman == "IsiKesanSaranLab")) ? "class='active'" : "").">
                    <a href=\"index.php?act=KesanSaranLab\">
                        <i class=\"material-icons\">colorize</i>
                        <span>Kesan & Saran Lab</span>
                    </a>
                  </li>";
        }

        //pasien, bayi rawat gabung dan operasi dihitung terpisah agar tidak membaca seluruh tabel
        $belumdibuat         = getOne2(
            "SELECT (SELECT count(dpjp_ranap.no_rawat) FROM kamar_inap inner join dpjp_ranap on dpjp_ranap.no_rawat=kamar_inap.no_rawat left join resume_pasien_ranap on resume_pasien_ranap.no_rawat=dpjp_ranap.no_rawat ".
            "WHERE kamar_inap.stts_pulang not in ('-','Pindah Kamar') AND kamar_inap.tgl_keluar>=adddate(current_date(),-30) AND dpjp_ranap.kd_dokter='".$kdDokter."' AND resume_pasien_ranap.no_rawat is null)+".
            "(SELECT count(dpjp_ranap.no_rawat) FROM kamar_inap inner join ranap_gabung on ranap_gabung.no_rawat=kamar_inap.no_rawat inner join dpjp_ranap on dpjp_ranap.no_rawat=ranap_gabung.no_rawat2 left join resume_pasien_ranap on resume_pasien_ranap.no_rawat=dpjp_ranap.no_rawat ".
            "WHERE kamar_inap.stts_pulang not in ('-','Pindah Kamar') AND kamar_inap.tgl_keluar>=adddate(current_date(),-30) AND dpjp_ranap.kd_dokter='".$kdDokter."' AND resume_pasien_ranap.no_rawat is null)+".
            "(SELECT count(DISTINCT operasi.no_rawat,operasi.tgl_operasi) FROM operasi left join laporan_operasi on laporan_operasi.no_rawat=operasi.no_rawat AND laporan_operasi.tanggal=operasi.tgl_operasi ".
            "WHERE operasi.tgl_operasi>=adddate(current_date(),-30) AND operasi.operator1='".$kdDokter."' AND laporan_operasi.no_rawat is null)"
        );
        if ($belumdibuat>0){
            echo "<li ".(($halaman == "ResumeLaporanOperasi") ? "class='active'" : "").">
                    <a href=\"index.php?act=ResumeLaporanOperasi\">
                        <i class=\"material-icons\">description</i>
                        <span>Resume & Lap.Operasi ($belumdibuat)</span>
                    </a>
                  </li>";
        }
    } catch(mysqli_sql_exception $e){
        //menu yang sudah tampil dibiarkan, dicoba lagi 10 menit berikutnya
    }

    if($datakonsul>0 && isset($_GET['bell']) && $_GET['bell']=='1'){
        echo "<audio autoplay='true' src='pages/bell.wav'></audio>";
    }
?>