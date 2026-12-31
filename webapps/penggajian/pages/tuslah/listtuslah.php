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
    <div align="center" class="link">
        <a href=?act=InputTuslah&action=TAMBAH>| Input Pendapatan Tuslah |</a>
        <a href=?act=InputPenerimaTuslah&action=TAMBAH>| Input Bagian Tuslah |</a>
        <a href=?act=HomeAdmin>| Menu Utama |</a>
    </div>   
    &nbsp;Pendapatan Tuslah : 
    <div style="width: 100%; height: 65px;overflow: auto;">
    <?php
        $_sql              = "SELECT set_tuslah.pendapatan_tuslah,set_tuslah.persen_rs,set_tuslah.bagian_rs,set_tuslah.persen_kry,set_tuslah.bagian_kry FROM set_tuslah WHERE set_tuslah.tahun='$tahun' and set_tuslah.bulan='$bulan' ORDER BY set_tuslah.bagian_kry";
        $hasil             = bukaquery($_sql);
        $jumlah            = mysqli_num_rows($hasil);
        $pendapatan_tuslah = "0";
        if($jumlah!=0) {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='12%'><div align='center'>Proses</div></td>                        
                        <td width='25%'><div align='center'>Pendapatan Tuslah</div></td>
                        <td width='6%'><div align='center'>% RS</div></td>
			<td width='25%'><div align='center'>Bagian RS</div></td>
                        <td width='7%'><div align='center'>% Kry</div></td>
                        <td width='25%'><div align='center'>Bagian Kry</div></td>
                    </tr>";					
            while($baris = mysqli_fetch_array($hasil)) {
                $pendapatan_tuslah=$baris[4];
                echo "<tr class='isi'>
                        <td>
                            <center>
                            <a href=?act=InputTuslah&action=UBAH>[edit]</a>
                            <a href=?act=ListTuslah&action=HAPUSAKTE&iyem=".encrypt_decrypt(json_encode(array("bagian_kry"=>$baris[0])),"e").">[hapus]</a>
                            </center>
                        </td>
                        <td>".formatDuit($baris[0])."</td>
                        <td>$baris[1]%</td>
                        <td>".formatDuit($baris[2])."</td>
                        <td>$baris[3]%</td>
                        <td>".formatDuit($baris[4])."</td>
                     </tr>";
            }
            echo "</table>";
        } else {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='12%'><div align='center'>Proses</div></td>                        
                        <td width='25%'><div align='center'>Pendapatan Tuslah</div></td>
                        <td width='6%'><div align='center'>% RS</div></td>
			<td width='25%'><div align='center'>Bagian RS</div></td>
                        <td width='7%'><div align='center'>% Kry</div></td>
                        <td width='25%'><div align='center'>Bagian Kry</div></td>
                    </tr>
                  </table>";	
        }

    ?>      
    </div>
    &nbsp;Pembagian Tuslah : 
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
                    <input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" autofocus/>
                    <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                </td>
            </tr>
        </table><br>
    </form>
    <div style="width: 100%; height: 64%; overflow: auto;">
    <?php
	$_sql   = "SELECT pembagian_tuslah.id,pegawai.nama,pembagian_tuslah.persen FROM pembagian_tuslah inner join pegawai on pembagian_tuslah.id=pegawai.id where pegawai.nama like '%".$keyword."%' ORDER BY persen desc";
        $hasil  = bukaquery($_sql);
        $jumlah = mysqli_num_rows($hasil);
	$ttl    = 0;
	$prosen = 0;
        if($jumlah!=0) {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='12%'><div align='center'>Proses</div></td>
                        <td width='50%'><div align='center'>Nama Karyawan</div></td>
                        <td width='13%'><div align='center'>Porsi Bagian</div></td>
			<td width='25%'><div align='center'>Bagian Karyawan</div></td>
                    </tr>";
	    $bagiankry=0;
            while($baris = mysqli_fetch_array($hasil)) {
                $bagiankry = ($baris[2]/100)*$pendapatan_tuslah;
                $ttl       = $ttl+$bagiankry;
                $prosen    = $prosen+$baris[2];
                echo "<tr class='isi'>
                        <td>
                            <center>
                                <a href=?act=InputPenerimaTuslah&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>str_replace(" ","_",$baris[0]))),"e").">[edit]</a>
                                <a href=?act=ListTuslah&action=HAPUSPENERIMA&iyem=".encrypt_decrypt(json_encode(array("id"=>str_replace(" ","_",$baris[0]))),"e").">[hapus]</a>
                            </center>
                        </td>
                        <td>$baris[1]</td>
                        <td>$baris[2]%</td>
                        <td>".formatDuit($bagiankry)."</td>
                     </tr>";
            }
            echo "</table>";
        } else {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='12%'><div align='center'>Proses</div></td>
                        <td width='50%'><div align='center'>Nama Karyawan</div></td>
                        <td width='13%'><div align='center'>Porsi Bagian</div></td>
			<td width='25%'><div align='center'>Bagian Karyawan</div></td>
                    </tr>
                  </table>";
        }
    ?>
    </div>
    <?php
        $aksi=isset($_GET['action'])?$_GET['action']:NULL;
        if ($aksi=="HAPUSAKTE") {
            try {
                Hapus(" set_tuslah  "," pendapatan_tuslah ='".validangka(isset($iyem['bagian_kry'])?$iyem['bagian_kry']:"")."' and tahun='$tahun' and bulan='$bulan' ","?act=ListTuslah");
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }
        if ($aksi=="HAPUSPENERIMA") {
            try {
                Hapus(" pembagian_tuslah "," id ='".validTeks(isset($iyem['id'])?$iyem['id']:"")."'","?act=ListTuslah");
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }
        echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah, Ttl Prosen : ".$prosen."%, Ttl Bagian : ".formatDuit($ttl)." | <a target=_blank href=../penggajian/pages/tuslah/LaporanTuslah.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">Laporan</a> | <a target=_blank href=../penggajian/pages/tuslah/LaporanTuslahExel.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">Excel</a> |</div></td>                        
                </tr>     
             </table>");
    ?>
</div>
