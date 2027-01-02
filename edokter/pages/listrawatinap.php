<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>PASIEN RAWAT INAP SAYA</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="14%"><center>Tgl.Masuk</center></th>
                                <th width="14%"><center>No.Rawat</center></th>
                                <th width="9%"><center>No.RM</center></th>
                                <th width="25%"><center>Nama Pasien</center></th>
                                <th width="5%"><center>JK</center></th>
                                <th width="8%"><center>Umur</center></th>
                                <th width="25%"><center>Kamar</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $querypasien = bukaquery(
                               "SELECT date_format(kamar_inap.tgl_masuk,'%d/%m/%Y') as tanggalmasuk,kamar_inap.tgl_masuk,kamar_inap.jam_masuk,dpjp_ranap.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,reg_periksa.umurdaftar,reg_periksa.sttsumur,kamar_inap.kd_kamar,bangsal.nm_bangsal ".
                               "FROM dpjp_ranap left join ranap_gabung on dpjp_ranap.no_rawat=ranap_gabung.no_rawat2 inner join kamar_inap on kamar_inap.no_rawat=ifnull(ranap_gabung.no_rawat,dpjp_ranap.no_rawat) inner join reg_periksa on dpjp_ranap.no_rawat=reg_periksa.no_rawat ".
                               "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal ".
                               "WHERE kamar_inap.stts_pulang='-' AND dpjp_ranap.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                           );
                           while($rsquerypasien = mysqli_fetch_array($querypasien)) {
                               echo "<tr>
                                       <td align='left' data-order='".$rsquerypasien["tgl_masuk"]." ".$rsquerypasien["jam_masuk"]."'>".$rsquerypasien["tanggalmasuk"]." ".$rsquerypasien["jam_masuk"]."</td>
                                       <td align='left'>".$rsquerypasien["no_rawat"]."</td>
                                       <td align='left'>".$rsquerypasien["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsquerypasien["jk"]."</td>
                                       <td align='left'>".$rsquerypasien["umurdaftar"]." ".$rsquerypasien["sttsumur"]."</td>
                                       <td align='left'>".$rsquerypasien["kd_kamar"]." ".htmlspecialchars($rsquerypasien["nm_bangsal"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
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
