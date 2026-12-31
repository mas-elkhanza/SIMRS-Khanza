<?php
    include '../conf/conf.php';
    amankanHalaman();
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanRL52.xls");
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

            $_sql = "select left(reg_periksa.tgl_registrasi,7) from reg_periksa where reg_periksa.tgl_registrasi between '$tanggal1' and '$tanggal2' group by left(reg_periksa.tgl_registrasi,7)  order by reg_periksa.tgl_registrasi";            
            $hasil=bukaquery($_sql);

            if(mysqli_num_rows($hasil)!=0) { 
              echo "<table width='100%'  border='1' align='left' cellpadding='0' cellspacing='0' class='tbl_form'>
                     <caption><br/><center><font color='000000' size='4' face='Arial'>Laporan RL 52<br> Periode $tanggal1 s.d. $tanggal2 </font></center><br/></caption>
                     <tr class=isi15>
                        <td width='5%' align=center>No</td>
                        <td width='20%' align=center>Bulan</td>
                        <td width='15%' align=center>Tahun</td>
                        <td width='25%' align=center>Poli</td>
                        <td width='10%' align=center>Pasien Lama</td>
                        <td width='10%' align=center>Pasien Baru</td>
                        <td width='15%' align=center>Jumlah Pasien</td>
                     </tr>";
                     $i=1;
                     $lama=0;
                     $baru=0;
                     $total=0;
                     $hasil2=bukaquery("select poliklinik.kd_poli,poliklinik.nm_poli from poliklinik");
                     $daftarbulan = array();
                     while($barisprefetch = mysqli_fetch_array($hasil)) {
                         $daftarbulan[] = $barisprefetch[0];
                     }
                     mysqli_data_seek($hasil,0);
                     $datajumlah = array();
                     $hasilprefetch = bukaquery("select left(reg_periksa.tgl_registrasi,7),reg_periksa.kd_poli,ifnull(sum(reg_periksa.stts_daftar='Lama'),0),ifnull(sum(reg_periksa.stts_daftar='Baru'),0),count(reg_periksa.no_rawat) from reg_periksa where reg_periksa.tgl_registrasi between '".min($daftarbulan)."-01' and last_day('".max($daftarbulan)."-01') group by left(reg_periksa.tgl_registrasi,7),reg_periksa.kd_poli");
                     while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                         $datajumlah[$barisprefetch[0]][strtoupper(rtrim($barisprefetch[1]))] = array($barisprefetch[1],$barisprefetch[2],$barisprefetch[3],$barisprefetch[4]);
                     }
                     while($baris = mysqli_fetch_array($hasil)) { 
                         $jumlah = isset($datajumlah[$baris[0]])?$datajumlah[$baris[0]]:array();
                         if(mysqli_num_rows($hasil2)>0){
                             mysqli_data_seek($hasil2,0);
                         }
                         while($baris2 = mysqli_fetch_array($hasil2)) { 
                             $kunci = strtoupper(rtrim($baris2[0]));
                             $jlama = isset($jumlah[$kunci])?$jumlah[$kunci][1]:0;
                             $lama=$lama+$jlama;
                             $jbaru = isset($jumlah[$kunci])?$jumlah[$kunci][2]:0;
                             $baru=$baru+$jbaru;
                             $jtotal = isset($jumlah[$kunci])?$jumlah[$kunci][3]:0;
                             $total=$total+$jtotal;
                             echo "<tr class='isi15'>
                                       <td>$i &nbsp;</td>
                                       <td>".konversiBulan(substr($baris[0],5,2))."&nbsp;</td>
                                       <td>".substr($baris[0],0,4)." &nbsp;</td>
                                       <td>".$baris2[1]." &nbsp;</td>
                                       <td>".$jlama." &nbsp;</td>
                                       <td>".$jbaru." &nbsp;</td>
                                       <td>".$jtotal." &nbsp;</td>
                                  </tr>";$i++;
                         }
                     }    
                       echo "
                       <tr class=isi15>
                         <td>&nbsp;</td>
                         <td>Total</td>
                         <td>&nbsp;</td>
                         <td>&nbsp;</td>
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
