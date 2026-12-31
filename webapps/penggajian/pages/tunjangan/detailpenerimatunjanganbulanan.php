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
                $action      = isset($_GET['action'])?validTeks($_GET['action']):NULL;
		$id          = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
                $id_tnj      = validTeks(isset($iyem['id_tnj'])?$iyem['id_tnj']:NULL);
                echo "<input type=hidden name=id  value=$id><input type=hidden name=action value=$action>";
		$_sql        = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
                $hasil       = bukaquery($_sql);
                $baris       = mysqli_fetch_row($hasil);
                if(!$baris){
                    $baris = array_fill(0,4,"");
                }
                $_sqlnext    = "SELECT pegawai.id FROM pegawai WHERE pegawai.id>'$id' order by pegawai.id asc limit 1";
                $hasilnext   = bukaquery($_sqlnext);
                $barisnext   = mysqli_fetch_row($hasilnext);
                $next       = isset($barisnext[0])?$barisnext[0]:0;
                $_sqlprev    = "SELECT pegawai.id FROM pegawai WHERE pegawai.id<'$id' order by pegawai.id desc limit 1";
                $hasilprev   = bukaquery($_sqlprev);
                $barisprev   = mysqli_fetch_row($hasilprev);
                $prev       = isset($barisprev[0])?$barisprev[0]:0;
                if(empty($prev)){
                    $prev=$next;
                }
                if(empty($next)){
                    $next=$prev;
                }
                echo "<div align='center' class='link'>
                          <a href=?act=DetailPenerimaTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$prev)),"e")."><<--</a>
                          <a href=?act=ListTunjangan>| List Penerima |</a>
                          <a href=?act=HomeAdmin>| Menu Utama |</a>
                          <a href=?act=DetailPenerimaTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$next)),"e").">-->></a>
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
                    <td width="31%" >Nama Tunjangan</td><td width="">:</td>
                    <td width="67%">
                        <select name="id_tnj" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                            <?php
                                $_sql = "SELECT master_tunjangan_bulanan.id,master_tunjangan_bulanan.nama,master_tunjangan_bulanan.tnj FROM master_tunjangan_bulanan ORDER BY master_tunjangan_bulanan.nama";
                                $hasil=bukaquery($_sql);
                                while($baris = mysqli_fetch_array($hasil)) {
                                    echo "<option id='TxtIsi1' value='$baris[0]'>$baris[1]  ".formatDuit($baris[2])."</option>";
                                }
                            ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
            </table>
            <div align="center"><input name=BtnSimpan type=submit class="button" value="SIMPAN">&nbsp<input name=BtnKosong type=reset class="button" value="KOSONG"></div><br>
            <?php
                $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
                if (isset($BtnSimpan)) {
		    $id     = validTeks(isset($_POST['id'])?trim($_POST['id']):NULL);
                    $id_tnj = validTeks(isset($_POST['id_tnj'])?trim($_POST['id_tnj']):NULL);
                    if ((isset($id))&&(isset($id_tnj))) {
                        switch($action) {
                            case "TAMBAH":
                                try {
                                    Tambah(" pnm_tnj_bulanan ","'$id','$id_tnj' "," Detail tunjangan bulanan diterima ");
                                    echo"<meta http-equiv='refresh' content='1;URL=?act=DetailPenerimaTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e")."'>";
                                } catch(mysqli_sql_exception $e) {
                                    if($e->getCode()==1062){
                                        echo "<b style='color:red'>Data tunjangan sudah ada..!!!</b>";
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
            <div style="width: 100%; height: 67%; overflow: auto;">
            <?php
                $_sql   = "SELECT pnm_tnj_bulanan.id,pnm_tnj_bulanan.id_tnj,master_tunjangan_bulanan.nama,master_tunjangan_bulanan.tnj from master_tunjangan_bulanan inner join pnm_tnj_bulanan on pnm_tnj_bulanan.id_tnj=master_tunjangan_bulanan.id where pnm_tnj_bulanan.id='$id' ORDER BY master_tunjangan_bulanan.nama ASC ";
                $hasil  = bukaquery($_sql);
                $jumlah = mysqli_num_rows($hasil);
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='10%'><div align='center'>Proses</div></td>
                                <td width='55%'><div align='center'>Nama Tunjangan</div></td>
                                <td width='35%'><div align='center'>Besar Tunjangan</div></td>
                            </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                      echo "<tr class='isi'>
                                <td>
                                    <center>
                                        <a href=?act=DetailPenerimaTunjanganBulanan&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0],"id_tnj"=>$baris[1])),"e").">[hapus]</a>
                                    </center>
                                </td>
                                <td>$baris[2]</td>
                                <td>".formatDuit($baris[3])."</td>
                           </tr>";
                    }
                    echo "</table>";
                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                                <tr class='head'>
                                    <td width='10%'><div align='center'>Proses</div></td>
                                    <td width='55%'><div align='center'>Nama Tunjangan</div></td>
                                    <td width='35%'><div align='center'>Besar Tunjangan</div></td>
                                </tr>
                            </table>";
                }
            ?>
            </div>
        </form>
        <?php
            if ($action=="HAPUS") {
                try {
                    Hapus(" pnm_tnj_bulanan "," id ='".$id."' and id_tnj='".$id_tnj."'  ","?act=DetailPenerimaTunjanganBulanan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id)),"e"));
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
