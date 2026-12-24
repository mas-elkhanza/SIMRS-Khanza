<?php
    /*
     * Port tahap 1 dari KhanzaHMSServiceSatuSehat (frmUtama.java): Encounter, Condition dan Observation tanda vital.
     * Satu Sehat memakai FHIR REST. Jadwal mengikuti Java:
     *   - tiap siklus (bawaan 240 detik = 4 menit)  : encounter2 -> Encounter "arrived" untuk registrasi yang punya permintaan radiologi
     *   - tiap "selang_jam" jam (bawaan 4, pada jam 00, 04, 08, ...) : encounter, observationTTV, condition
     *     Bila siklus kelompok ini belum selesai (waktu habis / token gagal) dicoba lagi di siklus berikutnya pada jam yang sama.
     *
     * Yang SUDAH dipindah   : Encounter (arrived -> finished), Condition (diagnosa), Observation suhu, respirasi, nadi, SpO2, GCS,
     *                         kesadaran, tensi, tinggi, berat, lingkar perut (ralan dan ranap).
     * Yang BELUM dipindah   : medication, vaksin, prosedur, clinical impression, diet gizi, medication request/dispense/statement,
     *                         specimen, service request, observation dan diagnostic report radiologi/lab, careplan, telaah resep,
     *                         alergi, DICOM router (tetap di service Java).
     *
     * Perbedaan dengan Java (disengaja):
     *  - Token OAuth diminta sekali per siklus (Java meminta token baru di setiap permintaan) dan diulang sekali bila dijawab 401.
     *    Token hanya di memori, tidak ditulis ke berkas.
     *  - ID Satu Sehat pasien/praktisi dicari berdasarkan NIK sekali per siklus (di-cache). Bila NIK pasti tidak terdaftar di Satu Sehat,
     *    data dilewati dan dicatat, dan NIK itu tidak dicari lagi sampai akhir hari (Java mencari ulang tiap siklus lalu tetap mengirim
     *    dengan "Patient/" kosong sehingga pasti ditolak). Kegagalan jaringan/server tidak diingat, jadi dicoba lagi di siklus berikutnya.
     *  - Registrasi dengan poli yang belum dimapping lokasi Satu Sehat (id_lokasi_satusehat kosong) dilewati.
     *  - Encounter "finished" (PUT) dikirim sekali per registrasi per hari (Java mengulang tiap siklus 4 jam).
     *  - Registrasi kemarin ikut diperiksa pada siklus jam 00 (Java memakai tanggal yang baru diganti pukul 01:01, jadi registrasi malam
     *    hari ikut terkirim); selebihnya hanya tanggal sesuai "tanggal_mundur_hari".
     *  - Encounter radiologi (encounter2) memakai kelas yang sama dengan encounter() (IGD = EMER), supaya PUT "finished" berikutnya konsisten.
     *  - Nadi memakai satuan "beats/minute" (Java menulis "breaths/minute").
     *  - Nilai tanda vital yang bukan angka atau nol dilewati dan dicatat; tensi harus "sistol/diastol" dengan keduanya > 0.
     *  - Condition disimpan dengan status dari diagnosa_pasien (Java menyimpan status_lanjut registrasi sehingga bisa tidak cocok
     *    dengan kunci pencarian dan terkirim berulang).
     *  - SQL memakai prepared statement; JSON dibentuk dengan escape yang benar; URL pencarian NIK di-encode.
     *  - Mode "kering" tidak menghubungi Satu Sehat sama sekali (tidak meminta token, tidak mencari ID).
     */

    class SsKlien {
        public $url_auth; public $url_fhir; public $client_id; public $secret; public $org; public $cfg;
        public $mati = false;            // token tidak bisa didapat: hentikan siklus agar tidak membanjiri server
        private $token = null;
        private $cache = array();
        private $tidak_ada = array();   // pencarian berhasil (HTTP 2xx) tetapi NIK tidak terdaftar di Satu Sehat

        function __construct($lay, $cfg){
            $this->url_auth  = rtrim($lay["url_auth"], "/");
            $this->url_fhir  = rtrim($lay["url_fhir"], "/");
            $this->client_id = $lay["client_id"];
            $this->secret    = $lay["secret"];
            $this->org       = $lay["id_organisasi"];
            $this->cfg       = $cfg;
        }

        function token($baru = false){
            if($this->token!==null && !$baru){ return $this->token; }
            $badan = http_build_query(array("client_id"=>$this->client_id, "client_secret"=>$this->secret));
            list($http, $isi, $err) = br_http("POST", $this->url_auth."/accesstoken?grant_type=client_credentials",
                array("Content-Type"=>"application/x-www-form-urlencoded"), $badan, $this->cfg);
            $j = json_decode($isi, true);
            if($http>=200 && $http<300 && is_array($j) && !empty($j["access_token"]) && is_string($j["access_token"])){
                $this->token = $j["access_token"];
                return $this->token;
            }
            br_log("satusehat", "GALAT", "gagal mengambil token (http=".$http.($err!=="" ? ", ".$err : "")."); cek client_id/secret/url_auth");
            $this->token = false;
            $this->mati = true;
            return false;
        }

        // array(kode_http, isi_json_atau_null, galat). kode 0 = tidak terhubung / tidak punya token.
        function minta($metode, $jalur, $badan = null){
            $t = $this->token();
            if($t===false){ return array(0, null, "token tidak tersedia"); }
            $isi = ""; $http = 0; $err = "";
            for($i = 0; $i < 2; $i++){
                list($http, $isi, $err) = br_http($metode, $this->url_fhir.$jalur,
                    array("Content-Type"=>"application/json", "Accept"=>"application/json", "Authorization"=>"Bearer ".$t), $badan, $this->cfg);
                if($http===401 && $i===0){
                    $t = $this->token(true);
                    if($t===false){ return array(0, null, "token tidak tersedia"); }
                    continue;
                }
                break;
            }
            $j = json_decode($isi, true);
            return array($http, is_array($j) ? $j : null, $err);
        }

        // ID Satu Sehat dari NIK. $jenis: "Patient" atau "Practitioner". "" bila tidak ditemukan / galat.
        function cariId($jenis, $nik){
            $k = $jenis.":".$nik;
            if(isset($this->cache[$k])){ return $this->cache[$k]; }
            $id = "";
            list($http, $j, $err) = $this->minta("GET", "/".$jenis."?identifier=".rawurlencode("https://fhir.kemkes.go.id/id/nik|".$nik));
            if($http>=200 && $http<300 && is_array($j) && isset($j["entry"]) && is_array($j["entry"])){
                foreach($j["entry"] as $e){
                    if(is_array($e) && isset($e["resource"]["id"]) && is_string($e["resource"]["id"])){ $id = $e["resource"]["id"]; }
                }
            }
            if($id==="" && $http>=200 && $http<300 && is_array($j)){ $this->tidak_ada[$k] = true; }
            $this->cache[$k] = $id;
            return $id;
        }

        // true bila pencarian terakhir untuk NIK ini berhasil dan NIK memang tidak terdaftar (bukan galat jaringan/server).
        function tidakAda($jenis, $nik){
            return isset($this->tidak_ada[$jenis.":".$nik]);
        }
    }

    function ss_json($b){
        return json_encode($b, JSON_UNESCAPED_UNICODE|JSON_UNESCAPED_SLASHES|JSON_INVALID_UTF8_SUBSTITUTE|JSON_PRESERVE_ZERO_FRACTION);
    }

    // Angka dari teks (koma desimal diterima); null bila bukan angka atau tidak positif.
    function ss_angka($s){
        $s = str_replace(",", ".", trim((string)$s));
        if(!preg_match('/^\d+(\.\d+)?$/', $s)){ return null; }
        $v = $s + 0;
        return ($v > 0) ? $v : null;
    }

    // Ringkasan alasan penolakan Satu Sehat untuk log (tanpa deret angka panjang seperti NIK).
    function ss_alasan($http, $j, $err){
        if($http===0){ return "gagal terhubung".($err!=="" ? ": ".$err : ""); }
        $t = "http=".$http;
        if(is_array($j) && isset($j["issue"][0]) && is_array($j["issue"][0])){
            $i = $j["issue"][0];
            if(isset($i["code"]) && is_string($i["code"])){ $t .= " ".$i["code"]; }
            if(isset($i["details"]["text"]) && is_string($i["details"]["text"])){ $t .= " ".$i["details"]["text"]; }
            elseif(isset($i["diagnostics"]) && is_string($i["diagnostics"])){ $t .= " ".$i["diagnostics"]; }
        }
        $t = preg_replace('/\d{10,}/', '#', $t);
        return mb_substr($t, 0, 160, "UTF-8");
    }

    function ss_encounter_badan($r, $idpasien, $idprak, $org, $status, $id){
        $mulai  = $r["tgl_registrasi"]."T".$r["jam_reg"]."+07:00";
        if($r["kd_poli"]==="IGDK"){ $kls = array("EMER", "emergency"); }
        else if($r["status_lanjut"]==="Ralan"){ $kls = array("AMB", "ambulatory"); }
        else{ $kls = array("IMP", "inpatient encounter"); }
        $b = array("resourceType"=>"Encounter");
        if($id!==null){ $b["id"] = $id; }
        $b["status"] = $status;
        $b["class"] = array("system"=>"http://terminology.hl7.org/CodeSystem/v3-ActCode", "code"=>$kls[0], "display"=>$kls[1]);
        $b["subject"] = array("reference"=>"Patient/".$idpasien, "display"=>$r["nm_pasien"]);
        $b["participant"] = array(array(
            "type"=>array(array("coding"=>array(array("system"=>"http://terminology.hl7.org/CodeSystem/v3-ParticipationType", "code"=>"ATND", "display"=>"attender")))),
            "individual"=>array("reference"=>"Practitioner/".$idprak, "display"=>$r["nama"])
        ));
        $b["period"] = array("start"=>$mulai);
        $b["location"] = array(array("location"=>array("reference"=>"Location/".$r["id_lokasi_satusehat"], "display"=>$r["nm_poli"])));
        $b["statusHistory"] = array(array("status"=>"arrived", "period"=>array("start"=>$mulai, "end"=>$mulai)));
        $b["serviceProvider"] = array("reference"=>"Organization/".$org);
        $b["identifier"] = array(array("system"=>"http://sys-ids.kemkes.go.id/encounter/".$org, "value"=>$r["no_rawat"]));
        return $b;
    }

    function ss_condition_badan($r, $idpasien){
        return array(
            "resourceType"=>"Condition",
            "clinicalStatus"=>array("coding"=>array(array("system"=>"http://terminology.hl7.org/CodeSystem/condition-clinical", "code"=>"active", "display"=>"Active"))),
            "category"=>array(array("coding"=>array(array("system"=>"http://terminology.hl7.org/CodeSystem/condition-category", "code"=>"encounter-diagnosis", "display"=>"Encounter Diagnosis")))),
            "code"=>array("coding"=>array(array("system"=>"http://hl7.org/fhir/sid/icd-10", "code"=>$r["kd_penyakit"], "display"=>$r["nm_penyakit"]))),
            "subject"=>array("reference"=>"Patient/".$idpasien, "display"=>$r["nm_pasien"]),
            "encounter"=>array("reference"=>"Encounter/".$r["id_encounter"],
                "display"=>"Diagnosa pasien ".$r["nm_pasien"]." selama kunjungan/dirawat dari tanggal ".$r["tgl_registrasi"]." ".$r["jam_reg"]." sampai ".$r["tgl_registrasi"]." ".$r["jam_reg"])
        );
    }

    // Jenis Observation tanda vital. tipe: qty = valueQuantity, teks = kesadaran, tensi = dua komponen.
    function ss_jenis_observasi(){
        $vs = array("http://terminology.hl7.org/CodeSystem/observation-category", "vital-signs", "Vital Signs");
        $lo = "http://loinc.org";
        return array(
            "suhu"      => array("kolom"=>"suhu_tubuh",   "tabel"=>"satu_sehat_observationttvsuhu",      "kat"=>$vs, "kode"=>array($lo, "8310-5", "Body temperature"),           "label"=>"Suhu Badan",   "tipe"=>"qty", "unit"=>"degree Celsius",    "ucum"=>"Cel"),
            "respirasi" => array("kolom"=>"respirasi",    "tabel"=>"satu_sehat_observationttvrespirasi", "kat"=>$vs, "kode"=>array($lo, "9279-1", "Respiratory rate"),           "label"=>"Respirasi",    "tipe"=>"qty", "unit"=>"breaths/minute",    "ucum"=>"/min"),
            "nadi"      => array("kolom"=>"nadi",         "tabel"=>"satu_sehat_observationttvnadi",      "kat"=>$vs, "kode"=>array($lo, "8867-4", "Heart rate"),                 "label"=>"Nadi",         "tipe"=>"qty", "unit"=>"beats/minute",      "ucum"=>"/min"),
            "spo2"      => array("kolom"=>"spo2",         "tabel"=>"satu_sehat_observationttvspo2",      "kat"=>$vs, "kode"=>array($lo, "59408-5", "Oxygen saturation"),         "label"=>"SpO2",         "tipe"=>"qty", "unit"=>"percent saturation","ucum"=>"%"),
            "gcs"       => array("kolom"=>"gcs",          "tabel"=>"satu_sehat_observationttvgcs",       "kat"=>$vs, "kode"=>array($lo, "9269-2", "Glasgow coma score total"),   "label"=>"GCS",          "tipe"=>"qty", "unit"=>"",                  "ucum"=>"{score}"),
            "kesadaran" => array("kolom"=>"kesadaran",    "tabel"=>"satu_sehat_observationttvkesadaran", "kat"=>array("http://terminology.hl7.org/CodeSystem/observation-category", "exam", "Exam"),
                                 "kode"=>array("http://snomed.info/sct", "1104441000000107", "ACVPU (Alert Confusion Voice Pain Unresponsive) scale score"), "label"=>"Kesadaran", "tipe"=>"teks"),
            "tensi"     => array("kolom"=>"tensi",        "tabel"=>"satu_sehat_observationttvtensi",     "kat"=>$vs, "kode"=>array($lo, "35094-2", "Blood pressure panel"),      "label"=>"Tensi",        "tipe"=>"tensi"),
            "tb"        => array("kolom"=>"tinggi",       "tabel"=>"satu_sehat_observationttvtb",        "kat"=>$vs, "kode"=>array($lo, "8302-2", "Body height"),                "label"=>"Tinggi Badan", "tipe"=>"qty", "unit"=>"centimeter",        "ucum"=>"cm"),
            "bb"        => array("kolom"=>"berat",        "tabel"=>"satu_sehat_observationttvbb",        "kat"=>$vs, "kode"=>array($lo, "29463-7", "Body Weight"),               "label"=>"Berat Badan",  "tipe"=>"qty", "unit"=>"kilogram",          "ucum"=>"kg"),
            "lp"        => array("kolom"=>"lingkar_perut","tabel"=>"satu_sehat_observationttvlp",        "kat"=>$vs, "kode"=>array($lo, "8280-0", "Waist Circumference at umbilicus by Tape measure"), "label"=>"Lingkar Perut", "tipe"=>"qty", "unit"=>"centimeter", "ucum"=>"cm", "hanya_ralan"=>true)
        );
    }

    // Badan Observation; $nilai sudah divalidasi (angka, teks, atau array(sistol, diastol)).
    function ss_observasi_badan($jn, $status, $r, $idpasien, $idprak, $nilai){
        $ranap = ($status==="Ranap");
        $waktu = $r["tgl_perawatan"]."T".$r["jam_rawat"]."+07:00";
        $b = array(
            "resourceType"=>"Observation",
            "status"=>"final",
            "category"=>array(array("coding"=>array(array("system"=>$jn["kat"][0], "code"=>$jn["kat"][1], "display"=>$jn["kat"][2])))),
            "code"=>array("coding"=>array(array("system"=>$jn["kode"][0], "code"=>$jn["kode"][1], "display"=>$jn["kode"][2]))),
            "subject"=>array("reference"=>"Patient/".$idpasien),
            "performer"=>array(array("reference"=>"Practitioner/".$idprak)),
            "encounter"=>array("reference"=>"Encounter/".$r["id_encounter"],
                "display"=>"Pemeriksaan Fisik ".$jn["label"]." di ".($ranap ? "Rawat Inap" : "Rawat Jalan/IGD").", Pasien ".$r["nm_pasien"]." Pada Tanggal ".$r["tgl_perawatan"]." Jam ".$r["jam_rawat"]),
            "effectiveDateTime"=>$waktu,
            "issued"=>$waktu
        );
        if($jn["tipe"]==="qty"){
            $q = array("value"=>$nilai);
            if($jn["unit"]!==""){ $q["unit"] = $jn["unit"]; }
            $q["system"] = "http://unitsofmeasure.org";
            $q["code"] = $jn["ucum"];
            $b["valueQuantity"] = $q;
        }else if($jn["tipe"]==="teks"){
            $b["valueCodeableConcept"] = array("text"=>$nilai);
        }else{
            $um = "http://unitsofmeasure.org";
            $b["component"] = array(
                array("code"=>array("coding"=>array(array("system"=>"http://loinc.org", "code"=>"8480-6", "display"=>"Systolic blood pressure"))),
                      "valueQuantity"=>array("value"=>$nilai[0], "unit"=>"mmHg", "system"=>$um, "code"=>"mm[Hg]")),
                array("code"=>array("coding"=>array(array("system"=>"http://loinc.org", "code"=>"8462-4", "display"=>"Diastolic blood pressure"))),
                      "valueQuantity"=>array("value"=>$nilai[1], "unit"=>"mmHg", "system"=>$um, "code"=>"mm[Hg]"))
            );
        }
        return $b;
    }

    function br_job_satusehat($ctx){
        $db = $ctx["db"]; $lay = $ctx["lay"]; $cfg = $ctx["cfg"]; $kering = ($cfg["mode"]!=="kirim");
        $paksa = !empty($ctx["paksa"]);
        $nm = "satusehat";
        $n = array("encounter_radiologi"=>0, "encounter_datang"=>0, "encounter_selesai"=>0, "observation"=>0, "condition"=>0, "gagal"=>0, "dilewati"=>0);
        foreach(array("url_auth", "url_fhir", "client_id", "secret", "id_organisasi") as $k){
            if(!isset($lay[$k]) || trim((string)$lay[$k])===""){
                br_log($nm, "GALAT", "pengaturan '$k' belum diisi di conf/bridging_config.php");
                $n["gagal"]++;
                return $n;
            }
        }
        foreach(array("url_auth", "url_fhir") as $k){
            $h = parse_url($lay[$k]);
            $aman = is_array($h) && isset($h["scheme"], $h["host"]) &&
                    ($h["scheme"]==="https" || ($h["scheme"]==="http" && in_array($h["host"], array("localhost", "127.0.0.1"), true)));
            if(!$aman){
                br_log($nm, "GALAT", "pengaturan '$k' harus berupa alamat https (kunci rahasia tidak boleh dikirim lewat http biasa)");
                $n["gagal"]++;
                return $n;
            }
        }
        $klien = new SsKlien($lay, $cfg);
        $org = $klien->org;
        $mulai = time();
        $batas = isset($lay["batas_detik"]) ? max(5, (int)$lay["batas_detik"]) : 600;
        $selang = isset($lay["selang_jam"]) ? max(1, min(24, (int)$lay["selang_jam"])) : 4;
        $jam = (int)date("G");
        $habis = false;

        $lewati = function($kunci, $alasan) use ($nm, &$n){
            $n["dilewati"]++;
            if(!br_ingat_ada($nm, "lewat:".$kunci.":".$alasan)){
                br_ingat_simpan($nm, "lewat:".$kunci.":".$alasan);
                br_log($nm, "LEWAT", $kunci." dilewati: ".$alasan);
            }
        };
        $berhenti = function() use ($klien, &$habis, $mulai, $batas, $nm){
            if($klien->mati){ return true; }
            if(time()-$mulai > $batas){
                if(!$habis){ br_log($nm, "INFO", "batas waktu siklus tercapai, sisanya dilanjutkan pada siklus berikutnya"); }
                $habis = true;
            }
            return $habis;
        };
        // Mengirim satu permintaan. Mode kering: hanya mencatat, mengembalikan null.
        // Hasil: array(berhasil, id). Berhasil bila HTTP 2xx dan balasan memuat id (bukan OperationOutcome).
        $kirim = function($metode, $jalur, $badan, $label) use ($klien, $kering, $nm, &$n){
            if($kering){
                br_log($nm, "KERING", "AKAN KIRIM ".$metode." ".$jalur." ".$label);
                return null;
            }
            list($http, $j, $err) = $klien->minta($metode, $jalur, ss_json($badan));
            if($http===0 && $klien->mati){ return array(false, ""); }
            $id = (is_array($j) && isset($j["id"]) && is_string($j["id"])) ? $j["id"] : "";
            $ok = ($http>=200 && $http<300 && $id!=="" && !(isset($j["resourceType"]) && $j["resourceType"]==="OperationOutcome"));
            if($ok){
                br_log($nm, "OK", $metode." ".$jalur." ".$label." respon ".$http);
                return array(true, $id);
            }
            $n["gagal"]++;
            br_log($nm, "TOLAK", $metode." ".$jalur." ".$label." ".ss_alasan($http, $j, $err));
            return array(false, "");
        };
        // ID pasien/praktisi dari NIK; "" bila tidak ada (sudah dicatat).
        // NIK yang pasti tidak terdaftar diingat sampai akhir hari (tersimpan sebagai hash, bukan NIK) agar tidak dicari ulang tiap siklus.
        $idDari = function($jenis, $nik, $kunci) use ($klien, $kering, $lewati, $nm){
            if($kering){ return "(kering)"; }
            $ing = "tdkada:".$jenis.":".substr(sha1($nik), 0, 16);
            $tak = "ID ".($jenis==="Patient" ? "pasien" : "praktisi")." tidak ditemukan di Satu Sehat";
            if(br_ingat_ada($nm, $ing)){ $lewati($kunci, $tak); return ""; }
            $id = $klien->cariId($jenis, $nik);
            if($id===""){
                if($klien->tidakAda($jenis, $nik)){ br_ingat_simpan($nm, $ing); }
                $lewati($kunci, $klien->mati ? "token tidak tersedia" : $tak);
            }
            return $id;
        };
        $simpanId = function($sql, $tipe, $param, $label, $id) use ($db, $nm){
            $h = br_query($db, $sql, $tipe, $param);
            if(!$h[0] && $h[1]!==1062){
                // id sudah dibuat di Satu Sehat tetapi tidak tersimpan: catat id-nya agar bisa dipulihkan
                br_log($nm, "GALAT", $label." sudah dibuat di Satu Sehat (id=".$id.") tetapi gagal disimpan ke database (".$h[1].")");
            }
        };

        $tgl2 = date("Y-m-d");
        $mundur = (int)$cfg["tanggal_mundur_hari"];
        if($jam===0){ $mundur = max($mundur, 1); }
        $tgl1 = date("Y-m-d", strtotime("-".$mundur." day"));

        $dasar_encounter =
            "select reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.no_rawat,pasien.nm_pasien,pasien.no_ktp,reg_periksa.kd_poli,".
            "pegawai.nama,pegawai.no_ktp as ktpdokter,poliklinik.nm_poli,satu_sehat_mapping_lokasi_ralan.id_lokasi_satusehat,reg_periksa.status_lanjut,".
            "ifnull(satu_sehat_encounter.id_encounter,'') as id_encounter ".
            "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join pegawai on pegawai.nik=reg_periksa.kd_dokter ".
            "inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli ".
            "inner join satu_sehat_mapping_lokasi_ralan on satu_sehat_mapping_lokasi_ralan.kd_poli=poliklinik.kd_poli ".
            "left join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat ";

        // Satu Encounter untuk satu baris registrasi: POST "arrived" bila belum punya id, PUT "finished" bila sudah punya.
        $dibuat = array(); // registrasi yang Encounter-nya baru dibuat pada siklus ini: PUT "finished" menunggu kelompok berikutnya (seperti Java)
        $proses_encounter = function($r, $dari_radiologi) use ($kering, $kirim, $idDari, $lewati, $org, $nm, &$n, $simpanId, &$dibuat){
            $no = $r["no_rawat"];
            if(trim((string)$r["no_ktp"])==="" || trim((string)$r["ktpdokter"])===""){ $lewati($no, "NIK pasien atau dokter kosong"); return; }
            if(trim((string)$r["id_lokasi_satusehat"])===""){ $lewati($no, "lokasi Satu Sehat poli belum dimapping"); return; }
            $punya = ($r["id_encounter"]!=="");
            if($punya && (isset($dibuat[$no]) || br_ingat_ada($nm, "selesai:".$no))){ return; }
            if($kering && $dari_radiologi && br_ingat_ada($nm, "kering:enc2:".$no)){ return; }
            $idpas = $idDari("Patient", trim($r["no_ktp"]), $no);
            if($idpas===""){ return; }
            $idprak = $idDari("Practitioner", trim($r["ktpdokter"]), $no);
            if($idprak===""){ return; }
            if(!$punya){
                $h = $kirim("POST", "/Encounter", ss_encounter_badan($r, $idpas, $idprak, $org, "arrived", null), "arrived no_rawat=".$no);
                if($h===null){ if($dari_radiologi){ br_ingat_simpan($nm, "kering:enc2:".$no); } return; }
                if($h[0]){
                    $simpanId("insert into satu_sehat_encounter(no_rawat,id_encounter) values(?,?)", "ss", array($no, $h[1]), "Encounter no_rawat=".$no, $h[1]);
                    $dibuat[$no] = true;
                    $n[$dari_radiologi ? "encounter_radiologi" : "encounter_datang"]++;
                }
            }else{
                $h = $kirim("PUT", "/Encounter/".rawurlencode($r["id_encounter"]), ss_encounter_badan($r, $idpas, $idprak, $org, "finished", $r["id_encounter"]), "finished no_rawat=".$no);
                if($h===null){ return; }
                if($h[0]){ br_ingat_simpan($nm, "selesai:".$no); $n["encounter_selesai"]++; }
            }
        };

        /* ---------------- encounter2: registrasi dengan permintaan radiologi, tiap siklus ---------------- */
        $rad = br_rows($db, $dasar_encounter."where reg_periksa.tgl_registrasi between ? and ? and ifnull(satu_sehat_encounter.id_encounter,'')='' ".
                            "and exists(select 1 from permintaan_radiologi where permintaan_radiologi.no_rawat=reg_periksa.no_rawat) ".
                            "order by reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.no_rawat", "ss", array($tgl1, $tgl2));
        foreach($rad as $r){
            if($berhenti()){ break; }
            $proses_encounter($r, true);
        }

        /* ---------------- kelompok tiap "selang_jam" jam ---------------- */
        $kunci_kel = ($kering ? "kelompok-kering:" : "kelompok:").date("YmdH");
        $jalankan = !$berhenti() && ($paksa || ($jam % $selang===0 && !br_ingat_ada($nm, $kunci_kel)));
        if($jalankan){
            br_log($nm, "INFO", "menjalankan kelompok encounter, observasi tanda vital dan diagnosa".($paksa ? " (dipaksa)" : ""));

            // encounter(): registrasi sudah bayar -> arrived (belum punya id) atau finished (sudah punya id)
            $enc = br_rows($db, $dasar_encounter."where reg_periksa.status_bayar='Sudah Bayar' and reg_periksa.tgl_registrasi between ? and ? ".
                                "order by reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.no_rawat", "ss", array($tgl1, $tgl2));
            foreach($enc as $r){
                if($berhenti()){ break; }
                $proses_encounter($r, false);
            }

            // observationTTV
            $jenis = ss_jenis_observasi();
            foreach($jenis as $kj => $jn){
                foreach(array("Ralan", "Ranap") as $st){
                    if($berhenti()){ break 2; }
                    if($st==="Ranap" && !empty($jn["hanya_ralan"])){ continue; }
                    $tb = ($st==="Ralan") ? "pemeriksaan_ralan" : "pemeriksaan_ranap";
                    $t = $jn["tabel"]; $kol = $jn["kolom"];
                    $sql = "select reg_periksa.no_rawat,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.no_ktp as ktppraktisi,".
                           $tb.".tgl_perawatan,".$tb.".jam_rawat,".$tb.".".$kol." as nilai ".
                           "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                           "inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat ".
                           "inner join ".$tb." on ".$tb.".no_rawat=reg_periksa.no_rawat inner join pegawai on ".$tb.".nip=pegawai.nik ".
                           "left join ".$t." on ".$t.".no_rawat=".$tb.".no_rawat and ".$t.".tgl_perawatan=".$tb.".tgl_perawatan ".
                           "and ".$t.".jam_rawat=".$tb.".jam_rawat and ".$t.".status='".$st."' ".
                           "where ".$tb.".".$kol."<>'' and ifnull(".$t.".id_observation,'')='' and ifnull(satu_sehat_encounter.id_encounter,'')<>'' ".
                           "and reg_periksa.tgl_registrasi between ? and ? order by ".$tb.".tgl_perawatan,".$tb.".jam_rawat,reg_periksa.no_rawat";
                    foreach(br_rows($db, $sql, "ss", array($tgl1, $tgl2)) as $r){
                        if($berhenti()){ break 3; }
                        $kunci = $r["no_rawat"]." ".$kj." ".$st." ".$r["tgl_perawatan"]." ".$r["jam_rawat"];
                        if(trim((string)$r["no_ktp"])==="" || trim((string)$r["ktppraktisi"])===""){ $lewati($kunci, "NIK pasien atau petugas pemeriksa kosong"); continue; }
                        // nilai
                        if($jn["tipe"]==="qty"){
                            $nilai = ss_angka($r["nilai"]);
                            if($nilai===null){ $lewati($kunci, "nilai bukan angka positif"); continue; }
                        }else if($jn["tipe"]==="teks"){
                            $nilai = strtr(trim((string)$r["nilai"]), array("Compos Mentis"=>"Alert", "Somnolence"=>"Voice", "Sopor"=>"Pain", "Coma"=>"Unresponsive"));
                        }else{
                            $p = explode("/", (string)$r["nilai"]);
                            $sis = ss_angka(isset($p[0]) ? $p[0] : ""); $dia = ss_angka(isset($p[1]) ? $p[1] : "");
                            if($sis===null || $dia===null){ $lewati($kunci, "tensi bukan format sistol/diastol"); continue; }
                            $nilai = array($sis, $dia);
                        }
                        $idpas = $idDari("Patient", trim($r["no_ktp"]), $kunci);
                        if($idpas===""){ continue; }
                        $idprak = $idDari("Practitioner", trim($r["ktppraktisi"]), $kunci);
                        if($idprak===""){ continue; }
                        $h = $kirim("POST", "/Observation", ss_observasi_badan($jn, $st, $r, $idpas, $idprak, $nilai), $kj." ".$st." no_rawat=".$r["no_rawat"]." ".$r["tgl_perawatan"]." ".$r["jam_rawat"]);
                        if($h!==null && $h[0]){
                            $simpanId("insert into ".$t."(no_rawat,tgl_perawatan,jam_rawat,status,id_observation) values(?,?,?,?,?)", "sssss",
                                      array($r["no_rawat"], $r["tgl_perawatan"], $r["jam_rawat"], $st, $h[1]), "Observation ".$kj." no_rawat=".$r["no_rawat"], $h[1]);
                            $n["observation"]++;
                        }
                    }
                }
            }

            // condition (diagnosa)
            if(!$berhenti()){
                $sql = "select reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.no_rawat,pasien.nm_pasien,pasien.no_ktp,".
                       "satu_sehat_encounter.id_encounter,diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit,diagnosa_pasien.status ".
                       "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                       "inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat ".
                       "inner join diagnosa_pasien on diagnosa_pasien.no_rawat=reg_periksa.no_rawat ".
                       "inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit ".
                       "left join satu_sehat_condition on satu_sehat_condition.no_rawat=diagnosa_pasien.no_rawat ".
                       "and satu_sehat_condition.kd_penyakit=diagnosa_pasien.kd_penyakit and satu_sehat_condition.status=diagnosa_pasien.status ".
                       "where ifnull(satu_sehat_condition.id_condition,'')='' and ifnull(satu_sehat_encounter.id_encounter,'')<>'' ".
                       "and reg_periksa.tgl_registrasi between ? and ? order by reg_periksa.no_rawat,diagnosa_pasien.prioritas";
                foreach(br_rows($db, $sql, "ss", array($tgl1, $tgl2)) as $r){
                    if($berhenti()){ break; }
                    $kunci = $r["no_rawat"]." diagnosa ".$r["kd_penyakit"]." ".$r["status"];
                    if(trim((string)$r["no_ktp"])===""){ $lewati($kunci, "NIK pasien kosong"); continue; }
                    $idpas = $idDari("Patient", trim($r["no_ktp"]), $kunci);
                    if($idpas===""){ continue; }
                    $h = $kirim("POST", "/Condition", ss_condition_badan($r, $idpas), "diagnosa ".$r["kd_penyakit"]." ".$r["status"]." no_rawat=".$r["no_rawat"]);
                    if($h!==null && $h[0]){
                        $simpanId("insert into satu_sehat_condition(no_rawat,kd_penyakit,status,id_condition) values(?,?,?,?)", "ssss",
                                  array($r["no_rawat"], $r["kd_penyakit"], $r["status"], $h[1]), "Condition no_rawat=".$r["no_rawat"], $h[1]);
                        $n["condition"]++;
                    }
                }
            }

            // kelompok dianggap selesai bila tidak terpotong waktu/token; bila --paksa tidak ditandai agar jadwal normal tetap jalan
            if(!$habis && !$klien->mati && !$paksa){
                br_ingat_simpan($nm, $kunci_kel);
            }
        }
        if($klien->mati){ $n["gagal"]++; }
        return $n;
    }
?>
