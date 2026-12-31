<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
	<div class="entry"> 
    <div align="center" class="link">
        <a href=?act=InputKelompokJabatan&action=TAMBAH>| Input Data |</a>
        <a href=?act=ListKelompokJabatan>| List Data |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>   
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php
                $action  = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $keyword = isset($_POST['keyword'])?trim($_POST['keyword']):NULL;
                $keyword = validTeks($keyword);
                echo "<input type=hidden name=keyword value=$keyword><input type=hidden name=action value=$action>";
        ?>
        <table width="100%" align="center">
            <tr class="head">
                <td width="25%" >Keyword</td><td width="">:</td>
                <td width="82%">
                    <input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" pattern="[a-zA-Z0-9, ./@_]{1,250}" title=" a-zA-Z0-9, ./@_ (Maksimal 250 karakter)" autocomplete="off" autofocus/>
                    <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                </td>
            </tr>
        </table><br>
    </form>
    <div style="width: 100%; height: 78%; overflow: auto;">
    <?php
        $_sql   = "SELECT kelompok_jabatan.kode_kelompok,kelompok_jabatan.nama_kelompok,kelompok_jabatan.indek FROM kelompok_jabatan where kelompok_jabatan.kode_kelompok like '%".$keyword."%' or kelompok_jabatan.nama_kelompok like '%".$keyword."%' ORDER BY kelompok_jabatan.indek desc ";
        $hasil  = bukaquery($_sql);
        $jumlah = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>					   
                        <td width='12%'><div align='center'>Proses</div></td>
                        <td width='20%'><div align='center'>Kode</div></td>
                        <td width='48%'><div align='center'>Kelompok Jabatan</div></td>
                        <td width='20%'><div align='center'>Index</div></td>
                    </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        echo "<tr class='isi'>
		    <td>
                                  <center>
                                    <a href=?act=InputKelompokJabatan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("kode_kelompok"=>str_replace(" ","_",$baris[0]))),"e").">[edit]</a>";?>
                                    <a href="?act=ListKelompokJabatan&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("kode_kelompok"=>$baris[0])),"e"); ?>" >[hapus]</a>
                            <?php
                            echo "</center>
                               </td>
                                <td>$baris[0]</td>
                                <td>$baris[1]</td>
                                <td>$baris[2]</td>                                
                             </tr>";
                    }
            echo "</table>";
        } else {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>					   
                        <td width='12%'><div align='center'>Proses</div></td>
                        <td width='20%'><div align='center'>Kode</div></td>
                        <td width='48%'><div align='center'>Kelompok Jabatan</div></td>
                        <td width='20%'><div align='center'>Index</div></td>
                    </tr>
                  </table>";
        }
        
        $aksi=isset($_GET['action'])?$_GET['action']:NULL;
        if ($aksi=="HAPUS") {
            try {
                Hapus(" kelompok_jabatan "," kode_kelompok ='".validTeks(isset($iyem['kode_kelompok'])?$iyem['kode_kelompok']:"")."' ","?act=ListKelompokJabatan");
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }
    ?>
    </div>
    <?php
        if($jumlah!=0) {
            $iyemlaporan = encrypt_decrypt("{\"keyword\":\"".$keyword."\",\"usere\":\"".USERHYBRIDWEB."\",\"passwordte\":\"".buatPassHybrid()."\"}","e");
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah | <a target=_blank href=../penggajian/pages/kelompokjabatan/LaporanKelompokJabatan.php?iyem=".$iyemlaporan.">Laporan</a> | <a target=_blank href=../penggajian/pages/kelompokjabatan/LaporanKelompokJabatanExel.php?iyem=".$iyemlaporan.">Excel</a> |</div></td>                        
                    </tr>     
                 </table>");
        }
    ?>
    </div>
</div>