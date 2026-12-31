<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 session_start();
 if(!isset($_SESSION['ses_admin_kepegawaian'])){
     exit(header("Location:../../index.php"));
 }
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
        $say     = "pegawai.id=keanggotaan.id and keanggotaan.koperasi='Y'";
        $_sql    = "SELECT pegawai.id,pegawai.nik,pegawai.nama FROM pegawai,keanggotaan where $say and pegawai.nik like '%".$keyword."%' or $say and pegawai.nama like '%".$keyword."%' ORDER BY pegawai.id ASC ";
        $hasil   = bukaquery($_sql);
        $jumlah  = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Peminjaman</font></h1></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='200px'><div align='center'>Nama</div></td>
                        <td width='200px'><div align='center'>Keterangan Pinjam</div></td>
                    </tr>";                        
                    $datapinjam = array();
                    $hasilprefetch = bukaquery("select peminjaman_koperasi.id as idpegawai from peminjaman_koperasi where peminjaman_koperasi.status='Belum Lunas' group by peminjaman_koperasi.id");
                    while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                        $datapinjam[$barisprefetch["idpegawai"]] = true;
                    }
                    while($baris = mysqli_fetch_array($hasil)) {
                        $status = isset($datapinjam[$baris[0]])?"Ada Pinjaman":"Tidak Ada Pinjaman";
                        echo "<tr class='isi'>
                                <td>$baris[1] &nbsp;</td>
                                <td>$baris[2] &nbsp;</td>
                                <td>$status &nbsp;</td>
                             </tr>";
                    }
            echo "</table>
                  <table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah</div></td>                        
                    </tr>     
                 </table>";
        } 
    ?>
    </body>
</html>