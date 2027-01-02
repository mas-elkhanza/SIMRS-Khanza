<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>KESAN DAN SARAN LAB BELUM DIISI (PERIKSA 7 HARI TERAKHIR)</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="15%"><center>Tanggal</center></th>
                                <th width="15%"><center>No.Rawat</center></th>
                                <th width="12%"><center>No.RM</center></th>
                                <th width="24%"><center>Nama Pasien</center></th>
                                <th width="24%"><center>Dokter Perujuk</center></th>
                                <th width="10%"><center>Detail</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                            $querylab = bukaquery(
                                "SELECT DISTINCT date_format(periksa_lab.tgl_periksa,'%d/%m/%Y') as tanggalperiksa,periksa_lab.tgl_periksa,periksa_lab.jam,periksa_lab.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,dokter.nm_dokter ".
                                "FROM periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join dokter on periksa_lab.dokter_perujuk=dokter.kd_dokter ".
                                "WHERE NOT EXISTS (SELECT 1 FROM saran_kesan_lab WHERE saran_kesan_lab.no_rawat=periksa_lab.no_rawat AND saran_kesan_lab.tgl_periksa=periksa_lab.tgl_periksa AND saran_kesan_lab.jam=periksa_lab.jam) ".
                                "AND periksa_lab.kategori in ('PK','MB') AND periksa_lab.tgl_periksa>=adddate(current_date(),-7) AND periksa_lab.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                            );
                            while($rsquerylab = mysqli_fetch_array($querylab)){
                                echo "<tr>
                                        <td align='center' valign='middle' data-order='".$rsquerylab["tgl_periksa"]." ".$rsquerylab["jam"]."'>".$rsquerylab["tanggalperiksa"]." ".$rsquerylab["jam"]."</td>
                                        <td align='center' valign='middle'>".$rsquerylab["no_rawat"]."</td>
                                        <td align='center' valign='middle'>".$rsquerylab["no_rkm_medis"]."</td>
                                        <td align='center' valign='middle'>".htmlspecialchars($rsquerylab["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        <td align='center' valign='middle'>".htmlspecialchars($rsquerylab["nm_dokter"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        <td align='center' valign='middle'><a href='index.php?act=IsiKesanSaranLab&iyem=".encrypt_decrypt("{\"norawat\":\"".$rsquerylab["no_rawat"]."\",\"tglperiksa\":\"".$rsquerylab["tgl_periksa"]."\",\"jam\":\"".$rsquerylab["jam"]."\"}","e")."' class='btn btn-warning waves-effect'>Lihat & Isi</a></td>
                                      </tr>";
                            }
                        ?>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
