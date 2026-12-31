<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
     <div align="center" class="link">
	<a href=?act=DetailTunjanganBulanan&action=TAMBAH>| Ms.Tunj Bulanan |</a>
        <a href=?act=DetailTunjanganHarian&action=TAMBAH>| Ms.Tunj Harian |</a>
        <a href=?act=DetailHarianBulanan&action=TAMBAH>| Harian-Bulanan |</a>
        <a href=?act=ListTunjangan>| List Penerima |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>   
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action     = isset($_GET['action'])?validTeks($_GET['action']):NULL;
		$id         = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
		$nama       = validTeks(isset($iyem['nama'])?str_replace("_"," ",$iyem['nama']):NULL);
                $tnj        = validangka(isset($iyem['tnj'])?$iyem['tnj']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Nama Tunjangan</td><td width="">:</td>
                    <td width="67%">
                        <input name="nama" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $nama;?>" size="50" maxlength="40" autofocus>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Besar tunjangan</td><td width="">:</td>
                    <td width="67%">
                        Rp <input name="tnj" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" value="<?php echo $tnj;?>" size="20" maxlength="15">
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
		    $id       = validTeks(isset($_POST['id'])?trim($_POST['id']):NULL);
                    $nama     = isset($_POST['nama'])?trim($_POST['nama']):NULL;
                    $nama     = validTeks($nama);
                    $tnj      = isset($_POST['tnj'])?trim($_POST['tnj']):NULL;
                    $tnj      = validangka($tnj);
                    if ((isset($nama))&&(isset($tnj))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" master_tunjangan_bulanan ","'0','$nama','$tnj' "," Master Tunjangan bulanan ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>str_replace(" ","_",$nama))),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data tunjangan sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                            case "UBAH":
                                try {
                                    Ubah(" master_tunjangan_bulanan ","tnj='$tnj',nama='$nama' WHERE id='$id' "," Master Tunjangan bulanan");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=DetailTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>str_replace(" ","_",$nama))),"e")."'></head><body></body></html>";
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
                $_sql    = "SELECT master_tunjangan_bulanan.id,master_tunjangan_bulanan.nama,master_tunjangan_bulanan.tnj from master_tunjangan_bulanan ORDER BY master_tunjangan_bulanan.nama ASC ";
                $hasil   = bukaquery($_sql);
                $jumlah  = mysqli_num_rows($hasil);
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='12%'><div align='center'>Proses</div></td>
                                <td width='55%'><div align='center'>Nama Tunjangan</div></td>
                                <td width='33%'><div align='center'>Besar Tunjangan</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                      echo "<tr class='isi'>
                                <td>
                                    <center>
                                        <a href=?act=DetailTunjanganBulanan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0],"nama"=>str_replace(" ","_",$baris[1]),"tnj"=>$baris[2])),"e").">[edit]</a>
                                        <a href=?act=DetailTunjanganBulanan&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0],"nama"=>str_replace(" ","_",$baris[1]))),"e").">[hapus]</a>
                                    </center>
                                </td>
                                <td>$baris[1]</td>
                                <td>".formatDuit($baris[2])."</td>
                           </tr>";
                    }
                    echo "</table>";
                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='12%'><div align='center'>Proses</div></td>
                                <td width='55%'><div align='center'>Nama Tunjangan</div></td>
                                <td width='33%'><div align='center'>Besar Tunjangan</div></td>
                            </tr>
                          </table>";
                }
            ?>
            </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" master_tunjangan_bulanan "," id ='".$id."' ","?act=DetailTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>$nama)),"e"));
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
