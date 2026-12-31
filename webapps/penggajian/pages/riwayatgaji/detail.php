<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        if(!strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages/riwayatgaji/berkas/")){
            exit(header("Location:../index.php"));
        }
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="entry">       
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php
            $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
            $id                 = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
            $gapok              = validangka(isset($iyem['gapok'])?$iyem['gapok']:NULL);
            echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
            $_sql               = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
            $hasil              = bukaquery($_sql);
            $baris              = mysqli_fetch_row($hasil);   
            $_sqlnext         	= "SELECT pegawai.id FROM pegawai WHERE pegawai.id>'$id' order by pegawai.id asc limit 1";
            $hasilnext        	= bukaquery($_sqlnext);
            $barisnext        	= mysqli_fetch_row($hasilnext);
            $next              = isset($barisnext[0])?$barisnext[0]:0;
            $_sqlprev         	= "SELECT pegawai.id FROM pegawai WHERE pegawai.id<'$id' order by pegawai.id desc limit 1";
            $hasilprev        	= bukaquery($_sqlprev);
            $barisprev        	= mysqli_fetch_row($hasilprev);
            $prev              = isset($barisprev[0])?$barisprev[0]:0;
            if(empty($prev)){
                $prev = $next;
            }
            if(empty($next)){
                $next = $prev;
            }
            echo "<div align='center' class='link'>
                      <a href=?act=InputRiwayatGaji&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListRiwayatGaji&action=LIHAT>| List Riwayat Gaji |</a>
                      <a href=?act=InputRiwayatGaji&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                  </div>";
        ?>
        <table width="100%" align="center" border="0" cellpadding="0" cellspacing="0" class="tbl_form">
            <tr class="isi2">
                <td width="17%" >NIP</td><td width="">:</td>
                <td width="31%"><?php echo $baris[0]??"";?></td>
                <td width="17%" >TMT Berkala YAD</td><td width="">:</td>
                <td width="31%">
                    <select name="TglBerkalaYad" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" id="TxtIsi4">
                         <?php
                            loadTglnow();
                         ?>
                    </select>
                    <select name="BlnBerkalaYad" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" id="TxtIsi4">
                         <?php
                            loadBlnnow();
                         ?>
                    </select>
                    <select name="ThnBerkalaYad" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" id="TxtIsi4">
                         <?php
                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%">Nama</td><td width="">:</td>
                <td width="31%"><?php echo $baris[1]??"";?></td>
                <td width="17%" >Nomor S.K.</td><td width="">:</td>
                <td width="31%"><input name="no_sk" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi5'));" type=text id="TxtIsi5" class="inputbox" value="<?php echo isset($no_sk)?$no_sk:NULL;?>" size="25" maxlength="25">
                <span id="MsgIsi5" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Jabatan/Pangkat</td><td width="">:</td>
                <td width="31%"><input name="jabatan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo isset($jabatan)?$jabatan:NULL;?>" size="40" maxlength="50">
                <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Tanggal S.K.</td><td width="">:</td>
                <td width="31%">
                    <select name="TglSK" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi6'));" id="TxtIsi6">
                         <?php
                            loadTglnow();
                         ?>
                    </select>
                    <select name="BlnSK" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi6'));" id="TxtIsi6">
                         <?php
                            loadBlnnow();
                         ?>
                    </select>
                    <select name="ThnSK" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi6'));" id="TxtIsi6">
                         <?php
                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi6" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Gaji Pokok Baru</td><td width="">:</td>
                <td width="31%"><input name="gapok" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo isset($gapok)?$gapok:NULL;?>" size="20" maxlength="20">
                <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Masa Kerja</td><td width="">:</td>
                <td width="31%">
                    <input name="masa_kerja" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi7'));" type=text id="TxtIsi7" class="inputbox" value="<?php echo isset($masa_kerja)?$masa_kerja:NULL;?>" size="10" maxlength="5">Tahun
                    <span id="MsgIsi7" style="color:#CC0000; font-size:10px;"></span>
                    <input name="bulan_kerja" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi8'));" type=text id="TxtIsi8" class="inputbox" value="<?php echo isset($bulan_kerja)?$bulan_kerja:NULL;?>" size="5" maxlength="2">Bulan
                    <span id="MsgIsi8" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >TMT Berkala</td><td width="">:</td>
                <td width="31%">
                    <select name="TglBerkala" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" id="TxtIsi3">
                         <?php
                            loadTglnow();
                         ?>
                    </select>
                    <select name="BlnBerkala" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" id="TxtIsi3">
                         <?php
                            loadBlnnow();
                         ?>
                    </select>
                    <select name="ThnBerkala" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" id="TxtIsi3">
                         <?php
                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Berkas Naik Gaji</td><td width="">:</td>
                <td width="31%">
                    <input name="dokumen" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi9'));" type=file id="TxtIsi9" size="40" maxlength="255" accept="image/jpeg,image/jpg"/>
                    <span id="MsgIsi9" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>            
        </table>
        <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;SIMPAN&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;KOSONG&nbsp;&nbsp;"></div><br>
        <div style="width: 100%; height: 66%; overflow: auto;">
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                $jabatan            = validTeks(trim(isset($_POST['jabatan'])?$_POST['jabatan']:""));                    
                $gapok              = validTeks(trim(isset($_POST['gapok'])?$_POST['gapok']:""));
                $tmt_berkala        = validTeks(trim(isset($_POST['ThnBerkala'])?$_POST['ThnBerkala']:"")."-".trim(isset($_POST['BlnBerkala'])?$_POST['BlnBerkala']:"")."-".trim(isset($_POST['TglBerkala'])?$_POST['TglBerkala']:""));
                $tmt_berkala_yad    = validTeks(trim(isset($_POST['ThnBerkalaYad'])?$_POST['ThnBerkalaYad']:"")."-".trim(isset($_POST['BlnBerkalaYad'])?$_POST['BlnBerkalaYad']:"")."-".trim(isset($_POST['TglBerkalaYad'])?$_POST['TglBerkalaYad']:""));
                $no_sk              = validTeks(trim(isset($_POST['no_sk'])?$_POST['no_sk']:""));
                $tgl_sk             = validTeks(trim(isset($_POST['ThnSK'])?$_POST['ThnSK']:"")."-".trim(isset($_POST['BlnSK'])?$_POST['BlnSK']:"")."-".trim(isset($_POST['TglSK'])?$_POST['TglSK']:""));
                $masa_kerja         = validTeks(trim(isset($_POST['masa_kerja'])?$_POST['masa_kerja']:""));
                $bulan_kerja        = validTeks(trim(isset($_POST['bulan_kerja'])?$_POST['bulan_kerja']:""));
                $dokumen            = "pages/riwayatgaji/berkas/".(isset($_FILES['dokumen']['name'])?namaUploadAcak($_FILES['dokumen']['name']):"");
                if ((!empty($id))&&(!empty($gapok))) {
                    switch($action) {
                        case "TAMBAH":
                            if((strtolower(substr($dokumen,-4))==".jpg")||(strtolower(substr($dokumen,-5))==".jpeg")){
                                if(($_FILES['dokumen']['type'] == 'image/jpeg')||($_FILES['dokumen']['type'] == 'image/jpg')){
                                    if(((@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['dokumen']['tmp_name'])){
                                        try {
                                            if(Tambah(" riwayat_naik_gaji "," '$id','$jabatan','$gapok','$tmt_berkala','$tmt_berkala_yad','$no_sk','$tgl_sk','$masa_kerja','$bulan_kerja','$dokumen' "," Riwayat Gaji Berkala ")){
                                                if(!@move_uploaded_file($_FILES['dokumen']['tmp_name'],$dokumen)){
                                                    Hapus2(" riwayat_naik_gaji ","berkas='$dokumen'");
                                                    echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                                }
                                            }
                                            echo"<meta http-equiv='refresh' content='1;URL=?act=InputRiwayatGaji&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                        } catch(mysqli_sql_exception $e) {
                                            if($e->getCode()==1062){
                                                echo "<b style='color:red'>Data riwayat gaji sudah ada..!!!</b>";
                                            }else{
                                                echo "<b style='color:red'>Gagal menyimpan</b>";
                                            }
                                        }
                                    }else{
                                        echo "Berkas harus JPEG/JPG";
                                    } 
                                }else{
                                    echo "Berkas harus JPEG/JPG";
                                } 
                            }else{
                                echo "Berkas harus JPEG/JPG";
                            } 
                            break;
                    }
                }else if ((empty($id))||(empty($gapok))){
                    echo 'Semua field harus isi..!!!';
                }
            }
            
            $_sql       = "SELECT riwayat_naik_gaji.pangkatjabatan,riwayat_naik_gaji.gapok,riwayat_naik_gaji.tmt_berkala,riwayat_naik_gaji.tmt_berkala_yad,riwayat_naik_gaji.no_sk,riwayat_naik_gaji.tgl_sk,riwayat_naik_gaji.masa_kerja,riwayat_naik_gaji.bulan_kerja,riwayat_naik_gaji.berkas from riwayat_naik_gaji where riwayat_naik_gaji.id='$id' ORDER BY riwayat_naik_gaji.tmt_berkala ASC ";
            $hasil      = bukaquery($_sql);
            $jumlah     = mysqli_num_rows($hasil);
            if($jumlah!=0) {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='5%'><div align='center'>Proses</div></td>
                            <td width='30%'><div align='center'>Pangkat/Jabatan</div></td>
                            <td width='12%'><div align='center'>Gapok</div></td>
                            <td width='10%'><div align='center'>TMT Berkala</div></td>
                            <td width='10%'><div align='center'>TMT Berkala YAD</div></td>
                            <td width='13%'><div align='center'>Nomor S.K.</div></td>
                            <td width='10%'><div align='center'>Tanggal S.K.</div></td>
                            <td width='10%'><div align='center'>Masa Kerja</div></td>
                        </tr>";
                while($baris = mysqli_fetch_array($hasil)) {  
                    $gb="-";
                    if($baris["berkas"]=="pages/riwayatgaji/berkas"){
                        $gb="-";                            
                    }else{
                        $gb="<img src='".$baris["berkas"]."' width='850px' height='950px'>";
                    }
                    echo "<tr class='isi'>
                            <td width='70'>
                                <center>
                                   <a href=?act=InputRiwayatGaji&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("pangkatjabatan"=>$baris[0],"gapok"=>$baris[1],"id"=>$id)),"e").">[hapus]</a>
                                </center>
                            </td>
                            <td>$baris[0]</td>
                            <td align='right'>".formatDuit($baris[1])."</td>
                            <td align='center'>$baris[2]</td>
                            <td align='center'>$baris[3]</td>
                            <td align='center'>$baris[4]</td>
                            <td align='center'>$baris[5]</td>
                            <td align='center'>$baris[6] Tahun $baris[7] Bulan</td>
                         </tr>
                         <tr class='isi'>
                            <td width='70'></td>
                            <td valign='top' align='center' colspan='9'><a target=_blank href=../penggajian/".$baris["berkas"].">".$gb."</a></td>
                         </tr>";    
                }
                echo "</table>";

            } else {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head3'>
                                <td width='5%'><div align='center'>Proses</div></td>
                                <td width='30%'><div align='center'>Pangkat/Jabatan</div></td>
                                <td width='12%'><div align='center'>Gapok</div></td>
                                <td width='10%'><div align='center'>TMT Berkala</div></td>
                                <td width='10%'><div align='center'>TMT Berkala YAD</div></td>
                                <td width='13%'><div align='center'>Nomor S.K.</div></td>
                                <td width='10%'><div align='center'>Tanggal S.K.</div></td>
                                <td width='10%'><div align='center'>Masa Kerja</div></td>
                            </tr>
                        </table>";
            }
        ?>
        </div>
    </form>
    <?php
        if ($action=="HAPUS") {
            try {
                $kondisihapus = "id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and pangkatjabatan ='".validTeks(isset($iyem['pangkatjabatan'])?$iyem['pangkatjabatan']:"")."' and gapok ='".validTeks(isset($iyem['gapok'])?$iyem['gapok']:"")."'";
                $filehapus    = getOne("select riwayat_naik_gaji.berkas from riwayat_naik_gaji where $kondisihapus");
                Hapus(" riwayat_naik_gaji ",$kondisihapus,"?act=InputRiwayatGaji&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                if((!empty($filehapus))&&is_file($filehapus)){
                    unlink($filehapus);
                }
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }      
    ?>
</div>
