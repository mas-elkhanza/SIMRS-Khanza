<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    
    $iyem = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
    $iyem = json_decode(encrypt_decrypt($iyem,"d"),true); 
    if (isset($iyem["nopermintaan"])) {
        $nopermintaan    = validTeks3($iyem["nopermintaan"],20);
        $querypermintaan = bukaquery(
            "SELECT date_format(konsultasi_perawat.tanggal,'%d-%m-%Y %H:%i:%s') as tanggalkonsultasi,konsultasi_perawat.no_permintaan,reg_periksa.no_rkm_medis,pasien.nm_pasien,".
            "petugas.nama,konsultasi_perawat.situation,konsultasi_perawat.background,konsultasi_perawat.assessment,konsultasi_perawat.recomendation FROM konsultasi_perawat ".
            "inner join reg_periksa on konsultasi_perawat.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
            "inner join petugas on konsultasi_perawat.nip=petugas.nip WHERE konsultasi_perawat.no_permintaan='$nopermintaan'"
        );
        if($rsquerypermintaan = mysqli_fetch_array($querypermintaan)){
            $BtnSimpan = isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $respon         = rapikanTeks(isset($_POST["respon"])?$_POST["respon"]:"");
                $instruksi      = rapikanTeks(isset($_POST["instruksi"])?$_POST["instruksi"]:"");
                $rencana        = rapikanTeks(isset($_POST["rencana"])?$_POST["rencana"]:"");
                $tgl            = date("Y-m-d H:i:s");
                if ((!empty($nopermintaan))&&(!empty($respon))&&(!empty($instruksi))&&(!empty($rencana))&&(mb_strlen($respon,"UTF-8")<=80)&&(mb_strlen($instruksi,"UTF-8")<=500)&&(mb_strlen($rencana,"UTF-8")<=500)) {
                    try {
                        $konektor  = bukakoneksi();
                        mysqli_query($konektor,"SET SESSION sql_mode='STRICT_TRANS_TABLES'");
                        $respon    = mysqli_real_escape_string($konektor,$respon);
                        $instruksi = mysqli_real_escape_string($konektor,$instruksi);
                        $rencana   = mysqli_real_escape_string($konektor,$rencana);
                        Tambah3("jawaban_konsultasi_perawat","'$nopermintaan','$tgl','$respon','$instruksi','$rencana','',''");
                        exit(header("Location:index.php?act=KonsultasiPerawat"));
                    } catch(mysqli_sql_exception $e){
                        if($e->getCode()==1062){
                            echo "<div class='row clearfix'>
                                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                        <div class='card'>
                                            <div class='body bg-success'>
                                                <center><h4>Konsultasi ini sudah dijawab...!</h4></center>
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
                                                <center><h4>Gagal menyimpan jawaban...!</h4></center>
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
                                        <center><h4>Semua field wajib diisi, maksimal 80 karakter untuk respon, 500 karakter untuk instruksi dan rencana...!</h4></center>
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
                                <h2><center>JAWAB KONSULTASI PERAWAT</center></h2>
                            </div>
                            <div class='body'>
                                <form method='POST' onsubmit='return validasiIsi();' enctype=multipart/form-data>
                                    <h7>Data Konsultasi :</h7>
                                    <table width='100%' align='center' class='table table-hover js-basic-example dataTable'>
                                        <tr>
                                            <td width='30%'>No.Permintaan</td>
                                            <td width='75%'>: ".$rsquerypermintaan["no_permintaan"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Tanggal</td>
                                            <td width='75%'>: ".$rsquerypermintaan["tanggalkonsultasi"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>No.RM</td>
                                            <td width='75%'>: ".$rsquerypermintaan["no_rkm_medis"]."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Nama Pasien</td>
                                            <td width='75%'>: ".htmlspecialchars($rsquerypermintaan["nm_pasien"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Perawat Konsul</td>
                                            <td width='75%'>: ".htmlspecialchars($rsquerypermintaan["nama"]??"",ENT_QUOTES|ENT_SUBSTITUTE)."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Situation</td>
                                            <td width='75%'>: ".nl2br(htmlspecialchars($rsquerypermintaan["situation"]??"",ENT_QUOTES|ENT_SUBSTITUTE))."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Background</td>
                                            <td width='75%'>: ".nl2br(htmlspecialchars($rsquerypermintaan["background"]??"",ENT_QUOTES|ENT_SUBSTITUTE))."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Assessment</td>
                                            <td width='75%'>: ".nl2br(htmlspecialchars($rsquerypermintaan["assessment"]??"",ENT_QUOTES|ENT_SUBSTITUTE))."</td>
                                        </tr>
                                        <tr>
                                            <td width='30%'>Recomendation</td>
                                            <td width='75%'>: ".nl2br(htmlspecialchars($rsquerypermintaan["recomendation"]??"",ENT_QUOTES|ENT_SUBSTITUTE))."</td>
                                        </tr>
                                    </table>
                                    <h7>Jawaban Konsultasi :</h7>
                                    <table width='100%' align='center' class='table table-hover js-basic-example dataTable'>
                                        <tr>
                                            <td width='100%'>
                                                Respon
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <input name=\"respon\" type=\"text\" onkeydown=\"setDefault(this, document.getElementById('MsgIsi1'));\" id=\"TxtIsi1\" value=\"".(isset($_POST["respon"])?htmlspecialchars($_POST["respon"],ENT_QUOTES|ENT_SUBSTITUTE):"")."\" placeholder=\"Ketik respon (Maksimal 80 karakter)\" class=\"form-control\" size=\"60\" maxlength=\"80\" autocomplete=\"off\" required autofocus/>
                                                        <span id=\"MsgIsi1\" style=\"color:#CC0000; font-size:10px;\"></span>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td width='100%'>
                                                Instruksi
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <textarea name=\"instruksi\" oninput=\"setDefault(this, document.getElementById('MsgIsi2'));\" id=\"TxtIsi2\" class=\"form-control\" rows=\"5\" maxlength=\"500\" placeholder=\"Ketik instruksi (Maksimal 500 karakter)\" required>".(isset($_POST["instruksi"])?htmlspecialchars($_POST["instruksi"],ENT_QUOTES|ENT_SUBSTITUTE):"")."</textarea>
                                                        <span id=\"MsgIsi2\" style=\"color:#CC0000; font-size:10px;\"></span>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td width='100%'>
                                                Rencana
                                                <div class=\"form-group\">
                                                    <div class=\"form-line\">
                                                        <textarea name=\"rencana\" oninput=\"setDefault(this, document.getElementById('MsgIsi3'));\" id=\"TxtIsi3\" class=\"form-control\" rows=\"5\" maxlength=\"500\" placeholder=\"Ketik rencana (Maksimal 500 karakter)\" required>".(isset($_POST["rencana"])?htmlspecialchars($_POST["rencana"],ENT_QUOTES|ENT_SUBSTITUTE):"")."</textarea>
                                                        <span id=\"MsgIsi3\" style=\"color:#CC0000; font-size:10px;\"></span>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                    </table>
                                    <center><button class='btn btn-success waves-effect' type='submit' name='BtnSimpan'>Simpan</button>&nbsp;&nbsp;<button class='btn btn-warning waves-effect' type='reset' name='BtnReset'>Reset</button>&nbsp;&nbsp;<a href='index.php?act=KonsultasiPerawat' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </form>
                            </div>
                        </div>
                    </div>
                  </div>";
        }else{
            JSRedirect("index.php?act=KonsultasiPerawat");
        }
    }else{
        echo "<div class='block-header'>
                    <h2><center>JAWAB KONSULTASI PERAWAT</center></h2>
              </div>
              <div class='row clearfix'>
                 <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                    <div class='card'>
                        <div class='body'>
                            <center>Maaf permintaan tidak ditemukan</center>
                        </div>
                    </div>
                 </div>
              </div>";
        JSRedirect2("index.php?act=KonsultasiPerawat",4);
    }
?>