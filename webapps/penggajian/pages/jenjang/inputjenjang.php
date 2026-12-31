<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div align="center" class="link">
        <a href=?act=InputJenjang&action=TAMBAH>| Input Data |</a>
        <a href=?act=ListJenjang>| List Data |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>  
    <div class="entry">
        <form name="frm_pelatihan" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $kode        = validTeks(isset($iyem['kode'])?str_replace("_"," ",$iyem['kode']):NULL);
                if($action != "UBAH"){
                    $nama      = "";
                    $tnj       = "";
                    $indek     = "";
                }else{
                    $_sql      = "SELECT * FROM jnj_jabatan WHERE jnj_jabatan.kode='$kode'";
                    $hasil     = bukaquery($_sql);
                    $baris     = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,4,"");
                    }
                    $kode      = $baris[0];
                    $nama      = $baris[1];
                    $tnj       = $baris[2];
                    $indek     = $baris[3];
                }
                echo"<input type=hidden name=kode value=$kode><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Kode Jenjang</td><td width="">:</td>
                    <td width="67%"><input name="kode" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $kode;?>" size="10" maxlength="5" pattern="[a-zA-Z0-9, ./@_]{1,5}" title=" a-zA-Z0-9, ./@_ (Maksimal 5 karakter)" autocomplete="off" autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Nama Jenjang</td><td width="">:</td>
                    <td width="67%"><input name="nama" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $nama;?>" size="40" maxlength="30" pattern="[a-zA-Z0-9, ./@_]{1,30}" title=" a-zA-Z0-9, ./@_ (Maksimal 30 karakter)" autocomplete="off"/>
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Tnj.Jabatan</td><td width="">:</td>
                    <td width="67%">Rp.<input name="tnj" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo $tnj;?>" size="20" maxlength="15" pattern="[0-9-]{1,15}" title=" 0-9- (Maksimal 15 karakter)" autocomplete="off"/>
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Index</td><td width="">:</td>
                    <td width="67%"><input name="indek" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" type=text id="TxtIsi4" class="inputbox" value="<?php echo $indek;?>" size="10" maxlength="3" pattern="[0-9-]{1,3}" title=" 0-9- (Maksimal 3 karakter)" autocomplete="off"/>
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $kode    = validTeks(trim(isset($_POST['kode'])?$_POST['kode']:""));
                    $nama    = validTeks(trim(isset($_POST['nama'])?$_POST['nama']:""));
                    $tnj     = validangka(trim(isset($_POST['tnj'])?$_POST['tnj']:""));
                    $indek   = validangka(trim(isset($_POST['indek'])?$_POST['indek']:""));
                    if ((isset($kode))&&(isset($nama))&&(isset($tnj))&&(isset($indek))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" jnj_jabatan "," '$kode','$nama','$tnj','$indek' "," Tunjangan Jabatan ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputJenjang&action=TAMBAH'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Kode jenjang sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" jnj_jabatan "," nama='$nama',tnj='$tnj',indek='$indek' WHERE kode='$kode' "," Tunjangan Jabatan ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=ListJenjang'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    echo "<b style='color:red'>Gagal mengubah</b>";
                                }
                                break;
                        }
                    }else{
                        echo 'Semua field harus isi..!!';
                    }
                }
            ?>
        </form>
    </div>
</div>