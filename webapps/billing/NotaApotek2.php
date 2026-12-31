<?php
 include '../conf/conf.php';
 amankanHalaman();
?>
<html>
    <head>
        <link rel="icon" href="../favicon.ico" type="image/x-icon"/>
        <link href="css/default.css" rel="stylesheet" type="text/css" />
    </head>
    <body>
        <script type="text/javascript">
            window.onload = function() { window.print(); }
        </script>

        <?php
            reportsqlinjection();      
            $usere      = isset($_GET['usere'])?trim($_GET['usere']):NULL;
            $passwordte = isset($_GET['passwordte'])?trim($_GET['passwordte']):NULL;
            if((USERHYBRIDWEB===$usere)&&(cekPassHybrid($passwordte))){
                $nonota    = validTeks4(str_replace("_"," ",(isset($_GET['nonota'])?$_GET['nonota']:"")),20); 

                $_sql      = "SELECT penjualan.tgl_jual,penjualan.nip,penjualan.no_rkm_medis,penjualan.nm_pasien,penjualan.keterangan,penjualan.ongkir,penjualan.ppn,penjualan.nama_bayar from penjualan where penjualan.nota_jual='$nonota'";            
                $hasil     = mysqli_fetch_array(bukaquery($_sql));
                if(!$hasil){
                    $hasil = array_fill_keys(array("keterangan","nama_bayar","nip","nm_pasien","no_rkm_medis","ongkir","ppn","tgl_jual"),"");
                }

                $tanggal   = $hasil["tgl_jual"]; 
                $catatan   = $hasil["keterangan"];
                $petugas   = getOne("select petugas.nama from petugas where petugas.nip='".$hasil["nip"]."'"); 
                $norm      = $hasil["no_rkm_medis"];
                $pasien    = $hasil["nm_pasien"]; 
                $ongkir    = validangka($hasil["ongkir"]);
                $ppnobat   = validangka($hasil["ppn"]);
                $ppn       = validangka(getOne("select akun_bayar.ppn from akun_bayar where akun_bayar.nama_bayar='$hasil[nama_bayar]'"))/100;
                $nilaippn  = 0;

                $_sql = "select detailjual.kode_brng,databarang.nama_brng, detailjual.kode_sat,
                         kodesatuan.satuan,detailjual.h_jual, detailjual.jumlah, 
                         detailjual.subtotal, detailjual.dis, detailjual.bsr_dis,detailjual.tambahan,detailjual.total,detailjual.aturan_pakai from 
                         detailjual inner join databarang inner join kodesatuan inner join jenis 
                         on detailjual.kode_brng=databarang.kode_brng and databarang.kdjns=jenis.kdjns 
                         and detailjual.kode_sat=kodesatuan.kode_sat where 
                         detailjual.nota_jual='$nonota'";            
                $hasil=bukaquery($_sql);


                  $setting=  mysqli_fetch_array(bukaquery("select setting.nama_instansi,setting.alamat_instansi,setting.kabupaten,setting.propinsi,setting.kontak,setting.email,setting.logo from setting"));
                  echo "<table width='".getOne("select set_nota.notaapotek from set_nota")."'  border='0' align='left' cellpadding='0' cellspacing='0' class='tbl_form'>
                         <tr class='isi14'>
                               <td width=50% colspan=4 align=left>
                                   <table width='100%' bgcolor='#ffffff' padding='0' align='left' border='0' class='tbl_form'>
                                        <tr>
                                            <td padding='0'>
                                                <img width='60' height='60' src='data:image/jpeg;base64,". base64_encode($setting['logo']). "'/>
                                            </td>
                                            <td>
                                            <center>
                                                <font color='000000' size='3'  face='Tahoma'>".$setting["nama_instansi"]."</font><br>
                                                <font color='000000' size='2'  face='Tahoma'>
                                                    ".$setting["alamat_instansi"].", ".$setting["kabupaten"].", ".$setting["propinsi"]."<br/>
                                                    ".$setting["kontak"].", E-mail : ".$setting["email"]."
                                                </font> 
                                            </center>
                                            </td>
                                        </tr>
                                   </table>
                               </td>
                         </tr>
                         <tr>
                             <td colspan='6'><hr/>
                                 <table width=100%>
                                     <tr class='isi14'>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>No.RM</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: $norm</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>No.Nota</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: $nonota</font>
                                        </td>                                                                
                                     </tr> 
                                     <tr class='isi14'>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>Nama Pasien</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: $pasien</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>Tanggal</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: $tanggal</font>
                                        </td>                                                                
                                     </tr> 
                                     <tr class='isi14'>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>Alamat Pasien</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: ".getOne(
                                                   "select alamat from pasien where no_rkm_medis='$norm'")."</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>Petugas</font>
                                        </td>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>: $petugas</font>
                                            </td>                                                                
                                     </tr> 

                                     <tr class='isi14'>
                                        <td width='25%'>
                                           <font color='000000' size='2' face='Tahoma'>Catatan</font>
                                        </td>
                                        <td width='25%' colspan='3'>
                                           <font color='000000' size='2' face='Tahoma'>: $catatan</font>
                                        </td>                                                              
                                     </tr> 
                                 </table>
                             </td>
                         </tr>
                         <tr class='isi14'>
                               <td colspan=4 height='100%' valign=top>
                                    <table width=100% cellpadding='0' cellspacing='0'>
                                       <tr class=isi15>
                                           <td width='5%' align=center><font color='000000' size='2'  face='Tahoma'>No</font></td>
                                           <td width='20%' align=center><font color='000000' size='2'  face='Tahoma'>Jml</font></td>
                                           <td width='35%' align=center><font color='000000' size='2'  face='Tahoma'>Nama Barang</font></td>
                                           <td width='20%' align=center><font color='000000' size='2'  face='Tahoma'>Total</font></td>
                                           <td width='20%' align=center><font color='000000' size='2'  face='Tahoma'>Aturan Pakai</font></td>
                                       </tr>";
                                              $ttlpesan=0;
                                              $i=1;
                                              while($barispesan = mysqli_fetch_array($hasil)) { 
                                                  $ttlpesan=$ttlpesan+validangka($barispesan["total"]);
                                                  echo "
                                                    <tr class='isi15'>
                                                        <td><font color='000000' size='2'  face='Tahoma'>$i</font></td>
                                                        <td><font color='000000' size='2'  face='Tahoma'>".$barispesan["jumlah"]." ".$barispesan["satuan"]."</font></td>
                                                        <td><font color='000000' size='2'  face='Tahoma'>".$barispesan["nama_brng"]."</font></td>
                                                        <td align=right><font color='000000' size='2'  face='Tahoma'>".formatDuit2($barispesan["total"])."</font></td>
                                                        <td><font color='000000' size='2'  face='Tahoma'>".$barispesan["aturan_pakai"]."</font></td>
                                                   </tr>";$i++;
                                              }    
                                              $nilaippn=($ttlpesan+$ppnobat)*$ppn;
                                     echo " <tr class='isi14'>
                                              <td colspan=2></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>Tagihan</font></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>".formatDuit2($ttlpesan)."</font></td>
                                              <td></td>
                                            </tr>     
                                            <tr class='isi14'>
                                              <td colspan=2></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>PPN</font></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>".formatDuit2($nilaippn+$ppnobat)."</font></td>
                                              <td></td>
                                            </tr>   
                                            <tr class='isi14'>
                                              <td colspan=2></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>Ongkos Kirim</font></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>".formatDuit2($ongkir)."</font></td>
                                              <td></td>
                                            </tr>   
                                            <tr class='isi14'>
                                              <td colspan=2></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>Total Bayar</font></td>
                                              <td align='right'><font color='000000' size='2'  face='Tahoma'>".formatDuit2($ttlpesan+$nilaippn+$ongkir+$ppnobat)."</font></td>
                                              <td></td>
                                            </tr> 
                                  </table>
                              </td>
                            </tr>
                         </table>";
            }else {
                exit(header("Location:../index.php"));
            } 
        ?>

    </body>
</html>
