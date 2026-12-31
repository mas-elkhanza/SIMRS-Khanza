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
   $bln_leng     = strlen(empty($baris[1])?date("m"):$baris[1]);
   if ($bln_leng==1){
    	$bulan = "0".$bulan;
   }else{
		$bulan = $bulan;
   }
?>
<div id="post">
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id                 = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $tglpres            = validTeks(isset($_GET['TglPres'])?$_GET['TglPres']:NULL);
                $tgl                = $tahun."-".$bulan."-".$tglpres;
                $jns                = validTeks(isset($iyem['jns'])?$iyem['jns']:NULL);
                $lembur             = validangka(isset($_GET['lembur'])?$_GET['lembur']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=tgl value=$tgl><input type=hidden name=action value=$action>";
		$_sql               = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
                $hasil              = bukaquery($_sql);
                $baris              = mysqli_fetch_row($hasil);
                if(!$baris){
                    $baris = array_fill(0,4,"");
                }
                $_sqlnext           = "SELECT pegawai.id FROM pegawai WHERE pegawai.id>'$id' order by pegawai.id asc limit 1";
                $hasilnext          = bukaquery($_sqlnext);
                $barisnext          = mysqli_fetch_row($hasilnext);
                $next              = isset($barisnext[0])?$barisnext[0]:0;
                $_sqlprev           = "SELECT pegawai.id FROM pegawai WHERE pegawai.id<'$id' order by pegawai.id desc limit 1";
                $hasilprev          = bukaquery($_sqlprev);
                $barisprev          = mysqli_fetch_row($hasilprev);
                $prev              = isset($barisprev[0])?$barisprev[0]:0;
                if(empty($next)){
                    $next=$prev;
                }
                if(empty($prev)){
                    $prev=$next;
                }
                echo "<div align='center' class='link'>
                          <a href=?act=DetailPresensi&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                          <a href=?act=ListPresensi>| List Lembur |</a>
                          <a href=?act=HomeAdmin>| Menu Utama |</a>
                          <a href=?act=DetailPresensi&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                      </div>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >NIP</td><td width="">:</td>
                    <td width="67%">
                     <?php echo $baris[0];?>
                    </td>
                </tr>
		<tr class="head">
                    <td width="31%">Nama</td><td width="">:</td>
                    <td width="67%"><?php echo $baris[1];?></td>
                </tr>
                <tr class="head">
                    <td width="31%" >Tanggal</td><td width="">:</td>
                    <td width="67%">
                        <select name="TglPres" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                             <?php
                                loadTgl2();
                             ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="25%" >Jenis Lembur</td><td width="">:</td>
                    <td width="75%">
                        <select name="jns" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" id="TxtIsi2">
                            <!-- <option id='TxtIsi2' value=' '>- Jenis Kelamin -</option> -->                            
                            <option id='TxtIsi2' value='HB'>HB</option>
                            <option id='TxtIsi2' value='HR'>HR</option>
                        </select>
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Lembur</td><td width="">:</td>
                    <td width="67%"><input name="lembur" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo isset($lembur)?$lembur:NULL;?>" size="10" maxlength="4" /> Jam, jk HR isi dengan 1
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $tgl                = $tahun."-".$bulan."-".validTeks(trim(isset($_POST['TglPres'])?$_POST['TglPres']:""));
                    $lembur             = validangka(trim(isset($_POST['lembur'])?$_POST['lembur']:""));
                    $jns                = validTeks(trim(isset($_POST['jns'])?$_POST['jns']:""));
                    if ((isset($id))&&(isset($tgl))&&(isset($jns))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" presensi "," '$tgl','$id','$jns','$lembur' "," lembur ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailPresensi&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data lembur sudah ada..!!!</b>";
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
                $_sql      = "SELECT presensi.tgl,presensi.id,presensi.jns,presensi.lembur from presensi where presensi.id='$id' and presensi.tgl like '%".$tahun."-".$bulan."%' ORDER BY presensi.tgl ASC ";
                $hasil     = bukaquery($_sql);
                $jumlah    = mysqli_num_rows($hasil);
                $ttllembur = 0;
                $ttlhr     = 0;
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='10%'><div align='center'>Proses</div></td>
                                <td width='20%'><div align='center'>Tgl.Lembur</div></td>
                                <td width='50%'><div align='center'>Jns Lembur</div></td>
                                <td width='20%'><div align='center'>Lembur</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        if($baris[2]=='HB'){
                            $ttllembur=$ttllembur+$baris[3];
                        }
                        if($baris[2]=='HR'){
                            $ttlhr=$ttlhr+$baris[3];
                        }
                        echo "  <tr class='isi'>
                                    <td width='70'>
                                        <center>"; ?>
                                        <a href="?act=DetailPresensi&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("tgl"=>$baris[0],"id"=>$baris[1])),"e"); ?>" >[hapus]</a>
                            <?php
                        echo "          </center>
                                    </td>
                                    <td>$baris[0]</td>
                                    <td>$baris[2]</td>
                                    <td>$baris[3] Jam</td>
                                </tr>";
                    }
                  echo "</table>";
                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                                <tr class='head'>
                                    <td width='10%'><div align='center'>Proses</div></td>
                                    <td width='20%'><div align='center'>Tgl.Lembur</div></td>
                                    <td width='50%'><div align='center'>Jns Lembur</div></td>
                                    <td width='20%'><div align='center'>Lembur</div></td>
                                </tr>
                          </table>";
                }
            ?>
            </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" presensi"," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and tgl ='".validTeks(isset($iyem['tgl'])?$iyem['tgl']:"")."'","?act=DetailPresensi&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah, Ttl.Lembur HB : ".$ttllembur." , Ttl.Lembur HR : ".$ttlhr." <a target=_blank href=../penggajian/pages/presensi/LaporanPresensiDetail.php?iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e").">| Laporan |</a></div></td>                        
                </tr>     
             </table>");
        ?>
    </div>
</div>
