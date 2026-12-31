<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baris        = mysqli_fetch_row($hasil);
   $tahun        = empty($baris[0])?date("Y"):$baris[0];
   $bulan        = empty($baris[1])?date("m"):$baris[1];
?>

<div id="post">
    <div align="center" class="link">
        <a href=?act=ListWarung>| List Warung |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>  
    <div class="entry">
        <form name="frm_pelatihan" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action            = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $pendapatan_warung = validTeks(isset($iyem['pendapatan_warung'])?str_replace("_"," ",$iyem['pendapatan_warung']):NULL);
                if($action != "UBAH"){
                    $persen_rs       = "";
		    $bagian_rs       = "";
                    $persen_kry      = "";
		    $bagian_kry      = "";
                }else{
                    $_sql              = "SELECT set_warung.pendapatan_warung,set_warung.persen_rs,set_warung.bagian_rs,set_warung.persen_kry,set_warung.bagian_kry FROM set_warung WHERE set_warung.tahun='$tahun' and set_warung.bulan='$bulan'";
                    $hasil             = bukaquery($_sql);
                    $baris             = mysqli_fetch_row($hasil);
                    $pendapatan_warung = isset($baris[0])?$baris[0]:"";
                    $persen_rs         = isset($baris[1])?$baris[1]:"";
		    $bagian_rs         = isset($baris[2])?$baris[2]:"";
                    $persen_kry        = isset($baris[3])?$baris[3]:"";
		    $bagian_kry        = isset($baris[4])?$baris[4]:"";
                }
                echo"<input type=hidden name=pendapatan_warung value=$pendapatan_warung><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Pendapatan Warung</td><td width="">:</td>
                    <td width="67%">
                        Rp.<input name="pendapatan_warung" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $pendapatan_warung;?>" size="30" maxlength="15" autofocus>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Prosentase RS</td><td width="">:</td>
                    <td width="67%">
                        <input name="persen_rs" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $persen_rs;?>" size="10" maxlength="6" />%
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Prosentase Kry</td><td width="">:</td>
                    <td width="67%">
                        <input name="persen_kry" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo $persen_kry;?>" size="10" maxlength="6" />%
                        <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan = isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;    
                if (isset($BtnSimpan)) {
                    $pendapatan_warung = validangka(trim(isset($_POST['pendapatan_warung'])?$_POST['pendapatan_warung']:""));
                    $persen_rs         = validangka(trim(isset($_POST['persen_rs'])?$_POST['persen_rs']:""));
		    $bagian_rs         = ($persen_rs/100)*$pendapatan_warung;
                    $persen_kry        = validangka(trim(isset($_POST['persen_kry'])?$_POST['persen_kry']:""));
		    $bagian_kry        = ($persen_kry/100)*$pendapatan_warung;
                    if ((isset($pendapatan_warung))&&(isset($persen_rs))&&(isset($persen_kry))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" set_warung ","'$tahun','$bulan','$pendapatan_warung','$persen_rs','$bagian_rs','$persen_kry','$bagian_kry' "," Pendapatan Warung");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputWarung&action=TAMBAH'></head><body></body></html>";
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
                                    Ubah(" set_warung ","pendapatan_warung='$pendapatan_warung',persen_rs='$persen_rs',bagian_rs='$bagian_rs',persen_kry='$persen_kry',
                                     bagian_kry='$bagian_kry' WHERE tahun='$tahun' and bulan='$bulan'  "," Pendapatan Warung");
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
