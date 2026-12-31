<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action         = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id             = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $tanggal        = validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:NULL);
                $pinjaman       = validangka(isset($iyem['pinjaman'])?$iyem['pinjaman']:NULL);
                $banyak_angsur  = validangka(isset($_GET['banyak_angsur'])?$_GET['banyak_angsur']:NULL);
                $pokok          = validangka(isset($_GET['pokok'])?$_GET['pokok']:NULL);
                $jasa           = validangka(isset($_GET['jasa'])?$_GET['jasa']:NULL);
                $status         = validTeks(isset($iyem['status'])?$iyem['status']:NULL);
                
                echo "<input type=hidden name=id  value=$id>
                      <input type=hidden name=action value=$action>";
                
		$_sql           = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
                $hasil          = bukaquery($_sql);
                $baris          = mysqli_fetch_row($hasil);
                $_sqlnext       = "SELECT pegawai.id FROM pegawai WHERE pegawai.id>'$id' order by pegawai.id asc limit 1";
                $hasilnext      = bukaquery($_sqlnext);
                $barisnext      = mysqli_fetch_row($hasilnext);
                $next          = isset($barisnext[0])?$barisnext[0]:0;
                $_sqlprev       = "SELECT pegawai.id FROM pegawai WHERE pegawai.id<'$id' order by pegawai.id desc limit 1";
                $hasilprev      = bukaquery($_sqlprev);
                $barisprev      = mysqli_fetch_row($hasilprev);
                $prev          = isset($barisprev[0])?$barisprev[0]:0;
                if(empty($prev)){
                    $prev=$next;
                }
                if(empty($next)){
                    $next=$prev;
                }

                echo "<div align='center' class='link'>
                        <a href=?act=DetailPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                        <a href=?act=ListPinjam>| List Pinjam |</a>
                        <a href=?act=HomeAdmin>| Menu Utama |</a>
                        <a href=?act=DetailPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                      </div>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >NIP</td><td width="">:</td>
                    <td width="67%">
                     <?php echo @$baris[0];?>
                    </td>
                </tr>
		<tr class="head">
                    <td width="31%">Nama</td><td width="">:</td>
                    <td width="67%"><?php echo @$baris[1];?></td>
                </tr>
                <tr class="head">
                    <td width="31%" >Tanggal Pinjam</td><td width="">:</td>
                    <td width="67%">
                        <select name="Tgl" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                            <?php
                               loadTgl2();
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
			<select name="Bln" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                            <?php
                               loadBln2();
                            ?>
                        </select>
			<select name="Thn" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                            <?php
                               loadThn4();
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Angsuran</td><td width="">:</td>
                    <td width="67%"><input name="banyak_angsur" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $banyak_angsur;?>" size="10" maxlength="4" /> X
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Pinjaman</td><td width="">:</td>
                    <td width="67%"><input name="pinjaman" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo $pinjaman;?>" size="20" maxlength="15" />
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $banyak_angsur      = validangka(trim(isset($_POST['banyak_angsur'])?$_POST['banyak_angsur']:""));
                    $pinjaman           = validangka(trim(isset($_POST['pinjaman'])?$_POST['pinjaman']:""));
                    $pokok              = ($banyak_angsur>0)?($pinjaman/$banyak_angsur):0;
                    $jasa               = 0.01*$pinjaman;
                    $Tgl                = validTeks(trim(isset($_POST['Tgl'])?$_POST['Tgl']:""));
                    $Bln                = validTeks(trim(isset($_POST['Bln'])?$_POST['Bln']:""));
                    $Thn                = validTeks(trim(isset($_POST['Thn'])?$_POST['Thn']:""));
                    $tgl_pinjam         = $Thn.'-'.$Bln.'-'.$Tgl;
                    $status             = 'Belum Lunas';
                    if ((!empty($id))&&($banyak_angsur>0)&&($pinjaman>0)) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" peminjaman_koperasi "," '$id','$tgl_pinjam','$pinjaman','$banyak_angsur','$pokok','$jasa','$status' "," peminjaman ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data peminjaman sudah ada..!!!</b>";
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
            <div style="width: 100%; height: 53%; overflow: auto;">
            <?php
                $_sql       = "select peminjaman_koperasi.id,peminjaman_koperasi.tanggal,peminjaman_koperasi.pinjaman,peminjaman_koperasi.banyak_angsur,peminjaman_koperasi.pokok,peminjaman_koperasi.jasa,peminjaman_koperasi.status from peminjaman_koperasi where peminjaman_koperasi.id='$id' order by peminjaman_koperasi.tanggal ";
                $hasil      = bukaquery($_sql);
                $jumlah     = mysqli_num_rows($hasil);
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='12%'><div align='center'>Proses</div></td>
                                <td width='10%'><div align='center'>Tgl.Pinjam</div></td>
                                <td width='15%'><div align='center'>Pinjaman</div></td>
                                <td width='10%'><div align='center'>Jml.Angsur</div></td>
                                <td width='14%'><div align='center'>Pokok</div></td>
                                <td width='12%'><div align='center'>Jasa</div></td>
                                <td width='14%'><div align='center'>Angsuran</div></td>
                                <td width='13%'><div align='center'>Status</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                      echo "<tr class='isi' title='$baris[1], $baris[2], $baris[3], $baris[4], $baris[5], $baris[6]'>
                                <td>
                                  <center>
                                    <a href=?act=BayarPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>str_replace(" ","_",$baris[0]),"tanggal"=>str_replace(" ","_",$baris[1]))),"e").">[Detail]</a>";?>
                                    <a href="?act=DetailPinjam&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("id"=>$baris[0],"tanggal"=>$baris[1])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td>$baris[1]</td>
                                <td>".formatDuit($baris[2])."</td>
                                <td>$baris[3]</td>
                                <td>".formatDuit($baris[4])."</td>
                                <td>".formatDuit($baris[5])."</td>
                                <td>".formatDuit($baris[4]+$baris[5])."</td>
                                <td>$baris[6]</td>
                           </tr>";
                    }
                    echo "</table>";
                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='12%'><div align='center'>Proses</div></td>
                                <td width='10%'><div align='center'>Tgl.Pinjam</div></td>
                                <td width='15%'><div align='center'>Pinjaman</div></td>
                                <td width='10%'><div align='center'>Jml.Angsur</div></td>
                                <td width='14%'><div align='center'>Pokok</div></td>
                                <td width='12%'><div align='center'>Jasa</div></td>
                                <td width='14%'><div align='center'>Angsuran</div></td>
                                <td width='13%'><div align='center'>Status</div></td>
                            </tr>
                         </table>";
                }
            ?>
            </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    $idhapus      = validTeks(isset($iyem["id"])?$iyem["id"]:"");
                    $tanggalhapus = validTeks(isset($iyem["tanggal"])?$iyem["tanggal"]:"");
                    $_sql  = "select angsuran_koperasi.id,angsuran_koperasi.tanggal_pinjam,angsuran_koperasi.tanggal_angsur,angsuran_koperasi.pokok,angsuran_koperasi.jasa from angsuran_koperasi where angsuran_koperasi.id='$idhapus' and angsuran_koperasi.tanggal_pinjam='$tanggalhapus'";
                    $hasil = bukaquery($_sql);
                    while($baris = mysqli_fetch_array($hasil)) {
                        EditData(" potongan "," angkop='0' WHERE id='".$baris["id"]."' and tahun=year(DATE_SUB('".$baris["tanggal_angsur"]."',INTERVAL 1 MONTH)) and bulan=MONTH(DATE_SUB('".$baris["tanggal_angsur"]."',INTERVAL 1 MONTH)) ");
                    }
                    HapusAll(" angsuran_koperasi where id ='$idhapus' and tanggal_pinjam ='$tanggalhapus'");
                    Hapus(" peminjaman_koperasi "," id ='$idhapus' and tanggal ='$tanggalhapus'","?act=DetailPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$idhapus)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }

            if(mysqli_num_rows($hasil)!=0) {
                echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td><div align='left'>Data : $jumlah <a target=_blank href=../penggajian/pages/pinjam/LaporanDetailPinjam.php?iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e").">| Laporan |</a></div></td>                        
                        </tr>     
                     </table>");
            }
        ?>
    </div>

</div>