<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>RIWAYAT ENDOSKOPI FARING/LARINGOSKOPI</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped table-hover js-basic-example dataTable">
                        <thead>
                            <tr>
                                <th width="20%"><center>Tanggal & Jam</center></th>
                                <th width="17%"><center>No.Rawat</center></th>
                                <th width="20%"><center>Cara Bayar</center></th>
                                <th width="33%"><center>Kiriman Dari</center></th>
                                <th width="10%"><center>Detail</center></th>
                            </tr>
                        </thead>
                        <tbody>
                        <?php 
                            $queryperiksa = bukaquery(
                                "select hasil_endoskopi_faring_laring.no_rawat,date_format(hasil_endoskopi_faring_laring.tanggal,'%d/%m/%Y %H:%i:%s') as tanggalperiksa,hasil_endoskopi_faring_laring.tanggal,hasil_endoskopi_faring_laring.kiriman_dari,penjab.png_jawab from hasil_endoskopi_faring_laring inner join reg_periksa ".
                                "on hasil_endoskopi_faring_laring.no_rawat=reg_periksa.no_rawat inner join penjab on reg_periksa.kd_pj=penjab.kd_pj where reg_periksa.no_rkm_medis='".cleankar(encrypt_decrypt($_SESSION["ses_pasien"],"d"))."' order by hasil_endoskopi_faring_laring.tanggal desc"
                            );
                            while($rsqueryperiksa = mysqli_fetch_array($queryperiksa)) {
                               echo "<tr>
                                        <td align='center' valign='middle'>".$rsqueryperiksa["tanggalperiksa"]."</td>
                                        <td align='center' valign='middle'>".$rsqueryperiksa["no_rawat"]."</td>
                                        <td align='center' valign='middle'>".$rsqueryperiksa["png_jawab"]."</td>
                                        <td align='center' valign='middle'>".$rsqueryperiksa["kiriman_dari"]."</td>
                                        <td align='center' valign='middle'><a href='index.php?act=HasilEndoskopiFaring&iyem=".encrypt_decrypt("{\"norawat\":\"".$rsqueryperiksa["no_rawat"]."\"}","e")."' class='btn btn-danger waves-effect'>Hasil</a></td>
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