<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 session_start();
 if(!isset($_SESSION['ses_admin_kepegawaian'])||($_SESSION['ses_admin_kepegawaian']!="admin")){
     exit(header("Location:../../index.php"));
 }
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanStatusWp.xls");
    header("Pragma: no-cache");
    header("Expires: 0");
    include '../../../conf/conf.php';
    amankanHalaman();
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<html>
    <head>
        <link rel="icon" href="../../../favicon.ico" type="image/x-icon"/>
        <link href="../../css/default.css" rel="stylesheet" type="text/css" />
    </head>
    <body>
   <?php
        $keyword = isset($iyem['keyword'])?$iyem['keyword']:"";
        $keyword = validTeks($keyword);
        $_sql    = "SELECT stts_wp.stts,stts_wp.ktg FROM stts_wp where stts_wp.stts like '%".$keyword."%' or stts_wp.ktg like '%".$keyword."%' ORDER BY stts_wp.stts ASC ";
        $hasil   = bukaquery($_sql);
        $no      = 1;
        if(mysqli_num_rows($hasil)!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h3><font color='999999'>Laporan Master Status WP</font></h3></caption>
                    <tr class='head'>
                        <td width='10%'><div align='center'>No.</strong></div></td>
                        <td width='28%'><div align='center'>Status WP</div></td>
                        <td width='60%'><div align='center'>Keterangan</div></td>
                    </tr>";
            while($baris = mysqli_fetch_array($hasil)) {
                echo "<tr class='isi'>
                        <td>$no</td>  
                        <td>$baris[0]</td>
                        <td>$baris[1]</td> 
                     </tr>";
                $no++;
            }
            echo "</table>";
        }else {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>					    
                        <td width='10%'><div align='center'>Proses</div></td>
                        <td width='28%'><div align='center'>Status WP</div></td>
                        <td width='60%'><div align='center'>Keterangan</div></td>
                    </tr>
                  </table>";
        } 
    ?>
    </body>
</html>
