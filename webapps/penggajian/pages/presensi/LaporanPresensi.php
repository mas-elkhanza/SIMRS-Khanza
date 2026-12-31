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
        $_sql         = "SELECT * FROM set_tahun";
        $hasil        = bukaquery($_sql);
        $baris        = mysqli_fetch_row($hasil);
        $tahun        = empty($baris[0])?date("Y"):$baris[0];
        $bulan        = empty($baris[1])?date("m"):$baris[1];
        $bln_leng     = strlen(empty($baris[1])?date("m"):$baris[1]);
        if ($bln_leng==1){
            $bulan    = "0".$bulan;
        }else{
            $bulan    = $bulan;
        }
        $keyword      = isset($iyem['keyword'])?$iyem['keyword']:"";
        $keyword      = validTeks($keyword);
        $_sql         = "SELECT pegawai.id,pegawai.nik,pegawai.nama,rekap.jmlhb,rekap.lemburhb,rekap.jmlhr,rekap.lemburhr FROM pegawai left join (select presensi.id,nullif(sum(presensi.jns='HB'),0) as jmlhb,sum(if(presensi.jns='HB',presensi.lembur,null)) as lemburhb,nullif(sum(presensi.jns='HR'),0) as jmlhr,sum(if(presensi.jns='HR',presensi.lembur,null)) as lemburhr from presensi where presensi.tgl like '%".$tahun."-".$bulan."%' and presensi.jns in ('HB','HR') group by presensi.id) rekap on rekap.id=pegawai.id where pegawai.stts_aktif='AKTIF' and pegawai.nik like '%".$keyword."%' or pegawai.stts_aktif='AKTIF' and pegawai.nama like '%".$keyword."%' ORDER BY pegawai.nik ASC";
        $hasil        = bukaquery($_sql);
        $jumlah       = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Lembur Tahun ".$tahun." Bulan ".$bulan."</font></h1></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='200px'><div align='center'>Nama</div></td>
                        <td width='100px'><div align='center'>Hadir HB</div></td>
                        <td width='100px'><div align='center'>Index Lembur HB</div></td>
                        <td width='100px'><div align='center'>Hadir HR</div></td>
                        <td width='100px'><div align='center'>Index Lembur HR</div></td>
                    </tr>";
            while($baris = mysqli_fetch_array($hasil)) {
                echo "<tr class='isi'>
                        <td>".@$baris[1]."&nbsp;</td>
                        <td>".@$baris[2]."&nbsp;</td>
                        <td>".$baris["jmlhb"]."&nbsp;</td>
                        <td>".$baris["lemburhb"]."&nbsp;</td>
                        <td>".$baris["jmlhr"]."&nbsp;</td>
                        <td>".$baris["lemburhr"]."&nbsp;</td>
                     </tr>";
            }
            echo "</table>";
        } else{
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Lembur Tahun ".$tahun." Bulan ".$bulan."</font></h1></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='200px'><div align='center'>Nama</div></td>
                        <td width='100px'><div align='center'>Hadir HB</div></td>
                        <td width='100px'><div align='center'>Index Lembur HB</div></td>
                        <td width='100px'><div align='center'>Hadir HR</div></td>
                        <td width='100px'><div align='center'>Index Lembur HR</div></td>
                    </tr>
                 </table>";
        }       
    ?>
    </body>
</html>