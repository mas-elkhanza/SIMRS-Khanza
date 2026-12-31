<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div align="center" class="link">
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div> 
    <div class="entry">
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action    = isset($_GET['action']) ? validTeks($_GET['action']):"TAMBAH" ;
                $tahun     = validTeks(isset($iyem['tahun']) ? $iyem['tahun']:date("y"));
                $bulan     = validTeks(isset($iyem['bulan']) ? $iyem['bulan']:date("m"));
                echo "<input type=hidden name=tahun value=$tahun><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Tahun Gaji</td><td width="">:</td>
                    <td width="67%">
                        <select name="tahun" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" autofocus>
                            <?php
                                loadThn4();
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Bulan Gaji</td><td width="">:</td>
		    <td width="67%">
                       <select name="bulan" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" id="TxtIsi2">
                            <?php
                                loadBln2();
                            ?>
                        </select>
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>       
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan = isset($_POST['BtnSimpan'])? $_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {                    
                    $bulan     = intval(isset($_POST['bulan'])?$_POST['bulan']:1);
                    $tahun     = intval(isset($_POST['tahun'])?$_POST['tahun']:date("Y"));
                    if(($bulan<1)||($bulan>12)||($tahun<1900)||($tahun>9999)){
                        $bulan = date("m");
                        $tahun = date("Y");
                    }
                    $bulan     = sprintf("%02d",$bulan);
                    $jumHari   = cal_days_in_month(CAL_GREGORIAN,$bulan,$tahun);
                    $sum       = 0;
                    for($hari=1;$hari<=$jumHari;$hari++){
                        if(date("w",mktime(0,0,0,$bulan,$hari,$tahun))==0){
                            $sum++;
                        }
                    }
                    $selisihhari=$jumHari-$sum;
                    if ((isset($tahun))&&(isset($bulan))) {
                        switch($action) {
                            case "TAMBAH":
                                    try {
                                        if(getOne("select count(set_tahun.tahun) from set_tahun")>0){
                                            echo "<b style='color:red'>Pengaturan tahun/bulan gaji sebelumnya masih ada, hapus dulu..!!!</b>";
                                            break;
                                        }
                                        Tambah(" set_tahun "," '$tahun','$bulan','$jumHari','$sum','$selisihhari' "," Seting Tahun & Bulan gaji ");
                                        echo"<meta http-equiv='refresh' content='1;URL=?act=InputTahun&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("bulan"=>$bulan,"tahun"=>$tahun)),"e")."'>";
                                    } catch(mysqli_sql_exception $e) {
                                        if($e->getCode()==1062){
                                            echo "<b style='color:red'>Data tahun/bulan sudah ada..!!!</b>";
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
            <div style="width: 100%; height: 100px; overflow: auto;">
            <?php
                $_sql   = "SELECT * FROM set_tahun ORDER BY set_tahun.tahun";
                $hasil  = bukaquery($_sql);
                $jumlah = mysqli_num_rows($hasil);
                $masuk  = 0;
                if($jumlah!=0) {
                    echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='15%'><div align='center'>Proses</div></td>
                                <td width='17%'><div align='center'>Tahun Gaji</div></td>
                                <td width='17%'><div align='center'>Bulan gaji</div></td>
                                <td width='17%'><div align='center'>Jumlah Hari</div></td>
                                <td width='17%'><div align='center'>Jumlah Akhad</div></td>
                                <td width='17%'><div align='center'>Normal Masuk</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        $masuk=$baris[4];
                        echo "<tr class='isi'>
                                <td width='120'>
                                    <center>"; ?>
                                        <a href="?act=InputTahun&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("tahun"=>$baris[0],"bulan"=>$baris[1])),"e"); ?>" >hapus</a>
                                <?php
                        echo "      </center>
                                </td>
                                <td>$baris[0]</td>
                                <td>$baris[1]</td>
                                <td>$baris[2]</td>
                                <td>$baris[3]</td>
                                <td>$baris[4]</td>
                              </tr>";
                    }
                echo "</table><br>";
        ?>
            </div>
            &nbsp;Libur Nasional di bulan ini :
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%" >Tgl.Libur Nasional</td><td width="">:</td>
                    <td width="67%">
                        <select name="tanggal2" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                            <!--<option id='TxtIsi12' value='null'>- Ruang -</option>-->
                            <?php
                                loadTgl2();
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="31%" >Keterangan</td><td width="">:</td>
                    <td width="67%"><input name="ktg" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo isset($ktg)?$ktg:NULL;?>" size="45" maxlength="40" />
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan2 type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <div style="width: 100%; height: 200px; overflow: auto;">                
            <?php
                $BtnSimpan2 = isset($_POST['BtnSimpan2'])?$_POST['BtnSimpan2']:NULL;
                $_sql2      = "SELECT * FROM set_tahun";
                $hasil2     = bukaquery($_sql2);
                $baris2     = mysqli_fetch_row($hasil2);
                $tahun2     = isset($baris2[0])?$baris2[0]:NULL;
                $bulan2     = isset($baris2[1])?sprintf("%02d",$baris2[1]):NULL;

                if (isset($BtnSimpan2)) {                   
                    $tanggal2    = validTeks(trim(isset($_POST['tanggal2'])?$_POST['tanggal2']:""));
                    $tgl         = $tahun2."-".$bulan2."-".$tanggal2;
                    $ktg         = validTeks(trim(isset($_POST['ktg'])?$_POST['ktg']:""));
                    if ((isset($tahun2))&&(isset($bulan2))&&(isset($tanggal2))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" set_hari_libur  "," '$tgl','$ktg' "," hari libur nasional ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=InputTahun&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("bulan"=>$bulan,"tahun"=>$tahun)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data hari libur sudah ada..!!!</b>";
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

                $_sql3   = "select `tanggal`, `ktg`
                           from set_hari_libur 
                           where tanggal like '%".$tahun2."-".$bulan2."%' ORDER BY tanggal";
                $hasil3  = bukaquery($_sql3);
                $jumlah3 = mysqli_num_rows($hasil3);

                if($jumlah3!=0) {
                    echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='70px'><div align='center'>Proses</div></td>
                                <td width='100px'><div align='center'>Tgl.Libur</div></td>
                                <td width='400px'><div align='center'>Keterangan</div></td>
                            </tr>";
                    while($baris3 = mysqli_fetch_array($hasil3)) {
                        echo "<tr class='isi'>
                                <td width='70'>
                                    <center>"; ?>
                                    <a href="?act=InputTahun&action=HAPUS2&iyem=<?php echo encrypt_decrypt(json_encode(array("tanggal3"=>$baris3[0])),"e"); ?>" >hapus</a>
                            <?php
                                echo "</center>
                                </td>
                                <td>$baris3[0]</td>
                                <td>$baris3[1]</td>
                             </tr>";
                    }
                    echo "</table><br>";
                    $sisamasuk=$masuk-$jumlah3;
                    echo "&nbsp;Total Masuk=Normal Masuk-Libur Nasional=$masuk-$jumlah3=$sisamasuk";
                }else{
                    echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='70px'><div align='center'>Proses</div></td>
                                <td width='100px'><div align='center'>Tgl.Libur</div></td>
                                <td width='400px'><div align='center'>Keterangan</div></td>
                            </tr>
                          </table>";
                }
            } else {
                echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='17%'><div align='center'>Tahun Gaji</div></td>
                                <td width='17%'><div align='center'>Bulan gaji</div></td>
                                <td width='17%'><div align='center'>Jumlah Hari</div></td>
                                <td width='17%'><div align='center'>Jumlah Akhad</div></td>
                                <td width='17%'><div align='center'>Normal Masuk</div></td>
                                <td width='15%'><div align='center'>Proses</div></td>
                            </tr>
                        </table>";
                    
            }
        ?>
        </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" set_tahun "," tahun ='".$tahun."' and bulan ='".$bulan."' ","?act=InputTahun&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("bulan"=>$bulan,"tahun"=>$tahun)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
            if ($action=="HAPUS2") {
                try {
                    Hapus(" set_hari_libur "," tanggal ='".validTeks(isset($iyem['tanggal3'])?$iyem['tanggal3']:"")."' ","?act=InputTahun&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("bulan"=>$bulan,"tahun"=>$tahun)),"e"));
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
        ?>
    </div>
</div>
