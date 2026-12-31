<?php
    include '../conf/conf.php';
    amankanHalaman();
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanRL53penyakitranap.xls");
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
            $alamatip      = validTeks4(str_replace("_"," ",(isset($_GET['alamatip'])?$_GET['alamatip']:"")),20); 

            $_sql = "select temporary.no,temporary.temp1,temporary.temp2,temporary.temp3,temporary.temp4,temporary.temp5,temporary.temp6,temporary.temp7,temporary.temp8 from temporary where temporary.temp37='$alamatip' order by temporary.no";                
            $hasil=bukaquery($_sql);

            if(mysqli_num_rows($hasil)!=0) { 
              echo "<table width='100%'  border='1' align='left' cellpadding='0' cellspacing='0' class='tbl_form'>
                     <caption><br/><center><font color='000000' size='4' face='Arial'>Laporan RL 53 10 Besar Penyakit Rawat Inap<br> Periode $tanggal1 s.d. $tanggal2 </font></center><br/></caption>
                     <tr class=isi15>
                        <td width='5%' align=center rowspan=2>No.Urut</td>
                        <td width='20%' align=center rowspan=2>Kode ICD 10</td>
                        <td width='15%' align=center rowspan=2>Deskripsi</td>
                        <td width='25%' align=center colspan=2>Pasien Keluar Hidup Menurut Jenis Kelamin</td>
                        <td width='25%' align=center colspan=2>Pasien Keluar Mati Menurut Jenis Kelamin</td>
                        <td width='10%' align=center rowspan=2>Jumlah</td>
                     </tr>
                     <tr class=isi15>
                        <td align=center>Laki-Laki</td>
                        <td align=center>Perempuan</td>
                        <td align=center>Laki-Laki</td>
                        <td align=center>Perempuan</td>
                     </tr>";
                     $i=1;
                     while($baris = mysqli_fetch_array($hasil)) { 
                         echo "<tr>
                                 <td>$i</td>
                                 <td>$baris[1] &nbsp;</td>
                                 <td>$baris[2] &nbsp;</td>
                                 <td>$baris[4] &nbsp;</td>
                                 <td>$baris[5] &nbsp;</td>
                                 <td>$baris[6] &nbsp;</td>
                                 <td>$baris[7] &nbsp;</td>
                                 <td>$baris[8] &nbsp;</td>
                               </tr>";$i++;
                     }    
                     echo "</table>";            
            } else {echo "<b>Data masih kosong !</b>";}
        }else {
            exit(header("Location:../index.php"));
        }  
    ?>

    </body>
</html>
