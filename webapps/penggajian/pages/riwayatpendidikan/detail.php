<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        if(!strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages/riwayatpendidikan/berkas/")){
            exit(header("Location:../index.php"));
        }
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="entry">        
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php
            echo "";
            $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
            $id                 = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
            $pendidikan         = validTeks(isset($iyem['pendidikan'])?$iyem['pendidikan']:NULL);
            $sekolah            = validTeks(isset($iyem['sekolah'])?$iyem['sekolah']:NULL);
            echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
            $_sql               = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
            $hasil              = bukaquery($_sql);
            $baris              = mysqli_fetch_row($hasil);   
            if(!$baris){
                $baris = array_fill(0,8,"");
            }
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
                      <a href=?act=InputRiwayatPendidikan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListRiwayatPendidikan&action=LIHAT>| List Riwayat Pendidikan |</a>
                      <a href=?act=InputRiwayatPendidikan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                  </div>";
        ?>
        <table width="100%" align="center" border="0" cellpadding="0" cellspacing="0" class="tbl_form">
            <tr class="isi2">
                <td width="17%" >NIP</td><td width="">:</td>
                <td width="31%"><?php echo $baris[0];?></td>
                <td width="17%" >Kepala/Rektor</td><td width="">:</td>
                <td width="31%"><input name="kepala" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi5'));" type=text id="TxtIsi5" class="inputbox" value="<?php echo isset($kepala)?$kepala:NULL;?>" size="40" maxlength="50">
                <span id="MsgIsi5" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%">Nama</td><td width="">:</td>
                <td width="31%"><?php echo $baris[1];?></td>
                <td width="17%" >Asal Pendanaan</td><td width="">:</td>
                <td width="31%">
                    <select name="pendanaan" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi6'));" id="TxtIsi6">
                        <option id='TxtIsi6' value='Biaya Sendiri'>Biaya Sendiri</option>
                        <option id='TxtIsi6' value='Biaya Instansi Sendiri'>Biaya Instansi Sendiri</option>
                        <option id='TxtIsi6' value='Lembaga Swasta Kerjasama'>Lembaga Swasta Kerjasama</option>
                        <option id='TxtIsi6' value='Lembaga Swasta Kompetisi'>Lembaga Swasta Kompetisi</option>
                        <option id='TxtIsi6' value='Lembaga Pemerintah Kerjasama'>Lembaga Pemerintah Kerjasama</option>
                        <option id='TxtIsi6' value='Lembaga Pemerintah Kompetisi'>Lembaga Pemerintah Kompetisi</option>
                        <option id='TxtIsi6' value='Lembaga Internasional'>Lembaga Internasional</option>
                    </select>
                    <span id="MsgIsi6" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Tingkat Pendidikan</td><td width="">:</td>
                <td width="31%">
                    <select name="pendidikan" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                        <option id='TxtIsi1' value='SD'>SD</option>
                        <option id='TxtIsi1' value='SMP'>SMP</option>
                        <option id='TxtIsi1' value='SMA'>SMA</option>
                        <option id='TxtIsi1' value='SMK'>SMK</option>
                        <option id='TxtIsi1' value='D I'>D I</option>
                        <option id='TxtIsi1' value='D II'>D II</option>
                        <option id='TxtIsi1' value='D III'>D III</option>
                        <option id='TxtIsi1' value='D IV'>D IV</option>
                        <option id='TxtIsi1' value='S1'>S1</option>
                        <option id='TxtIsi1' value='S2'>S2</option>
                        <option id='TxtIsi1' value='S3'>S3</option>
                        <option id='TxtIsi1' value='Post Doctor'>Post Doctor</option>
                    </select>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Keterangan</td><td width="">:</td>
                <td width="31%">
                    <input name="keterangan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi7'));" type=text id="TxtIsi7" class="inputbox" value="<?php echo isset($keterangan)?$keterangan:NULL;?>" size="40" maxlength="50">
                    <span id="MsgIsi7" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Sekolah/Kampus</td><td width="">:</td>
                <td width="31%">
                    <input name="sekolah" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo isset($sekolah)?$sekolah:NULL;?>" size="40" maxlength="50">
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Status Pendidikan</td><td width="">:</td>
                <td width="31%">
                    <input name="status" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi8'));" type=text id="TxtIsi8" class="inputbox" value="<?php echo isset($status)?$status:NULL;?>" size="40" maxlength="40">
                    <span id="MsgIsi8" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Jurusan</td><td width="">:</td>
                <td width="31%">
                    <input name="jurusan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo isset($jurusan)?$jurusan:NULL;?>" size="40" maxlength="40">
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Berkas Ijazah</td><td width="">:</td>
                <td width="31%">
                    <input name="dokumen" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi9'));" type=file id="TxtIsi9" size="40" maxlength="255" accept="image/jpeg,image/jpg"/>
                    <span id="MsgIsi9" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Tahun Lulus </td><td width="">:</td>
                <td width="31%" colspan="4">                        
                    <select name="thn_lulus" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" id="TxtIsi4">
                         <?php                               
                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>            
        </table>
        <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;SIMPAN&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;KOSONG&nbsp;&nbsp;"></div><br>
        <div style="width: 100%; height: 62%; overflow: auto;">
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                $pendidikan         = validTeks(trim(isset($_POST['pendidikan'])?$_POST['pendidikan']:""));
                $sekolah            = validTeks(trim(isset($_POST['sekolah'])?$_POST['sekolah']:""));
                $jurusan            = validTeks(trim(isset($_POST['jurusan'])?$_POST['jurusan']:""));
                $thn_lulus          = validTeks(trim(isset($_POST['thn_lulus'])?$_POST['thn_lulus']:""));
                $kepala             = validTeks(trim(isset($_POST['kepala'])?$_POST['kepala']:""));
                $pendanaan          = validTeks(trim(isset($_POST['pendanaan'])?$_POST['pendanaan']:""));
                $keterangan         = validTeks(trim(isset($_POST['keterangan'])?$_POST['keterangan']:""));
                $status             = validTeks(trim(isset($_POST['status'])?$_POST['status']:""));                    
                $dokumen            = "pages/riwayatpendidikan/berkas/".(isset($_FILES['dokumen']['name'])?namaUploadAcak($_FILES['dokumen']['name']):"");
                if ((!empty($id))&&(!empty($pendidikan))&&(!empty($sekolah))) {
                    switch($action) {
                        case "TAMBAH":
                            if((strtolower(substr($dokumen,-4))==".jpg")||(strtolower(substr($dokumen,-5))==".jpeg")){
                                if(($_FILES['dokumen']['type'] == 'image/jpeg')||($_FILES['dokumen']['type'] == 'image/jpg')){
                                    if(((@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['dokumen']['tmp_name'])){
                                        try {
                                            if(Tambah(" riwayat_pendidikan "," '$id','$pendidikan','$sekolah','$jurusan','$thn_lulus','$kepala','$pendanaan','$keterangan','$status','$dokumen' "," Riwayat Pendidikan ")){
                                                if(!@move_uploaded_file($_FILES['dokumen']['tmp_name'],$dokumen)){
                                                    Hapus2(" riwayat_pendidikan ","berkas='$dokumen'");
                                                    echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                                }
                                            }
                                            echo"<meta http-equiv='refresh' content='1;URL=?act=InputRiwayatPendidikan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                        } catch(mysqli_sql_exception $e) {
                                            if($e->getCode()==1062){
                                                echo "<b style='color:red'>Data riwayat pendidikan sudah ada..!!!</b>";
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
                }else if ((empty($id))||(empty($pendidikan))||(empty($sekolah))){
                    echo 'Semua field harus isi..!!!';
                }
            }
            $_sql   = "SELECT riwayat_pendidikan.pendidikan,riwayat_pendidikan.sekolah,riwayat_pendidikan.jurusan,riwayat_pendidikan.thn_lulus,riwayat_pendidikan.kepala,riwayat_pendidikan.pendanaan,riwayat_pendidikan.keterangan,riwayat_pendidikan.status,riwayat_pendidikan.berkas from riwayat_pendidikan where riwayat_pendidikan.id='$id' ORDER BY riwayat_pendidikan.thn_lulus ASC ";
            $hasil  = bukaquery($_sql);
            $jumlah = mysqli_num_rows($hasil);
            if($jumlah!=0) {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head3'>
                            <td width='5%'><div align='center'>Proses</div></td>
                            <td width='10%'><div align='center'>Pendidikan</div></td>
                            <td width='20%'><div align='center'>Sekolah/Kampus</div></td>
                            <td width='5%'><div align='center'>Jurusan</div></td>
                            <td width='5%'><div align='center'>Lulus</div></td>
                            <td width='15%'><div align='center'>Kepala/Rektor</div></td>
                            <td width='15%'><div align='center'>Asal Pendanaan</div></td>
                            <td width='15%'><div align='center'>Keterangan</div></td>
                            <td width='10%'><div align='center'>Status</div></td>
                        </tr>";
                while($baris = mysqli_fetch_array($hasil)) {   
                    $gb="-";
                    if($baris["berkas"]=="pages/riwayatpendidikan/berkas"){
                        $gb="-";                            
                    }else{
                        $gb="<img src='".$baris["berkas"]."' width='850px' height='950px'>";
                    }
                    echo "<tr class='isi'>
                            <td width='70'>
                                <center>
                                   <a href=?act=InputRiwayatPendidikan&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("pendidikan"=>$baris[0],"sekolah"=>$baris[1],"id"=>$id)),"e").">[hapus]</a>
                                </center>
                            </td>
                            <td>$baris[0]</td>
                            <td>$baris[1]</td>
                            <td>$baris[2]</td>
                            <td>$baris[3]</td>
                            <td>$baris[4]</td>
                            <td>$baris[5]</td>
                            <td>$baris[6]</td>
                            <td>$baris[7]</td>
                          </tr>
                          <tr class='isi'>
                            <td width='70'></td>
                            <td valign='top' align='center' colspan='10'><a target=_blank href=../penggajian/".$baris["berkas"].">".$gb."</a></td>
                          </tr>";                           
                }
                echo "</table>";
            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head3'>
                                <td width='5%'><div align='center'>Proses</div></td>
                                <td width='10%'><div align='center'>Pendidikan</div></td>
                                <td width='20%'><div align='center'>Sekolah/Kampus</div></td>
                                <td width='5%'><div align='center'>Jurusan</div></td>
                                <td width='5%'><div align='center'>Lulus</div></td>
                                <td width='15%'><div align='center'>Kepala/Rektor</div></td>
                                <td width='15%'><div align='center'>Asal Pendanaan</div></td>
                                <td width='15%'><div align='center'>Keterangan</div></td>
                                <td width='10%'><div align='center'>Status</div></td>
                            </tr>
                       </table>";                
            }
        ?>
        </div>
    </form>
    <?php
        if ($action=="HAPUS") {
            try {
                $kondisihapus = "id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and pendidikan ='".validTeks(isset($iyem['pendidikan'])?$iyem['pendidikan']:"")."' and sekolah ='".validTeks(isset($iyem['sekolah'])?$iyem['sekolah']:"")."'";
                $filehapus    = getOne("select riwayat_pendidikan.berkas from riwayat_pendidikan where $kondisihapus");
                Hapus(" riwayat_pendidikan ",$kondisihapus,"?act=InputRiwayatPendidikan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                if((!empty($filehapus))&&is_file($filehapus)){
                    unlink($filehapus);
                }
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }        
    ?>
</div>

