<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        if(!strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages/upload/")){
            exit(header("Location:../index.php"));
        }
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div class="entry">        
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $no_rawat           = validTeks4((isset($iyem['no_rawat'])?$iyem['no_rawat']:NULL),20);
                $tanggal            = validTeks4((isset($iyem['tanggal'])?$iyem['tanggal']:NULL),14);
                $jam                = validTeks5((isset($iyem['jam'])?$iyem['jam']:NULL),14);
                $kd_jenis_prw       = validTeks4((isset($iyem['kd_jenis_prw'])?$iyem['kd_jenis_prw']:NULL),20);
                $no_rm              = getOne("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='$no_rawat'");
                $nama_pasien        = getOne("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='$no_rm'");
                $nm_perawatan       = getOne("select nm_perawatan from jns_perawatan_lab where kd_jenis_prw='$kd_jenis_prw'");
                echo "<input type=hidden name=no_rawat value=$no_rawat>
                      <input type=hidden name=tanggal value=$tanggal>
                      <input type=hidden name=jam  value=$jam>
                      <input type=hidden name=kd_jenis_prw  value=$kd_jenis_prw>
                      <input type=hidden name=action value=$action>";
            ?>
            <div style="width: 100%; height: 22%; overflow: auto;">
                <table width="100%" align="center">
                    <tr class="head">
                        <td width="31%" >No.Rawat</td><td width="">:</td>
                        <td width="67%"><?php echo $no_rawat;?></td>
                    </tr>
                    <tr class="head">
                        <td width="31%">Pasien</td><td width="">:</td>
                        <td width="67%"><?php echo $no_rm." ".$nama_pasien;?></td>
                    </tr>  
                    <tr class="head">
                        <td width="31%">Tanggal & Jam</td><td width="">:</td>
                        <td width="67%"><?php echo $tanggal." ".$jam;?></td>
                    </tr>
                    <tr class="head">
                        <td width="31%">Pemeriksaan</td><td width="">:</td>
                        <td width="67%"><?php echo $nm_perawatan;?></td>
                    </tr>
                    <tr class="head">
                        <td width="31%" >File/Gambar</td><td width="">:</td>
                        <td width="67%">
                            <input name="gambar" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=file id="TxtIsi1" size="50" maxlength="500" accept="image/jpeg,image/jpg"/>
                            <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                        </td>
                    </tr>        
                </table>
            </div>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;Simpan&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;Kosong&nbsp;&nbsp;"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $no_rawat     = validTeks4(trim(isset($_POST['no_rawat'])?$_POST['no_rawat']:""),20);
                    $tanggal      = validTeks4(trim(isset($_POST['tanggal'])?$_POST['tanggal']:""),14);
                    $jam          = validTeks4(trim(isset($_POST['jam'])?$_POST['jam']:""),14);
                    $kd_jenis_prw = validTeks4(trim(isset($_POST['kd_jenis_prw'])?$_POST['kd_jenis_prw']:""),20);
                    $gambar       = "pages/upload/".(isset($_FILES['gambar']['name'])?namaUploadAcak($_FILES['gambar']['name']):"");
                    if((strtolower(substr($gambar,-4))==".jpg")||(strtolower(substr($gambar,-5))==".jpeg")){
                        if(($_FILES['gambar']['type'] == 'image/jpeg')||($_FILES['gambar']['type'] == 'image/jpg')){
                            if(((@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['gambar']['tmp_name'])){
                                if ((!empty($no_rawat))&&(!empty($kd_jenis_prw))&&(!empty($gambar))) {
                                    try {
                                        if(Tambah(" detail_periksa_labpa_gambar "," '$no_rawat','$kd_jenis_prw','$tanggal','$jam','$gambar' "," Gambar Lab PA ")){
                                            if(!@move_uploaded_file($_FILES['gambar']['tmp_name'],$gambar)){
                                                Hapus2(" detail_periksa_labpa_gambar ","photo='$gambar'");
                                                echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                            }
                                        }
                                        echo"<meta http-equiv='refresh' content='1;URL=?act=List&iyem=".encrypt_decrypt(json_encode(array("no_rawat"=>$no_rawat,"tanggal"=>$tanggal,"jam"=>$jam,"kd_jenis_prw"=>$kd_jenis_prw)),"e")."'>";
                                    } catch(mysqli_sql_exception $e) {
                                        if($e->getCode()==1062){
                                            echo "<b style='color:red'>Data gambar sudah ada..!!!</b>";
                                        }else{
                                            echo "<b style='color:red'>Gagal menyimpan</b>";
                                        }
                                    }
                                }else if ((empty($no_rawat))||(empty($gambar))||(empty($kd_jenis_prw))){
                                    echo 'Semua field harus isi..!!!';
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
                        
                }
            ?>
            <div style="width: 100%; height: 78%; overflow: auto;">
            <?php
                $_sql = "SELECT * from detail_periksa_labpa_gambar where detail_periksa_labpa_gambar.no_rawat='$no_rawat' and detail_periksa_labpa_gambar.tgl_periksa='$tanggal' and detail_periksa_labpa_gambar.jam='$jam' and detail_periksa_labpa_gambar.kd_jenis_prw='$kd_jenis_prw'";
                $hasil=bukaquery($_sql);

                if(mysqli_num_rows($hasil)!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='5%'><div align='center'>Proses</div></td>
                                <td width='95%'><div align='center'>File/Gambar</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {                        
                      echo "<tr class='isi'>
                                <td valign='Top' align='center'>
                                    <center>"; ?>
                                    <a href="?act=List&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("no_rawat"=>$baris["no_rawat"],"tanggal"=>$baris["tgl_periksa"],"jam"=>$baris["jam"],"gambar"=>$baris["photo"],"kd_jenis_prw"=>$baris["kd_jenis_prw"])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td valign='Top' align='center'><img src='$baris[4]' width='99%' height='99%'></td>
                           </tr>";
                    }
                    echo "</table>";

                }
            ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    $kondisihapus = "no_rawat ='".validTeks4((isset($iyem['no_rawat'])?$iyem['no_rawat']:""),20)."' and tgl_periksa ='".validTeks4((isset($iyem['tanggal'])?$iyem['tanggal']:""),14)."' and jam ='".validTeks4((isset($iyem['jam'])?$iyem['jam']:""),14)."' and photo ='".validTeks(isset($iyem['gambar'])?$iyem['gambar']:"")."' and kd_jenis_prw ='".validTeks4((isset($iyem['kd_jenis_prw'])?$iyem['kd_jenis_prw']:""),20)."'";
                    $filehapus    = getOne("select detail_periksa_labpa_gambar.photo from detail_periksa_labpa_gambar where $kondisihapus");
                    Hapus(" detail_periksa_labpa_gambar ",$kondisihapus,"?act=List&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("no_rawat"=>$no_rawat,"tanggal"=>$tanggal,"jam"=>$jam,"kd_jenis_prw"=>$kd_jenis_prw)),"e"));
                    if((!empty($filehapus))&&is_file($filehapus)){
                        unlink($filehapus);
                    }
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
        
        ?>
    </div>

</div>