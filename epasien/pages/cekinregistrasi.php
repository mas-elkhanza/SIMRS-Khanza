<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $normpasien = cleankar(encrypt_decrypt($_SESSION["ses_pasien"],"d"));
    
    $json       = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
    $json       = json_decode(encrypt_decrypt($json,"d"),true);
    if (isset($json["kd_dokter"])) {
        $kd_dokter  = validTeks($json["kd_dokter"]);
        $kd_poli    = validTeks($json["kd_poli"]);
        $tanggal    = validTeks($json["tanggal"]);
        $kd_pj      = validTeks($json["kd_pj"]);
        $status     = validTeks($json["status"]);
        $no_reg     = validTeks($json["no_reg"]);
        $sekarang   = date("Y-m-d");
        $interval   = getOne2("select (TO_DAYS('$tanggal')-TO_DAYS('$sekarang'))");
        $statusbooking = getOne("select booking_registrasi.status from booking_registrasi where booking_registrasi.no_rkm_medis='$normpasien' and booking_registrasi.tanggal_periksa='$tanggal'");
        if($statusbooking != "Belum"){
            echo "<div class='block-header'>
                        <h2><center>Gagal memproses booking</center></h2>
                  </div>
                  <div class='row clearfix'>
                     <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                        <div class='card'>
                            <div class='body'>
                                <center>Status booking Anda saat ini ".(empty($statusbooking)?"tidak ditemukan":$statusbooking).", tidak bisa dicekin/dibatalkan lagi</center><br/>
                                <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                            </div>
                        </div>
                     </div>
                  </div>";
            JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",5);
        }else if($status == "batal"){
            try{
                $update = Ubah2("booking_registrasi","status='Batal' where no_rkm_medis='$normpasien' and tanggal_periksa='$tanggal' and kd_dokter='$kd_dokter' and kd_poli='$kd_poli' and kd_pj='$kd_pj'");
            }catch(mysqli_sql_exception $e){
                $update = false;
            }
            if($update){
                echo "<div class='block-header'>
                            <h2><center>Pembatalan booking berhasil</center></h2>
                      </div>
                      <div class='row clearfix'>
                         <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body'>
                                    <center>Riwayat booking Anda akan tetap tercatat dan statusnya menjadi batal</center><br/>
                                    <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </div>
                            </div>
                         </div>
                      </div>";
                JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",7);
            }else{
                echo "<div class='block-header'>
                            <h2><center>Pembatalan booking gagal</center></h2>
                      </div>
                      <div class='row clearfix'>
                         <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body'>
                                    <center>Terjadi kesalahan, silahkan kontak admin</center><br/>
                                    <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </div>
                            </div>
                         </div>
                      </div>";
                JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",4);
            }
        }else{
            if($interval<0){
                echo "<div class='block-header'>
                            <h2><center>Gagal melakukan cekin</center></h2>
                      </div>
                      <div class='row clearfix'>
                         <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body'>
                                    <center>Booking Anda sudah kadaluarsa</center><br/>
                                    <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </div>
                            </div>
                         </div>
                      </div>";
                JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",5);
            }else if($interval>1){
                echo "<div class='block-header'>
                            <h2><center>Gagal melakukan cekin</center></h2>
                      </div>
                      <div class='row clearfix'>
                         <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body'>
                                    <center>Cekin hanya bisa dilakukan 24 jam sebelum pemeriksaan</center><br/>
                                    <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                </div>
                            </div>
                         </div>
                      </div>";
                JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",7);
            }else{
                Ubah2("pasien","umur=CONCAT(CONCAT(CONCAT(TIMESTAMPDIFF(YEAR, tgl_lahir, CURDATE()), ' Th '),CONCAT(TIMESTAMPDIFF(MONTH, tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, tgl_lahir, CURDATE()) div 12) * 12), ' Bl ')),CONCAT(TIMESTAMPDIFF(DAY, DATE_ADD(DATE_ADD(tgl_lahir,INTERVAL TIMESTAMPDIFF(YEAR, tgl_lahir, CURDATE()) YEAR), INTERVAL TIMESTAMPDIFF(MONTH, tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, tgl_lahir, CURDATE()) div 12) * 12) MONTH), CURDATE()), ' Hr')) where no_rkm_medis='$normpasien'");
                $statuspoli  = getOne2("select if(exists(select 1 from reg_periksa where reg_periksa.no_rkm_medis='$normpasien' and reg_periksa.kd_poli='$kd_poli'),'Lama','Baru')");
                $max         = getOne2("select ifnull(MAX(CONVERT(RIGHT(reg_periksa.no_rawat,6),signed)),0)+1 from reg_periksa where reg_periksa.tgl_registrasi='$tanggal'");
                $no_rawat    = str_replace("-","/",$tanggal."/").sprintf("%06s", $max);
                $sttsumur    = "Th";
                $umur        = 0;
                $querypasien = bukaquery2("select pasien.namakeluarga,pasien.alamatpj,pasien.kelurahanpj,pasien.kecamatanpj,pasien.kabupatenpj,pasien.propinsipj,pasien.keluarga,TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) as tahun,(TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) div 12) * 12)) as bulan,
                                          TIMESTAMPDIFF(DAY, DATE_ADD(DATE_ADD(pasien.tgl_lahir,INTERVAL TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) YEAR), INTERVAL TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) div 12) * 12) MONTH), CURDATE()) as hari,pasien.tgl_daftar
                                          from pasien where pasien.no_rkm_medis='$normpasien'");
                if($rsquerypasien = mysqli_fetch_array($querypasien)) {
                    if($rsquerypasien["tahun"] > 0){
                        $umur       = $rsquerypasien["tahun"];
                        $sttsumur   = "Th";
                    }else if($rsquerypasien["tahun"] == 0){
                        if($rsquerypasien["bulan"] > 0){
                            $umur       = $rsquerypasien["bulan"];
                            $sttsumur   = "Bl";
                        }else if($rsquerypasien["bulan"] == 0){
                            $umur       = $rsquerypasien["hari"];
                            $sttsumur   = "Hr";
                        }
                    }
                    
                    $biayareg   = 0;
                    $sttsdaftar = "Lama";
                    if($rsquerypasien["tgl_daftar"]==$tanggal){
                        $biayareg   = getOne2("select poliklinik.registrasi from poliklinik where poliklinik.kd_poli='$kd_poli'");
                        $sttsdaftar = "Baru";
                    }else{
                        $biayareg   = getOne2("select poliklinik.registrasilama from poliklinik where poliklinik.kd_poli='$kd_poli'");
                    }

                    try{
                        $insert     = Tambah4("reg_periksa","'$no_reg','$no_rawat','$tanggal',current_time(),'$kd_dokter','$normpasien','$kd_poli','".$rsquerypasien["namakeluarga"]."','".$rsquerypasien["alamatpj"].", ".$rsquerypasien["kelurahanpj"].", ".$rsquerypasien["kecamatanpj"].", ".$rsquerypasien["kabupatenpj"].", ".$rsquerypasien["propinsipj"]."','".$rsquerypasien["keluarga"]."','".$biayareg."','Belum','".$sttsdaftar."','Ralan','$kd_pj','$umur','$sttsumur','Belum Bayar','$statuspoli'");
                    }catch(mysqli_sql_exception $e){
                        $insert = false;
                    }
                    if($insert){
                        Ubah3("skdp_bpjs","status='Sudah Periksa' where no_rkm_medis='$normpasien' and tanggal_datang='$tanggal'");
                        Ubah3("booking_registrasi","status='Terdaftar' where no_rkm_medis='$normpasien' and tanggal_periksa='$tanggal' and kd_dokter='$kd_dokter' and kd_poli='$kd_poli' and kd_pj='$kd_pj'");
                        
                        echo "<div class='block-header'>
                                    <h2><center>Proses cekin berhasil</center></h2>
                              </div>
                              <div class='row clearfix'>
                                 <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                    <div class='card'>
                                        <div class='body'>
                                            <center>Silahkan tunjukkan bukti registrasi/pendaftaran kepada petugas kami jika dibutuhkan</center><br/>
                                            <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                        </div>
                                    </div>
                                 </div>
                              </div>";
                        JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",7);
                    }else{
                        echo "<div class='block-header'>
                                    <h2><center>Proses cekin gagal</center></h2>
                              </div>
                              <div class='row clearfix'>
                                 <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                    <div class='card'>
                                        <div class='body'>
                                            <center>Terjadi kesalahan, silahkan kontak admin</center><br/>
                                            <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                        </div>
                                    </div>
                                 </div>
                              </div>";
                        JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",4); 
                    }
                }else{
                    echo "<div class='block-header'>
                                <h2><center>Gagal melakukan cekin</center></h2>
                          </div>
                          <div class='row clearfix'>
                             <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                                <div class='card'>
                                    <div class='body'>
                                        <center>Pasien tidak ditemukan</center><br/>
                                        <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                                    </div>
                                </div>
                             </div>
                          </div>";
                    JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",5);
                }   
            }
        }
    }else{
        echo "<div class='block-header'>
                        <h2><center>Gagal melakukan cekin</center></h2>
                  </div>
                  <div class='row clearfix'>
                     <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                        <div class='card'>
                            <div class='body'>
                                <center>Kami tidak menemukan data booking Anda</center><br/>
                                <center><a href='index.php?act=BookingRegistrasi&hal=Booking' class='btn btn-danger waves-effect'>Kembali</a></center>
                            </div>
                        </div>
                     </div>
                  </div>";
            JSRedirect2("index.php?act=BookingRegistrasi&hal=Booking",5);
    }
        
?>
