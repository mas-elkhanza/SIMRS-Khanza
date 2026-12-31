<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div align="center" class="link">
        <a href=?act=DetailBpjs&action=TAMBAH>| Stts BPJS |</a>
        <a href=?act=DetailJamsostek&action=TAMBAH>| Stts Jamsostek |</a>
        <a href=?act=DetailKoperasi&action=TAMBAH>| Stts Koperasi |</a>
        <a href=?act=ListKeanggotaan>| List Keanggotaan |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action     = isset($_GET['action'])?validTeks($_GET['action']):NULL;
		$stts       = validTeks(isset($iyem['stts'])?str_replace("_"," ",$iyem['stts']):NULL);
                $biaya      = validangka(isset($iyem['biaya'])?$iyem['biaya']:NULL);
                echo "<input type=hidden name=stts  value=$stts><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Stts Keanggotaan</td><td width="">:</td>
                    <td width="67%"><input name="stts" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $stts;?>" size="10" maxlength="5" pattern="[a-zA-Z0-9, ./@_]{1,5}" title=" a-zA-Z0-9, ./@_ (Maksimal 5 karakter)" autocomplete="off" autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Biaya Jamsostek</td><td width="">:</td>
                    <td width="67%">Rp <input name="biaya" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" value="<?php echo $biaya;?>" size="20" maxlength="15" pattern="[0-9-]{1,15}" title=" 0-9- (Maksimal 15 karakter)" autocomplete="off">
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $stts    = validTeks(trim(isset($_POST['stts'])?$_POST['stts']:""));
                    $biaya   = validangka(trim(isset($_POST['biaya'])?$_POST['biaya']:""));
                    if ((isset($stts))&&(isset($biaya))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" jamsostek "," '$stts','$biaya' "," Status Keanggotaan Jamsostek ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailJamsostek&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("stts"=>str_replace(" ","_",$stts))),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Status keanggotaan sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
			    case "UBAH":
                                try {
                                    Ubah(" jamsostek ","biaya='$biaya' WHERE stts='$stts'  "," Status Keanggotaan Jamsostek ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=DetailJamsostek&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("stts"=>str_replace(" ","_",$stts))),"e")."'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    echo "<b style='color:red'>Gagal mengubah</b>";
                                }
                                break;
                        }
                    }else{
                        echo 'Semua field harus isi..!!!';
                    }
                }
            ?>
            <div style="width: 100%; height: 69%; overflow: auto;">
            <?php
                $_sql = "SELECT jamsostek.stts,jamsostek.biaya from jamsostek ORDER BY jamsostek.stts ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='12%'><div align='center'>Proses</div></td>
                                <td width='33%'><div align='center'>Status Keanggotaan</div></td>
                                <td width='55%'><div align='center'>Biaya Jamsostek</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                      echo "<tr class='isi'>
                                <td>
                                    <center>
			    <a href=?act=DetailJamsostek&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("stts"=>str_replace(" ","_",$baris[0]),"biaya"=>$baris[1])),"e").">[edit]</a>";?>
                                    <a href="?act=DetailJamsostek&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("stts"=>$baris[0])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td>$baris[0]</td>
                                <td>".formatDuit($baris[1])."</td>
                           </tr>";
                    }
                    echo "</table>";

                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                                <tr class='head'>
                                    <td width='12%'><div align='center'>Proses</div></td>
                                    <td width='33%'><div align='center'>Status Keanggotaan</div></td>
                                    <td width='55%'><div align='center'>Biaya Jamsostek</div></td>
                                </tr>
                          </table>";
                }
            ?>
            </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" jamsostek "," stts ='".$stts."' ","?act=DetailJamsostek&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("stts"=>$stts)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }

            if($jumlah!=0) {
                echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah</div></td>
                    </tr>
                 </table>");
            }
        ?>
    </div>

</div>