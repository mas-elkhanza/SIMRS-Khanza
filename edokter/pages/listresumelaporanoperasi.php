<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>RESUME RAWAT INAP BELUM DIBUAT (PULANG 30 HARI TERAKHIR)</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="15%"><center>Tgl.Pulang</center></th>
                                <th width="15%"><center>No.Rawat</center></th>
                                <th width="10%"><center>No.RM</center></th>
                                <th width="30%"><center>Nama Pasien</center></th>
                                <th width="20%"><center>Kamar</center></th>
                                <th width="10%"><center>Lama</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $queryresume = bukaquery(
                               "SELECT date_format(kamar_inap.tgl_keluar,'%d/%m/%Y') as tanggalpulang,kamar_inap.tgl_keluar,kamar_inap.jam_keluar,dpjp_ranap.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,kamar_inap.kd_kamar,bangsal.nm_bangsal,datediff(current_date(),kamar_inap.tgl_keluar) as lama ".
                               "FROM dpjp_ranap left join ranap_gabung on dpjp_ranap.no_rawat=ranap_gabung.no_rawat2 inner join kamar_inap on kamar_inap.no_rawat=ifnull(ranap_gabung.no_rawat,dpjp_ranap.no_rawat) inner join reg_periksa on dpjp_ranap.no_rawat=reg_periksa.no_rawat ".
                               "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal ".
                               "WHERE kamar_inap.stts_pulang not in ('-','Pindah Kamar') AND kamar_inap.tgl_keluar>=adddate(current_date(),-30) AND dpjp_ranap.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."' ".
                               "AND NOT EXISTS (SELECT 1 FROM resume_pasien_ranap WHERE resume_pasien_ranap.no_rawat=dpjp_ranap.no_rawat)"
                           );
                           while($rsqueryresume = mysqli_fetch_array($queryresume)) {
                               echo "<tr>
                                       <td align='left' data-order='".$rsqueryresume["tgl_keluar"]." ".$rsqueryresume["jam_keluar"]."'>".$rsqueryresume["tanggalpulang"]." ".$rsqueryresume["jam_keluar"]."</td>
                                       <td align='left'>".$rsqueryresume["no_rawat"]."</td>
                                       <td align='left'>".$rsqueryresume["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsqueryresume["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsqueryresume["kd_kamar"]." ".htmlspecialchars($rsqueryresume["nm_bangsal"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left' data-order='".$rsqueryresume["lama"]."'>".$rsqueryresume["lama"]." Hari</td>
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
<div class="block-header">
    <h2><center>LAPORAN OPERASI BELUM DIBUAT (OPERASI 30 HARI TERAKHIR)</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="15%"><center>Tgl.Operasi</center></th>
                                <th width="15%"><center>No.Rawat</center></th>
                                <th width="10%"><center>No.RM</center></th>
                                <th width="25%"><center>Nama Pasien</center></th>
                                <th width="25%"><center>Operasi</center></th>
                                <th width="10%"><center>Lama</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $queryoperasi = bukaquery(
                               "SELECT date_format(operasi.tgl_operasi,'%d/%m/%Y %H:%i:%s') as tanggaloperasi,operasi.tgl_operasi,operasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,group_concat(paket_operasi.nm_perawatan separator ', ') as nm_perawatan,datediff(current_date(),operasi.tgl_operasi) as lama ".
                               "FROM operasi inner join reg_periksa on operasi.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join paket_operasi on operasi.kode_paket=paket_operasi.kode_paket ".
                               "WHERE operasi.tgl_operasi>=adddate(current_date(),-30) AND operasi.operator1='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."' ".
                               "AND NOT EXISTS (SELECT 1 FROM laporan_operasi WHERE laporan_operasi.no_rawat=operasi.no_rawat AND laporan_operasi.tanggal=operasi.tgl_operasi) ".
                               "GROUP BY operasi.tgl_operasi,operasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien"
                           );
                           while($rsqueryoperasi = mysqli_fetch_array($queryoperasi)) {
                               echo "<tr>
                                       <td align='left' data-order='".$rsqueryoperasi["tgl_operasi"]."'>".$rsqueryoperasi["tanggaloperasi"]."</td>
                                       <td align='left'>".$rsqueryoperasi["no_rawat"]."</td>
                                       <td align='left'>".$rsqueryoperasi["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsqueryoperasi["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".htmlspecialchars($rsqueryoperasi["nm_perawatan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left' data-order='".$rsqueryoperasi["lama"]."'>".$rsqueryoperasi["lama"]." Hari</td>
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
