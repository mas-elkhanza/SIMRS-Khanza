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
    if(!isset($_SESSION['ses_admin_penerimaanaset'])){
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
    $nofaktur       = validTeks((isset($_POST['nofaktur'])?$_POST['nofaktur']:(isset($_SESSION['nofaktur'])?$_SESSION['nofaktur']:"")));
    $datalama       = mysqli_fetch_array(bukaquery("select inventaris_bukti_pemesanan.photo from inventaris_bukti_pemesanan where inventaris_bukti_pemesanan.no_faktur='$nofaktur'"));
    if(!$datalama){
        exit("<center><br><br><font face='tahoma' size='4' color='#545454'>Data tidak ditemukan, silahkan ulangi ..!!</font></center>");
    }
    $lama           = $datalama[0];
    if(@file_put_contents($file, $image_base64)!==false){
        Ubah2("inventaris_bukti_pemesanan","photo='pages/upload/$fileName' where no_faktur='$nofaktur'");
        hapusBerkasLama($folderPath,$lama,"inventaris_bukti_pemesanan","photo");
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
