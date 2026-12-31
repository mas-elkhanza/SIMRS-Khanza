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
        $id           = validTeks(isset($iyem['id'])?$iyem['id']:"");
        $_sqlc        = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
        $hasilc       = bukaquery($_sqlc);
        $barisc       = mysqli_fetch_row($hasilc);
        if(!$barisc){
            $barisc = array_fill(0,2,"");
        }
        $_sql         = "SELECT presensi.tgl,presensi.id,presensi.jns,presensi.lembur from presensi where presensi.id='$id' and presensi.tgl like '%".$tahun."-".$bulan."%' ORDER BY presensi.tgl ASC ";
        $hasil        = bukaquery($_sql);
        $jumlah       = mysqli_num_rows($hasil);
        $ttllembur    = 0;
        $ttlhr        = 0;
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Lembur ".$barisc[0]." ".$barisc[1]." Tahun ".$tahun." Bulan ".$bulan."<br></font></h1></caption>
                    <tr class='head'>
                        <td width='90px'><div align='center'>Tgl.Lembur</div></td>
                        <td width='110px'><div align='center'>Jns Lembur</div></td>
                        <td width='110px'><div align='center'><strong>Lembur</div></td>
                    </tr>";
            while($baris = mysqli_fetch_array($hasil)) {
                if($baris[2]=='HB'){
                    $ttllembur=$ttllembur+$baris[3];
                }
                if($baris[2]=='HR'){
                    $ttlhr=$ttlhr+$baris[3];
                }
                echo "<tr class='isi'>
                        <td>$baris[0]&nbsp;</td>
                        <td>$baris[2]&nbsp;</td>
                        <td>$baris[3] Jam &nbsp;</td>
                      </tr>";
            }
            echo "</table>
                  <table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Ttl.Lembur HB : ".$ttllembur." , Ttl.Lembur HR : ".$ttlhr."</div></td>                        
                    </tr>     
                  </table>";
        }else{
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Lembur ".$barisc[0]." ".$barisc[1]." Tahun ".$tahun." Bulan ".$bulan."<br></font></h1></caption>
                    <tr class='head'>
                        <td width='90px'><div align='center'>Tgl.Lembur</div></td>
                        <td width='110px'><div align='center'>Jns Lembur</div></td>
                        <td width='110px'><div align='center'><strong>Lembur</div></td>
                    </tr>
                  </table>";
        } 
    ?>
    </body>
</html>