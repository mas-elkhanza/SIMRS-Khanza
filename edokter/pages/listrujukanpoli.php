<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>RUJUKAN INTERNAL POLI HARI INI</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="8%"><center>Jam</center></th>
                                <th width="14%"><center>No.Rawat</center></th>
                                <th width="9%"><center>No.RM</center></th>
                                <th width="23%"><center>Nama Pasien</center></th>
                                <th width="5%"><center>JK</center></th>
                                <th width="7%"><center>Umur</center></th>
                                <th width="14%"><center>Poli Tujuan</center></th>
                                <th width="20%"><center>Dokter Perujuk</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $querypasien = bukaquery(
                               "SELECT reg_periksa.jam_reg,reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,reg_periksa.umurdaftar,reg_periksa.sttsumur,poliklinik.nm_poli,dokter.nm_dokter ".
                               "FROM rujukan_internal_poli inner join reg_periksa on rujukan_internal_poli.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                               "inner join poliklinik on rujukan_internal_poli.kd_poli=poliklinik.kd_poli inner join dokter on reg_periksa.kd_dokter=dokter.kd_dokter WHERE reg_periksa.tgl_registrasi=current_date() ".
                               "AND rujukan_internal_poli.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                           );
                           while($rsquerypasien = mysqli_fetch_array($querypasien)) {
                               echo "<tr>
                                       <td align='left'>".$rsquerypasien["jam_reg"]."</td>
                                       <td align='left'>".$rsquerypasien["no_rawat"]."</td>
                                       <td align='left'>".$rsquerypasien["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsquerypasien["jk"]."</td>
                                       <td align='left'>".$rsquerypasien["umurdaftar"]." ".$rsquerypasien["sttsumur"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_poli"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_dokter"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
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
