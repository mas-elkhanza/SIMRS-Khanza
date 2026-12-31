<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div class="entry">
        <form name="frm_unit" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                echo "";
                $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $id          = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                if($action == "TAMBAH"){
                    $nik       = '';
                }else if($action == "UBAH"){
                    $_sql      = "SELECT id,nik,nama,indek,pengurang, cuti_diambil,dankes FROM pegawai WHERE id='$id'";
                    $hasil     = bukaquery($_sql);
                    $baris     = mysqli_fetch_row($hasil);
                    if(!$baris){
                        $baris = array_fill(0,7,"");
                    }
                    $id        = $baris[0];
                    $nik       = $baris[1];
                    $nama      = $baris[2];
                    if(empty($baris[3])){
                        $indek = '-';
                    }else{
                        $indek = $baris[3];
                    }

                    if(empty($baris[4])){
                        $pengurang = '-';
                    }else{
                        $pengurang = $baris[4];
                    }

                    if(empty($baris[5])){
                        $cuti_diambil = '-';
                    }else{
                        $cuti_diambil = $baris[5];
                    }

                    if(empty($baris[6])){
                        $dankes='-';
                    }else{
                        $dankes  = $baris[6];
                    }
                }
                
                echo"<input type=hidden name=id value=$id><input type=hidden name=action value=$action>";

                $_sqlnext         = "SELECT id FROM pegawai WHERE id>'$id' order by id asc limit 1";
                $hasilnext        = bukaquery($_sqlnext);
                $barisnext        = mysqli_fetch_row($hasilnext);
                $next            = isset($barisnext[0])?$barisnext[0]:0;

                $_sqlprev         = "SELECT id FROM pegawai WHERE id<'$id' order by id desc limit 1";
                $hasilprev        = bukaquery($_sqlprev);
                $barisprev        = mysqli_fetch_row($hasilprev);
                $prev            = isset($barisprev[0])?$barisprev[0]:0;

                if(empty($next)){
                    $next=$prev;
                }

                if(empty($prev)){
                    $prev=$next;
                }

                echo "<div align='center' class='link'>
                      <a href=?act=EditIndexPegawai&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                      <a href=?act=ListIndexPegawai>| Index Pegawai |</a>
                      <a href=?act=EditIndexPegawai&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
                      </div>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="45%" >NIP</td><td width="">:</td>
                    <td width="55%"><?php echo isset($nik)?$nik:NULL; ?></td>
                </tr>
                <tr class="head">
                    <td width="45%" >Nama</td><td width="">:</td>
                    <td width="55%"><?php echo isset($nama)?$nama:NULL;?></td>
                </tr>
                <tr class="head">
                    <td width="45%" >Index Struktural</td><td width="">:</td>
                    <td width="55%"><input name="indek" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo isset($indek)?$indek:NULL;?>" size="10" maxlength="2" autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="45%" >Pengurang</td><td width="">:</td>
                    <td width="55%"><input name="pengurang" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo isset($pengurang)?$pengurang:NULL;?>" size="10" maxlength="5"> %
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="45%" valign="top">Cuti Yang Sudah Diambil</td><td width="" valign="top">:</td>
                    <td width="55%" valign="top"><input name="cuti_diambil" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" type=text id="TxtIsi3" class="inputbox" value="<?php echo isset($cuti_diambil)?$cuti_diambil:NULL;?>" size="10" maxlength="5"> X
                      <br>(hanya untuk menampilkan data cuti yang tidak diinput lewat lampiran, Sisa cuti diambil dari data ini ditambah dengan inputan cuti tiap bulan)
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="45%" >Dana Kesehatan Selama 1 Tahun</td><td width="">:</td>
                    <td width="55%">Rp.<input name="dankes" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" type=text id="TxtIsi4" class="inputbox" value="<?php echo isset($dankes)?$dankes:NULL;?>" size="15" maxlength="20">
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
                    $id               = trim(isset($_POST['id'])?$_POST['id']:"");
                    $id               = validTeks($id);
                    $indek            = trim(isset($_POST['indek'])?$_POST['indek']:"");
                    $indek            = validangka($indek);
                    $pengurang        = trim(isset($_POST['pengurang'])?$_POST['pengurang']:"");
                    $pengurang        = validangka($pengurang);
                    $cuti_diambil     = trim(isset($_POST['cuti_diambil'])?$_POST['cuti_diambil']:"");
                    $cuti_diambil     = validangka($cuti_diambil);
                    $dankes           = trim(isset($_POST['dankes'])?$_POST['dankes']:"");
                    $dankes           = validangka($dankes);
                    if ((isset($pengurang))&&(isset($indek))) {
                        switch($action) {
                            case "UBAH":
                                try {
                                    Ubah(" pegawai "," pengurang='$pengurang',indek='$indek',cuti_diambil='$cuti_diambil',dankes='$dankes' WHERE id='".validTeks(isset($iyem['id'])?$iyem['id']:"")."' "," Index Pegawai ");
                                    echo"<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=EditIndexPegawai&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'></head><body></body></html>";
                                } catch(mysqli_sql_exception $e) {
                                    echo "<b style='color:red'>Gagal mengubah</b>";
                                }
                                break;
                        }
                    }else{
                        echo 'Semua field harus isi..!!';
                    }
                }
            ?>
        </form>
    </div>
</div>