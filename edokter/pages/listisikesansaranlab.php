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
            "SELECT date_format(periksa_lab.tgl_periksa,'%d-%m-%Y') as tanggalperiksa,periksa_lab.jam,periksa_lab.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,dokter.nm_dokter,group_concat(jns_perawatan_lab.nm_perawatan separator ', ') as nm_perawatan ".
            "FROM periksa_lab inner join reg_periksa on periksa_lab.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join dokter on periksa_lab.dokter_perujuk=dokter.kd_dokter ".
            "inner join jns_perawatan_lab on periksa_lab.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw WHERE periksa_lab.no_rawat='$norawat' AND periksa_lab.tgl_periksa='$tglperiksa' AND periksa_lab.jam='$jam' AND periksa_lab.kategori in ('PK','MB') ".
            "GROUP BY periksa_lab.tgl_periksa,periksa_lab.jam,periksa_lab.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,dokter.nm_dokter"
        );
        if($rsdetail = mysqli_fetch_array($querydetail)){
            $BtnSimpan = isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if(isset($BtnSimpan)){
                $kesan = rapikanTeks(isset($_POST["kesan"])?$_POST["kesan"]:"");
                $saran = rapikanTeks(isset($_POST["saran"])?$_POST["saran"]:"");
                if((($kesan!="")||($saran!=""))&&(mb_strlen($kesan,"UTF-8")<=700)&&(mb_strlen($saran,"UTF-8")<=700)){
                    try {
                        $konektor = bukakoneksi();
                        mysqli_query($konektor,"SET SESSION sql_mode='STRICT_TRANS_TABLES'");
                        $kesan    = mysqli_real_escape_string($konektor,$kesan);
                        $saran    = mysqli_real_escape_string($konektor,$saran);
                        Tambah3("saran_kesan_lab","'$norawat','$tglperiksa','$jam','$saran','$kesan'");
                        exit(header("Location:index.php?act=KesanSaranLab"));
                    } catch(mysqli_sql_exception $e){
                        if($e->getCode()==1062){
                            echo "<div class='row clearfix'>
                                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                        <div class='card'>
                                            <div class='body bg-success'>
                                                <center><h4>Kesan dan saran sudah diisi...!</h4></center>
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
                                                <center><h4>Gagal menyimpan kesan dan saran...!</h4></center>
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
                                        <center><h4>Kesan atau saran wajib diisi, maksimal 700 karakter...!</h4></center>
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
                                <h2><center>KESAN DAN SARAN LAB</center></h2>
                            </div>
                            <div class='body'>
                                <form method='POST' enctype=multipart/form-data>
                                    <h7>Data Pemeriksaan :</h7>
                                    <table width='100%' align='center' class='table table-hover dataTable'>
                                        <tr>
                                            <td width='30%'>No.Rawat</td>
                                            <td width='70%'>: ".$rsdetail["no_rawat"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Tanggal</td>
                                            <td width='70%'>: ".$rsdetail["tanggalperiksa"]." ".$rsdetail["jam"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>No.RM</td>
                                            <td width='70%'>: ".$rsdetail["no_rkm_medis"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Nama Pasien</td>
                                            <td width='70%'>: ".htmlspecialchars($rsdetail["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Dokter Perujuk</td>
                                            <td width='70%'>: ".htmlspecialchars($rsdetail["nm_dokter"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Jenis Pemeriksaan</td>
                                            <td width='70%'>: ".htmlspecialchars($rsdetail["nm_perawatan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                    </table>
                                    <h7>Hasil Pemeriksaan :</h7>
                                    <div class='table-responsive'>
                                    <table width='100%' align='center' class='table table-bordered table-striped table-hover dataTable'>
                                        <thead>
                                            <tr>
                                                <th width='35%'><center>Pemeriksaan</center></th>
                                                <th width='20%'><center>Hasil</center></th>
                                                <th width='10%'><center>Satuan</center></th>
                                                <th width='20%'><center>Nilai Rujukan</center></th>
                                                <th width='15%'><center>Keterangan</center></th>
                                            </tr>
                                        </thead>
                                        <tbody>";
                                        $queryhasil = bukaquery(
                                            "SELECT template_laboratorium.Pemeriksaan,detail_periksa_lab.nilai,template_laboratorium.satuan,detail_periksa_lab.nilai_rujukan,detail_periksa_lab.keterangan FROM detail_periksa_lab ".
                                            "inner join template_laboratorium on detail_periksa_lab.id_template=template_laboratorium.id_template WHERE detail_periksa_lab.no_rawat='$norawat' AND detail_periksa_lab.tgl_periksa='$tglperiksa' AND detail_periksa_lab.jam='$jam' ".
                                            "ORDER BY detail_periksa_lab.kd_jenis_prw,template_laboratorium.urut"
                                        );
                                        while($rshasil = mysqli_fetch_array($queryhasil)){
                                            echo "<tr>
                                                    <td>".htmlspecialchars($rshasil["Pemeriksaan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td>".htmlspecialchars($rshasil["nilai"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td>".htmlspecialchars($rshasil["satuan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td>".htmlspecialchars($rshasil["nilai_rujukan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                    <td>".htmlspecialchars($rshasil["keterangan"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                                  </tr>";
                                        }
            echo "                      </tbody>
                                    </table>
                                    </div>
                                    <h7>Kesan dan Saran :</h7>
                                    <table width='100%' align='center' class='table table-hover dataTable'>
                                        <tr>
                                            <td width='100%'>
                                                Kesan
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <textarea name=\"kesan\" class=\"form-control\" rows=\"5\" maxlength=\"700\" placeholder=\"Ketik kesan (Maksimal 700 karakter)\">".(isset($_POST["kesan"])?htmlspecialchars($_POST["kesan"],ENT_QUOTES|ENT_SUBSTITUTE):"")."</textarea>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td width='100%'>
                                                Saran
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <textarea name=\"saran\" class=\"form-control\" rows=\"5\" maxlength=\"700\" placeholder=\"Ketik saran (Maksimal 700 karakter)\">".(isset($_POST["saran"])?htmlspecialchars($_POST["saran"],ENT_QUOTES|ENT_SUBSTITUTE):"")."</textarea>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                    </table>
                                    <center><button class='btn btn-success waves-effect' type='submit' name='BtnSimpan'>Simpan</button>&nbsp;&nbsp;<button class='btn btn-warning waves-effect' type='reset' name='BtnReset'>Reset</button>&nbsp;&nbsp;<a href='index.php?act=KesanSaranLab' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </form>
                            </div>
                        </div>
                    </div>
                  </div>";
        }else{
            JSRedirect("index.php?act=KesanSaranLab");
        }
    }else{
        echo "<div class='block-header'>
                    <h2><center>KESAN DAN SARAN LAB</center></h2>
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
        JSRedirect2("index.php?act=KesanSaranLab",4);
    }
?>
