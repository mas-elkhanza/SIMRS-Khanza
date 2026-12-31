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
            $tanggal         = validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:"");
            $id              = validTeks(isset($iyem['id'])?$iyem['id']:"");
            $_sql2           = "SELECT peminjaman_koperasi.id,peminjaman_koperasi.banyak_angsur,peminjaman_koperasi.pinjaman,peminjaman_koperasi.pokok,peminjaman_koperasi.jasa,peminjaman_koperasi.tanggal,peminjaman_koperasi.status FROM peminjaman_koperasi where peminjaman_koperasi.id='$id' and peminjaman_koperasi.tanggal='$tanggal'";
            $hasil2          = bukaquery($_sql2);
            $baris2          = mysqli_fetch_row($hasil2);
            @$id             = $baris2[0];
            @$banyak_angsur  = $baris2[1];
            @$pinjaman       = $baris2[2];
            @$pokok          = $baris2[3];
            @$jasa           = $baris2[4];
            @$setoran        = $baris2[4]+$baris2[3];
            @$tanggal        = $baris2[5];
            @$status         = $baris2[6];                
            $_sql            = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
            $hasil           = bukaquery($_sql);
            $baris           = mysqli_fetch_row($hasil);
            $_sqlj           = "select count(angsuran_koperasi.id),sum(angsuran_koperasi.pokok) from angsuran_koperasi where angsuran_koperasi.id='$id' and angsuran_koperasi.tanggal_pinjam='$tanggal' group by angsuran_koperasi.id";
            $hasilj          = bukaquery($_sqlj);
            $barisj          = mysqli_fetch_array($hasilj);
            @$jml_sdh_angsur = $barisj[0];
            @$sdh_setor      = $barisj[1];
            @$sisa_pinjam    = $pinjaman-($jml_sdh_angsur*$pokok);
        ?>
        <table width="100%" align="center">
            <caption><h1 class=title><font color='999999'>Laporan Bayar Peminjaman</font></h1></caption>
            <tr class="head">
                <td width="31%" >NIP</td><td width="">:</td>
                <td width="67%">
                 <?php echo @$baris[0];?>
                </td>
            </tr>
            <tr class="head">
                <td width="31%">Nama</td><td width="">:</td>
                <td width="67%"><?php echo @$baris[1];?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Tanggal Pinjam</td><td width="">:</td>
                <td width="67%"><?php echo $tanggal;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Angsuran</td><td width="">:</td>
                <td width="67%"><?php echo $banyak_angsur;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($pinjaman);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Pokok</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($pokok);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jasa</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($jasa);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Setoran</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($setoran);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Status Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo $status;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Sdh Diangsur</td><td width="">:</td>
                <td width="67%"><?php echo formatDec($jml_sdh_angsur);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Ttl.Sdh Diangsur</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($sdh_setor);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Sisa Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($sisa_pinjam);?></td>
            </tr>
        </table>     
        <?php
            $_sql   = "select angsuran_koperasi.id,angsuran_koperasi.tanggal_pinjam,angsuran_koperasi.tanggal_angsur,angsuran_koperasi.pokok,angsuran_koperasi.jasa from angsuran_koperasi where angsuran_koperasi.id='$id' and angsuran_koperasi.tanggal_pinjam='$tanggal'";
            $hasil  = bukaquery($_sql);
            $jumlah = mysqli_num_rows($hasil);
            if($jumlah!=0) {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='5%'><div align='center'>No.</div></td>
                            <td width='15%'><div align='center'>Tgl.Angsur</div></td>
                            <td width='23%'><div align='center'>Pokok</div></td>
                            <td width='23%'><div align='center'>Jasa</div></td>
                            <td width='24%'><div align='center'>Angsuran</div></td>
                        </tr>";
                $i=1;
                while($baris = mysqli_fetch_array($hasil)) {
                  echo "<tr class='isi' title='$baris[2], $baris[3], $baris[4]'>
                            <td>$i</td>
                            <td>$baris[2]</td>
                            <td>".formatDuit($baris[3])."</td>
                            <td>".formatDuit($baris[4])."</td>
                            <td>".formatDuit($baris[3]+$baris[4])."</td>
                       </tr>";$i++;
                }
                echo "</table>";
            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='5%'><div align='center'>No.</div></td>
                            <td width='15%'><div align='center'>Tgl.Angsur</div></td>
                            <td width='23%'><div align='center'>Pokok</div></td>
                            <td width='23%'><div align='center'>Jasa</div></td>
                            <td width='24%'><div align='center'>Angsuran</div></td>
                        </tr>
                     </table>";
            }
        ?>
    </body>
</html>
