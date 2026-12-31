<?php
    include '../conf/conf.php';
    amankanHalaman();
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanRekapKunjuangnDokter.xls");
    header("Pragma: no-cache");
    header("Expires: 0");
?>
<html>
    <body>
    <?php
        reportsqlinjection();  
        $usere      = isset($_GET['usere'])?trim($_GET['usere']):NULL;
        $passwordte = isset($_GET['passwordte'])?trim($_GET['passwordte']):NULL;
        if((USERHYBRIDWEB===$usere)&&(cekPassHybrid($passwordte))){
            $tanggal1      = validTeks4((isset($_GET['tanggal1'])?$_GET['tanggal1']:""),20); 
            $tanggal2      = validTeks4((isset($_GET['tanggal2'])?$_GET['tanggal2']:""),20); 

            $_sql = "select dokter.kd_dokter,dokter.nm_dokter from dokter ";            
            $hasil=bukaquery($_sql);

            if(mysqli_num_rows($hasil)!=0) { 
              echo "<table width='100%'  border='1' align='left' cellpadding='0' cellspacing='0' class='tbl_form'>
                     <caption><br/><center><font color='000000' size='4' face='Arial'>Laporan Kunjuangan Rawat Jalan Per Dokter<br> Periode $tanggal1 s.d. $tanggal2 </font></center><br/></caption>
                     <tr class=isi15>
                        <td width='5%' align=center>No</td>
                        <td width='35%' align=center>Nama Dokter</td>
                        <td width='20%' align=center>Pasien Lama</td>
                        <td width='20%' align=center>Pasien Baru</td>
                        <td width='20%' align=center>Jumlah Pasien</td>
                     </tr>";
                     $i=1;
                     $lama=0;
                     $baru=0;
                     $total=0;
                     $jumlah=array();
                     $hasiljumlah=bukaquery("select reg_periksa.kd_dokter,ifnull(sum(reg_periksa.stts_daftar='Lama'),0),ifnull(sum(reg_periksa.stts_daftar='Baru'),0),count(reg_periksa.no_rawat) from reg_periksa where reg_periksa.tgl_registrasi between '$tanggal1' and '$tanggal2' group by reg_periksa.kd_dokter");
                     while($barisjumlah = mysqli_fetch_array($hasiljumlah)) {
                         $jumlah[strtoupper(rtrim($barisjumlah[0]))]=$barisjumlah;
                     }
                     while($baris = mysqli_fetch_array($hasil)) { 
                                       $kunci = strtoupper(rtrim($baris[0]));
                                       $jlama = isset($jumlah[$kunci])?$jumlah[$kunci][1]:0;
                                       $lama=$lama+$jlama;
                                       $jbaru = isset($jumlah[$kunci])?$jumlah[$kunci][2]:0;
                                       $baru=$baru+$jbaru;
                                       $jtotal = isset($jumlah[$kunci])?$jumlah[$kunci][3]:0;
                                       $total=$total+$jtotal;
                       echo "<tr class='isi15'>
                               <td>$i &nbsp;</td>
                               <td>".$baris[1]." &nbsp;</td>
                               <td>".$jlama." &nbsp;</td>
                               <td>".$jbaru." &nbsp;</td>
                               <td>".$jtotal." &nbsp;</td>
                             </tr>";$i++;
                                          }    
                       echo "
                       <tr class=isi15>
                         <td>&nbsp;</td>
                         <td>Total</td>
                         <td>$lama &nbsp;</td>
                         <td>$baru &nbsp;</td>
                         <td>$total &nbsp;</td>
                       </tr>    
                     </table>";

            } else {echo "<b>Data masih kosong !</b>";}
        }else {
            exit(header("Location:../index.php"));
        }    
            
    ?>

    </body>
</html>
