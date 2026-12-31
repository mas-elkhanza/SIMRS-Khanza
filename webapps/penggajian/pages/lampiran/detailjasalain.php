<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baristahun   = mysqli_fetch_row($hasil);
   $tahun        = empty($baristahun[0])?date("Y"):$baristahun[0];
   $bulan        = empty($baristahun[1])?date("m"):$baristahun[1];
?>
<div id="post">
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action             =isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id                 =validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $thn                =$tahun;
                $bln                =$bulan;
                $bsr_jasa           =validangka(isset($iyem['bsr_jasa'])?$iyem['bsr_jasa']:NULL);
                $ktg                =validTeks(isset($iyem['ktg'])?$iyem['ktg']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
		$_sql  = "SELECT nik,nama FROM pegawai where id='$id'";
                $hasil = bukaquery($_sql);
                $baris = mysqli_fetch_row($hasil);
                if(!$baris){
                    $baris = array_fill(0,5,"");
                }

                $_sqlnext           = "SELECT id FROM pegawai WHERE id>'$id' order by id asc limit 1";
                $hasilnext          = bukaquery($_sqlnext);
                $barisnext          = mysqli_fetch_row($hasilnext);
                $next               = isset($barisnext[0])?$barisnext[0]:0;

                $_sqlprev           = "SELECT id FROM pegawai WHERE id<'$id' order by id desc limit 1";
                $hasilprev          = bukaquery($_sqlprev);
                $barisprev          = mysqli_fetch_row($hasilprev);
                $prev               = isset($barisprev[0])?$barisprev[0]:0;

                if(empty($prev)){
                    $prev=$next;
                }

                if(empty($next)){
                    $next=$prev;
                }

                echo "<div align='center' class='link'>
                      <a href=?act=InputJasaLain&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListLampiran&action=LIHAT>| List Lampiran |</a>
                      <a href=?act=HomeAdmin>| Menu Utama |</a>
                      <a href=?act=InputJasaLain&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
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
                    <td width="31%" >Besar Jasa</td><td width="">:</td>
                    <td width="67%">Rp.<input name="bsr_jasa" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $bsr_jasa;?>" size="30" maxlength="15">
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Keterangan</td><td width="">:</td>
                    <td width="67%"><input name="ktg" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $ktg;?>" size="50" maxlength="40">
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $thn                = $tahun;
                    $bln                = $bulan;
                    $bsr_jasa           = validangka(trim(isset($_POST['bsr_jasa'])?$_POST['bsr_jasa']:""));
                    $ktg                = validTeks(trim(isset($_POST['ktg'])?$_POST['ktg']:""));
                    if ((!empty($id))&&(!empty($bsr_jasa))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" jasa_lain "," '$thn','$bln','$id','$bsr_jasa','$ktg' "," Tambahan Jaga ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=InputJasaLain&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data jasa lain sudah ada..!!!</b>";
                                    }else{
                                        echo "<b style='color:red'>Gagal menyimpan</b>";
                                    }
                                }
                                break;
                        }
                    }else if ((empty($id))||(empty($bsr_jasa))){
                        echo 'Semua field harus isi..!!!';
                    }
                }
            ?>
            <div style="width: 100%; height: 61%; overflow: auto;">
            <?php
                $_sql = "SELECT thn, bln, id, bsr_jasa, ktg
                        from jasa_lain  where id='$id'
		and thn='".$tahun."' and bln='".$bulan."' ORDER BY bsr_jasa ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);

                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='10%'><div align='center'>Proses</div></td>
                                <td width='30%'><div align='center'>Besar Jasa</div></td>
                                <td width='60%'><div align='center'>Keterangan</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {                        
                      echo "<tr class='isi'>
                                <td width='70'>
                                    <center>"; ?>
                                    <a href="?act=InputJasaLain&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("thn"=>$baris[0],"bln"=>$baris[1],"id"=>$baris[2],"bsr_jasa"=>$baris[3],"ktg"=>$baris[4])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                                </td>
                                <td>".formatDuit($baris[3])."</td>
                                <td>$baris[4]</td>
                           </tr>";
                    }
                echo "</table>";

            } else {echo "Data jasa lain masih kosong !";}
        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" jasa_lain "," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and thn ='".validTeks(isset($iyem['thn'])?$iyem['thn']:"")."' and bln ='".validTeks(isset($iyem['bln'])?$iyem['bln']:"")."' and bsr_jasa ='".validTeks(isset($iyem['bsr_jasa'])?$iyem['bsr_jasa']:"")."' and ktg ='".validTeks(isset($iyem['ktg'])?$iyem['ktg']:"")."'","?act=InputJasaLain&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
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