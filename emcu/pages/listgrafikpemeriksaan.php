<?php
    if (strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")) {
        exit(header("Location:../index.php"));
    }

    $sekarang    = date("Y-m-d");
    $thnsekarang = substr($sekarang, 0, 4);
    $blnsekarang = substr($sekarang, 5, 2);
    $tglsekarang = substr($sekarang, 8, 2);
    $thncarimcu  = $thnsekarang;
    $blncarimcu  = $blnsekarang;
    $tglcarimcu  = $tglsekarang;
    $thncarimcu2 = $thnsekarang;
    $blncarimcu2 = $blnsekarang;
    $tglcarimcu2 = $tglsekarang;

    $perusahaan = validTeks4(encrypt_decrypt($_SESSION["ses_emcu"], "d"), 20);

    if (isset($_POST["BtnCari"])) {
        $thncarimcu  = validTeks(trim(isset($_POST['tgl_cari_mcu'])) ? substr($_POST['tgl_cari_mcu'], 6, 4) : $thnsekarang);
        $blncarimcu  = validTeks(trim(isset($_POST['tgl_cari_mcu'])) ? substr($_POST['tgl_cari_mcu'], 3, 2) : $blnsekarang);
        $tglcarimcu  = validTeks(trim(isset($_POST['tgl_cari_mcu'])) ? substr($_POST['tgl_cari_mcu'], 0, 2) : $tglsekarang);
        $thncarimcu2 = validTeks(trim(isset($_POST['tgl_cari_mcu2'])) ? substr($_POST['tgl_cari_mcu2'], 6, 4) : $thnsekarang);
        $blncarimcu2 = validTeks(trim(isset($_POST['tgl_cari_mcu2'])) ? substr($_POST['tgl_cari_mcu2'], 3, 2) : $blnsekarang);
        $tglcarimcu2 = validTeks(trim(isset($_POST['tgl_cari_mcu2'])) ? substr($_POST['tgl_cari_mcu2'], 0, 2) : $tglsekarang);
    }

    $grafikmcu  = array();
    $kolommcu   = array('kasifikasi_bmi','risiko_lingkar_pinggang','submandibula','axilla','supraklavikula','leher','inguinal','oedema','sinus_frontalis','sinus_maxilaris','palpebra','sklera','cornea','buta_warna','konjungtiva','lensa','pupil','menggunakan_kacamata','luas_lapang_pandang','lubang_telinga','daun_telinga','selaput_pendengaran','proc_mastoideus','septum_nasi','lubang_hidung','sinus','bibir','gusi','gigi','caries','lidah','faring','tonsil','kelenjar_limfe','kelenjar_gondok','gerakan_dada','vocal_femitus','perkusi_dada','bunyi_napas','bunyi_tambahan','ictus_cordis','bunyi_jantung','batas','mamae','inspeksi','palpasi','hepar','perkusi_abdomen','auskultasi','limpa','costovertebral','scoliosis','kondisi_kulit','ekstrimitas_atas','ekstrimitas_bawah','area_genitalia','anus_perianal');
    $sqlgrafik  = "";
    foreach ($kolommcu as $kolom) {
        $sqlgrafik .= ($sqlgrafik==""?"":",")."penilaian_mcu.".$kolom.",penilaian_mcu.".$kolom."+0";
    }
    $jumlahmcu   = array();
    $koneksi     = bukakoneksi();
    $querygrafik = mysqli_query($koneksi,"select ".$sqlgrafik." FROM reg_periksa INNER JOIN penilaian_mcu ON reg_periksa.no_rawat=penilaian_mcu.no_rawat INNER JOIN booking_mcu_perusahaan_berhasil_registrasi ON reg_periksa.no_rawat=booking_mcu_perusahaan_berhasil_registrasi.no_rawat INNER JOIN booking_mcu_perusahaan ON booking_mcu_perusahaan_berhasil_registrasi.no_mcu=booking_mcu_perusahaan.no_mcu WHERE booking_mcu_perusahaan.kode_perusahaan='$perusahaan' AND booking_mcu_perusahaan.tanggal_mcu between '$thncarimcu-$blncarimcu-$tglcarimcu' AND '$thncarimcu2-$blncarimcu2-$tglcarimcu2'",MYSQLI_USE_RESULT);
    while ($rowgrafik = mysqli_fetch_row($querygrafik)) {
        foreach ($kolommcu as $urut => $kolom) {
            $urutnilai = ($rowgrafik[$urut*2+1]===null?-1:(int)$rowgrafik[$urut*2+1]);
            if (!isset($jumlahmcu[$urut][$urutnilai])) {
                $jumlahmcu[$urut][$urutnilai] = array($rowgrafik[$urut*2],0);
            }
            if ($rowgrafik[$urut*2]!==null) {
                $jumlahmcu[$urut][$urutnilai][1]++;
            }
        }
    }
    mysqli_free_result($querygrafik);
    mysqli_close($koneksi);
    foreach ($kolommcu as $urut => $kolom) {
        if (isset($jumlahmcu[$urut])) {
            ksort($jumlahmcu[$urut]);
            foreach ($jumlahmcu[$urut] as $nilaimcu) {
                $grafikmcu[$kolom][] = array($kolom => $nilaimcu[0], "jumlah" => $nilaimcu[1]);
            }
        }
    }
