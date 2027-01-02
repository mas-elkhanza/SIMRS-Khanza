<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>JADWAL OPERASI SAYA</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="10%"><center>Tanggal</center></th>
                                <th width="12%"><center>Jam</center></th>
                                <th width="13%"><center>No.Rawat</center></th>
                                <th width="8%"><center>No.RM</center></th>
                                <th width="19%"><center>Nama Pasien</center></th>
                                <th width="18%"><center>Operasi</center></th>
                                <th width="11%"><center>Ruang OK</center></th>
                                <th width="9%"><center>Status</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $querypasien = bukaquery(
                               "SELECT date_format(booking_operasi.tanggal,'%d/%m/%Y') as tanggaloperasi,booking_operasi.tanggal,booking_operasi.jam_mulai,booking_operasi.jam_selesai,".
                               "booking_operasi.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,paket_operasi.nm_perawatan,ruang_ok.nm_ruang_ok,booking_operasi.status FROM booking_operasi ".
                               "inner join reg_periksa on booking_operasi.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                               "inner join paket_operasi on booking_operasi.kode_paket=paket_operasi.kode_paket inner join ruang_ok on booking_operasi.kd_ruang_ok=ruang_ok.kd_ruang_ok ".
                               "WHERE booking_operasi.tanggal>=current_date() AND booking_operasi.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                           );
                           while($rsquerypasien = mysqli_fetch_array($querypasien)) {
                               echo "<tr>
                                       <td align='left' data-order='".$rsquerypasien["tanggal"]." ".$rsquerypasien["jam_mulai"]."'>".$rsquerypasien["tanggaloperasi"]."</td>
                                       <td align='left'>".substr($rsquerypasien["jam_mulai"],0,5)." - ".substr($rsquerypasien["jam_selesai"],0,5)."</td>
                                       <td align='left'>".$rsquerypasien["no_rawat"]."</td>
                                       <td align='left'>".$rsquerypasien["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_perawatan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".htmlspecialchars($rsquerypasien["nm_ruang_ok"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsquerypasien["status"]."</td>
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
