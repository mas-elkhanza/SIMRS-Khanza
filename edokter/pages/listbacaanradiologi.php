<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    
    $iyem = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
    $iyem = json_decode(encrypt_decrypt($iyem,"d"),true);
    if(isset($iyem["norawat"])){
        $norawat    = validTeks3($iyem["norawat"],17);
        $tglperiksa = validTeks3($iyem["tglperiksa"],10);
        $jam        = validTeks4($iyem["jam"],8);
        
        $querydetail = bukaquery(
            "SELECT date_format(periksa_radiologi.tgl_periksa,'%d-%m-%Y') as tanggalperiksa, periksa_radiologi.jam, ".
            "periksa_radiologi.no_rawat, reg_periksa.no_rkm_medis, pasien.nm_pasien, ".
            "dokter.nm_dokter, group_concat(jns_perawatan_radiologi.nm_perawatan separator ', ') as nm_perawatan FROM periksa_radiologi ".
            "inner join reg_periksa on periksa_radiologi.no_rawat=reg_periksa.no_rawat ".
            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
            "inner join dokter on periksa_radiologi.dokter_perujuk=dokter.kd_dokter ".
            "inner join jns_perawatan_radiologi on periksa_radiologi.kd_jenis_prw=jns_perawatan_radiologi.kd_jenis_prw ".
            "WHERE periksa_radiologi.no_rawat='$norawat' AND periksa_radiologi.tgl_periksa='$tglperiksa' AND periksa_radiologi.jam='$jam' ".
            "GROUP BY periksa_radiologi.no_rawat,periksa_radiologi.tgl_periksa,periksa_radiologi.jam,reg_periksa.no_rkm_medis,pasien.nm_pasien,dokter.nm_dokter"
        );
        if($rsdetail = mysqli_fetch_array($querydetail)){
            $BtnSimpan = isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if(isset($BtnSimpan)){
                $hasil      = rapikanTeks(isset($_POST["hasil"])?$_POST["hasil"]:"");
                if((!empty($norawat))&&(!empty($tglperiksa))&&(!empty($jam))&&(!empty($hasil))&&(mb_strlen($hasil,"UTF-8")<=5000)){
                    try {
                        $konektor = bukakoneksi();
                        mysqli_query($konektor,"SET SESSION sql_mode='STRICT_TRANS_TABLES'");
                        $hasil    = mysqli_real_escape_string($konektor,$hasil);
                        Tambah3("hasil_radiologi","'$norawat','$tglperiksa','$jam','$hasil'");
                        exit(header("Location:index.php?act=HasilRadiologi"));
                    } catch(mysqli_sql_exception $e){
                        if($e->getCode()==1062){
                            echo "<div class='row clearfix'>
                                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                        <div class='card'>
                                            <div class='body bg-success'>
                                                <center><h4>Hasil bacaan sudah diisi...!</h4></center>
                                            </div>
                                        </div>
                                    </div>
                                  </div>";
                        }else if($e->getCode()==1366){
                            echo "<div class='row clearfix'>
                                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                        <div class='card'>
                                            <div class='body bg-success'>
                                                <center><h4>Ada simbol yang tidak bisa disimpan, silakan hapus simbol tersebut...!</h4></center>
                                            </div>
                                        </div>
                                    </div>
                                  </div>";
                        }else{
                            echo "<div class='row clearfix'>
                                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                        <div class='card'>
                                            <div class='body bg-success'>
                                                <center><h4>Gagal menyimpan hasil bacaan...!</h4></center>
                                            </div>
                                        </div>
                                    </div>
                                  </div>";
                        }
                    }
                }else{
                    echo "<div class='row clearfix'>
                            <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                <div class='card'>
                                    <div class='body bg-success'>
                                        <center><h4>Hasil bacaan wajib diisi, maksimal 5000 karakter...!</h4></center>
                                    </div>
                                </div>
                            </div>
                          </div>";
                }
            }
            echo "<div class='row clearfix'>
                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                        <div class='card'>
                            <div class='header'>
                                <h2><center>HASIL BACAAN RADIOLOGI</center></h2>
                            </div>
                            <div class='body'>
                                <form method='POST' onsubmit='return validasiIsi();' enctype=multipart/form-data>
                                    <h7>Data Pemeriksaan :</h7>
                                    <table width='100%' align='center' class='table table-hover js-basic-example dataTable'>
                                        <tr>
                                            <td width='30%'>No.Rawat</td>
                                            <td width='75%'>: ".$rsdetail["no_rawat"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Tanggal</td>
                                            <td width='75%'>: ".$rsdetail["tanggalperiksa"]." ".$rsdetail["jam"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>No.RM</td>
                                            <td width='75%'>: ".$rsdetail["no_rkm_medis"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Nama Pasien</td>
                                            <td width='75%'>: ".htmlspecialchars($rsdetail["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Dokter Perujuk</td>
                                            <td width='75%'>: ".htmlspecialchars($rsdetail["nm_dokter"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Jenis Pemeriksaan</td>
                                            <td width='75%'>: ".htmlspecialchars($rsdetail["nm_perawatan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                    </table>
                                    <h7>Gambar Radiologi :</h7>
                                    <table width='100%' align='center' class='table table-hover js-basic-example dataTable'>";
                                    $querygambar = bukaquery("SELECT gambar_radiologi.lokasi_gambar FROM gambar_radiologi WHERE gambar_radiologi.no_rawat='$norawat' AND gambar_radiologi.tgl_periksa='$tglperiksa' AND gambar_radiologi.jam='$jam' ORDER BY gambar_radiologi.lokasi_gambar");
                                    session_write_close();
                                    ini_set("default_socket_timeout","10");
                                    while($rsgambar = mysqli_fetch_array($querygambar)){
                                        $src = 'data: image/jpeg;base64,'.base64_encode((string)@file_get_contents("http://".host()."/webapps/radiologi/".$rsgambar["lokasi_gambar"]));
                                        echo "<tr>
                                                <td valign='top' align='center' width='100%'><img alt='Gambar Radiologi' src='$src' style='max-width:100%; height:auto;'/></td>
                                              </tr>";
                                        unset($src);
                                        ob_flush();
                                        flush();
                                    }
            echo "                  </table>
                                    <h7>Hasil Bacaan :</h7>
                                    <button type='button' class='btn bg-pink waves-effect pull-right' data-toggle='modal' data-target='#ModalTemplate'>Pilih Template</button>
                                    <div style='clear:both;'></div>
                                    <div id='InfoTemplate' style='display:none; background-color:#FCE4EC; color:#880E4F; padding:10px; margin-top:10px;'></div>
                                    <table width='100%' align='center' class='table table-hover js-basic-example dataTable'>
                                        <tr>
                                            <td width='100%'>
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <textarea name=\"hasil\" oninput=\"setDefault(this, document.getElementById('MsgIsi1'));\" id=\"TxtIsi1\" class=\"form-control\" rows=\"12\" maxlength=\"5000\" placeholder=\"Ketik hasil bacaan atau pilih template (Maksimal 5000 karakter)\" required>".(isset($_POST["hasil"])?htmlspecialchars($_POST["hasil"],ENT_QUOTES|ENT_SUBSTITUTE):"")."</textarea>
                                                        <span id=\"MsgIsi1\" style=\"color:#CC0000; font-size:10px;\"></span>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                    </table>
                                    <center><button class='btn btn-success waves-effect' type='submit' name='BtnSimpan'>Simpan</button>&nbsp;&nbsp;<button class='btn btn-warning waves-effect' type='reset' name='BtnReset' onclick=\"document.getElementById('InfoTemplate').style.display='none';\">Reset</button>&nbsp;&nbsp;<a href='index.php?act=HasilRadiologi' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </form>
                            </div>
                        </div>
                    </div>
                  </div>
                  <div class='modal fade' id='ModalTemplate' tabindex='-1' role='dialog'>
                    <div class='modal-dialog modal-lg' role='document'>
                        <div class='modal-content'>
                            <div class='modal-header'>
                                <h4 class='modal-title'>Template Hasil Radiologi</h4>
                            </div>
                            <div class='modal-body'>
                                <div class='table-responsive'>
                                    <table width='100%' id='TabelTemplate' class='table table-bordered table-striped table-hover dataTable'>
                                        <thead>
                                            <tr>
                                                <th width='14%'><center>No.Template</center></th>
                                                <th width='24%'><center>Nama Pemeriksaan</center></th>
                                                <th width='50%'><center>Template Hasil Radiologi</center></th>
                                                <th width='12%'><center>Pilih</center></th>
                                            </tr>
                                        </thead>
                                        <tbody>";
                                        $querytemplate = bukaquery(
                                            "SELECT template_hasil_radiologi.no_template,template_hasil_radiologi.nama_pemeriksaan,template_hasil_radiologi.template_hasil_radiologi FROM template_hasil_radiologi ORDER BY template_hasil_radiologi.no_template"
                                        );
                                        while($rstemplate = mysqli_fetch_array($querytemplate)){
                                            echo "<tr>
                                                    <td align='center'>".htmlspecialchars($rstemplate["no_template"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td>".htmlspecialchars($rstemplate["nama_pemeriksaan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td style='white-space:pre-line;'>".htmlspecialchars($rstemplate["template_hasil_radiologi"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td align='center'><button type='button' class='btn btn-warning waves-effect' data-dismiss='modal' onclick=\"pilihTemplate(this.parentNode.parentNode);\">Pilih</button></td>
                                                  </tr>";
                                        }
            echo "                      </tbody>
                                    </table>
                                </div>
                            </div>
                            <div class='modal-footer'>
                                <button type='button' class='btn btn-danger waves-effect' data-dismiss='modal'>Tutup</button>
                            </div>
                        </div>
                    </div>
                  </div>
                  <script type='text/javascript'>
                    document.addEventListener('DOMContentLoaded', function(){ $('#TabelTemplate').DataTable({autoWidth: false, lengthChange: false}); });
                    function pilihTemplate(baris){
                        document.getElementById('TxtIsi1').value = baris.cells[2].textContent;
                        document.getElementById('InfoTemplate').textContent = 'Template '+baris.cells[0].textContent+' - '+baris.cells[1].textContent+' dimuat. Silakan sesuaikan sebelum disimpan.';
                        document.getElementById('InfoTemplate').style.display = 'block';
                    }
                  </script>";
        }else{
            JSRedirect("index.php?act=HasilRadiologi");
        }
    }else{
        echo "<div class='block-header'>
                    <h2><center>HASIL BACAAN RADIOLOGI</center></h2>
              </div>
              <div class='row clearfix'>
                 <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                    <div class='card'>
                        <div class='body'>
                            <center>Maaf data tidak ditemukan</center>
                        </div>
                    </div>
                 </div>
              </div>";
        JSRedirect2("index.php?act=HasilRadiologi",4);
    }
?>
