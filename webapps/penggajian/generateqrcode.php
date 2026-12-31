<?php
    include '../conf/conf.php';
    amankanHalaman();
    bukaIyemHalaman();
    include '../phpqrcode/qrlib.php'; 
    
    $kodedokter = validTeks(str_replace("_"," ",(isset($_GET['kodedokter'])?$_GET['kodedokter']:"")));
    $usere      = isset($_GET['usere'])?$_GET['usere']:NULL;
    $passwordte = isset($_GET['passwordte'])?$_GET['passwordte']:NULL;
    $nmdokter   = ((USERHYBRIDWEB!==$usere)||(!cekPassHybrid($passwordte))||empty($kodedokter))?"":getOne("select dokter.nm_dokter from dokter where dokter.kd_dokter='$kodedokter'");
    if(!empty($nmdokter)){
        $PNG_TEMP_DIR   = dirname(__FILE__).DIRECTORY_SEPARATOR.'temp'.DIRECTORY_SEPARATOR;
        $PNG_WEB_DIR    = 'temp/';
        if (!file_exists($PNG_TEMP_DIR)) mkdir($PNG_TEMP_DIR);
        $filename              = $PNG_TEMP_DIR.basename($kodedokter).'.png';
        $errorCorrectionLevel  = 'L';
        $matrixPointSize       = 4;
        $setting               = mysqli_fetch_array(bukaquery("select nama_instansi,kabupaten from setting"));
        QRcode::png("Dikeluarkan di ".$setting["nama_instansi"].", Kabupaten/Kota ".$setting["kabupaten"]."\nDitandatangani secara elektronik oleh ".$nmdokter."\nID ".getOne3("select ifnull(sha1(sidikjari.sidikjari),'".$kodedokter."') from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik='".$kodedokter."'",$kodedokter)."\n".date('d-m-Y'), $filename, $errorCorrectionLevel, $matrixPointSize, 2);
    }   
?>
