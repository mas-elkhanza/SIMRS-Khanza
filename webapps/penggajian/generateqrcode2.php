<?php
    include '../conf/conf.php';
    amankanHalaman();
    bukaIyemHalaman();
    include '../phpqrcode/qrlib.php'; 
    
    $usere      = isset($_GET['usere'])?$_GET['usere']:NULL;
    $passwordte = isset($_GET['passwordte'])?$_GET['passwordte']:NULL;
    $barcode    = validTeks8((isset($_GET['barcode'])?$_GET['barcode']:""),50);
    if((USERHYBRIDWEB===$usere)&&(cekPassHybrid($passwordte))&&(!empty($barcode))){
        $PNG_TEMP_DIR   = dirname(__FILE__).DIRECTORY_SEPARATOR.'temp'.DIRECTORY_SEPARATOR;
        $PNG_WEB_DIR    = 'temp/';
        if (!file_exists($PNG_TEMP_DIR)) mkdir($PNG_TEMP_DIR);
        $filename              = $PNG_TEMP_DIR.basename($barcode).'.png';
        $errorCorrectionLevel  = 'L';
        $matrixPointSize       = 4;
        $barcode=str_replace("_"," ",$barcode);
        $barcode=str_replace("garing","/",$barcode);
        $barcode=str_replace("cross","#",$barcode);
        QRcode::png($barcode, $filename, $errorCorrectionLevel, $matrixPointSize, 2);
    }   
?>
