<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }

    $_sql      = "SELECT * FROM set_tahun";
    $hasil     = bukaquery($_sql);
    $baris     = mysqli_fetch_row($hasil);
    $tahun     = empty($baris[0])?date("Y"):$baris[0];
    $blnini    = empty($baris[1])?date("m"):$baris[1];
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
        <div align="center" class="link">
            <a href=?act=DetailTindakan&action=TAMBAH>| Master Tindakan |</a>
            <a href=?act=ListTindakan>| Tindakan Paramedis |</a>
            <a href=?act=ListTindakanDokter>| Tindakan Dokter |</a>
            <a href=?act=ListTindakanSpesialis>| Tindakan Spesialis |</a>
            <a href=?act=HomeAdmin>| Menu Utama |</a>
        </div>   
	<form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
            <?php
                $action     = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $keyword    = isset($_POST['keyword'])?trim($_POST['keyword']):NULL;        
                $keyword    = validTeks($keyword);
                echo "<input type=hidden name=keyword value=$keyword><input type=hidden name=action value=$action>";
            ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="25%" >Keyword</td><td width="">:</td>
                    <td width="82%"><input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" autofocus/>
                        <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                    </td>
                </tr>
            </table><br>
            <div style="width: 100%; height: 78%; overflow: auto;">
            <?php        
                $_sql   = "SELECT pegawai.id,pegawai.nik,pegawai.nama,pegawai.departemen,sum(tindakan.jmlh),sum(tindakan.jm) FROM tindakan right OUTER JOIN pegawai ON tindakan.id=pegawai.id and tindakan.tgl like '%".$tahun."-".$bulan."%'
		           where pegawai.stts_aktif='AKTIF' and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%' or pegawai.departemen like '%".$keyword."%') group by pegawai.id order by pegawai.id ASC ";
                $hasil  = bukaquery($_sql);
                $jumlah = mysqli_num_rows($hasil);
                $ttljm  = 0;
                if($jumlah!=0) {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='8%'><div align='center'>Proses</div></td>
                                <td width='10%'><div align='center'>NIP</div></td>
                                <td width='32%'><div align='center'>Nama</div></td>
                                <td width='20%'><div align='center'>Departemen</div></td>
                                <td width='15%'><div align='center'>Jumlah Tindakan</div></td>
                                <td width='15%'><div align='center'>Ttl.JM Tindakan</div></td>
                            </tr>";
                            $tindakanpegawai = array();
                            $idpegawai       = array();
                            while($baris = mysqli_fetch_array($hasil)) {
                                $idpegawai[] = (int)$baris[0];
                            }
                            mysqli_data_seek($hasil,0);
                            if(count($idpegawai)>0){
                                $hasil2          = bukaquery("select tindakan.id,master_tindakan.nama,sum(tindakan.jmlh) from master_tindakan inner join tindakan on tindakan.tnd=master_tindakan.id where tindakan.id in (".implode(",",$idpegawai).") and tindakan.tgl like '%".$tahun."-".$bulan."%' group by tindakan.id,tindakan.tnd order by tindakan.id,tindakan.tnd");
                                while($baris2 = mysqli_fetch_array($hasil2)) {
                                    $tindakanpegawai[$baris2[0]][] = array($baris2[1],$baris2[2]);
                                }
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                $ttljm=$ttljm+$baris[5];
                                echo "<tr class='isi' title='$baris[1] $baris[2]'>
                                        <td>
                                            <center>
                                                <a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">[Detail]</a>
                                            </center>
                                        </td>
                                        <td><a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[1]</a></td>
                                        <td><a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[2]</a></td>
                                        <td><a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[3]</a></td>
                                        <td><a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">";
                                foreach((isset($tindakanpegawai[$baris[0]])?$tindakanpegawai[$baris[0]]:array()) as $baris2) {
                                    echo "<table width='300px'><tr class='isi3'><td width='200px'>$baris2[0]</td><td>: $baris2[1]</td></tr></table>";
                                }
                                echo"&nbsp;</a>
                                        </td>
                                        <td><a href=?act=InputTindakan&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">".formatDuit($baris[5])."</a></td>
                                      </tr>";
                            }
                    echo "</table>";           
                } else {
                    echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <tr class='head'>
                                <td width='8%'><div align='center'>Proses</div></td>
                                <td width='10%'><div align='center'>NIP</div></td>
                                <td width='32%'><div align='center'>Nama</div></td>
                                <td width='20%'><div align='center'>Departemen</div></td>
                                <td width='15%'><div align='center'>Jumlah Tindakan</div></td>
                                <td width='15%'><div align='center'>Ttl.JM Tindakan</div></td>
                            </tr>
                          </table>";
                }
            ?>
            </div>
	</form>
    <?php
        echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah, Ttl.JM : ".formatDuit($ttljm)."  <a target=_blank href=../penggajian/pages/tindakan/laporantindakan.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">| Laporan |</a></div></td>                        
                </tr>     
             </table>");
        
    ?>
    </div>
</div>
