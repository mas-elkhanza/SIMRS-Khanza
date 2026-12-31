<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"ubah.php")){
        exit(header("Location:index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div class="t">
<div class="b">
<div class="l">
<div class="r">
<div class="bl">
<div class="br">
<div class="tl">
<div class="tr">
<div class="y">

<div id="post">
    <h1 class="title">::[ Input  Keterangan]::</h1>
    <div class="entry">
        <form name="frm_ruang" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action     = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id         = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $jam_datang = preg_replace('/[^0-9: \-]/','',(isset($iyem['jam_datang'])?$iyem['jam_datang']:""));
				$keterangan = "";
                if($action == "TAMBAH"){
                    $id      = validTeks(isset($iyem['id'])?$iyem['id']:"");
                }else if($action == "UBAH"){
                    $_sql         = "SELECT id, keterangan FROM rekap_presensi WHERE id='$id' and jam_datang='$jam_datang'";
                    $hasil        = bukaquery($_sql);
                    while($baris  = mysqli_fetch_row($hasil)){
                        $id           = $baris[0];
                        $keterangan   = $baris[1];
                    }
                        
                }
                echo"<input type='hidden' name='id' value='$id'><input type='hidden' name='jam_datang' value='$jam_datang'><input type='hidden' name='action' value='$action'>";
                
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Keterangan </td><td width="">:</td>
                    <td width="67%"><input name="keterangan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $keterangan;?>" size="40" maxlength="100"/>
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="Simpan"/>&nbsp<input name=BtnKosong type=reset class="button" value="Kosong"/></div><br/>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id           = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $keterangan   = validTeks(trim(isset($_POST['keterangan'])?$_POST['keterangan']:""));    
                    $jam_datang   = preg_replace('/[^0-9: \-]/','',trim(isset($_POST['jam_datang'])?$_POST['jam_datang']:""));   
				    if ((!empty($id))&&(!empty($keterangan))) {
                                Ubah(" rekap_presensi "," keterangan='$keterangan'  WHERE id='$id' and jam_datang='$jam_datang'  ", " Keterangan ");
                                echo"<html><head><link rel='icon' href='../favicon.ico' type='image/x-icon'/><title></title><meta http-equiv='refresh' content='1;URL=?page=TampilPulang'></head><body></body></html>";
                    }else if (empty($id)||empty($keterangan)){
                        echo '<b>Semua field harus isi..!!</b>';
                    }
                }
            ?>
        </form>
    </div>
</div>

</div>
</div>
</div>
</div>
</div>
</div>
</div>
</div>
</div>