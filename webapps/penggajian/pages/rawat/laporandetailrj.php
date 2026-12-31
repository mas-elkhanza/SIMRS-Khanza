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
        $_sql      = "SELECT * FROM set_tahun";
        $hasil     = bukaquery($_sql);
        $baristhn  = mysqli_fetch_row($hasil);
        $tahun     = empty($baristhn[0])?date("Y"):$baristhn[0];
        $blnini    = empty($baristhn[1])?date("m"):$baristhn[1];
        $bln_leng  = strlen($blnini);
        $bulan     = "0";
        if ($bln_leng==1){
            $bulan = "0".$blnini;
        }else{
            $bulan = $blnini;
        }
        $id        = validTeks(isset($iyem['id'])?$iyem['id']:"");
        $_sql      = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
        $hasil     = bukaquery($_sql);
        $baris     = mysqli_fetch_row($hasil); 
        if(!$baris){
            $baris = array_fill(0,9,"");
        }
        $nik       = $baris[0];
        $nama      = $baris[1];
        $_sql      = "select rawatjalan.tgl,rawatjalan.id,rawatjalan.tnd,master_tindakan.nama,rawatjalan.jm,rawatjalan.nm_pasien,rawatjalan.kamar,rawatjalan.diagnosa,rawatjalan.jmlh 
                      from rawatjalan inner join master_tindakan on rawatjalan.tnd=master_tindakan.id where rawatjalan.id='$id' and rawatjalan.tgl like '%".$tahun."-".$bulan."%' ORDER BY rawatjalan.tgl ASC";
        $hasil     = bukaquery($_sql);
        $jumlah    = mysqli_num_rows($hasil);
        $ttljm     = 0;
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Rawat Jalan Dokter ".$nik." ".$nama." Tahun ".$tahun." Bulan ".$bulan."</font></h1><br></caption>
                    <tr class='head'>
                        <td width='20%'><div align='center'>Jmlh.Tindakan</div></td>
                        <td width='50%'><div align='center'>Nama Tindakan</div></td>
                        <td width='30%'><div align='center'>JM Tindakan</div></td>
                    </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        $ttljm=$ttljm+$baris[4];
                        echo "<tr class='isi'>
                                <td>$baris[8]&nbsp;</td>
                                <td>$baris[3]&nbsp;</td>
                                <td>".formatDuit($baris[4])."&nbsp;</td>
                             </tr>";
                    }
            echo "</table>
                  <table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td><div align='left'>Jumlah Total JM : Jumlah Total JM : ".formatDuit($ttljm)."</div></td>                        
                        </tr>     
                  </table>";
        }else{
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Rawat Jalan Dokter ".$nik." ".$nama." Tahun ".$tahun." Bulan ".$bulan."</font></h1><br></caption>
                    <tr class='head'>
                        <td width='20%'><div align='center'>Jmlh.Tindakan</div></td>
                        <td width='50%'><div align='center'>Nama Tindakan</div></td>
                        <td width='30%'><div align='center'>JM Tindakan</div></td>
                    </tr>
                  </table>";
        }
    ?>
    </body>
</html>