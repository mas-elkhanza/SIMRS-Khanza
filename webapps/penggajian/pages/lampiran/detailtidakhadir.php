<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();

   $_sql         = "SELECT * FROM set_tahun";
   $hasil        = bukaquery($_sql);
   $baristahun   = mysqli_fetch_row($hasil);
   $tahun     = empty($baristahun[0])?date("Y"):$baristahun[0];
   $blnini    = empty($baristahun[1])?date("m"):$baristahun[1];
   $hari      = empty($baristahun[2])?date("d"):$baristahun[2];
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
                $tgl                =$tahun."-".$bulan."-01";
                $jns                =validTeks(isset($iyem['jns'])?$iyem['jns']:NULL);
                $ktg                =validTeks(isset($iyem['ktg'])?$iyem['ktg']:NULL);
                $jml                =validTeks(isset($_GET['jml'])?$_GET['jml']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=tgl value=$tgl><input type=hidden name=action value=$action>";
		$_sql = "SELECT nik,nama FROM pegawai where id='$id'";
                $hasil=bukaquery($_sql);
                $baris = mysqli_fetch_row($hasil);

                $_sqlnext         	= "SELECT id FROM pegawai WHERE id>'$id' order by id asc limit 1";
                $hasilnext        	= bukaquery($_sqlnext);
                $barisnext        	= mysqli_fetch_row($hasilnext);
                $next               = isset($barisnext[0])?$barisnext[0]:0;

                $_sqlprev         	= "SELECT id FROM pegawai WHERE id<'$id' order by id desc limit 1";
                $hasilprev        	= bukaquery($_sqlprev);
                $barisprev        	= mysqli_fetch_row($hasilprev);
                $prev               = isset($barisprev[0])?$barisprev[0]:0;

                if(empty($prev)){
                    $prev=$next;
                }

                if(empty($next)){
                    $next=$prev;
                }

                echo "<div align='center' class='link'>
                      <a href=?act=InputTidakHadir&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListLampiran&action=LIHAT>| List Lampiran |</a>
                      <a href=?act=HomeAdmin>| Menu Utama |</a>
                      <a href=?act=InputTidakHadir&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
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
                    <td width="25%" >Ketidakhadiran</td><td width="">:</td>
                    <td width="75%">
                        <select name="jns" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                            <!-- <option id='TxtIsi1' value=' '>- Jenis Kelamin -</option> -->
                            <option id='TxtIsi1' value='A'>A</option>
                            <option id='TxtIsi1' value='S'>S</option>
                            <option id='TxtIsi1' value='C'>C</option>
                            <option id='TxtIsi1' value='I'>I</option>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Keterangan</td><td width="">:</td>
                    <td width="67%"><input name="ktg" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $ktg;?>" size="50" maxlength="40" />
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Jumlah</td><td width="">:</td>
                    <td width="67%"><input name="jml" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo $jml;?>" size="10" maxlength="5" />
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id                 =validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
                    $tgl                =$tahun."-".$bulan."-1";
                    $ktg                = validTeks(trim(isset($_POST['ktg'])?$_POST['ktg']:""));
                    $jns                = validTeks(trim(isset($_POST['jns'])?$_POST['jns']:""));
                    $jml                = validangka(trim(isset($_POST['jml'])?$_POST['jml']:""));
                    if ((isset($id))&&(isset($tgl))&&(isset($jns))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" ketidakhadiran "," '$tgl','$id','$jns','$ktg','$jml' "," ketidakhadiran ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=InputTidakHadir&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data ketidakhadiran sudah ada..!!!</b>";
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
            <div style="width: 100%; height: 55%; overflow: auto;">
            <?php
                $_sql = "SELECT tgl,id,jns,ktg,jml
                        from ketidakhadiran where id='$id'
		and tgl like '%".$tahun."-".$bulan."%' ORDER BY tgl ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);
                $ttls=0;
                $ttla=0;
                $ttlc=0;
                $ttli=0;

                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='10%'><div align='center'>Proses</div></td>
                            <td width='20%'><div align='center'>Jns.Tdk Hadir</div></td>
                            <td width='50%'><div align='center'>Katerangan</div></td>
                            <td width='20%'><div align='center'>Jumlah</div></td>
                        </tr>";
                while($baris = mysqli_fetch_array($hasil)) {
                    if($baris[2]=='S'){
                        $ttls=$ttls+$baris[4];
                    }
                    if($baris[2]=='A'){
                        $ttla=$ttla+$baris[4];
                    }
                    if($baris[2]=='C'){
                        $ttlc=$ttlc+$baris[4];
                    }
                    if($baris[2]=='I'){
                        $ttli=$ttli+$baris[4];
                    }

                  echo "<tr class='isi'>
                            <td width='70'>
                                <center>"; ?>
                                <a href="?act=InputTidakHadir&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("tgl"=>$baris[0],"id"=>$baris[1],"jns"=>$baris[2])),"e"); ?>" >[hapus]</a>
                        <?php
                        echo "</center>
                            </td>
                            <td>$baris[2]</td>
                            <td>$baris[3]</td>
                            <td>$baris[4]</td>
                       </tr>";
                }
                echo "</table>";

        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" ketidakhadiran"," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' and tgl ='".validTeks(isset($iyem['tgl'])?$iyem['tgl']:"")."' and jns ='".validTeks(isset($iyem['jns'])?$iyem['jns']:"")."'","?act=InputTidakHadir&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah, A : ".$ttla." , S : ".$ttls.", C : ".$ttlc.", I : ".$ttli."</div></td>                        
                    </tr>     
                 </table>");
        ?>
    </div>
</div>