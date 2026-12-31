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
            <a href=?act=InputPendidikan&action=TAMBAH>| Input Data |</a>
            <a href=?act=ListPendidikan>| List Data |</a>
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
                        <input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="65" maxlength="250" autofocus/>
                        <input name=BtnCari type=submit class="button" value="&nbsp;&nbsp;Cari&nbsp;&nbsp;">
                    </td>
                </tr>
            </table><br>
        </form>
        <div style="width: 100%; height: 78%; overflow: auto;">
        <?php
            $_sql   = "SELECT pendidikan.tingkat,pendidikan.indek,pendidikan.gapok1,pendidikan.kenaikan,pendidikan.maksimal FROM pendidikan where pendidikan.tingkat like '%".$keyword."%' ORDER BY pendidikan.indek DESC,pendidikan.tingkat";
            $hasil  = bukaquery($_sql);
            $jumlah = mysqli_num_rows($hasil);       
            if($jumlah!=0) {            
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='12%'><div align='center'>Proses</div></td>
                            <td width='28%'><div align='center'>Tingkat Pendidikan</div></td>
                            <td width='15%'><div align='center'>Index Pendidikan</div></td>
                            <td width='15%'><div align='center'>Gaji Pokok</div></td>
                            <td width='15%'><div align='center'>Kenaikan Per Tahun</div></td>
                            <td width='15%'><div align='center'>Jml Tahun Maksimal</div></td>
                        </tr>";
                        while($baris = mysqli_fetch_array($hasil)) {
                            echo "<tr class='isi'>
                                    <td>
                                        <center>
                                           <a href=?act=InputPendidikan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("tingkat"=>str_replace(" ","_",$baris[0]))),"e").">[edit]</a>";?>
                                           <a href="?act=ListPendidikan&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("tingkat"=>$baris[0])),"e"); ?>" >[hapus]</a>
                                <?php
                                echo "</center>
                                    </td>
                                    <td>$baris[0]</td>
                                    <td>$baris[1]</td>
                                    <td>".formatDuit($baris[2])."</td>
                                    <td>".formatDuit($baris[3])."</td>
                                    <td>$baris[4]</td>
                                 </tr>";
                        }
                echo "</table>";
            } else {
                echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head'>
                            <td width='12%'><div align='center'>Proses</div></td>
                            <td width='28%'><div align='center'>Tingkat Pendidikan</div></td>
                            <td width='15%'><div align='center'>Index Pendidikan</div></td>
                            <td width='15%'><div align='center'>Gaji Pokok</div></td>
                            <td width='15%'><div align='center'>Kenaikan Per Tahun</div></td>
                            <td width='15%'><div align='center'>Jml Tahun Maksimal</div></td>
                        </tr>
                      </table>";
            }

            $hapus=isset($_GET['action'])?$_GET['action']:NULL;
            if ($hapus=="HAPUS") {
                try {
                    Hapus(" pendidikan "," tingkat ='".validTeks(isset($iyem['tingkat'])?$iyem['tingkat']:"")."' ","?act=ListPendidikan");
                } catch(mysqli_sql_exception $e) {
                    echo "<b style='color:red'>Gagal menghapus</b>";
                }
            }
        ?>
        </div>
        <?php
            echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                     <tr class='head'>
                        <td width='12%'><div align='left'>Data : $jumlah | <a target=_blank href=../penggajian/pages/pendidikan/LaporanPendidikan.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">Laporan</a> | <a target=_blank href=../penggajian/pages/pendidikan/LaporanPendidikanExel.php?iyem=".encrypt_decrypt(json_encode(array("keyword"=>$keyword)),"e").">Excel</a> |</div></td>                        
                     </tr>     
                  </table>");
        ?>
    </div>
</div>