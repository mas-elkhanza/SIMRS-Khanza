<?php
    require_once(__DIR__."/dokter_lib.php");

    function title(){
        $judul ="Aplikasi E-Dokter --)(*!!@#$%";
        $judul = preg_replace("[^A-Za-z0-9_\-\./,|]"," ",$judul);
        $judul = str_replace(array('.','-','/',',')," ",$judul);
        $judul = trim($judul);
        echo "$judul";	
    }

    function cekSessiAdmin() {
        if (isset($_SESSION['ses_dokter'])) {
            return true;
        } else {
            return false;
        }
    }

    function PasienAktif() {
        if (cekSessiAdmin()) {
            return $_SESSION['ses_dokter'];
        }
    }

    function isPengunjung() {
        if (cekSessiAdmin()) {
            return false;
        } else {
            return true;
        }
    }

    function formProtek() {
        $aksi=isset($_GET['act'])?$_GET['act']:NULL;
        if (!cekSessiAdmin()) {
            $form = array (
                'HomeUser','Pasien','KonsultasiDokter','KonsultasiPerawat','BalasKonsultasiDokter','BalasKonsultasiPerawat',
                'HasilRadiologi','BacaanRadiologi',
                'Kunjungan','PasienDetail','DkSOAP','DkCatatan','DkDiagnosa','DkTindakan','DkResep','DkLab','DkRad','DkResume','DkSurat','DkOperasi','DkEdukasi','DkBridging'
            );
            foreach ($form as $page) {
                if ($aksi==$page) {
                    echo "<META HTTP-EQUIV = 'Refresh' Content = '0; URL = ?act=Home'>";
                    exit;
                    break;
                }
            }
        }	
    }

    function actionPages() {
        $aksi=isset($_REQUEST['act'])?$_REQUEST['act']:NULL;
        formProtek();
        switch ($aksi) {
            case "Pasien"                   : include_once("pages/listpasien.php"); break;
            case "HomeUser"                 : include_once("pages/listhome.php"); break;
            case "KonsultasiDokter"         : include_once("pages/listkonsultasidokter.php"); break;
            case "KonsultasiPerawat"        : include_once("pages/listkonsultasiperawat.php"); break;
            case "BalasKonsultasiDokter"    : include_once("pages/listbalaskonsultasidokter.php"); break;
            case "BalasKonsultasiPerawat"   : include_once("pages/listbalaskonsultasiperawat.php"); break;
            case "HasilRadiologi"           : include_once("pages/listhasilradiologi.php"); break;
            case "BacaanRadiologi"          : include_once("pages/listbacaanradiologi.php"); break;
            case "Kunjungan"                : include_once("pages/dk_kunjungan.php"); break;
            case "PasienDetail"             : include_once("pages/dk_pasien.php"); break;
            case "DkSOAP"                   : include_once("pages/dk_soap.php"); break;
            case "DkCatatan"                : include_once("pages/dk_catatan.php"); break;
            case "DkDiagnosa"               : include_once("pages/dk_diagnosa.php"); break;
            case "DkTindakan"               : include_once("pages/dk_tindakan.php"); break;
            case "DkResep"                  : include_once("pages/dk_resep.php"); break;
            case "DkLab"                    : include_once("pages/dk_lab.php"); break;
            case "DkRad"                    : include_once("pages/dk_rad.php"); break;
            case "DkResume"                 : include_once("pages/dk_resume.php"); break;
            case "DkSurat"                  : include_once("pages/dk_surat.php"); break;
            case "DkOperasi"                : include_once("pages/dk_operasi.php"); break;
            case "DkEdukasi"                : include_once("pages/dk_edukasi.php"); break;
            case "DkBridging"               : include_once("pages/dk_bridging.php"); break;
            default                         : include_once("pages/listhome.php");
        }   
    }
 
?>
