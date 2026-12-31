<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baris        = mysqli_fetch_row($hasil);
   
   $tahun     = empty($baris[0])?date("Y"):$baris[0];
   $blnini    = empty($baris[1])?date("m"):$baris[1];
   $hari      = empty($baris[2])?date("d"):$baris[2];
   $bln_leng  = strlen($blnini);
   $bulan     = "0";
   if ($bln_leng==1){
       $bulan="0".$blnini;
   }else{
       $bulan=$blnini;
   }
?>
<div id="post">
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action             =isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id                 =validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $TglPres            =validTeks(isset($iyem['TglPres'])?$iyem['TglPres']:date('d'));
                $tgl                =$tahun."-".$bulan."-".$TglPres;
                $jml                = validangka(isset($iyem['jml'])?$iyem['jml']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=tgl value=$tgl><input type=hidden name=action value=$action>";
		$_sql = "SELECT nik,nama FROM pegawai where id='$id'";
                $hasil=bukaquery($_sql);
                $baris = mysqli_fetch_row($hasil);

                $_sqlnext         = "SELECT id FROM pegawai WHERE id>'$id' order by id asc limit 1";
                $hasilnext        = bukaquery($_sqlnext);
                $barisnext        = mysqli_fetch_row($hasilnext);
                $next            = isset($barisnext[0])?$barisnext[0]:0;

                $_sqlprev         = "SELECT id FROM pegawai WHERE id<'$id' order by id desc limit 1";
                $hasilprev        = bukaquery($_sqlprev);
                $barisprev        = mysqli_fetch_row($hasilprev);
                $prev            = isset($barisprev[0])?$barisprev[0]:0;

                if(empty($prev)){
                    $prev=$next;
                }

                if(empty($next)){
                    $next=$prev;
                }

                echo "<div align='center' class='link'>
                      <a href=?act=InputTambahJaga&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListLampiran&action=LIHAT>| List Lampiran |</a>
                      <a href=?act=HomeAdmin>| Menu Utama |</a>
                      <a href=?act=InputTambahJaga&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                      </div>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >NIP</td><td width="">:</td>
                    <td width="67%"><?php echo @$baris[0];?></td>
                </tr>
		        <tr class="head">
                    <td width="31%">Nama</td><td width="">:</td>
                    <td width="67%"><?php echo @$baris[1];?></td>
                </tr>
                <tr class="head">
                    <td width="31%" >Jml.Tambahan</td><td width="">:</td>
                    <td width="67%"><input name="jml" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $jml;?>" size="10" maxlength="5" autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 =validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $tgl                =$tahun."-".$bulan."-01";
                    $jml                =validangka(trim(isset($_POST['jml'])?$_POST['jml']:""));
                    if ((isset($id))&&(isset($jml))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" tambahjaga "," '$tgl','$id','$jml' "," Tambahan Jaga ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=InputTambahJaga&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data tambahan jaga sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                        }
                    }else {
                        echo 'Semua field harus isi..!!!';
                    }
                }
            ?>
            <div style="width: 100%; height: 65%; overflow: auto;">
            <?php
                $_sql = "SELECT tgl,id,jml from tambahjaga  where id='$id' and tgl like '%".$tahun."-".$bulan."%' ORDER BY tgl ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);

                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='10%'><div align='center'>Proses</div></td>
                            <td width='90%'><div align='center'>Jml.Tambahan Jaga</div></td>
                        </tr>";
                while($baris = mysqli_fetch_array($hasil)) {                        
                  echo "<tr class='isi'>
                            <td width='70'>
                                <center>"; ?>
                                <a href="?act=InputTambahJaga&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("tgl"=>$baris[0],"id"=>$baris[1])),"e"); ?>" >[hapus]</a>
                        <?php
                        echo "</center>
                            </td>
                            <td>$baris[2]</td>
                       </tr>";
                }
                echo "</table>";

        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" tambahjaga "," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and tgl ='".validTeks(isset($iyem['tgl'])?$iyem['tgl']:"")."'","?act=InputTambahJaga&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah <a target=_blank href=pages/lampiran/LaporanTambahJaga.php?iyem=".encrypt_decrypt(json_encode(array("id"=>$id,"tahun"=>$tahun,"bulan"=>$bulan)),"e").">| Laporan |</a></div></td>                        
                    </tr>     
                 </table>");
        ?>
    </div>
</div>