?>
<link href="plugins/bootstrap-datepicker/css/bootstrap-datepicker.min.css" rel="stylesheet" />
<div class="block-header">
    <h2><center><b>GRAFIK PEMERIKSAAN MCU</b></center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <form id="form_validation" action="" method="POST" autocomplete="off">
                    <div class="row clearfix">
                        <div class="col-md-6">
                            <label for="tgl_cari_mcu">Tanggal MCU</label>
                            <div class="form-group">
                                <div class="form-line">
                                    <input type="text" data-provide="datepicker" data-date-format="dd-mm-yyyy" pattern="(0[1-9]|1[0-9]|2[0-9]|3[01])-(0[1-9]|1[012])-[0-9]{4}" title=" DD-MM-YYYY" placeholder="DD-MM-YYYY" name="tgl_cari_mcu" class="datepicker form-control" required autocomplete="off" value="<?=$tglcarimcu."-".$blncarimcu."-".$thncarimcu;?>"/>
                                </div>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label for="tgl_cari_mcu2">Sampai Dengan</label>
                            <div class="form-group">
                                <div class="form-line">
                                    <input type="text" data-provide="datepicker" data-date-format="dd-mm-yyyy" pattern="(0[1-9]|1[0-9]|2[0-9]|3[01])-(0[1-9]|1[012])-[0-9]{4}" title=" DD-MM-YYYY" placeholder="DD-MM-YYYY" name="tgl_cari_mcu2" class="datepicker form-control" required autocomplete="off" value="<?=$tglcarimcu2."-".$blncarimcu2."-".$thncarimcu2;?>"/>
                                </div>
                            </div>
                        </div>
                    </div>

                    <center>
                        <button class="btn btn-danger waves-effect" type="submit" name="BtnCari">Tampilkan Grafik</button>
                    </center>
                </form>
                <br>
                <div class="row clearfix">
                    <div class="col-md-6">
                        <?php
                            $dataBMI = [];
                            foreach ((isset($grafikmcu["kasifikasi_bmi"])?$grafikmcu["kasifikasi_bmi"]:array()) as $row) {
                                $dataBMI[] = [
                                    'label' => $row['kasifikasi_bmi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Klasifikasi BMI</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_bmi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-md-6">
                        <?php
                            $dataPinggang = [];
                            foreach ((isset($grafikmcu["risiko_lingkar_pinggang"])?$grafikmcu["risiko_lingkar_pinggang"]:array()) as $row) {
                                $dataPinggang[] = [
                                    'label' => $row['risiko_lingkar_pinggang']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Risiko Lingkar Perut</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_pinggang" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSubmandibula = [];
                            foreach ((isset($grafikmcu["submandibula"])?$grafikmcu["submandibula"]:array()) as $row) {
                                $dataSubmandibula[] = [
                                    'label' => $row['submandibula']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Submandibula Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_submandibula" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataAxilla = [];
                            foreach ((isset($grafikmcu["axilla"])?$grafikmcu["axilla"]:array()) as $row) {
                                $dataAxilla[] = [
                                    'label' => $row['axilla']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Axilla Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_axilla" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSupraklavikula = [];
                            foreach ((isset($grafikmcu["supraklavikula"])?$grafikmcu["supraklavikula"]:array()) as $row) {
                                $dataSupraklavikula[] = [
                                    'label' => $row['supraklavikula']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Supraklavikula Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_supraklavikula" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLeher = [];
                            foreach ((isset($grafikmcu["leher"])?$grafikmcu["leher"]:array()) as $row) {
                                $dataLeher[] = [
                                    'label' => $row['leher']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Leher Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_leher" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataInguinal = [];
                            foreach ((isset($grafikmcu["inguinal"])?$grafikmcu["inguinal"]:array()) as $row) {
                                $dataInguinal[] = [
                                    'label' => $row['inguinal']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Inguinal Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_inguinal" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataOedema = [];
                            foreach ((isset($grafikmcu["oedema"])?$grafikmcu["oedema"]:array()) as $row) {
                                $dataOedema[] = [
                                    'label' => $row['oedema']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Oedema Muka</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_oedema" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSinusFrontalis = [];
                            foreach ((isset($grafikmcu["sinus_frontalis"])?$grafikmcu["sinus_frontalis"]:array()) as $row) {
                                $dataSinusFrontalis[] = [
                                    'label' => $row['sinus_frontalis']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Nyeri Tekan Sinus Frontalis Muka</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_sinus_frontalis" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSinusMaxilaris = [];
                            foreach ((isset($grafikmcu["sinus_maxilaris"])?$grafikmcu["sinus_maxilaris"]:array()) as $row) {
                                $dataSinusMaxilaris[] = [
                                    'label' => $row['sinus_maxilaris']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Nyeri Tekanan Sinus Maxilaris Muka</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_sinus_maxilaris" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataPalpebra = [];
                            foreach ((isset($grafikmcu["palpebra"])?$grafikmcu["palpebra"]:array()) as $row) {
                                $dataPalpebra[] = [
                                    'label' => $row['palpebra']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Palpebra Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_palpebra" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSklera = [];
                            foreach ((isset($grafikmcu["sklera"])?$grafikmcu["sklera"]:array()) as $row) {
                                $dataSklera[] = [
                                    'label' => $row['sklera']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Sklera Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_sklera" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataCornea = [];
                            foreach ((isset($grafikmcu["cornea"])?$grafikmcu["cornea"]:array()) as $row) {
                                $dataCornea[] = [
                                    'label' => $row['cornea']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Cornea Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_cornea" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataButaWarna = [];
                            foreach ((isset($grafikmcu["buta_warna"])?$grafikmcu["buta_warna"]:array()) as $row) {
                                $dataButaWarna[] = [
                                    'label' => $row['buta_warna']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Buta Warna Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_buta_warna" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataKonjungtiva = [];
                            foreach ((isset($grafikmcu["konjungtiva"])?$grafikmcu["konjungtiva"]:array()) as $row) {
                                $dataKonjungtiva[] = [
                                    'label' => $row['konjungtiva']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Konjungtiva Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_konjungtiva" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLensa = [];
                            foreach ((isset($grafikmcu["lensa"])?$grafikmcu["lensa"]:array()) as $row) {
                                $dataLensa[] = [
                                    'label' => $row['lensa']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Lensa Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_lensa" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataPupil = [];
                            foreach ((isset($grafikmcu["pupil"])?$grafikmcu["pupil"]:array()) as $row) {
                                $dataPupil[] = [
                                    'label' => $row['pupil']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Pupil Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_pupil" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataMenggunakanKacamata = [];
                            foreach ((isset($grafikmcu["menggunakan_kacamata"])?$grafikmcu["menggunakan_kacamata"]:array()) as $row) {
                                $dataMenggunakanKacamata[] = [
                                    'label' => $row['menggunakan_kacamata']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Menggunakan Kacamata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_menggunakan_kacamata" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLuasLapangPandang = [];
                            foreach ((isset($grafikmcu["luas_lapang_pandang"])?$grafikmcu["luas_lapang_pandang"]:array()) as $row) {
                                $dataLuasLapangPandang[] = [
                                    'label' => $row['luas_lapang_pandang']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Luas Lapang Pandang Mata</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_luas_lapang_pandang" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLubangTelinga = [];
                            foreach ((isset($grafikmcu["lubang_telinga"])?$grafikmcu["lubang_telinga"]:array()) as $row) {
                                $dataLubangTelinga[] = [
                                    'label' => $row['lubang_telinga']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Lubang Telinga</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_lubang_telinga" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataDaunTelinga = [];
                            foreach ((isset($grafikmcu["daun_telinga"])?$grafikmcu["daun_telinga"]:array()) as $row) {
                                $dataDaunTelinga[] = [
                                    'label' => $row['daun_telinga']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Daun Telinga</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_daun_telinga" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSelaputPendengaran = [];
                            foreach ((isset($grafikmcu["selaput_pendengaran"])?$grafikmcu["selaput_pendengaran"]:array()) as $row) {
                                $dataSelaputPendengaran[] = [
                                    'label' => $row['selaput_pendengaran']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Selaput Dengar Telinga</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_selaput_pendengaran" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataProcMastoideus = [];
                            foreach ((isset($grafikmcu["proc_mastoideus"])?$grafikmcu["proc_mastoideus"]:array()) as $row) {
                                $dataProcMastoideus[] = [
                                    'label' => $row['proc_mastoideus']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Proc. Mastoideus Telinga</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_proc_mastoideus" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSeptumNasi = [];
                            foreach ((isset($grafikmcu["septum_nasi"])?$grafikmcu["septum_nasi"]:array()) as $row) {
                                $dataSeptumNasi[] = [
                                    'label' => $row['septum_nasi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Septum Nasi Hidung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_septum_nasi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLubangHidung = [];
                            foreach ((isset($grafikmcu["lubang_hidung"])?$grafikmcu["lubang_hidung"]:array()) as $row) {
                                $dataLubangHidung[] = [
                                    'label' => $row['lubang_hidung']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Lubang Hidung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_lubang_hidung" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataSinusHidung = [];
                            foreach ((isset($grafikmcu["sinus"])?$grafikmcu["sinus"]:array()) as $row) {
                                $dataSinusHidung[] = [
                                    'label' => $row['sinus']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Sinus Hidung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_sinus" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataBibir = [];
                            foreach ((isset($grafikmcu["bibir"])?$grafikmcu["bibir"]:array()) as $row) {
                                $dataBibir[] = [
                                    'label' => $row['bibir']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Bibir</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_bibir" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataGusi = [];
                            foreach ((isset($grafikmcu["gusi"])?$grafikmcu["gusi"]:array()) as $row) {
                                $dataGusi[] = [
                                    'label' => $row['gusi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Gusi</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_gusi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataGigi = [];
                            foreach ((isset($grafikmcu["gigi"])?$grafikmcu["gigi"]:array()) as $row) {
                                $dataGigi[] = [
                                    'label' => $row['gigi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Gigi</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_gigi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataCaries = [];
                            foreach ((isset($grafikmcu["caries"])?$grafikmcu["caries"]:array()) as $row) {
                                $dataCaries[] = [
                                    'label' => $row['caries']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Caries</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_caries" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLidah = [];
                            foreach ((isset($grafikmcu["lidah"])?$grafikmcu["lidah"]:array()) as $row) {
                                $dataLidah[] = [
                                    'label' => $row['lidah']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Lidah</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_lidah" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataFaring = [];
                            foreach ((isset($grafikmcu["faring"])?$grafikmcu["faring"]:array()) as $row) {
                                $dataFaring[] = [
                                    'label' => $row['faring']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Faring Mulut</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_faring" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataTonsil = [];
                            foreach ((isset($grafikmcu["tonsil"])?$grafikmcu["tonsil"]:array()) as $row) {
                                $dataTonsil[] = [
                                    'label' => $row['tonsil']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Tonsil Mulut</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_tonsil" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataKelenjarLimfe = [];
                            foreach ((isset($grafikmcu["kelenjar_limfe"])?$grafikmcu["kelenjar_limfe"]:array()) as $row) {
                                $dataKelenjarLimfe[] = [
                                    'label' => $row['kelenjar_limfe']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Kelenjar Limfe</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_kelenjar_limfe" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataKelenjarGondok = [];
                            foreach ((isset($grafikmcu["kelenjar_gondok"])?$grafikmcu["kelenjar_gondok"]:array()) as $row) {
                                $dataKelenjarGondok[] = [
                                    'label' => $row['kelenjar_gondok']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Kelenjar Gondok</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_kelenjar_gondok" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataGerakanDada = [];
                            foreach ((isset($grafikmcu["gerakan_dada"])?$grafikmcu["gerakan_dada"]:array()) as $row) {
                                $dataGerakanDada[] = [
                                    'label' => $row['gerakan_dada']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Gerakan Dada Paru-paru</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_gerakan_dada" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataVocalFemitus = [];
                            foreach ((isset($grafikmcu["vocal_femitus"])?$grafikmcu["vocal_femitus"]:array()) as $row) {
                                $dataVocalFemitus[] = [
                                    'label' => $row['vocal_femitus']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Vocal Fremitus Paru-paru</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_vocal_femitus" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataPerkusiDada = [];
                            foreach ((isset($grafikmcu["perkusi_dada"])?$grafikmcu["perkusi_dada"]:array()) as $row) {
                                $dataPerkusiDada[] = [
                                    'label' => $row['perkusi_dada']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Perkusi Paru-paru</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_perkusi_dada" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataBunyiNapas = [];
                            foreach ((isset($grafikmcu["bunyi_napas"])?$grafikmcu["bunyi_napas"]:array()) as $row) {
                                $dataBunyiNapas[] = [
                                    'label' => $row['bunyi_napas']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Bunyi Napas Paru-paru</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_bunyi_napas" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataBunyiTambahan = [];
                            foreach ((isset($grafikmcu["bunyi_tambahan"])?$grafikmcu["bunyi_tambahan"]:array()) as $row) {
                                $dataBunyiTambahan[] = [
                                    'label' => $row['bunyi_tambahan']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Bunyi Tambahan Paru-paru</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_bunyi_tambahan" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataIctusCordis = [];
                            foreach ((isset($grafikmcu["ictus_cordis"])?$grafikmcu["ictus_cordis"]:array()) as $row) {
                                $dataIctusCordis[] = [
                                    'label' => $row['ictus_cordis']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Ictus Cordis Jantung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_ictus_cordis" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataBunyiJantung = [];
                            foreach ((isset($grafikmcu["bunyi_jantung"])?$grafikmcu["bunyi_jantung"]:array()) as $row) {
                                $dataBunyiJantung[] = [
                                    'label' => $row['bunyi_jantung']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Bunyi Jantung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_bunyi_jantung" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataBatasJantung = [];
                            foreach ((isset($grafikmcu["batas"])?$grafikmcu["batas"]:array()) as $row) {
                                $dataBatasJantung[] = [
                                    'label' => $row['batas']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Batas Jantung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_batas" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataMamae = [];
                            foreach ((isset($grafikmcu["mamae"])?$grafikmcu["mamae"]:array()) as $row) {
                                $dataMamae[] = [
                                    'label' => $row['mamae']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Mamae</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_mamae" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataInspeksi = [];
                            foreach ((isset($grafikmcu["inspeksi"])?$grafikmcu["inspeksi"]:array()) as $row) {
                                $dataInspeksi[] = [
                                    'label' => $row['inspeksi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Inspeksi Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_inspeksi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataPalpasi = [];
                            foreach ((isset($grafikmcu["palpasi"])?$grafikmcu["palpasi"]:array()) as $row) {
                                $dataPalpasi[] = [
                                    'label' => $row['palpasi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Palpasi Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_palpasi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataHepar = [];
                            foreach ((isset($grafikmcu["hepar"])?$grafikmcu["hepar"]:array()) as $row) {
                                $dataHepar[] = [
                                    'label' => $row['hepar']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Hepar Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_hepar" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataPerkusiAbdomen = [];
                            foreach ((isset($grafikmcu["perkusi_abdomen"])?$grafikmcu["perkusi_abdomen"]:array()) as $row) {
                                $dataPerkusiAbdomen[] = [
                                    'label' => $row['perkusi_abdomen']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Perkusi Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_perkusi_abdomen" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataAuskultasi = [];
                            foreach ((isset($grafikmcu["auskultasi"])?$grafikmcu["auskultasi"]:array()) as $row) {
                                $dataAuskultasi[] = [
                                    'label' => $row['auskultasi']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Auskultasi Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_auskultasi" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataLimpa = [];
                            foreach ((isset($grafikmcu["limpa"])?$grafikmcu["limpa"]:array()) as $row) {
                                $dataLimpa[] = [
                                    'label' => $row['limpa']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Limpa Abdomen</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_limpa" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataCostovertebral = [];
                            foreach ((isset($grafikmcu["costovertebral"])?$grafikmcu["costovertebral"]:array()) as $row) {
                                $dataCostovertebral[] = [
                                    'label' => $row['costovertebral']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Nyeri Ketok CVA Punggung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_costovertebral" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataScoliosis = [];
                            foreach ((isset($grafikmcu["scoliosis"])?$grafikmcu["scoliosis"]:array()) as $row) {
                                $dataScoliosis[] = [
                                    'label' => $row['scoliosis']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Scoliosis Punggung</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_scoliosis" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataKondisiKulit = [];
                            foreach ((isset($grafikmcu["kondisi_kulit"])?$grafikmcu["kondisi_kulit"]:array()) as $row) {
                                $dataKondisiKulit[] = [
                                    'label' => $row['kondisi_kulit']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Kondisi Kulit</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_kondisi_kulit" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataEkstrimitasAtas = [];
                            foreach ((isset($grafikmcu["ekstrimitas_atas"])?$grafikmcu["ekstrimitas_atas"]:array()) as $row) {
                                $dataEkstrimitasAtas[] = [
                                    'label' => $row['ekstrimitas_atas']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Ekstremitas Atas</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_ekstrimitas_atas" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataEkstrimitasBawah = [];
                            foreach ((isset($grafikmcu["ekstrimitas_bawah"])?$grafikmcu["ekstrimitas_bawah"]:array()) as $row) {
                                $dataEkstrimitasBawah[] = [
                                    'label' => $row['ekstrimitas_bawah']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Ekstremitas Bawah</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_ekstrimitas_bawah" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataAreaGenitalia = [];
                            foreach ((isset($grafikmcu["area_genitalia"])?$grafikmcu["area_genitalia"]:array()) as $row) {
                                $dataAreaGenitalia[] = [
                                    'label' => $row['area_genitalia']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Area Genitalia</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_area_genitalia" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <?php
                            $dataAnusPerianal = [];
                            foreach ((isset($grafikmcu["anus_perianal"])?$grafikmcu["anus_perianal"]:array()) as $row) {
                                $dataAnusPerianal[] = [
                                    'label' => $row['anus_perianal']." (".$row['jumlah'].")",
                                    'data'  => (int)$row['jumlah']
                                ];
                            }
                        ?>
                        <div class="container-fluid">
                            <div class="card">
                                <div class="header bg-white">
                                    <div class="text-center">Anus & Perianal</div>
                                </div>
                                <div class="body">
                                    <div id="pie_chart_anus_perianal" class="flot-chart" style="height: 400px;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                </div>  
            </div>
        </div>
    </div>
</div>

<!-- JS -->
<script src="plugins/jquery/jquery.min.js"></script>
<script src="plugins/bootstrap-datepicker/js/bootstrap-datepicker.min.js"></script>

<script>
$(function() {
    var dataBMI = <?= json_encode($dataBMI) ?>;
    if (dataBMI.length > 0) {
        $.plot("#pie_chart_bmi", dataBMI, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_bmi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPinggang = <?= json_encode($dataPinggang) ?>;
    if (dataPinggang.length > 0) {
        $.plot("#pie_chart_pinggang", dataPinggang, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_pinggang").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSubmandibula = <?= json_encode($dataSubmandibula) ?>;
    if (dataSubmandibula.length > 0) {
        $.plot("#pie_chart_submandibula", dataSubmandibula, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_submandibula").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataAxilla = <?= json_encode($dataAxilla) ?>;
    if (dataAxilla.length > 0) {
        $.plot("#pie_chart_axilla", dataAxilla, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_axilla").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSupraklavikula = <?= json_encode($dataSupraklavikula) ?>;
    if (dataSupraklavikula.length > 0) {
        $.plot("#pie_chart_supraklavikula", dataSupraklavikula, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_supraklavikula").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLeher = <?= json_encode($dataLeher) ?>;
    if (dataLeher.length > 0) {
        $.plot("#pie_chart_leher", dataLeher, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_leher").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataInguinal = <?= json_encode($dataInguinal) ?>;
    if (dataInguinal.length > 0) {
        $.plot("#pie_chart_inguinal", dataInguinal, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_inguinal").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataOedema = <?= json_encode($dataOedema) ?>;
    if (dataOedema.length > 0) {
        $.plot("#pie_chart_oedema", dataOedema, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_oedema").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSinusFrontalis = <?= json_encode($dataSinusFrontalis) ?>;
    if (dataSinusFrontalis.length > 0) {
        $.plot("#pie_chart_sinus_frontalis", dataSinusFrontalis, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_sinus_frontalis").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSinusMaxilaris = <?= json_encode($dataSinusMaxilaris) ?>;
    if (dataSinusMaxilaris.length > 0) {
        $.plot("#pie_chart_sinus_maxilaris", dataSinusMaxilaris, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_sinus_maxilaris").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPalpebra = <?= json_encode($dataPalpebra) ?>;
    if (dataPalpebra.length > 0) {
        $.plot("#pie_chart_palpebra", dataPalpebra, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_palpebra").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSklera = <?= json_encode($dataSklera) ?>;
    if (dataSklera.length > 0) {
        $.plot("#pie_chart_sklera", dataSklera, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_sklera").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataCornea = <?= json_encode($dataCornea) ?>;
    if (dataCornea.length > 0) {
        $.plot("#pie_chart_cornea", dataCornea, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_cornea").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataButaWarna = <?= json_encode($dataButaWarna) ?>;
    if (dataButaWarna.length > 0) {
        $.plot("#pie_chart_buta_warna", dataButaWarna, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_buta_warna").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataKonjungtiva = <?= json_encode($dataKonjungtiva) ?>;
    if (dataKonjungtiva.length > 0) {
        $.plot("#pie_chart_konjungtiva", dataKonjungtiva, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_konjungtiva").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLensa = <?= json_encode($dataLensa) ?>;
    if (dataLensa.length > 0) {
        $.plot("#pie_chart_lensa", dataLensa, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_lensa").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPupil = <?= json_encode($dataPupil) ?>;
    if (dataPupil.length > 0) {
        $.plot("#pie_chart_pupil", dataPupil, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_pupil").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataMenggunakanKacamata = <?= json_encode($dataMenggunakanKacamata) ?>;
    if (dataMenggunakanKacamata.length > 0) {
        $.plot("#pie_chart_menggunakan_kacamata", dataMenggunakanKacamata, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_menggunakan_kacamata").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLuasLapangPandang = <?= json_encode($dataLuasLapangPandang) ?>;
    if (dataLuasLapangPandang.length > 0) {
        $.plot("#pie_chart_luas_lapang_pandang", dataLuasLapangPandang, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_luas_lapang_pandang").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLubangTelinga = <?= json_encode($dataLubangTelinga) ?>;
    if (dataLubangTelinga.length > 0) {
        $.plot("#pie_chart_lubang_telinga", dataLubangTelinga, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_lubang_telinga").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataDaunTelinga = <?= json_encode($dataDaunTelinga) ?>;
    if (dataDaunTelinga.length > 0) {
        $.plot("#pie_chart_daun_telinga", dataDaunTelinga, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_daun_telinga").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSelaputPendengaran = <?= json_encode($dataSelaputPendengaran) ?>;
    if (dataSelaputPendengaran.length > 0) {
        $.plot("#pie_chart_selaput_pendengaran", dataSelaputPendengaran, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_selaput_pendengaran").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataProcMastoideus = <?= json_encode($dataProcMastoideus) ?>;
    if (dataProcMastoideus.length > 0) {
        $.plot("#pie_chart_proc_mastoideus", dataProcMastoideus, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_proc_mastoideus").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSeptumNasi = <?= json_encode($dataSeptumNasi) ?>;
    if (dataSeptumNasi.length > 0) {
        $.plot("#pie_chart_septum_nasi", dataSeptumNasi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_septum_nasi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLubangHidung = <?= json_encode($dataLubangHidung) ?>;
    if (dataLubangHidung.length > 0) {
        $.plot("#pie_chart_lubang_hidung", dataLubangHidung, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_lubang_hidung").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataSinusHidung = <?= json_encode($dataSinusHidung) ?>;
    if (dataSinusHidung.length > 0) {
        $.plot("#pie_chart_sinus", dataSinusHidung, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_sinus").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataBibir = <?= json_encode($dataBibir) ?>;
    if (dataBibir.length > 0) {
        $.plot("#pie_chart_bibir", dataBibir, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_bibir").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataGusi = <?= json_encode($dataGusi) ?>;
    if (dataGusi.length > 0) {
        $.plot("#pie_chart_gusi", dataGusi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_gusi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataGigi = <?= json_encode($dataGigi) ?>;
    if (dataGigi.length > 0) {
        $.plot("#pie_chart_gigi", dataGigi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_gigi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataCaries = <?= json_encode($dataCaries) ?>;
    if (dataCaries.length > 0) {
        $.plot("#pie_chart_caries", dataCaries, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_caries").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLidah = <?= json_encode($dataLidah) ?>;
    if (dataLidah.length > 0) {
        $.plot("#pie_chart_lidah", dataLidah, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_lidah").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataFaring = <?= json_encode($dataFaring) ?>;
    if (dataFaring.length > 0) {
        $.plot("#pie_chart_faring", dataFaring, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_faring").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataTonsil = <?= json_encode($dataTonsil) ?>;
    if (dataTonsil.length > 0) {
        $.plot("#pie_chart_tonsil", dataTonsil, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_tonsil").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataKelenjarLimfe = <?= json_encode($dataKelenjarLimfe) ?>;
    if (dataKelenjarLimfe.length > 0) {
        $.plot("#pie_chart_kelenjar_limfe", dataKelenjarLimfe, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_kelenjar_limfe").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataKelenjarGondok = <?= json_encode($dataKelenjarGondok) ?>;
    if (dataKelenjarGondok.length > 0) {
        $.plot("#pie_chart_kelenjar_gondok", dataKelenjarGondok, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_kelenjar_gondok").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataGerakanDada = <?= json_encode($dataGerakanDada) ?>;
    if (dataGerakanDada.length > 0) {
        $.plot("#pie_chart_gerakan_dada", dataGerakanDada, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_gerakan_dada").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataVocalFemitus = <?= json_encode($dataVocalFemitus) ?>;
    if (dataVocalFemitus.length > 0) {
        $.plot("#pie_chart_vocal_femitus", dataVocalFemitus, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_vocal_femitus").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPerkusiDada = <?= json_encode($dataPerkusiDada) ?>;
    if (dataPerkusiDada.length > 0) {
        $.plot("#pie_chart_perkusi_dada", dataPerkusiDada, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_perkusi_dada").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataBunyiNapas = <?= json_encode($dataBunyiNapas) ?>;
    if (dataBunyiNapas.length > 0) {
        $.plot("#pie_chart_bunyi_napas", dataBunyiNapas, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_bunyi_napas").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataBunyiTambahan = <?= json_encode($dataBunyiTambahan) ?>;
    if (dataBunyiTambahan.length > 0) {
        $.plot("#pie_chart_bunyi_tambahan", dataBunyiTambahan, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_bunyi_tambahan").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataIctusCordis = <?= json_encode($dataIctusCordis) ?>;
    if (dataIctusCordis.length > 0) {
        $.plot("#pie_chart_ictus_cordis", dataIctusCordis, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_ictus_cordis").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataBunyiJantung = <?= json_encode($dataBunyiJantung) ?>;
    if (dataBunyiJantung.length > 0) {
        $.plot("#pie_chart_bunyi_jantung", dataBunyiJantung, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_bunyi_jantung").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataBatasJantung = <?= json_encode($dataBatasJantung) ?>;
    if (dataBatasJantung.length > 0) {
        $.plot("#pie_chart_batas", dataBatasJantung, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_batas").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataMamae = <?= json_encode($dataMamae) ?>;
    if (dataMamae.length > 0) {
        $.plot("#pie_chart_mamae", dataMamae, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_mamae").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataInspeksi = <?= json_encode($dataInspeksi) ?>;
    if (dataInspeksi.length > 0) {
        $.plot("#pie_chart_inspeksi", dataInspeksi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_inspeksi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPalpasi = <?= json_encode($dataPalpasi) ?>;
    if (dataPalpasi.length > 0) {
        $.plot("#pie_chart_palpasi", dataPalpasi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_palpasi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataHepar = <?= json_encode($dataHepar) ?>;
    if (dataHepar.length > 0) {
        $.plot("#pie_chart_hepar", dataHepar, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_hepar").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataPerkusiAbdomen = <?= json_encode($dataPerkusiAbdomen) ?>;
    if (dataPerkusiAbdomen.length > 0) {
        $.plot("#pie_chart_perkusi_abdomen", dataPerkusiAbdomen, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_perkusi_abdomen").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataAuskultasi = <?= json_encode($dataAuskultasi) ?>;
    if (dataAuskultasi.length > 0) {
        $.plot("#pie_chart_auskultasi", dataAuskultasi, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_auskultasi").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataLimpa = <?= json_encode($dataLimpa) ?>;
    if (dataLimpa.length > 0) {
        $.plot("#pie_chart_limpa", dataLimpa, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_limpa").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataCostovertebral = <?= json_encode($dataCostovertebral) ?>;
    if (dataCostovertebral.length > 0) {
        $.plot("#pie_chart_costovertebral", dataCostovertebral, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_costovertebral").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataScoliosis = <?= json_encode($dataScoliosis) ?>;
    if (dataScoliosis.length > 0) {
        $.plot("#pie_chart_scoliosis", dataScoliosis, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_scoliosis").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataKondisiKulit = <?= json_encode($dataKondisiKulit) ?>;
    if (dataKondisiKulit.length > 0) {
        $.plot("#pie_chart_kondisi_kulit", dataKondisiKulit, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_kondisi_kulit").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataEkstrimitasAtas = <?= json_encode($dataEkstrimitasAtas) ?>;
    if (dataEkstrimitasAtas.length > 0) {
        $.plot("#pie_chart_ekstrimitas_atas", dataEkstrimitasAtas, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_ekstrimitas_atas").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataEkstrimitasBawah = <?= json_encode($dataEkstrimitasBawah) ?>;
    if (dataEkstrimitasBawah.length > 0) {
        $.plot("#pie_chart_ekstrimitas_bawah", dataEkstrimitasBawah, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_ekstrimitas_bawah").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataAreaGenitalia = <?= json_encode($dataAreaGenitalia) ?>;
    if (dataAreaGenitalia.length > 0) {
        $.plot("#pie_chart_area_genitalia", dataAreaGenitalia, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_area_genitalia").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
    
    var dataAnusPerianal = <?= json_encode($dataAnusPerianal) ?>;
    if (dataAnusPerianal.length > 0) {
        $.plot("#pie_chart_anus_perianal", dataAnusPerianal, {
            series: {
                pie: {
                    show: true,
                    radius: 1,
                    label: {
                        show: true,
                        radius: 0.75,
                        formatter: function(label, series) {
                            return '<div style="font-size:12px;text-align:center;padding:2px;color:white;">'
                                + label + '<br/>' + Math.round(series.percent) + '%</div>';
                        },
                        background: { opacity: 0.6 }
                    }
                }
            },
            legend: { show: true }
        });
    } else {
        $("#pie_chart_anus_perianal").html("<div class='text-center text-muted mt-5'>Kosong</div>");
    }
});
</script>
