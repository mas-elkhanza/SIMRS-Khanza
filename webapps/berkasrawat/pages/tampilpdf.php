<?php
     require_once("../../conf/conf.php");
     amankanHalaman();
     bukaIyemHalaman();
     ini_set("session.cookie_httponly","1");
     ini_set("session.cookie_samesite","Lax");
     ini_set("session.use_strict_mode","1");
     if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
         ini_set("session.cookie_secure","1");
     }
     session_start();
     header("Expires: Mon, 26 Jul 1997 05:00:00 GMT"); 
     header("Last-Modified: ".gmdate("D, d M Y H:i:s")." GMT"); 
     header("Cache-Control: no-store, no-cache, must-revalidate"); 
     header("Cache-Control: post-check=0, pre-check=0", false);
     header("Pragma: no-cache"); // HTTP/1.0
?>

<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <link href="../css/default.css" rel="stylesheet" type="text/css" />
</head>
<body>
    <table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" class="tbl_form">
    <?php
        $norawat      = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
        $norawat      = json_decode(encrypt_decrypt($norawat,"d"),true); 
        $no_rawat     = validTeks4(isset($norawat["no_rawat"])?$norawat["no_rawat"]:"",20);
        if (($no_rawat!="")&&isset($_SESSION['ses_vedika'])&&(getOne("select count(reg_periksa.no_rawat) from reg_periksa where reg_periksa.no_rawat='$no_rawat' and reg_periksa.kd_pj='".validTeks4(encrypt_decrypt($_SESSION["carabayar"],"d"),3)."'")>0)) {
            $_sql2 = "SELECT berkas_digital_perawatan.no_rawat,berkas_digital_perawatan.kode, 
                      master_berkas_digital.nama,berkas_digital_perawatan.lokasi_file 
                      from berkas_digital_perawatan inner join master_berkas_digital 
                      on berkas_digital_perawatan.kode=master_berkas_digital.kode 
                      where berkas_digital_perawatan.no_rawat='$no_rawat' ORDER BY master_berkas_digital.nama ASC ";
            $hasil2=bukaquery($_sql2);
            $no=1;
            while($baris2 = mysqli_fetch_array($hasil2)) { 
                echo "<tr class='isi8'> 
                        <td width='99%'>
                            <object data='../".$baris2["lokasi_file"]."' type='application/pdf' width='100%' height='730px'>
                            Tidak suport pdf, Silahkan download <a href='../".$baris2["lokasi_file"]."'>Download PDF</a>
                            </object>
                        </td>
                      </tr>";
            }
        }else{
            exit(header("Location:../index.php"));
        }
    ?>                                
    </table>    
</body>
</html>

