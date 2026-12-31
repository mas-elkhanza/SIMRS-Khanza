<?php
    include '../conf/conf.php';
    amankanHalaman();
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanRL51.xls");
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
            $tanggal1 = validTeks4((isset($_GET['tanggal1'])?$_GET['tanggal1']:""),20); 
            $tanggal2 = validTeks4((isset($_GET['tanggal2'])?$_GET['tanggal2']:""),20); 
            $_sql     = "select left(reg_periksa.tgl_registrasi,7) from reg_periksa where reg_periksa.tgl_registrasi between '$tanggal1' and '$tanggal2' group by left(reg_periksa.tgl_registrasi,7) order by reg_periksa.tgl_registrasi";            
            $hasil    = bukaquery($_sql);
            if(mysqli_num_rows($hasil)!=0) { 
              echo "<table width='100%'  border='1' align='left' cellpadding='0' cellspacing='0' class='tbl_form'>
                     <caption><br/><center><font color='000000' size='4' face='Arial'>Laporan RL 51<br> Periode $tanggal1 s.d. $tanggal2 </font></center><br/></caption>
                     <tr class=isi15>
                        <td width='5%' align=center>No</td>
                        <td width='20%' align=center>Bulan</td>
                        <td width='15%' align=center>Tahun</td>
                        <td width='20%' align=center>Pasien Lama</td>
                        <td width='20%' align=center>Pasien Baru</td>
                        <td width='20%' align=center>Jumlah Pasien</td>
                     </tr>";
                     $i=1;
                     $lama=0;
                     $baru=0;
                     $total=0;
                     $daftarbulan = array();
                     while($barisprefetch = mysqli_fetch_array($hasil)) {
                         $daftarbulan[] = $barisprefetch[0];
                     }
                     mysqli_data_seek($hasil,0);
                     $datajumlah = array();
                     $hasilprefetch = bukaquery("select left(reg_periksa.tgl_registrasi,7),ifnull(sum(reg_periksa.stts_daftar='Lama'),0),ifnull(sum(reg_periksa.stts_daftar='Baru'),0),count(reg_periksa.no_rawat) from reg_periksa where reg_periksa.tgl_registrasi between '".min($daftarbulan)."-01' and last_day('".max($daftarbulan)."-01') group by left(reg_periksa.tgl_registrasi,7)");
                     while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                         $datajumlah[$barisprefetch[0]] = $barisprefetch;
                     }
                     while($baris = mysqli_fetch_array($hasil)) { 
                                       $barisjumlah = isset($datajumlah[$baris[0]])?array($datajumlah[$baris[0]][1],$datajumlah[$baris[0]][2],$datajumlah[$baris[0]][3]):array(0,0,0);
                                       $jlama = $barisjumlah[0];
                                       $lama=$lama+$jlama;
                                       $jbaru = $barisjumlah[1];
                                       $baru=$baru+$jbaru;
                                       $jtotal = $barisjumlah[2];
                                       $total=$total+$jtotal;
                       echo "<tr class='isi15'>
                               <td>$i &nbsp;</td>
                               <td>".konversiBulan(substr($baris[0],5,2))."&nbsp;</td>
                               <td>".substr($baris[0],0,4)." &nbsp;</td>
                               <td>".$jlama." &nbsp;</td>
                               <td>".$jbaru." &nbsp;</td>
                               <td>".$jtotal." &nbsp;</td>
                             </tr>";$i++;
                     }    
                       echo "
                       <tr class=isi15>
                         <td>&nbsp;</td>
                         <td>Total</td>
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
