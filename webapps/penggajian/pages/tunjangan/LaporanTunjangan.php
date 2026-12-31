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
        $_sql    = "select pegawai.id,pegawai.nik,pegawai.nama,pegawai.departemen from pegawai where pegawai.stts_aktif='AKTIF' and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%' or pegawai.departemen like '%".$keyword."%') order by pegawai.id ASC ";
        $hasil   = bukaquery($_sql);
        $jumlah  = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Penerima Tunjangan</font></h1></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='250px'><div align='center'>Nama</div></td>
                        <td width='100px'><div align='center'>Departemen</div></td>
                        <td width='300px'><div align='center'>Tnj. Bulanan Diterima</div></td>
                        <td width='250px'><div align='center'>Tnj. Harian Diterima</div></td>
                    </tr>";
                    $tnjbulanan  = array();
                    $hasil2      = bukaquery("select pnm_tnj_bulanan.id,master_tunjangan_bulanan.nama,master_tunjangan_bulanan.tnj from pnm_tnj_bulanan inner join master_tunjangan_bulanan on pnm_tnj_bulanan.id_tnj=master_tunjangan_bulanan.id order by pnm_tnj_bulanan.id,pnm_tnj_bulanan.id_tnj");
                    while($baris2 = mysqli_fetch_array($hasil2)) {
                        $tnjbulanan[$baris2[0]][] = array($baris2[1],$baris2[2]);
                    }
                    $tnjharian  = array();
                    $hasil2      = bukaquery("select pnm_tnj_harian.id,master_tunjangan_harian.nama,master_tunjangan_harian.tnj from pnm_tnj_harian inner join master_tunjangan_harian on pnm_tnj_harian.id_tnj=master_tunjangan_harian.id order by pnm_tnj_harian.id,pnm_tnj_harian.id_tnj");
                    while($baris2 = mysqli_fetch_array($hasil2)) {
                        $tnjharian[$baris2[0]][] = array($baris2[1],$baris2[2]);
                    }
                    while($baris = mysqli_fetch_array($hasil)) {
                        echo "<tr class='isi'>
                                <td>$baris[1]&nbsp;</td>
                                <td>$baris[2]&nbsp;</td>
                                <td>$baris[3]&nbsp;</td>
                                <td>";
                        foreach((isset($tnjbulanan[$baris[0]])?$tnjbulanan[$baris[0]]:array()) as $baris2) {
                            echo "<table width='300px'><tr class='isi3'><td width='150px'>$baris2[0]&nbsp;</td><td>: ".formatDuit($baris2[1])."&nbsp;</td></tr></table>";
                        }
			echo"&nbsp;
				</td>
                                <td>";
                        foreach((isset($tnjharian[$baris[0]])?$tnjharian[$baris[0]]:array()) as $baris2) {
                            echo "<table width='300px'><tr class='isi3'><td width='150px'>$baris2[0]&nbsp;</td><td>: ".formatDuit($baris2[1])."&nbsp;</td></tr></table>";
                        }
                        echo"&nbsp;
                                </td>
                             </tr>";
                    }
            echo "</table>";
        }else{
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Penerima Tunjangan</font></h1></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='250px'><div align='center'>Nama</div></td>
                        <td width='100px'><div align='center'>Departemen</div></td>
                        <td width='300px'><div align='center'>Tnj. Bulanan Diterima</div></td>
			<td width='250px'><div align='center'>Tnj. Harian Diterima</div></td>
                    </tr>
                </table>";
        } 
    ?>
    </body>
</html>