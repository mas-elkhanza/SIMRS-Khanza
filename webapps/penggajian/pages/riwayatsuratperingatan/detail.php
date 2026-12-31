<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        if(!strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages/riwayatsuratperingatan/berkas/")){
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
            $jenis              = validTeks(isset($_GET['jenis'])?$_GET['jenis']:NULL);
            $nama_peringatan    = validTeks(isset($iyem['nama_peringatan'])?$iyem['nama_peringatan']:NULL);
            echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
            $_sql               = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
            $hasil              = bukaquery($_sql);
            $baris              = mysqli_fetch_row($hasil);   
            if(!$baris){
                $baris = array_fill(0,3,"");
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
                    <a href=?act=InputRiwayatSuratPeringatan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                    <a href=?act=ListRiwayatSuratPeringatan&action=LIHAT>| List Riwayat Surat Peringatan |</a>
                    <a href=?act=InputRiwayatSuratPeringatan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                  </div>";
        ?>
        <table width="100%" align="center" border="0" cellpadding="0" cellspacing="0" class="tbl_form">
            <tr class="isi2">
                <td width="17%" >NIP</td><td width="">:</td>
                <td width="31%"><?php echo $baris[0];?></td>
                <td width="17%" >Tanggal Peringatan</td><td width="">:</td>
                <td width="31%">
                    <select name="TglPeringatan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                         <?php
                            loadTglnow();
                         ?>
                    </select>
                    <select name="BlnPeringatan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                         <?php
                            loadBlnnow();
                         ?>
                    </select>
                    <select name="ThnPeringatan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                         <?php
                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%">Nama</td><td width="">:</td>
                <td width="31%"><?php echo $baris[1];?></td>
                <td width="17%" >Jenis Peringatan</td><td width="">:</td>
                <td width="31%">
                    <input name="jenis" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo isset($jenis)?$jenis:NULL;?>" size="40" maxlength="30">
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="17%" >Nama Peringatan</td><td width="">:</td>
                <td width="31%">
                    <input name="nama_peringatan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo isset($nama_peringatan)?$nama_peringatan:NULL;?>" size="40" maxlength="60">
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="17%" >Dokumen/Surat Peringatan</td><td width="">:</td>
                <td width="31%">
                    <input name="dokumen" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" type=file id="TxtIsi4" size="40" maxlength="255" accept="image/jpeg,image/jpg"/>
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
        </table>
        <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;SIMPAN&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;KOSONG&nbsp;&nbsp;"></div><br>
        <div style="width: 100%; height: 70%; overflow: auto;">
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                $jenis              = validTeks(trim(isset($_POST['jenis'])?$_POST['jenis']:""));
                $nama_peringatan   = validTeks(trim(isset($_POST['nama_peringatan'])?$_POST['nama_peringatan']:""));
                $tanggal            = validTeks(trim(isset($_POST['ThnPeringatan'])?$_POST['ThnPeringatan']:"")."-".trim(isset($_POST['BlnPeringatan'])?$_POST['BlnPeringatan']:"")."-".trim(isset($_POST['TglPeringatan'])?$_POST['TglPeringatan']:""));
                $dokumen            = "pages/riwayatsuratperingatan/berkas/".(isset($_FILES['dokumen']['name'])?namaUploadAcak($_FILES['dokumen']['name']):"");
                if ((!empty($id))&&(!empty($jenis))&&(!empty($nama_peringatan))) {
                    switch($action) {
                        case "TAMBAH":
                            if((strtolower(substr($dokumen,-4))==".jpg")||(strtolower(substr($dokumen,-5))==".jpeg")){
                                if(($_FILES['dokumen']['type'] == 'image/jpeg')||($_FILES['dokumen']['type'] == 'image/jpg')){
                                    if(((@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['dokumen']['tmp_name'])){
                                        try {
                                            if(Tambah(" riwayat_surat_peringatan "," '$id','$jenis','$nama_peringatan','$tanggal','$dokumen' "," Riwayat Peringatan ")){
                                                if(!@move_uploaded_file($_FILES['dokumen']['tmp_name'],$dokumen)){
                                                    Hapus2(" riwayat_surat_peringatan ","berkas='$dokumen'");
                                                    echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                                }
                                            }
                                            echo"<meta http-equiv='refresh' content='1;URL=?act=InputRiwayatSuratPeringatan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                        } catch(mysqli_sql_exception $e) {
                                            if($e->getCode()==1062){
                                                echo "<b style='color:red'>Data riwayat surat peringatan sudah ada..!!!</b>";
                                            }else{
                                                echo "<b style='color:red'>Gagal menyimpan: ".$e->getMessage()."</b>";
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
                }else if ((empty($id))||(empty($jenis))||(empty($nama_peringatan))){
                    echo 'Semua field harus isi..!!!';
                }
            }
            
            $_sql       = "SELECT riwayat_surat_peringatan.jenis,riwayat_surat_peringatan.nama_peringatan,riwayat_surat_peringatan.tanggal,riwayat_surat_peringatan.berkas from riwayat_surat_peringatan where riwayat_surat_peringatan.id='$id' ORDER BY riwayat_surat_peringatan.tanggal ASC ";
            $hasil      = bukaquery($_sql);
            $jumlah     = mysqli_num_rows($hasil);
            if($jumlah!=0) {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head3'>
                            <td width='5%'><div align='center'>Proses</div></td>
                            <td width='20%'><div align='center'>Jenis Peringatan</div></td>
                            <td width='70%'><div align='center'>Nama Peringatan</div></td>
                            <td width='5%'><div align='center'>Tanggal</div></td>
                        </tr>";
                while($baris = mysqli_fetch_array($hasil)) {   
                    $gb="-";
                    if($baris["berkas"]=="pages/riwayatsuratperingatan/berkas"){
                        $gb="-";                            
                    }else{
                        $gb="<img src='".$baris["berkas"]."' width='850px' height='950px'>";
                    }
                    echo "<tr class='isi'>
                            <td width='70'>
                                <center>
                                    <a href=?act=InputRiwayatSuratPeringatan&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("tanggal"=>$baris["tanggal"],"nama_peringatan"=>$baris["nama_peringatan"],"id"=>$id)),"e").">[hapus]</a>
                                </center>
                            </td>
                            <td>$baris[0]</td>
                            <td>$baris[1]</td>
                            <td>$baris[2]</td>
                          </tr>
                          <tr class='isi'>
                            <td width='70'></td>
                            <td valign='top' align='center' colspan='3'><a target=_blank href=../penggajian/".$baris["berkas"].">".$gb."</a></td>
                          </tr>";   
                }
                echo "</table>";
            } else {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                           <tr class='head3'>
                                <td width='5%'><div align='center'>Proses</div></td>
                                <td width='20%'><div align='center'>Jenis Peringatan</div></td>
                                <td width='70%'><div align='center'>Nama Peringatan</div></td>
                                <td width='5%'><div align='center'>Tanggal</div></td>
                            </tr>
                      </table>";            
            }
        ?>
        </div>                        
    </form>
    <?php
        if ($action=="HAPUS") {
            try {
                $kondisihapus = "id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and tanggal ='".validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:"")."' and nama_peringatan ='".validTeks(isset($iyem['nama_peringatan'])?$iyem['nama_peringatan']:"")."'";
                $filehapus    = getOne("select riwayat_surat_peringatan.berkas from riwayat_surat_peringatan where $kondisihapus");
                Hapus(" riwayat_surat_peringatan ",$kondisihapus,"?act=InputRiwayatSuratPeringatan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                if((!empty($filehapus))&&is_file($filehapus)){
                    unlink($filehapus);
                }
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus: ".$e->getMessage()."</b>";
            }
        }
    ?>
</div>
