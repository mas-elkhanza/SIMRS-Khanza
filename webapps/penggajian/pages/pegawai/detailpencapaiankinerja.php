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
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id                 = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $tahun              = $tahun;
                $bulan              = $bulan;
                $kode_pencapaian    = validTeks(isset($iyem['kode_pencapaian'])?$iyem['kode_pencapaian']:NULL);
                $keterangan         = validTeks(isset($iyem['keterangan'])?$iyem['keterangan']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
		$_sql               = "SELECT nik,nama FROM pegawai where id='$id'";
                $hasil              = bukaquery($_sql);
                $baris              = mysqli_fetch_row($hasil);
                if(!$baris){
                    $baris = array_fill(0,2,"");
                }

                $_sqlnext         	= "SELECT id FROM pegawai WHERE id>'$id' order by id asc limit 1";
                $hasilnext        	= bukaquery($_sqlnext);
                $barisnext        	= mysqli_fetch_row($hasilnext);
                $next              = isset($barisnext[0])?$barisnext[0]:0;

                $_sqlprev         	= "SELECT id FROM pegawai WHERE id<'$id' order by id desc limit 1";
                $hasilprev        	= bukaquery($_sqlprev);
                $barisprev        	= mysqli_fetch_row($hasilprev);
                $prev              = isset($barisprev[0])?$barisprev[0]:0;

                if(empty($prev)){
                    $prev=$next;
                }

                if(empty($next)){
                    $next=$prev;
                }

                echo "<div align='center' class='link'>
                      <a href=?act=DetailPencapaianKinerja&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListIndexPegawai>| Index Pegawai |</a>
                      <a href=?act=DetailPencapaianKinerja&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                      </div>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >NIP</td><td width="">:</td>
                    <td width="67%"><?php echo $baris[0];?></td>
                </tr>
		        <tr class="head">
                    <td width="31%">Nama</td><td width="">:</td>
                    <td width="67%"><?php echo $baris[1];?></td>
                </tr>
                <tr class="head">
                    <td width="25%" >Pencapaian Kinerja</td><td width="">:</td>
                    <td width="75%">
                        <select name="kode_pencapaian" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                            <!--<option id='TxtIsi12' value='null'>- Ruang -</option>-->
                            <?php
                                $_sql = "SELECT kode_pencapaian,nama_pencapaian FROM pencapaian_kinerja ORDER BY nama_pencapaian";
                                $hasil=bukaquery($_sql);

                                if($action == "UBAH"){
                                    $_sql2 = "SELECT kode_pencapaian,nama_pencapaian FROM pencapaian_kinerja where kode_pencapaian='$kode_pencapaian'";
                                    $hasil2=bukaquery($_sql2);
                                    while($baris2 = mysqli_fetch_array($hasil2)) {
                                        echo "<option id='TxtIsi1' value='$baris2[0]'>$baris2[0]  $baris2[1]</option>";
                                    }
                                }

                                while($baris = mysqli_fetch_array($hasil)) {
                                    echo "<option id='TxtIsi1' value='$baris[0]'>$baris[0] $baris[1]</option>";
                                }
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Keterangan</td><td width="">:</td>
                    <td width="67%"><input name="keterangan" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $keterangan;?>" size="50" maxlength="150">
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $tahun              = $tahun;
                    $bulan              = $bulan;
                    $kode_pencapaian    = validTeks(trim(isset($_POST['kode_pencapaian'])?$_POST['kode_pencapaian']:""));
                    $keterangan         = validTeks(trim(isset($_POST['keterangan'])?$_POST['keterangan']:""));
                    if ((isset($id))&&(isset($kode_pencapaian))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" pencapaian_kinerja_pegawai "," '$id','$kode_pencapaian','$tahun','$bulan','$keterangan' "," Pencapaian Kinerja ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailPencapaianKinerja&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data pencapaian kinerja sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                        }
                    }else{
                        echo 'Semua field harus isi..!!!';
                    }
                }
            ?>
            <div style="width: 100%; height: 61%; overflow: auto;">
            <?php
                $_sql       = "Select pencapaian_kinerja_pegawai.tahun,pencapaian_kinerja_pegawai.bulan,pencapaian_kinerja_pegawai.id,pencapaian_kinerja_pegawai.kode_pencapaian, 
                                pencapaian_kinerja.nama_pencapaian,pencapaian_kinerja_pegawai.keterangan from pencapaian_kinerja_pegawai inner join pencapaian_kinerja on
                                pencapaian_kinerja_pegawai.kode_pencapaian=pencapaian_kinerja.kode_pencapaian where pencapaian_kinerja_pegawai.id='$id' and 
                                pencapaian_kinerja_pegawai.tahun='$tahun' and pencapaian_kinerja_pegawai.bulan='$bulan' order by 
                                pencapaian_kinerja_pegawai.tahun,pencapaian_kinerja_pegawai.bulan ASC ";
                $hasil      = bukaquery($_sql);
                $jumlah     = mysqli_num_rows($hasil);

                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='5%' align='center'>Proses</td>
                                <td width='5%' align='center'>Tahun</td>
                                <td width='5%' align='center'>Bulan</td>
                                <td width='50%' align='center'>Hasil Pencapaian</td>
                                <td width='35%' align='center'>Keterangan</td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {                        
                      echo "<tr class='isi'>
                                <td>
                                    <center>"; ?>
                                    <a href="?act=DetailPencapaianKinerja&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("id"=>$baris["id"],"kode_pencapaian"=>$baris["kode_pencapaian"])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td>".$baris["tahun"]."</td>
                                <td>".$baris["bulan"]."</td>
                                <td>".$baris["nama_pencapaian"]."</td>
                                <td>".$baris["keterangan"]."</td>
                           </tr>";
                    }
                echo "</table>";
            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='5%' align='center'>Proses</td>
                                <td width='5%' align='center'>Tahun</td>
                                <td width='5%' align='center'>Bulan</td>
                                <td width='50%' align='center'>Hasil Pencapaian</td>
                                <td width='35%' align='center'>Keterangan</td>
                            </tr>
                        </table>";
            }
        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" pencapaian_kinerja_pegawai "," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and tahun ='".$tahun."' and bulan ='".$bulan."' and kode_pencapaian ='".validTeks(isset($iyem['kode_pencapaian'])?$iyem['kode_pencapaian']:"")."'","?act=DetailPencapaianKinerja&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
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