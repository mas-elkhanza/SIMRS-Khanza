<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $kodedokter = encrypt_decrypt($_SESSION["ses_dokter"],"d");
    $jumlahpasien = mysqli_fetch_array(bukaquery("select count(reg_periksa.no_rkm_medis),ifnull(sum(reg_periksa.status_lanjut='Ralan'),0),ifnull(sum(reg_periksa.status_lanjut='Ranap'),0),ifnull(sum(reg_periksa.stts='Belum'),0),ifnull(sum(reg_periksa.stts='Sudah'),0),ifnull(sum(reg_periksa.stts='Batal'),0) from reg_periksa where reg_periksa.kd_dokter='".validTeks4($kodedokter,20)."' and reg_periksa.tgl_registrasi=current_date()"));
?>
<div class="block-header">
    <h2><center>DASHBOARD DOKTER HARI INI</center></h2>
</div>

<!-- Widgets -->
<div class="row clearfix">
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-pink hover-expand-effect">
            <div class="icon">
                <i class="material-icons">enhanced_encryption</i>
            </div>
            <div class="content">
                <div class="text">KUNJUNGAN</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[0];?>" data-speed="3000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-cyan hover-expand-effect">
            <div class="icon">
                <i class="material-icons">airline_seat_recline_normal</i>
            </div>
            <div class="content">
                <div class="text">RAWAT JALAN</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[1];?>" data-speed="2000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-light-green hover-expand-effect">
            <div class="icon">
                <i class="material-icons">local_hotel</i>
            </div>
            <div class="content">
                <div class="text">LANJUT RANAP</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[2];?>" data-speed="1000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-light-blue hover-expand-effect">
            <div class="icon">
                <i class="material-icons">bookmark</i>
            </div>
            <div class="content">
                <div class="text">BELUM DILAYANI</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[3];?>" data-speed="1000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-teal hover-expand-effect">
            <div class="icon">
                <i class="material-icons">local_pharmacy</i>
            </div>
            <div class="content">
                <div class="text">SUDAH DILAYANI</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[4];?>" data-speed="1000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
    <div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
        <div class="info-box bg-orange hover-expand-effect">
            <div class="icon">
                <i class="material-icons">assignment_late</i>
            </div>
            <div class="content">
                <div class="text">BATAL</div>
                <div class="number count-to" data-from="0" data-to="<?=$jumlahpasien[5];?>" data-speed="1000" data-fresh-interval="20"></div>
            </div>
        </div>
    </div>
</div>