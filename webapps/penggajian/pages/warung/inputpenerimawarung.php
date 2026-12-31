<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baristh      = mysqli_fetch_row($hasil);
   $tahun        = empty($baristh[0])?date("Y"):$baristh[0];
   $bulan        = empty($baristh[1])?date("m"):$baristh[1];
?>
<div id="post">
     <div align="center" class="link">
        <a href=?act=ListWarung>| List Warung |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>
    <div class="entry">
        <form name="frm_pelatihan" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id          = validTeks(isset($iyem['id'])?str_replace("_"," ",$iyem['id']):NULL);
                if($action == "TAMBAH"){
                    $persen      = "";
                }else if($action == "UBAH"){
                    $_sql        = "SELECT pembagian_warung.id,pembagian_warung.persen FROM pembagian_warung WHERE pembagian_warung.id='$id' ";
                    $hasil       = bukaquery($_sql);
                    $baris       = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,2,"");
                    }
                    $id          = $baris[0];
                    $persen      = $baris[1];
                }
                echo"<input type=hidden name=id value=$id><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Pegawai</td><td width="">:</td>
                    <td width="67%">
                         <select name="id" class="text1" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                            <?php                            
                                if($action == "UBAH"){
                                    $_sql2  = "SELECT pegawai.id,pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id' ORDER BY pegawai.nama";
                                    $hasil2 = bukaquery($_sql2);
                                    while($baris2 = mysqli_fetch_array($hasil2)) {
                                        echo "<option id='TxtIsi1' value='$baris2[0]'>$baris2[2] $baris2[1]</option>";
                                    }
                                }
                                if($action == "TAMBAH"){
                                    $_sql     = "SELECT pegawai.id,pegawai.nik,pegawai.nama FROM pegawai ORDER BY pegawai.nama";
                                    $hasildep = bukaquery($_sql);
                                    while($barisdep = mysqli_fetch_array($hasildep)) {
                                        echo "<option id='TxtIsi1' value='$barisdep[0]'>$barisdep[2] $barisdep[1]</option>";
                                    }
                                }                                
                            ?>
                        </select>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id          = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $persen      = "100";
                    if ((isset($id))&&(isset($persen))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" pembagian_warung ","'$id','$persen' "," Penerima Warung ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputPenerimaWarung&action=TAMBAH'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data warung sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" pembagian_warung ","persen='$persen' WHERE id='$id'  "," Penerima Warung ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=ListWarung'></head><body></body></html>";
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
