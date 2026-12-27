<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baris        = mysqli_fetch_row($hasil);
   $tahun        = empty($baris[0])?date("Y"):$baris[0];
   $bulan        = empty($baris[1])?date("m"):$baris[1];
?>
<div id="post">
    <div align="center" class="link">
        <a href=?act=ListTuslah>| List Tuslah |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>  
    <div class="entry">
        <form name="frm_pelatihan" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action            = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $pendapatan_tuslah = validangka(str_replace("_"," ",isset($_GET['pendapatan_tuslah']))?str_replace("_"," ",$_GET['pendapatan_tuslah']):NULL);
                if($action != "UBAH"){
                    $persen_rs         = "";
		    $bagian_rs         = "";
                    $persen_kry        = "";
		    $bagian_kry        = "";
                }else{
                    $_sql              = "SELECT set_tuslah.pendapatan_tuslah,set_tuslah.persen_rs,set_tuslah.bagian_rs,set_tuslah.persen_kry,set_tuslah.bagian_kry FROM set_tuslah WHERE set_tuslah.tahun='$tahun' and set_tuslah.bulan='$bulan'";
                    $hasil             = bukaquery($_sql);
                    $baris             = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,5,"");
                    }
                    $pendapatan_tuslah = $baris[0];
                    $persen_rs         = $baris[1];
		    $bagian_rs         = $baris[2];
                    $persen_kry        = $baris[3];
		    $bagian_kry        = $baris[4];
                }
                echo"<input type=hidden name=pendapatan_tuslah value=$pendapatan_tuslah><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Pendapatan Tuslah</td><td width="">:</td>
                    <td width="67%">
                        Rp.<input name="pendapatan_tuslah" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $pendapatan_tuslah;?>" size="30" maxlength="15" autofocus>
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
                    $pendapatan_tuslah  = trim(isset($_POST['pendapatan_tuslah'])?$_POST['pendapatan_tuslah']:"");
                    $pendapatan_tuslah  = validangka($pendapatan_tuslah);
                    $persen_rs          = trim(isset($_POST['persen_rs'])?$_POST['persen_rs']:"");
                    $persen_rs          = validangka($persen_rs);
		    $bagian_rs          = ($persen_rs/100)*$pendapatan_tuslah;
                    $persen_kry         = trim(isset($_POST['persen_kry'])?$_POST['persen_kry']:"");
                    $persen_kry         = validangka($persen_kry);
		    $bagian_kry         = ($persen_kry/100)*$pendapatan_tuslah;
                    if (isset($pendapatan_tuslah)) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" set_tuslah ","'$tahun','$bulan','$pendapatan_tuslah','$persen_rs','$bagian_rs','$persen_kry','$bagian_kry' "," Pendapatan Tuslah");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=?act=InputTuslah&action=TAMBAH'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data tuslah sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" set_tuslah ","pendapatan_tuslah='$pendapatan_tuslah',persen_rs='$persen_rs',bagian_rs='$bagian_rs',persen_kry='$persen_kry',
                                    bagian_kry='$bagian_kry'  WHERE tahun='$tahun' and bulan='$bulan'  "," Pendapatan Tuslah");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=ListTuslah'></head><body></body></html>";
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
