<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div align="center" class="link">
        <a href=?act=InputSttswp&action=TAMBAH>| Input Data |</a>
        <a href=?act=ListSttswp>| List Data |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>  
    <div class="entry">
        <form name="frm_pelatihan" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action     = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $stts       = validTeks(isset($iyem['stts'])?str_replace("_"," ",$iyem['stts']):NULL);
                if($action != "UBAH"){
                    $ktg    = "";
                }else{
                    $_sql   = "SELECT * FROM stts_wp WHERE stts_wp.stts='$stts'";
                    $hasil  = bukaquery($_sql);
                    $baris  = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,2,"");
                    }
                    $stts   = $baris[0];
                    $ktg    = $baris[1];
                }
                echo"<input type=hidden name=stts value=$stts><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Status WP</td><td width="">:</td>
                    <td width="67%">
                        <input name="stts" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $stts;?>" size="10" maxlength="5" autofocus>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Keterangan</td><td width="">:</td>
                    <td width="67%">
                        <input name="ktg" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $ktg;?>" size="50" maxlength="50" />
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $stts   = validTeks(trim(isset($_POST['stts'])?$_POST['stts']:""));
                    $ktg    = validTeks(trim(isset($_POST['ktg'])?$_POST['ktg']:""));
                    if ((isset($stts))&&(isset($ktg))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" stts_wp "," '$stts','$ktg' "," status WP ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputSttswp&action=TAMBAH'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Status WP sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" stts_wp "," ktg='$ktg' WHERE stts='$stts' "," status WP ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=ListSttswp'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    echo "<b style='color:red'>Gagal mengubah</b>";
                                }
                                break;
                        }
                    }else {
                        echo 'Semua field harus isi..!!';
                    }
                }
            ?>
        </form>
    </div>
</div>

