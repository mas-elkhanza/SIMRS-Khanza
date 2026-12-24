<?php
    /*
     * Port dari KhanzaHMSServiceMobileJKNFKTP (frmUtama.java), dijalankan satu kali per siklus.
     * Untuk pasien registrasi hari ini yang punya jadwal poli/dokter:
     *   - pasien bukan BPJS            : POST /antrean/add (sekali, sekali per no_rawat per hari, selama task 1 belum tercatat)
     *   - task 1 (mulai pelayanan poli): POST /antrean/panggil status 1, bila sudah ada pemeriksaan / berkas diterima
     *   - task 2 (batal)               : POST /antrean/panggil status 2 lalu POST /antrean/batal, bila reg_periksa.stts='Batal'
     * Perbedaan dengan Java (disengaja): SQL memakai prepared statement, hari praktik diambil dari tanggal
     * registrasi (Java memakai hari saat service dinyalakan), tanda tangan dan header memakai satu cap waktu,
     * sertifikat SSL diverifikasi (bisa dimatikan di config), kegagalan jaringan dianggap gagal sehingga
     * dicoba lagi di siklus berikutnya (Java membiarkan baris task tetap tercatat), dan /antrean/add yang sudah
     * diterima BPJS (code 200) diingat per hari agar tidak dikirim ulang tiap menit seperti di Java.
     */
    function br_job_mobilejkn_fktp($ctx){
        $db = $ctx["db"]; $lay = $ctx["lay"]; $cfg = $ctx["cfg"]; $kering = ($cfg["mode"]!=="kirim");
        $n = array("diperiksa"=>0, "add"=>0, "task1"=>0, "task2"=>0, "gagal"=>0, "dilewati"=>0);
        $nm = "mobilejkn_fktp";
        foreach(array("url","consid","secret","user_key","user","pass") as $k){
            if(!isset($lay[$k]) || $lay[$k]===""){
                br_log($nm, "GALAT", "pengaturan '$k' belum diisi di conf/bridging_config.php");
                $n["gagal"]++;
                return $n;
            }
        }
        $url = rtrim($lay["url"], "/");
        $kodebpjs = br_satu($db, "select password_asuransi.kd_pj from password_asuransi limit 1");
        $tgl2 = date("Y-m-d");
        $tgl1 = date("Y-m-d", strtotime("-".(int)$cfg["tanggal_mundur_hari"]." day"));

        $regs = br_rows($db,
            "select reg_periksa.no_reg,reg_periksa.no_rawat,reg_periksa.tgl_registrasi,reg_periksa.kd_dokter,dokter.nm_dokter,reg_periksa.kd_poli,poliklinik.nm_poli,reg_periksa.stts_daftar,reg_periksa.no_rkm_medis,reg_periksa.kd_pj,".
            "pasien.no_ktp,pasien.no_peserta,pasien.no_tlp from reg_periksa inner join dokter on reg_periksa.kd_dokter=dokter.kd_dokter inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli ".
            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.tgl_registrasi between ? and ? order by reg_periksa.no_rawat", "ss", array($tgl1, $tgl2));

        // Mengirim satu permintaan; mengembalikan array(berhasil, kode, pesan). Pada mode kering hanya mencatat.
        $kirim = function($jalur, $badan, $no_rawat) use ($url, $lay, $cfg, $kering, $nm){
            $label = $jalur." no_rawat=".$no_rawat;
            if($kering){
                br_log($nm, "KERING", "AKAN KIRIM ".$label);
                return array(true, "200", "mode kering");
            }
            list($http, $isi, $err) = br_post($url.$jalur, br_header_mobilejkn($lay), json_encode($badan, JSON_UNESCAPED_UNICODE|JSON_UNESCAPED_SLASHES), $cfg);
            list($kode, $pesan) = br_metadata($isi);
            if($kode===""){
                br_log($nm, "GALAT", $label." HTTP ".$http." ".$err." ".$pesan);
                return array(false, (string)$http, $err!=="" ? $err : $pesan);
            }
            br_log($nm, $kode==="200" ? "OK" : "TOLAK", $label." respon BPJS ".$kode." ".$pesan);
            return array($kode==="200", $kode, $pesan);
        };

        foreach($regs as $rs){
            $n["diperiksa"]++;
            $no_rawat = $rs["no_rawat"];
            $hari = br_hari_khanza($rs["tgl_registrasi"]);
            $jadwal = br_rows($db, "select jam_mulai,jam_selesai from jadwal where jadwal.hari_kerja=? and jadwal.kd_dokter=? and jadwal.kd_poli=? limit 1", "sss", array($hari, $rs["kd_dokter"], $rs["kd_poli"]));
            if(!$jadwal){
                br_log($nm, "LEWAT", "jadwal poli/dokter tidak ditemukan no_rawat=".$no_rawat);
                $n["dilewati"]++;
                continue;
            }
            $kodedokter = br_satu($db, "select maping_dokter_pcare.kd_dokter_pcare from maping_dokter_pcare where maping_dokter_pcare.kd_dokter=?", "s", array($rs["kd_dokter"]));
            $kodepoli   = br_satu($db, "select maping_poliklinik_pcare.kd_poli_pcare from maping_poliklinik_pcare where maping_poliklinik_pcare.kd_poli_rs=?", "s", array($rs["kd_poli"]));
            if($kodedokter==="" || $kodepoli===""){
                br_log($nm, "LEWAT", "mapping poli/dokter tidak ditemukan no_rawat=".$no_rawat);
                $n["dilewati"]++;
                continue;
            }
            $task1 = false; $task2 = false;
            foreach(br_rows($db, "select referensi_mobilejkn_bpjs_taskid.taskid from referensi_mobilejkn_bpjs_taskid where referensi_mobilejkn_bpjs_taskid.no_rawat=?", "s", array($no_rawat)) as $t){
                if($t["taskid"]==="1"){ $task1 = true; }
                if($t["taskid"]==="2"){ $task2 = true; }
            }
            $adalahBpjs = ($rs["kd_pj"]===$kodebpjs);
            $nomorkartu = $adalahBpjs ? (string)$rs["no_peserta"] : "";

            if(!$task1){
                if(!$adalahBpjs && !br_ingat_ada($nm, "add:".$no_rawat)){
                    $badan = array(
                        "nomorkartu"=>"", "nik"=>(string)$rs["no_ktp"], "nohp"=>(string)$rs["no_tlp"], "kodepoli"=>$kodepoli,
                        "namapoli"=>$rs["nm_poli"], "norm"=>$rs["no_rkm_medis"], "tanggalperiksa"=>$rs["tgl_registrasi"],
                        "kodedokter"=>ctype_digit($kodedokter) ? (int)$kodedokter : $kodedokter, "namadokter"=>$rs["nm_dokter"],
                        "jampraktek"=>substr($jadwal[0]["jam_mulai"], 0, 5)."-".substr($jadwal[0]["jam_selesai"], 0, 5),
                        "nomorantrean"=>$rs["no_reg"], "angkaantrean"=>(int)$rs["no_reg"],
                        "keterangan"=>"Peserta harap 30 menit lebih awal guna pencatatan administrasi."
                    );
                    $h = $kirim("/antrean/add", $badan, $no_rawat);
                    $n["add"]++;
                    if(!$h[0]){ $n["gagal"]++; }
                    elseif(!$kering){ br_ingat_simpan($nm, "add:".$no_rawat); }
                }
                $datajam = br_satu($db, "select concat(pemeriksaan_ralan.tgl_perawatan,' ',pemeriksaan_ralan.jam_rawat) from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat=? order by pemeriksaan_ralan.tgl_perawatan,pemeriksaan_ralan.jam_rawat limit 1", "s", array($no_rawat));
                if($datajam===""){
                    $datajam = br_satu($db, "select if(mutasi_berkas.diterima='0000-00-00 00:00:00','',mutasi_berkas.diterima) from mutasi_berkas where mutasi_berkas.no_rawat=?", "s", array($no_rawat));
                }
                if($datajam!==""){
                    $boleh = $kering ? true : br_sisip($db, "insert into referensi_mobilejkn_bpjs_taskid values(?,?,?)", "sss", array($no_rawat, "1", $datajam));
                    if($boleh){
                        $h = $kirim("/antrean/panggil", array(
                            "tanggalperiksa"=>$rs["tgl_registrasi"], "kodepoli"=>$kodepoli, "nomorkartu"=>$nomorkartu,
                            "status"=>"1", "waktu"=>(string)(strtotime($datajam)*1000)
                        ), $no_rawat);
                        $n["task1"]++;
                        if(!$h[0]){
                            $n["gagal"]++;
                            if(!$kering){ br_hapus($db, "delete from referensi_mobilejkn_bpjs_taskid where taskid='1' and no_rawat=?", "s", array($no_rawat)); }
                        }
                    }
                }
            }
            if(!$task2){
                $datajam = br_satu($db, "select now() from reg_periksa where reg_periksa.stts='Batal' and reg_periksa.no_rawat=?", "s", array($no_rawat));
                if($datajam!==""){
                    $boleh = $kering ? true : br_sisip($db, "insert into referensi_mobilejkn_bpjs_taskid values(?,?,?)", "sss", array($no_rawat, "2", $datajam));
                    if($boleh){
                        $waktu = (string)(strtotime($datajam)*1000);
                        $h = $kirim("/antrean/panggil", array(
                            "tanggalperiksa"=>$rs["tgl_registrasi"], "kodepoli"=>$kodepoli, "nomorkartu"=>$nomorkartu,
                            "status"=>"2", "waktu"=>$waktu
                        ), $no_rawat);
                        if(!$h[0]){
                            $n["gagal"]++;
                            if(!$kering){ br_hapus($db, "delete from referensi_mobilejkn_bpjs_taskid where taskid='2' and no_rawat=?", "s", array($no_rawat)); }
                        }
                        $h = $kirim("/antrean/batal", array(
                            "tanggalperiksa"=>$rs["tgl_registrasi"], "kodepoli"=>$kodepoli, "nomorkartu"=>$nomorkartu,
                            "alasan"=>"pasien batal periksa"
                        ), $no_rawat);
                        $n["task2"]++;
                        if(!$h[0]){
                            $n["gagal"]++;
                            if(!$kering){ br_hapus($db, "delete from referensi_mobilejkn_bpjs_taskid where taskid='2' and no_rawat=?", "s", array($no_rawat)); }
                        }
                    }
                }
            }
        }
        return $n;
    }
?>
