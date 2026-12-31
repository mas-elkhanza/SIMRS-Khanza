<?php
    require_once('../../conf/conf.php');
    amankanHalaman();
    bukaIyemHalaman();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    if(!isset($_SESSION['ses_admin_penagihanpiutang'])){
        exit(header("Location:../index.php"));
    }
    
    $img            = isset($_POST["image"])?$_POST["image"]:"";
    $folderPath     = "upload/";
    $image_parts    = explode(";base64,", $img);
    $image_base64   = isset($image_parts[1])?base64_decode($image_parts[1],true):false;
    if(($image_base64===false)||(substr($image_base64,0,3)!=="\xFF\xD8\xFF")){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Gambar belum diambil atau tidak valid, silahkan ulangi ..!!</font></center>");
    }
    $fileName       = namaFileAcak("jpeg");
    $file           = $folderPath . $fileName;
    $notagihan      = validTeks((isset($_POST['notagihan'])?$_POST['notagihan']:(isset($_SESSION['notagihan'])?$_SESSION['notagihan']:"")));
    $datalama       = mysqli_fetch_array(bukaquery("select bukti_penagihan_piutang.photo from bukti_penagihan_piutang where bukti_penagihan_piutang.no_tagihan='$notagihan'"));
    if(!$datalama){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Data tidak ditemukan, silahkan ulangi ..!!</font></center>");
    }
    $lama           = $datalama[0];
    if(@file_put_contents($file, $image_base64)!==false){
        Ubah2("bukti_penagihan_piutang","photo='pages/upload/$fileName' where no_tagihan='$notagihan'");
        hapusBerkasLama($folderPath,$lama,"bukti_penagihan_piutang","photo");
    } else {
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Gagal menyimpan gambar, silahkan ulangi ..!!</font></center>");
    }
?>
<html xmlns="http://www.w3.org/1999/xhtml">
<body>
    <center><br><br><font face='tahoma' size='4' color='#545454'>Proses uploud photo selesai, silahkan tutup browser ..!!  </font></center>
    <script type='text/javascript'>window.open('', '_self').close();window.open('','_self','').close();window.close();this.focus();self.opener=this;self.close();</script>
</body>
</html>
