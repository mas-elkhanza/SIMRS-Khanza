<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div id="post">
    <div class="entry">
    <div align="center" class="link">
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
                <td width="82%"><input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" autofocus/>
                    <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                </td>
            </tr>
        </table><br>
        <div style="width: 100%; height: 78%; overflow: auto;">
        <?php
            $say    = "keanggotaan.koperasi='Y' and pegawai.stts_aktif='AKTIF'";
            $_sql   = "SELECT pegawai.id,pegawai.nik,pegawai.nama FROM pegawai inner join keanggotaan on pegawai.id=keanggotaan.id
                       where $say and pegawai.nik like '%".$keyword."%' or $say and pegawai.nama like '%".$keyword."%' ORDER BY pegawai.id ASC ";
            $hasil  = bukaquery($_sql);
            $jumlah = mysqli_num_rows($hasil);
            if($jumlah!=0) {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='10%'><div align='center'>Proses</div></td>
                            <td width='12%'><div align='center'>NIP</div></td>
                            <td width='48%'><div align='center'>Nama</div></td>
                            <td width='30%'><div align='center'>Keterangan Pinjam</div></td>
                        </tr>";
                        $datapinjam = array();
                        $hasilprefetch = bukaquery("select peminjaman_koperasi.id as idpegawai from peminjaman_koperasi where peminjaman_koperasi.status='Belum Lunas' group by peminjaman_koperasi.id");
                        while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                            $datapinjam[$barisprefetch["idpegawai"]] = true;
                        }
                        while($baris = mysqli_fetch_array($hasil)) {
                            $status = isset($datapinjam[$baris[0]])?"Ada Pinjaman":"Tidak Ada Pinjaman";
                            echo "<tr class='isi'>
                                    <td>
                                        <center>
                                            <a href=?act=DetailPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$baris[0])),"e").">[Detail]</a>&nbsp;
                                        </center>
                                    </td>
                                    <td>$baris[1]</td>
                                    <td>$baris[2]</td>
                                    <td>$status</td>
                                 </tr>";
                        }
                echo "</table>";
            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='10%'><div align='center'>Proses</div></td>
                            <td width='12%'><div align='center'>NIP</div></td>
                            <td width='48%'><div align='center'>Nama</div></td>
                            <td width='30%'><div align='center'>Keterangan Pinjam</div></td>
                        </tr>
                      </table>";
            }
        ?>
        </div>
    </form>
    <?php
        echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah <a target=_blank href=../penggajian/pages/pinjam/LaporanPinjam.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">| Laporan |</a></div></td>                        
                </tr>     
             </table>");
    ?>
    </div>
</div>
