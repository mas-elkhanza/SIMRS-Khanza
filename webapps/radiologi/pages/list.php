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
                $no_rawat           = validTeks(isset($iyem['no_rawat'])?$iyem['no_rawat']:NULL);
                $tanggal            = validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:NULL);
                $jam                = validTeks3(isset($iyem['jam'])?$iyem['jam']:NULL);
                $no_rm              = getOne("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='$no_rawat'");
                $nama_pasien        = getOne("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='$no_rm'");
                echo "<input type=hidden name=no_rawat value=$no_rawat>
                      <input type=hidden name=tanggal value=$tanggal>
                      <input type=hidden name=jam  value=$jam>
                      <input type=hidden name=action value=$action>";
            ?>
            <div style="width: 100%; height: 17%; overflow: auto;">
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
                    <td width="31%" >File Gambar Radiologi</td><td width="">:</td>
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
                    $no_rawat    = validTeks(trim(isset($_POST['no_rawat'])?$_POST['no_rawat']:""));
                    $tanggal     = validTeks(trim(isset($_POST['tanggal'])?$_POST['tanggal']:""));
                    $jam         = validTeks(trim(isset($_POST['jam'])?$_POST['jam']:""));
                    $gambar     = "pages/upload/".(isset($_FILES['gambar']['name'])?namaUploadAcak($_FILES['gambar']['name']):"");
                    if((strtolower(substr($gambar,-4))==".jpg")||(strtolower(substr($gambar,-5))==".jpeg")){
                        if(($_FILES['gambar']['type'] == 'image/jpeg')||($_FILES['gambar']['type'] == 'image/jpg')){
                            if(((@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['gambar']['tmp_name'])){
                                if ((!empty($no_rawat))&&(!empty($gambar))) {
                                    try {
                                        if(Tambah(" gambar_radiologi "," '$no_rawat','$tanggal','$jam','$gambar' "," Gambar Radiologi ")){
                                            if(!@move_uploaded_file($_FILES['gambar']['tmp_name'],$gambar)){
                                                Hapus2(" gambar_radiologi ","lokasi_gambar='$gambar'");
                                                echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                            }
                                        }
                                        echo"<meta http-equiv='refresh' content='1;URL=?act=List&iyem=".encrypt_decrypt(json_encode(array("no_rawat"=>$no_rawat,"tanggal"=>$tanggal,"jam"=>$jam)),"e")."'>";
                                    } catch(mysqli_sql_exception $e) {
                                        if($e->getCode()==1062){
                                            echo "<b style='color:red'>Data gambar sudah ada..!!!</b>";
                                        }else{
                                            echo "<b style='color:red'>Gagal menyimpan</b>";
                                        }
                                    }
                                }else if ((empty($no_rawat))||(empty($gambar))){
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
            <div style="width: 100%; height: 72%; overflow: auto;">
            <?php
                $_sql = "SELECT * from gambar_radiologi where gambar_radiologi.no_rawat='$no_rawat' and gambar_radiologi.tgl_periksa='$tanggal' and gambar_radiologi.jam='$jam' ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);

                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='5%'><div align='center'>Proses</div></td>
                                <td width='95%'><div align='center'>Gambar Radiologi</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {                        
                      echo "<tr class='isi'>
                                <td valign='Top' align='center'>
                                    <center>"; ?>
                                    <a href="?act=List&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("no_rawat"=>$baris[0],"tanggal"=>$baris[1],"jam"=>$baris[2],"gambar"=>$baris[3])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td valign='Top' align='center'><img src='$baris[3]' width='99%' height='99%'></td>
                           </tr>";
                    }
                echo "</table>";

            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='5%'><div align='center'>Proses</div></td>
                            <td width='95%'><div align='center'>Gambar Radiologi</div></td>
                        </tr>
                      </table>";
                
            }
        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    $kondisihapus = "no_rawat ='".validTeks(isset($iyem['no_rawat'])?$iyem['no_rawat']:"")."' and tgl_periksa ='".validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:"")."' and jam ='".validTeks(isset($iyem['jam'])?$iyem['jam']:"")."' and lokasi_gambar ='".validTeks(isset($iyem['gambar'])?$iyem['gambar']:"")."'";
                    $filehapus    = getOne("select gambar_radiologi.lokasi_gambar from gambar_radiologi where $kondisihapus");
                    Hapus(" gambar_radiologi ",$kondisihapus,"?act=List&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("no_rawat"=>$no_rawat,"tanggal"=>$tanggal,"jam"=>$jam)),"e"));
                    if((!empty($filehapus))&&is_file($filehapus)){
                        unlink($filehapus);
                    }
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }

        
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah</div></td>                        
                    </tr>     
                 </table>");
        
        ?>
    </div>

</div>