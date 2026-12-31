<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
    //dibuka langsung dari Khanza dengan keyword polos
    if(!isset($iyem["keyword"])&&isset($_GET["keyword"])){ $iyem["keyword"]=$_GET["keyword"]; }
    
    $action   = isset($_GET['action'])?validTeks($_GET['action']):NULL;
    $keyword  = isset($iyem['keyword'])?str_replace("_"," ",$iyem['keyword']):NULL;
    $keyword  = validTeks($keyword);
    echo "<input type=hidden name=keyword value=$keyword><input type=hidden name=action value=$action>";
?>
<div style="width: 100%; height: 99%; overflow: auto;">
    <?php
        $_sql   = "SELECT pegawai.id,pegawai.nik,pegawai.nama,pegawai.departemen,pegawai.bidang FROM pegawai where pegawai.stts_aktif='AKTIF' and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%') order by pegawai.id ASC ";
        $hasil  = bukaquery($_sql);
        $jumlah = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head2'>
                        <td width='5%'><div align='center'>Proses</div></td>
                        <td width='8%'><div align='center'>NIP</div></td>
                        <td width='20%'><div align='center'>Nama</div></td>
                        <td width='12%'><div align='center'>Departemen</div></td>
                        <td width='10%'><div align='center'>Bidang</div></td>
                        <td width='55%'><div align='center'>Riwayat Kegiatan Ilmiah & Pelatihan Pegawai</div></td>
                    </tr>";
                    $datariwayat = array();
                    $hasilprefetch = bukaquery("SELECT riwayat_seminar.nama_seminar,riwayat_seminar.mulai,riwayat_seminar.penyelengara,riwayat_seminar.tempat,riwayat_seminar.id as idpegawai from riwayat_seminar ORDER BY riwayat_seminar.id,riwayat_seminar.mulai,riwayat_seminar.nama_seminar ASC");
                    while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                        $datariwayat[$barisprefetch["idpegawai"]][] = $barisprefetch;
                    }
                    while($baris = mysqli_fetch_array($hasil)) {
                        echo "<tr class='isi' title='$baris[1] $baris[2]'>
                                <td valign='top'>
                                    <center>
                                        <a href=?act=InputRiwayatSeminar&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">[Detail]</a>
                                    </center>
                                </td>
                                <td valign='top'><a href=?act=InputRiwayatSeminar&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[1]</a></td>
                                <td valign='top'><a href=?act=InputRiwayatSeminar&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[2]</a></td>
                                <td valign='top'><a href=?act=InputRiwayatSeminar&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[3]</a></td>
                                <td valign='top'><a href=?act=InputRiwayatSeminar&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">$baris[4]</a></td>
                                <td valign='top'>
                                   <table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>";
                        $barisriwayat = isset($datariwayat[$baris[0]])?$datariwayat[$baris[0]]:array();
                        if(count($barisriwayat)!=0) {
                            echo "    <tr class='isi7'>
                                        <td width='5%'><div align='center'>NO.</div></td>
                                        <td width='35%'><div align='center'>Nama Kegiatan</div></td>
                                        <td width='20%'><div align='center'>Tanggal</div></td>
                                        <td width='20%'><div align='center'>Penyelenggara</div></td>
                                        <td width='20%'><div align='center'>Tempat</div></td>
                                      </tr>";
                        }
                        $no=1;
                        foreach($barisriwayat as $baris2) { 
                            echo "    <tr> 
                                        <td>$no</td>
                                        <td>$baris2[0]</td>
                                        <td>$baris2[1]</td>
                                        <td>$baris2[2]</td>
                                        <td>$baris2[3]</td>
                                      </tr>";
                            $no++;
                        }
                        echo "     </table>
                                </td>
                             </tr>";
                    }
            echo "</table>";           
        } else {
            echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head2'>
                        <td width='5%'><div align='center'>Proses</div></td>
                        <td width='8%'><div align='center'>NIP</div></td>
                        <td width='20%'><div align='center'>Nama</div></td>
                        <td width='12%'><div align='center'>Departemen</div></td>
                        <td width='10%'><div align='center'>Bidang</div></td>
                        <td width='55%'><div align='center'>Riwayat Kegiatan Ilmiah & Pelatihan Pegawai</div></td>
                    </tr>
                  </table>";
        }
    ?>
</div>
