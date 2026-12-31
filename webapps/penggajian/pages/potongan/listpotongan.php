<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baris        = mysqli_fetch_row($hasil);
   $tahun        = empty($baris[0])?date("Y"):$baris[0];
   $bulan        = empty($baris[1])?date("m"):$baris[1];
?>
<div id="post">
    <div class="entry">
        <div align="center" class="link">
          <a href=?act=InputDansos&action=TAMBAH>| Set Dana Sosial |</a>
          <a href=?act=ListPotongan>| List Potongan |</a>
          <a href=?act=HomeAdmin>| Menu Utama |</a>
        </div>
	<form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
               $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
               $keyword     = validTeks(isset($iyem['keyword'])?$iyem['keyword']:NULL);
               echo "<input type=hidden name=keyword value=$keyword><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                   <td width="25%" >Keyword</td><td width="">:</td>
                   <td width="82%"><input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" autofocus/>
                       <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                   </td>
                </tr>
            </table><br>
            <div style="width: 100%; height: 78%; overflow: auto;">
            <?php
                $_sqldansos     = "SELECT dansos.dana FROM dansos";
                $hasildansos    = bukaquery($_sqldansos);
                $barisdansos    = mysqli_fetch_row($hasildansos);
                $danadansos     = isset($barisdansos[0])?$barisdansos[0]:0;
                $_sqlcari       = "select pegawai.id,pegawai.stts_kerja,koperasi.wajib,jamsostek.biaya as biayajamsostek,bpjs.biaya as biayabpjs,
                                   exists(select potongan.id from potongan where potongan.tahun='$tahun' and potongan.bulan='$bulan' and potongan.id=pegawai.id) as adapotongan
                                   from pegawai inner join keanggotaan on keanggotaan.id=pegawai.id inner join jamsostek on keanggotaan.jamsostek=jamsostek.stts
                                   inner join koperasi on keanggotaan.koperasi=koperasi.stts inner join bpjs on keanggotaan.bpjs=bpjs.stts";
                $hasilcari      = bukaquery($_sqlcari);
                while($bariscari = mysqli_fetch_array($hasilcari)) {
                    $dansos         = ($bariscari["stts_kerja"]!="Poc")?$danadansos:0;
                    $simwajib       = $bariscari["wajib"];
                    $jamsostek      = $bariscari["biayajamsostek"];
                    $bpjs           = $bariscari["biayabpjs"];
                    if($bariscari["adapotongan"]==1) {
                        EditData(" potongan ","bpjs='$bpjs',jamsostek='$jamsostek',dansos='$dansos',simwajib='$simwajib' where potongan.tahun='$tahun' and potongan.bulan='$bulan' and id='$bariscari[0]'  ");
                    }else{
                        InsertData(" potongan ","'$tahun','$bulan','$bariscari[0]','$bpjs','$jamsostek','$dansos','$simwajib','0','0','0','0','0','0','-' ");
                    }
                }


                $keyword   = isset($_POST['keyword'])?trim($_POST['keyword']):NULL;
                $keyword   = validTeks($keyword);

                $_sql      = "SELECT pegawai.id,pegawai.nik,pegawai.nama,pegawai.departemen,keanggotaan.koperasi,keanggotaan.jamsostek,keanggotaan.bpjs,
                                potongan.bpjs,potongan.jamsostek,potongan.dansos,potongan.simwajib,potongan.angkop,potongan.angla,potongan.telpri,potongan.pajak, 
                                potongan.pribadi,potongan.lain,potongan.ktg FROM keanggotaan inner join pegawai on keanggotaan.id=pegawai.id 
                                inner join potongan on pegawai.id=potongan.id WHERE potongan.tahun='".$tahun."' and potongan.bulan='".$bulan."' 
                                and pegawai.stts_aktif='AKTIF' and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%' or pegawai.departemen 
                                like '%".$keyword."%' or keanggotaan.koperasi like '%".$keyword."%' or keanggotaan.bpjs like '%".$keyword."%' or 
                                keanggotaan.jamsostek like '%".$keyword."%') order by pegawai.id ASC ";
                $hasil     = bukaquery($_sql);
                $jumlah    = mysqli_num_rows($hasil);
                $jml       = 0;
                if($jumlah!=0) {
                    echo "<table width='2100px' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                           <tr class='head'>
                               <td width='70px'><div align='center'>Proses</div></td>
                               <td width='100px'><div align='center'>NIP</div></td>
                               <td width='250px'><div align='center'>Nama</div></td>
                               <td width='100px'><div align='center'>Departemen</div></td>
                               <td width='80px'><div align='center'>Anggota Koperasi</div></td>
                               <td width='80px'><div align='center'>Anggota Jamsostek</div></td>
                               <td width='80px'><div align='center'>Anggota BPJS</div></td>
                               <td width='100px'><div align='center'>BPJS</div></td>
                               <td width='100px'><div align='center'>Jamsostek</div></td>
                               <td width='100px'><div align='center'>Dana Sosial</div></td>
                               <td width='100px'><div align='center'>Simpanan Wajib</div></td>
                               <td width='100px'><div align='center'>Angsuran Koperasi</div></td>
                               <td width='100px'><div align='center'>Angsuran Lain</div></td>
                               <td width='100px'><div align='center'>Telepon Pribadi</div></td>
                               <td width='100px'><div align='center'>Pajak</div></td>
                               <td width='100px'><div align='center'>Pribadi</div></td>
                               <td width='100px'><div align='center'>Lain-Lain</div></td>
                               <td width='100px'><div align='center'>Total Potongan</div></td>
                               <td width='200px'><div align='center'>Keterangan</div></td>
                           </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        $ttl=$baris[7]+$baris[8]+$baris[9]+$baris[10]+$baris[11]+$baris[12]+$baris[13]+$baris[14]+$baris[15]+$baris[16];
                        $jml=$jml+$ttl;
                        echo "<tr class='isi' title='$baris[1] $baris[2]'>
                                <td>
                                   <center>
                                       <a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">[Update]</a>
                                   </center>
                               </td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[1]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[2]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[3]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[4]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[5]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[6]</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[7])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[8])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[9])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[10])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[11])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[12])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[13])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[14])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[15])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[16])."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($ttl)."</a></td>
                               <td><a href=?act=InputPotongan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[17]</a></td>
                            </tr>";
                    }
                    echo "</table>";
                } else {
                    echo "<table width='2100px' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='70px'><div align='center'>Proses</div></td>
                                <td width='100px'><div align='center'>NIP</div></td>
                                <td width='250px'><div align='center'>Nama</div></td>
                                <td width='100px'><div align='center'>Departemen</div></td>
                                <td width='80px'><div align='center'>Anggota Koperasi</div></td>
                                <td width='80px'><div align='center'>Anggota Jamsostek</div></td>
                                <td width='80px'><div align='center'>Anggota BPJS</div></td>
                                <td width='100px'><div align='center'>BPJS</div></td>
                                <td width='100px'><div align='center'>Jamsostek</div></td>
                                <td width='100px'><div align='center'>Dana Sosial</div></td>
                                <td width='100px'><div align='center'>Simpanan Wajib</div></td>
                                <td width='100px'><div align='center'>Angsuran Koperasi</div></td>
                                <td width='100px'><div align='center'>Angsuran Lain</div></td>
                                <td width='100px'><div align='center'>Telepon Pribadi</div></td>
                                <td width='100px'><div align='center'>Pajak</div></td>
                                <td width='100px'><div align='center'>Pribadi</div></td>
                                <td width='100px'><div align='center'>Lain-Lain</div></td>
                                <td width='100px'><div align='center'>Total Potongan</div></td>
                                <td width='200px'><div align='center'>Keterangan</div></td>
                            </tr>
                         </table>";
               }
           ?>
            </div>
	</form>
        <?php
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah, Jml.Ptg : ".formatDuit($jml)." <a target=_blank href=../penggajian/pages/potongan/LaporanPotongan.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">| Laporan |</a> </div></td>
                    </tr>
                 </table>");
        ?>
    </div>
</div>
