<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>JADWAL PRAKTEK SAYA</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="15%"><center>Praktek Berikutnya</center></th>
                                <th width="15%"><center>Hari</center></th>
                                <th width="20%"><center>Jam</center></th>
                                <th width="30%"><center>Poliklinik</center></th>
                                <th width="10%"><center>Booking</center></th>
                                <th width="10%"><center>Kuota</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $queryjadwal = bukaquery(
                               "SELECT jadwal.hari_kerja,jadwal.jam_mulai,jadwal.jam_selesai,jadwal.kd_poli,poliklinik.nm_poli,jadwal.kuota FROM jadwal inner join poliklinik on jadwal.kd_poli=poliklinik.kd_poli ".
                               "WHERE jadwal.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                           );
                           while($rsqueryjadwal = mysqli_fetch_array($queryjadwal)) {
                               $tanggalpraktek = strtotime("+".((array_search($rsqueryjadwal["hari_kerja"],array("SENIN","SELASA","RABU","KAMIS","JUMAT","SABTU","AKHAD"))+8-date("N"))%7)." day");
                               echo "<tr>
                                       <td align='left' data-order='".date("Y-m-d",$tanggalpraktek)." ".$rsqueryjadwal["jam_mulai"]."'>".date("d/m/Y",$tanggalpraktek)."</td>
                                       <td align='left'>".$rsqueryjadwal["hari_kerja"]."</td>
                                       <td align='left'>".$rsqueryjadwal["jam_mulai"]." - ".$rsqueryjadwal["jam_selesai"]."</td>
                                       <td align='left'>".htmlspecialchars($rsqueryjadwal["nm_poli"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".getOne("SELECT count(booking_registrasi.no_rkm_medis) FROM booking_registrasi WHERE booking_registrasi.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."' AND booking_registrasi.kd_poli='".$rsqueryjadwal["kd_poli"]."' AND booking_registrasi.tanggal_periksa='".date("Y-m-d",$tanggalpraktek)."' AND booking_registrasi.status<>'Batal'")."</td>
                                       <td align='left'>".$rsqueryjadwal["kuota"]."</td>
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
    <h2><center>PASIEN BOOKING HARI INI DAN BERIKUTNYA</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="15%"><center>Tgl.Periksa</center></th>
                                <th width="10%"><center>No.Reg</center></th>
                                <th width="10%"><center>No.RM</center></th>
                                <th width="30%"><center>Nama Pasien</center></th>
                                <th width="5%"><center>JK</center></th>
                                <th width="20%"><center>Poliklinik</center></th>
                                <th width="10%"><center>Status</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                           $querybooking = bukaquery(
                               "SELECT date_format(booking_registrasi.tanggal_periksa,'%d/%m/%Y') as tanggalperiksa,booking_registrasi.tanggal_periksa,booking_registrasi.no_reg,booking_registrasi.no_rkm_medis,pasien.nm_pasien,pasien.jk,poliklinik.nm_poli,booking_registrasi.status ".
                               "FROM booking_registrasi inner join pasien on booking_registrasi.no_rkm_medis=pasien.no_rkm_medis inner join poliklinik on booking_registrasi.kd_poli=poliklinik.kd_poli ".
                               "WHERE booking_registrasi.tanggal_periksa>=current_date() AND booking_registrasi.status<>'Batal' AND booking_registrasi.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'"
                           );
                           while($rsquerybooking = mysqli_fetch_array($querybooking)) {
                               echo "<tr>
                                       <td align='left' data-order='".$rsquerybooking["tanggal_periksa"]." ".$rsquerybooking["no_reg"]."'>".$rsquerybooking["tanggalperiksa"]."</td>
                                       <td align='left'>".$rsquerybooking["no_reg"]."</td>
                                       <td align='left'>".$rsquerybooking["no_rkm_medis"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerybooking["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsquerybooking["jk"]."</td>
                                       <td align='left'>".htmlspecialchars($rsquerybooking["nm_poli"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                       <td align='left'>".$rsquerybooking["status"]."</td>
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
