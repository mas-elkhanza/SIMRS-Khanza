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
                $action   = isset($_GET['action'])?validTeks($_GET['action']):NULL;
		$id       = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
		$nama     = validTeks(isset($iyem['nama'])?str_replace("_"," ",$iyem['nama']):NULL);
                $tnj      = validangka(isset($iyem['tnj'])?$iyem['tnj']:NULL);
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
		    $id     = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $nama   = validTeks(trim(isset($_POST['nama'])?$_POST['nama']:""));
                    $tnj    = validangka(trim(isset($_POST['tnj'])?$_POST['tnj']:""));
                    if ((isset($nama))&&(isset($tnj))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" master_tunjangan_harian ","'0','$nama','$tnj' "," Master Tunjangan Harian ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailTunjanganHarian&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>str_replace(" ","_",$nama))),"e")."'>";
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
                                    Ubah(" master_tunjangan_harian ","tnj='$tnj',nama='$nama' WHERE id='$id'  "," Master Tunjangan Harian ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=DetailTunjanganHarian&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>str_replace(" ","_",$nama))),"e")."'></head><body></body></html>";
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
                $_sql = "SELECT master_tunjangan_harian.id,master_tunjangan_harian.nama,master_tunjangan_harian.tnj from master_tunjangan_harian ORDER BY master_tunjangan_harian.nama ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);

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
				    <a href=?act=DetailTunjanganHarian&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0],"nama"=>str_replace(" ","_",$baris[1]),"tnj"=>$baris[2])),"e").">[edit]</a>
                                    <a href=?act=DetailTunjanganHarian&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0],"nama"=>str_replace(" ","_",$baris[1]))),"e").">[hapus]</a>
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
            $aksi=isset($_GET['action'])?$_GET['action']:NULL;
            if ($aksi=="HAPUS") {
                try {
                    Hapus(" master_tunjangan_harian "," id ='".$id."' ","?act=DetailTunjanganHarian&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("nama"=>$nama)),"e"));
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
