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
                $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $no_inventaris      = validTeks4(str_replace("_"," ",isset($iyem['no_inventaris'])?$iyem['no_inventaris']:""),30);
                echo "<input type=hidden name=no_inventaris value=$no_inventaris>
                      <input type=hidden name=action value=$action>";
            ?>
            <div style="width: 100%; height: 10%; overflow: auto;">
                <table width="100%" align="center">
                    <tr class="head">
                        <td width="31%" >No.Inventaris</td><td width="">:</td>
                        <td width="67%"><?php echo $no_inventaris;?></td>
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
                    $no_inventaris = validTeks4(trim(isset($_POST['no_inventaris'])?$_POST['no_inventaris']:""),30);
                    $gambar        = "pages/upload/".(isset($_FILES['gambar']['name'])?namaUploadAcak($_FILES['gambar']['name']):"");
                    if((strtolower(substr($gambar,-4))==".jpg")||(strtolower(substr($gambar,-5))==".jpeg")){
                        if(($_FILES['gambar']['type'] == 'image/jpeg')||($_FILES['gambar']['type'] == 'image/jpg')){
                            if(((@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['gambar']['tmp_name'])== 'image/jpg'))&&validIsiUpload($_FILES['gambar']['tmp_name'])){
                                if ((!empty($no_inventaris))&&(!empty($gambar))) {
                                    try {
                                        if(Tambah(" inventaris_gambar "," '$no_inventaris','$gambar' "," Gambar Inventaris ")){
                                            if(!@move_uploaded_file($_FILES['gambar']['tmp_name'],$gambar)){
                                                Hapus2(" inventaris_gambar ","photo='$gambar'");
                                                echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                            }
                                        }
                                        echo"<meta http-equiv='refresh' content='1;URL=?act=List&iyem=".encrypt_decrypt(json_encode(array("no_inventaris"=>$no_inventaris)),"e")."'>";
                                    } catch(mysqli_sql_exception $e) {
                                        if($e->getCode()==1062){
                                            echo "<b style='color:red'>Data gambar sudah ada..!!!</b>";
                                        }else{
                                            echo "<b style='color:red'>Gagal menyimpan</b>";
                                        }
                                    }
                                }else if ((empty($no_inventaris))||(empty($gambar))){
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
                $_sql = "SELECT * from inventaris_gambar where no_inventaris='$no_inventaris'";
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
                                    <a href="?act=List&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("no_inventaris"=>$baris["no_inventaris"])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td valign='Top' align='center'><img src='$baris[photo]' width='99%' height='99%'></td>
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
                    $kondisihapus = "no_inventaris ='".validTeks4((isset($iyem['no_inventaris'])?$iyem['no_inventaris']:""),30)."'";
                    $filehapus    = getOne("select inventaris_gambar.photo from inventaris_gambar where $kondisihapus");
                    Hapus(" inventaris_gambar ",$kondisihapus,"?act=List&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("no_inventaris"=>$no_inventaris)),"e"));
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