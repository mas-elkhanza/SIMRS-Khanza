<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
   <div align="center" class="link">
        <a href=?act=InputBidang&action=TAMBAH>| Input Data |</a>
        <a href=?act=ListBidang>| List Data |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>  
    <div class="entry">
        <form name="frm_ruang" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $nama        = validTeks(isset($iyem['nama'])?$iyem['nama']:NULL);
                if($action == "TAMBAH"){
                }else if($action == "UBAH"){
                    $_sql      = "SELECT bidang.nama FROM bidang WHERE bidang.nama='$nama'";
                    $hasil     = bukaquery($_sql);
                    $baris     = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,1,"");
                    }
                    $nama      = $baris[0];
                }
                echo"<input type=hidden name=nama value=$nama><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Bidang</td><td width="">:</td>
                    <td width="67%"><input name="nama" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $nama;?>" size="30" maxlength="15" pattern="[a-zA-Z0-9, ./@_]{1,15}" title=" a-zA-Z0-9, ./@_ (Maksimal 15 karakter)" autocomplete="off" autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $nama   = isset($_POST['nama'])?trim($_POST['nama']):NULL;
                    $nama   = validTeks($nama);
                    if (!empty($nama)) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" bidang "," '$nama' "," Bidang ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputBidang&action=TAMBAH'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data bidang sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" bidang "," nama='$nama' WHERE nama='".validTeks(isset($iyem['nama'])?$iyem['nama']:"")."' ","bidang");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=ListBidang'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    echo "<b style='color:red'>Gagal mengubah</b>";
                                }
                                break;
                        }
                    }else if (empty($nama)){
                        echo 'Semua field harus isi..!!';
                    }
                }
            ?>
        </form>
    </div>
</div>