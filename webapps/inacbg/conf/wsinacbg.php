<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"conf")){
        exit(header("Location:../index.php"));
    }
    require_once('../conf/conf.php');

    function getKey() {
       // F-14 (#194): kunci INA-CBG/e-Klaim per instalasi via env
       // KHANZA_INACBG_KEY (hex 64 karakter = 32 byte). Tanpa env, gagal
       // (fail-closed) - kunci lama di source publik dianggap bocor.
       $keyRS = getenv("KHANZA_INACBG_KEY");
       if(($keyRS===false)||(strlen((string)$keyRS)!==64)||(!ctype_xdigit((string)$keyRS))){
           throw new RuntimeException("F-14: environment KHANZA_INACBG_KEY wajib diisi hex 64 karakter (kunci AES-256 per instalasi).");
       }
       return $keyRS;
    }

    function getUrlWS() {
        // F-14 (#194): URL WS e-Klaim per instalasi via env KHANZA_INACBG_URL,
        // wajib https:// agar data klaim (PHI) tidak dikirim lewat HTTP polos.
        $UrlWS = getenv("KHANZA_INACBG_URL");
        if(($UrlWS===false)||(trim((string)$UrlWS)==="")||(strtolower(substr(trim((string)$UrlWS),0,8))!=="https://")){
            throw new RuntimeException("F-14: environment KHANZA_INACBG_URL wajib diisi URL https:// ke WS e-Klaim.");
        }
        return trim($UrlWS);
    }
    
    function getKelasRS() {
        $kelasRS = "CP";
        return $kelasRS;
    }

    function mc_encrypt($data, $strkey) {
        $key = hex2bin($strkey);
        if (mb_strlen($key, "8bit") !== 32) {
                throw new Exception("Needs a 256-bit key!");
        }

        $iv_size = openssl_cipher_iv_length("aes-256-cbc");
        $iv = openssl_random_pseudo_bytes($iv_size); 
        $encrypted = openssl_encrypt($data,"aes-256-cbc",$key,OPENSSL_RAW_DATA,$iv );
        $signature = mb_substr(hash_hmac("sha256",$encrypted,$key,true),0,10,"8bit");
        $encoded = chunk_split(base64_encode($signature.$iv.$encrypted));        
        return $encoded;
    }
    
    function mc_decrypt($str, $strkey){
        $key = hex2bin($strkey);
        if (mb_strlen($key, "8bit") !== 32) {
            throw new Exception("Needs a 256-bit key!");
        }
        
        $iv_size = openssl_cipher_iv_length("aes-256-cbc");
        $decoded = base64_decode($str);
        $signature = mb_substr($decoded,0,10,"8bit");
        $iv = mb_substr($decoded,10,$iv_size,"8bit");
        $encrypted = mb_substr($decoded,$iv_size+10,NULL,"8bit");
        $calc_signature = mb_substr(hash_hmac("sha256",$encrypted,$key,true),0,10,"8bit");        
        if(!mc_compare($signature,$calc_signature)) {
            return "SIGNATURE_NOT_MATCH"; 
        }
        
        $decrypted = openssl_decrypt($encrypted,"aes-256-cbc",$key,OPENSSL_RAW_DATA,$iv);
        return $decrypted;
    }
    
    function mc_compare($a, $b) {
        if (strlen($a) !== strlen($b)) {
            return false;
        }
        
        $result = 0;
        
        for($i = 0; $i < strlen($a); $i ++) {
            $result |= ord($a[$i]) ^ ord($b[$i]);
        }
        
        return $result == 0;
    }
    
    function GenerateNomorCovid(){	
        $nomor="";
        $request ='{
                        "metadata": {
                            "method": "generate_claim_number"
                        }, 
                        "data": {
                            "payor_id": "71" 
                        }
                    }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            $nomor=$msg['response']['claim_number'];
        }
        return $nomor;
    }
    
    function BuatKlaimBaru($nomor_kartu,$nomor_sep,$nomor_rm,$nama_pasien,$tgl_lahir,$gender){	
        $request ='{
                        "metadata":{
                            "method":"new_claim"
                        },
                        "data":{
                            "nomor_kartu":"'.$nomor_kartu.'",
                            "nomor_sep":"'.$nomor_sep.'",
                            "nomor_rm":"'.$nomor_rm.'",
                            "nama_pasien":"'.$nama_pasien.'",
                            "tgl_lahir":"'.$tgl_lahir.'",
                            "gender":"'.$gender.'"
                        }
                    }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_klaim_baru","no_sep='".$nomor_sep."'");
            InsertData2("inacbg_klaim_baru","'".$nomor_sep."','".$msg['response']['patient_id']."','".$msg['response']['admission_id']."','".$msg['response']['hospital_admission_id']."'");
        }else{
            echo "\n<br>Respon Klaim Baru : ".$msg['metadata']['message'];
        }
        return $msg['metadata']['message'];
    }
    
    function BuatKlaimBaruInternal($nomor_kartu,$nomor_sep,$nomor_rm,$nama_pasien,$tgl_lahir,$gender){	
        $request ='{
                        "metadata":{
                            "method":"new_claim"
                        },
                        "data":{
                            "nomor_kartu":"'.$nomor_kartu.'",
                            "nomor_sep":"'.$nomor_sep.'",
                            "nomor_rm":"'.$nomor_rm.'",
                            "nama_pasien":"'.$nama_pasien.'",
                            "tgl_lahir":"'.$tgl_lahir.'",
                            "gender":"'.$gender.'"
                        }
                    }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_klaim_baru_internal","no_sep='".$nomor_sep."'");
            InsertData2("inacbg_klaim_baru_internal","'".$nomor_sep."','".$msg['response']['patient_id']."','".$msg['response']['admission_id']."','".$msg['response']['hospital_admission_id']."'");
        }else{
            echo "\n<br>Respon Klaim Internal : ".$msg['metadata']['message'];
        }
        return $msg['metadata']['message'];
    }
    
    function BuatKlaimBaru2($nomor_kartu,$nomor_sep,$nomor_rm,$nama_pasien,$tgl_lahir,$gender,$norawat){
        $request ='{
                        "metadata":{
                            "method":"new_claim"
                        },
                        "data":{
                            "nomor_kartu":"'.$nomor_kartu.'",
                            "nomor_sep":"'.$nomor_sep.'",
                            "nomor_rm":"'.$nomor_rm.'",
                            "nama_pasien":"'.$nama_pasien.'",
                            "tgl_lahir":"'.$tgl_lahir.'",
                            "gender":"'.$gender.'"
                        }
                    }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_klaim_baru2","no_sep='".$nomor_sep."'");
            InsertData2("inacbg_klaim_baru2","'".$norawat."','".$nomor_sep."','".$msg['response']['patient_id']."','".$msg['response']['admission_id']."','".$msg['response']['hospital_admission_id']."'");
        }else{
            echo "\n<br>Respon Klaim Baru : ".$msg['metadata']['message'];
        }
        return $msg['metadata']['message'];
    }
    
    function UpdateDataPasien($nomor_rmlama,$nomor_kartu,$nomor_rm,$nama_pasien,$tgl_lahir,$gender){	
        $request ='{
                        "metadata": {
                            "method": "update_patient",
                            "nomor_rm": "'.$nomor_rmlama.'"
                        },
                        "data": {
                            "nomor_kartu": "'.$nomor_kartu.'",
                            "nomor_rm": "'.$nomor_rm.'",
                            "nama_pasien": "'.$nama_pasien.'",
                            "tgl_lahir": "'.$tgl_lahir.'",
                            "gender": "'.$gender.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Update Data Pasien : ".$msg['metadata']['message'];
    }
    
    function HapusDataPasien($nomor_rm,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method": "delete_patient"
                        },
                        "data": {
                            "nomor_rm": "'.$nomor_rm.'",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Hapus Data Pasien : ".$msg['metadata']['message'];
    }
    
    function UpdateDataKlaim($nomor_sep,$nomor_kartu,$tgl_masuk,$tgl_pulang,$jenis_rawat,$kelas_rawat,$adl_sub_acute,
                            $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                            $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg,
                            $tarif_poli_eks,$nama_dokter,$kode_tarif,$payor_id,$payor_cd,$cob_cd,$coder_nik,$norawat,$sistole,$diastole,$asalrujukan){	
        
        $prosedur_non_bedah=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter Paramedis' and nm_perawatan not like '%terapi%'")+
                            getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter Paramedis' and nm_perawatan not like '%terapi%'");
        if($prosedur_non_bedah==""){
            $prosedur_non_bedah="0";
        }
        $prosedur_bedah=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Operasi'");
        if($prosedur_bedah==""){
            $prosedur_bedah="0";
        }
        $konsultasi=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter'")+
                     getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter'"));
        if($konsultasi==""){
            $konsultasi="0";
        }
        $tenaga_ahli=0;
        if($tenaga_ahli==""){
            $tenaga_ahli="0";
        }
        $keperawatan=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Paramedis'")+
                      getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Paramedis'"));
        if($keperawatan==""){
            $keperawatan="0";
        }
        $radiologi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Radiologi'");
        if($radiologi==""){
            $radiologi="0";
        }
        $laboratorium=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Laborat'");
        if($laboratorium==""){
            $laboratorium="0";
        }
        $kamar=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Kamar'");
        if($kamar==""){
            $kamar="0";
        }
        $obat_kronis=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where nm_perawatan like '%kronis%' and no_rawat='".$norawat."' and status='Obat'");
        $obat_kemoterapi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where nm_perawatan like '%kemo%' and no_rawat='".$norawat."' and status='Obat'");
        $obat=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Obat'")+
               getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Retur Obat'")+
               getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Resep Pulang'")-$obat_kronis-$obat_kemoterapi);
        if($obat==""){
            $obat="0";
        }        
        if($obat_kemoterapi==""){
            $obat_kemoterapi="0";
        }        
        if($obat_kronis==""){
            $obat_kronis="0";
        }        
        $bmhp=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Tambahan'");
        if($bmhp==""){
            $bmhp="0";
        }
        $sewa_alat=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Harian'")+
                    getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Service'"));
        if($sewa_alat==""){
            $sewa_alat="0";
        }
        $rehabilitasi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter Paramedis' and nm_perawatan like '%terapi%'")+
                            getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter Paramedis' and nm_perawatan like '%terapi%'");
        if($rehabilitasi==""){
            $rehabilitasi="0";
        }
        
        $hasilcorona=bukaquery(
                "select pemulasaraan_jenazah,if(pemulasaraan_jenazah='Ya',1,0) as ytpemulasaraan_jenazah, 
                kantong_jenazah,if(kantong_jenazah='Ya',1,0) as ytkantong_jenazah, 
                peti_jenazah,if(peti_jenazah='Ya',1,0) as ytpeti_jenazah,  
                plastik_erat,if(plastik_erat='Ya',1,0) as ytplastik_erat,  
                desinfektan_jenazah,if(desinfektan_jenazah='Ya',1,0) as ytdesinfektan_jenazah,   
                mobil_jenazah,if(mobil_jenazah='Ya',1,0) as ytmobil_jenazah,    
                desinfektan_mobil_jenazah,if(desinfektan_mobil_jenazah='Ya',1,0) as ytdesinfektan_mobil_jenazah,  
                covid19_status_cd,if(covid19_status_cd='ODP',1,if(covid19_status_cd='PDP',2,3)) as ytcovid19_status_cd, 
                nomor_kartu_t, episodes1, episodes2,episodes3, episodes4, episodes5, episodes6, 
                covid19_cc_ind,if(covid19_cc_ind='Ya',1,0) as ytcovid19_cc_ind 
                from perawatan_corona where no_rawat='".$norawat."'");
        if($bariscorona = mysqli_fetch_array($hasilcorona)) {
            $episodes1 = $bariscorona["episodes1"];
            $episodes2 = $bariscorona["episodes2"];
            $episodes3 = $bariscorona["episodes3"];
            $episodes4 = $bariscorona["episodes4"];
            $episodes5 = $bariscorona["episodes5"];
            $episodes6 = $bariscorona["episodes6"];
            $episodes  = ($episodes1==0?"":"1;$episodes1#").($episodes2==0?"":"2;$episodes2#").($episodes3==0?"":"3;$episodes3#").($episodes4==0?"":"4;$episodes4#").($episodes5==0?"":"5;$episodes5#").($episodes6==0?"":"6;$episodes6#");  
            $episodes  = substr($episodes, 0, -1);
            $request ='{
                            "metadata": {
                                "method": "set_claim_data",
                                "nomor_sep": "'.$nomor_sep.'"
                            },
                            "data": {
                                "nomor_sep": "'.$nomor_sep.'",
                                "nomor_kartu": "'.$nomor_kartu.'",
                                "tgl_masuk": "'.$tgl_masuk.'",
                                "tgl_pulang": "'.$tgl_pulang.'",
                                "cara_masuk": "'.$asalrujukan.'",
                                "jenis_rawat": "'.$jenis_rawat.'",
                                "kelas_rawat": "'.$kelas_rawat.'",
                                "adl_sub_acute": "'.$adl_sub_acute.'",
                                "adl_chronic": "'.$adl_chronic.'",
                                "icu_indikator": "'.$icu_indikator.'",
                                "icu_los": "'.$icu_los.'",
                                "ventilator_hour": "'.$ventilator_hour.'",
                                "upgrade_class_ind": "'.$upgrade_class_ind.'",
                                "upgrade_class_class": "'.$upgrade_class_class.'",
                                "upgrade_class_los": "'.$upgrade_class_los.'",
                                "add_payment_pct": "'.$add_payment_pct.'",
                                "birth_weight": "'.$birth_weight.'",
                                "sistole": '.$sistole.',
                                "diastole": '.$diastole.',
                                "discharge_status": "'.$discharge_status.'",
                                "tarif_rs": {
                                    "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                    "prosedur_bedah": "'.$prosedur_bedah.'",
                                    "konsultasi": "'.$konsultasi.'",
                                    "tenaga_ahli": "'.$tenaga_ahli.'",
                                    "keperawatan": "'.$keperawatan.'",
                                    "penunjang": "0",
                                    "radiologi": "'.$radiologi.'",
                                    "laboratorium": "'.$laboratorium.'",
                                    "pelayanan_darah": "0",
                                    "rehabilitasi": "'.$rehabilitasi.'",
                                    "kamar": "'.($kamar+$tarif_poli_eks).'",
                                    "rawat_intensif": "0",
                                    "obat": "'.$obat.'",
                                    "obat_kronis": "'.$obat_kronis.'",
                                    "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                    "alkes": "0",
                                    "bmhp": "'.$bmhp.'",
                                    "sewa_alat": "'.$sewa_alat.'"
                                 },
                                "pemulasaraan_jenazah": "'.$bariscorona["ytpemulasaraan_jenazah"].'", 
                                "kantong_jenazah": "'.$bariscorona["ytkantong_jenazah"].'", 
                                "peti_jenazah": "'.$bariscorona["ytpeti_jenazah"].'", 
                                "plastik_erat": "'.$bariscorona["ytplastik_erat"].'", 
                                "desinfektan_jenazah": "'.$bariscorona["ytdesinfektan_jenazah"].'", 
                                "mobil_jenazah": "'.$bariscorona["ytmobil_jenazah"].'", 
                                "desinfektan_mobil_jenazah": "'.$bariscorona["ytdesinfektan_mobil_jenazah"].'", 
                                "covid19_status_cd": "'.$bariscorona["ytcovid19_status_cd"].'", 
                                "nomor_kartu_t": "'.$bariscorona["nomor_kartu_t"].'", 
                                "episodes": "'.$episodes.'",
                                "covid19_cc_ind": "'.$bariscorona["ytcovid19_cc_ind"].'",
                                "tarif_poli_eks": "'.$tarif_poli_eks.'",
                                "nama_dokter": "'.$nama_dokter.'",
                                "kode_tarif": "'.$kode_tarif.'",
                                "payor_id": "71",
                                "payor_cd": "JAMINAN COVID-19",
                                "cob_cd": "'.$cob_cd.'",
                                "coder_nik": "'.$coder_nik.'"
                            }
                       }';
        }else{
            $request ='{
                            "metadata": {
                                "method": "set_claim_data",
                                "nomor_sep": "'.$nomor_sep.'"
                            },
                            "data": {
                                "nomor_sep": "'.$nomor_sep.'",
                                "nomor_kartu": "'.$nomor_kartu.'",
                                "tgl_masuk": "'.$tgl_masuk.'",
                                "tgl_pulang": "'.$tgl_pulang.'",
                                "jenis_rawat": "'.$jenis_rawat.'",
                                "kelas_rawat": "'.$kelas_rawat.'",
                                "adl_sub_acute": "'.$adl_sub_acute.'",
                                "adl_chronic": "'.$adl_chronic.'",
                                "icu_indikator": "'.$icu_indikator.'",
                                "icu_los": "'.$icu_los.'",
                                "ventilator_hour": "'.$ventilator_hour.'",
                                "upgrade_class_ind": "'.$upgrade_class_ind.'",
                                "upgrade_class_class": "'.$upgrade_class_class.'",
                                "upgrade_class_los": "'.$upgrade_class_los.'",
                                "add_payment_pct": "'.$add_payment_pct.'",
                                "birth_weight": "'.$birth_weight.'",
                                "sistole": '.$sistole.',
                                "diastole": '.$diastole.',
                                "discharge_status": "'.$discharge_status.'",
                                "tarif_rs": {
                                    "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                    "prosedur_bedah": "'.$prosedur_bedah.'",
                                    "konsultasi": "'.$konsultasi.'",
                                    "tenaga_ahli": "'.$tenaga_ahli.'",
                                    "keperawatan": "'.$keperawatan.'",
                                    "penunjang": "0",
                                    "radiologi": "'.$radiologi.'",
                                    "laboratorium": "'.$laboratorium.'",
                                    "pelayanan_darah": "0",
                                    "rehabilitasi": "0",
                                    "kamar": "'.($kamar+$tarif_poli_eks).'",
                                    "rawat_intensif": "0",
                                    "obat": "'.$obat.'",
                                    "obat_kronis": "'.$obat_kronis.'",
                                    "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                    "alkes": "0",
                                    "bmhp": "'.$bmhp.'",
                                    "sewa_alat": "'.$sewa_alat.'"
                                 },
                                "tarif_poli_eks": "0",
                                "nama_dokter": "'.$nama_dokter.'",
                                "kode_tarif": "'.$kode_tarif.'",
                                "payor_id": "3",
                                "payor_cd": "JKN",
                                "cob_cd": "'.$cob_cd.'",
                                "coder_nik": "'.$coder_nik.'"
                            }
                       }';
        }
            
        //echo "Data : ".$request;
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_data_terkirim", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_data_terkirim","'".$nomor_sep."','".$coder_nik."'");
            SetDiagnosaDRG($nomor_sep, $diagnosa);
            SetProsedurDRG($nomor_sep, $procedure);
            if(GroupingDRG($nomor_sep)=="Ok"){
                InacBGToDRG($nomor_sep,$diagnosainacbg,$procedureinacbg);
                GroupingStage1($nomor_sep,$coder_nik);
            }
        }else{
            echo "\n<br>Respon Update Klaim : ".$msg['metadata']['message'];
        }
    }
    
    function UpdateDataKlaimInternal($nomor_sep,$nomor_kartu,$tgl_masuk,$tgl_pulang,$jenis_rawat,$kelas_rawat,$adl_sub_acute,
                            $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                            $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg,
                            $tarif_poli_eks,$nama_dokter,$kode_tarif,$payor_id,$payor_cd,$cob_cd,$coder_nik,$norawat,$sistole,$diastole,$asalrujukan){	
        
        $prosedur_non_bedah=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter Paramedis' and nm_perawatan not like '%terapi%'")+
                            getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter Paramedis' and nm_perawatan not like '%terapi%'");
        if($prosedur_non_bedah==""){
            $prosedur_non_bedah="0";
        }
        $prosedur_bedah=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Operasi'");
        if($prosedur_bedah==""){
            $prosedur_bedah="0";
        }
        $konsultasi=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter'")+
                     getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter'"));
        if($konsultasi==""){
            $konsultasi="0";
        }
        $tenaga_ahli=0;
        if($tenaga_ahli==""){
            $tenaga_ahli="0";
        }
        $keperawatan=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Paramedis'")+
                      getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Paramedis'"));
        if($keperawatan==""){
            $keperawatan="0";
        }
        $radiologi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Radiologi'");
        if($radiologi==""){
            $radiologi="0";
        }
        $laboratorium=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Laborat'");
        if($laboratorium==""){
            $laboratorium="0";
        }
        $kamar=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Kamar'");
        if($kamar==""){
            $kamar="0";
        }
        $obat_kronis=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where nm_perawatan like '%kronis%' and no_rawat='".$norawat."' and status='Obat'");
        $obat_kemoterapi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where nm_perawatan like '%kemo%' and no_rawat='".$norawat."' and status='Obat'");
        $obat=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Obat'")+
               getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Retur Obat'")+
               getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Resep Pulang'")-$obat_kronis-$obat_kemoterapi);
        if($obat==""){
            $obat="0";
        }        
        if($obat_kemoterapi==""){
            $obat_kemoterapi="0";
        }        
        if($obat_kronis==""){
            $obat_kronis="0";
        }        
        $bmhp=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Tambahan'");
        if($bmhp==""){
            $bmhp="0";
        }
        $sewa_alat=(getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Harian'")+
                    getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Service'"));
        if($sewa_alat==""){
            $sewa_alat="0";
        }
        $rehabilitasi=getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ralan Dokter Paramedis' and nm_perawatan like '%terapi%'")+
                            getOne("select if(sum(totalbiaya)='','0',sum(totalbiaya)) from billing where no_rawat='".$norawat."' and status='Ranap Dokter Paramedis' and nm_perawatan like '%terapi%'");
        if($rehabilitasi==""){
            $rehabilitasi="0";
        }
        
        $hasilcorona=bukaquery(
                "select pemulasaraan_jenazah,if(pemulasaraan_jenazah='Ya',1,0) as ytpemulasaraan_jenazah, 
                kantong_jenazah,if(kantong_jenazah='Ya',1,0) as ytkantong_jenazah, 
                peti_jenazah,if(peti_jenazah='Ya',1,0) as ytpeti_jenazah,  
                plastik_erat,if(plastik_erat='Ya',1,0) as ytplastik_erat,  
                desinfektan_jenazah,if(desinfektan_jenazah='Ya',1,0) as ytdesinfektan_jenazah,   
                mobil_jenazah,if(mobil_jenazah='Ya',1,0) as ytmobil_jenazah,    
                desinfektan_mobil_jenazah,if(desinfektan_mobil_jenazah='Ya',1,0) as ytdesinfektan_mobil_jenazah,  
                covid19_status_cd,if(covid19_status_cd='ODP',1,if(covid19_status_cd='PDP',2,3)) as ytcovid19_status_cd, 
                nomor_kartu_t, episodes1, episodes2,episodes3, episodes4, episodes5, episodes6, 
                covid19_cc_ind,if(covid19_cc_ind='Ya',1,0) as ytcovid19_cc_ind 
                from perawatan_corona where no_rawat='".$norawat."'");
        if($bariscorona = mysqli_fetch_array($hasilcorona)) {
            $episodes1 = $bariscorona["episodes1"];
            $episodes2 = $bariscorona["episodes2"];
            $episodes3 = $bariscorona["episodes3"];
            $episodes4 = $bariscorona["episodes4"];
            $episodes5 = $bariscorona["episodes5"];
            $episodes6 = $bariscorona["episodes6"];
            $episodes  = ($episodes1==0?"":"1;$episodes1#").($episodes2==0?"":"2;$episodes2#").($episodes3==0?"":"3;$episodes3#").($episodes4==0?"":"4;$episodes4#").($episodes5==0?"":"5;$episodes5#").($episodes6==0?"":"6;$episodes6#");  
            $episodes  = substr($episodes, 0, -1);
            $request ='{
                            "metadata": {
                                "method": "set_claim_data",
                                "nomor_sep": "'.$nomor_sep.'"
                            },
                            "data": {
                                "nomor_sep": "'.$nomor_sep.'",
                                "nomor_kartu": "'.$nomor_kartu.'",
                                "tgl_masuk": "'.$tgl_masuk.'",
                                "tgl_pulang": "'.$tgl_pulang.'",
                                "cara_masuk": "'.$asalrujukan.'",
                                "jenis_rawat": "'.$jenis_rawat.'",
                                "kelas_rawat": "'.$kelas_rawat.'",
                                "adl_sub_acute": "'.$adl_sub_acute.'",
                                "adl_chronic": "'.$adl_chronic.'",
                                "icu_indikator": "'.$icu_indikator.'",
                                "icu_los": "'.$icu_los.'",
                                "ventilator_hour": "'.$ventilator_hour.'",
                                "upgrade_class_ind": "'.$upgrade_class_ind.'",
                                "upgrade_class_class": "'.$upgrade_class_class.'",
                                "upgrade_class_los": "'.$upgrade_class_los.'",
                                "add_payment_pct": "'.$add_payment_pct.'",
                                "birth_weight": "'.$birth_weight.'",
                                "sistole": '.$sistole.',
                                "diastole": '.$diastole.',
                                "discharge_status": "'.$discharge_status.'",
                                "tarif_rs": {
                                    "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                    "prosedur_bedah": "'.$prosedur_bedah.'",
                                    "konsultasi": "'.$konsultasi.'",
                                    "tenaga_ahli": "'.$tenaga_ahli.'",
                                    "keperawatan": "'.$keperawatan.'",
                                    "penunjang": "0",
                                    "radiologi": "'.$radiologi.'",
                                    "laboratorium": "'.$laboratorium.'",
                                    "pelayanan_darah": "0",
                                    "rehabilitasi": "'.$rehabilitasi.'",
                                    "kamar": "'.($kamar+$tarif_poli_eks).'",
                                    "rawat_intensif": "0",
                                    "obat": "'.$obat.'",
                                    "obat_kronis": "'.$obat_kronis.'",
                                    "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                    "alkes": "0",
                                    "bmhp": "'.$bmhp.'",
                                    "sewa_alat": "'.$sewa_alat.'"
                                 },
                                "pemulasaraan_jenazah": "'.$bariscorona["ytpemulasaraan_jenazah"].'", 
                                "kantong_jenazah": "'.$bariscorona["ytkantong_jenazah"].'", 
                                "peti_jenazah": "'.$bariscorona["ytpeti_jenazah"].'", 
                                "plastik_erat": "'.$bariscorona["ytplastik_erat"].'", 
                                "desinfektan_jenazah": "'.$bariscorona["ytdesinfektan_jenazah"].'", 
                                "mobil_jenazah": "'.$bariscorona["ytmobil_jenazah"].'", 
                                "desinfektan_mobil_jenazah": "'.$bariscorona["ytdesinfektan_mobil_jenazah"].'", 
                                "covid19_status_cd": "'.$bariscorona["ytcovid19_status_cd"].'", 
                                "nomor_kartu_t": "'.$bariscorona["nomor_kartu_t"].'", 
                                "episodes": "'.$episodes.'",
                                "covid19_cc_ind": "'.$bariscorona["ytcovid19_cc_ind"].'",
                                "tarif_poli_eks": "'.$tarif_poli_eks.'",
                                "nama_dokter": "'.$nama_dokter.'",
                                "kode_tarif": "'.$kode_tarif.'",
                                "payor_id": "71",
                                "payor_cd": "JAMINAN COVID-19",
                                "cob_cd": "'.$cob_cd.'",
                                "coder_nik": "'.$coder_nik.'"
                            }
                       }';
        }else{
            $request ='{
                            "metadata": {
                                "method": "set_claim_data",
                                "nomor_sep": "'.$nomor_sep.'"
                            },
                            "data": {
                                "nomor_sep": "'.$nomor_sep.'",
                                "nomor_kartu": "'.$nomor_kartu.'",
                                "tgl_masuk": "'.$tgl_masuk.'",
                                "tgl_pulang": "'.$tgl_pulang.'",
                                "jenis_rawat": "'.$jenis_rawat.'",
                                "kelas_rawat": "'.$kelas_rawat.'",
                                "adl_sub_acute": "'.$adl_sub_acute.'",
                                "adl_chronic": "'.$adl_chronic.'",
                                "icu_indikator": "'.$icu_indikator.'",
                                "icu_los": "'.$icu_los.'",
                                "ventilator_hour": "'.$ventilator_hour.'",
                                "upgrade_class_ind": "'.$upgrade_class_ind.'",
                                "upgrade_class_class": "'.$upgrade_class_class.'",
                                "upgrade_class_los": "'.$upgrade_class_los.'",
                                "add_payment_pct": "'.$add_payment_pct.'",
                                "birth_weight": "'.$birth_weight.'",
                                "sistole": '.$sistole.',
                                "diastole": '.$diastole.',
                                "discharge_status": "'.$discharge_status.'",
                                "tarif_rs": {
                                    "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                    "prosedur_bedah": "'.$prosedur_bedah.'",
                                    "konsultasi": "'.$konsultasi.'",
                                    "tenaga_ahli": "'.$tenaga_ahli.'",
                                    "keperawatan": "'.$keperawatan.'",
                                    "penunjang": "0",
                                    "radiologi": "'.$radiologi.'",
                                    "laboratorium": "'.$laboratorium.'",
                                    "pelayanan_darah": "0",
                                    "rehabilitasi": "0",
                                    "kamar": "'.($kamar+$tarif_poli_eks).'",
                                    "rawat_intensif": "0",
                                    "obat": "'.$obat.'",
                                    "obat_kronis": "'.$obat_kronis.'",
                                    "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                    "alkes": "0",
                                    "bmhp": "'.$bmhp.'",
                                    "sewa_alat": "'.$sewa_alat.'"
                                 },
                                "tarif_poli_eks": "0",
                                "nama_dokter": "'.$nama_dokter.'",
                                "kode_tarif": "'.$kode_tarif.'",
                                "payor_id": "3",
                                "payor_cd": "JKN",
                                "cob_cd": "'.$cob_cd.'",
                                "coder_nik": "'.$coder_nik.'"
                            }
                       }';
        }
            
        //echo "Data : ".$request;
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_data_terkirim_internal", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_data_terkirim_internal","'".$nomor_sep."','".$coder_nik."'");
            SetDiagnosaDRG($nomor_sep, $diagnosa);
            SetProsedurDRG($nomor_sep, $procedure);
            if(GroupingDRG($nomor_sep)=="Ok"){
                InacBGToDRG($nomor_sep,$diagnosainacbg,$procedureinacbg);
                GroupingStage1Internal($nomor_sep,$coder_nik);
            }
        }else{
            echo "\n<br>Respon Update Klaim : ".$msg['metadata']['message'];
        }
    }
    
    function UpdateDataKlaim2($nomor_sep,$nomor_kartu,$tgl_masuk,$tgl_pulang,$jenis_rawat,$kelas_rawat,$adl_sub_acute,
                            $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                            $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg,
                            $tarif_poli_eks,$nama_dokter,$kode_tarif,$payor_id,$payor_cd,$cob_cd,$coder_nik,
                            $prosedur_non_bedah,$prosedur_bedah,$konsultasi,$tenaga_ahli,$keperawatan,$penunjang,
                            $radiologi,$laboratorium,$pelayanan_darah,$rehabilitasi,$kamar,$rawat_intensif,$obat,
                            $obat_kronis,$obat_kemoterapi,$alkes,$bmhp,$sewa_alat,$sistole,$diastole,$cara_masuk){	
        $request ='{
                        "metadata": {
                            "method": "set_claim_data",
                            "nomor_sep": "'.$nomor_sep.'"
                        },
                        "data": {
                            "nomor_sep": "'.$nomor_sep.'",
                            "nomor_kartu": "'.$nomor_kartu.'",
                            "tgl_masuk": "'.$tgl_masuk.'",
                            "tgl_pulang": "'.$tgl_pulang.'",
                            "cara_masuk": "'.$cara_masuk.'",
                            "jenis_rawat": "'.$jenis_rawat.'",
                            "kelas_rawat": "'.$kelas_rawat.'",
                            "adl_sub_acute": "'.$adl_sub_acute.'",
                            "adl_chronic": "'.$adl_chronic.'",
                            "icu_indikator": "'.$icu_indikator.'",
                            "icu_los": "'.$icu_los.'",
                            "ventilator_hour": "'.$ventilator_hour.'",
                            "upgrade_class_ind": "'.$upgrade_class_ind.'",
                            "upgrade_class_class": "'.$upgrade_class_class.'",
                            "upgrade_class_los": "'.$upgrade_class_los.'",
                            "add_payment_pct": "'.$add_payment_pct.'",
                            "birth_weight": "'.$birth_weight.'",
                            "sistole": '.$sistole.',
                            "diastole": '.$diastole.',
                            "discharge_status": "'.$discharge_status.'",
                            "tarif_rs": {
                                "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                "prosedur_bedah": "'.$prosedur_bedah.'",
                                "konsultasi": "'.$konsultasi.'",
                                "tenaga_ahli": "'.$tenaga_ahli.'",
                                "keperawatan": "'.$keperawatan.'",
                                "penunjang": "'.$penunjang.'",
                                "radiologi": "'.$radiologi.'",
                                "laboratorium": "'.$laboratorium.'",
                                "pelayanan_darah": "'.$pelayanan_darah.'",
                                "rehabilitasi": "'.$rehabilitasi.'",
                                "kamar": "'.$kamar.'",
                                "rawat_intensif": "'.$rawat_intensif.'",
                                "obat": "'.$obat.'",
                                "obat_kronis": "'.$obat_kronis.'",
                                "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                "alkes": "'.$alkes.'",
                                "bmhp": "'.$bmhp.'",
                                "sewa_alat": "'.$sewa_alat.'"
                             },
                            "tarif_poli_eks": "'.$tarif_poli_eks.'",
                            "nama_dokter": "'.$nama_dokter.'",
                            "kode_tarif": "'.$kode_tarif.'",
                            "payor_id": "'.$payor_id.'",
                            "payor_cd": "'.$payor_cd.'",
                            "cob_cd": "'.$cob_cd.'",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        //echo "Data : ".$request;
        $msg= Request($request);
        $respon="Berhasil";
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_data_terkirim2", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_data_terkirim2","'".$nomor_sep."','".$coder_nik."'");
            SetDiagnosaDRG($nomor_sep, $diagnosa);
            SetProsedurDRG($nomor_sep, $procedure);
            if(GroupingDRG($nomor_sep)=="Ok"){
                InacBGToDRG($nomor_sep,$diagnosainacbg,$procedureinacbg);
                GroupingStage12($nomor_sep,$coder_nik);
            }
            $respon="Berhasil";
        }else{
            $respon="Gagal";
            echo "\n<br>Respon Update Klaim : ".$msg['metadata']['message'];
        }
        return $respon;
    }
    
    function SetDiagnosaDRG($nomorsep,$diagnosa){	
        if($diagnosa!=""){
            $request ='{
                            "metadata": {
                                "method": "idrg_diagnosa_set",
                                "nomor_sep": "'.$nomorsep.'"
                            },
                            "data": {
                                "diagnosa": "#"
                            }
                       }';
            $msg= Request($request);
            $request ='{
                            "metadata": {
                                "method": "idrg_diagnosa_set",
                                "nomor_sep": "'.$nomorsep.'"
                            },
                            "data": {
                                "diagnosa": "'.$diagnosa.'"
                            }
                       }';
            $msg= Request($request);
            echo "\n<br>Respon Set Diagnosa DRG : ".$msg['metadata']['message'];
        }
    }
    
    function SetProsedurDRG($nomorsep,$prosedur){	
        if($prosedur!=""){
            $request ='{
                            "metadata": {
                                "method": "idrg_procedure_set",
                                "nomor_sep": "'.$nomorsep.'"
                            },
                            "data": {
                                "procedure": "#"
                            }
                       }';
            $msg= Request($request);
            $request ='{
                            "metadata": {
                                "method": "idrg_procedure_set",
                                "nomor_sep": "'.$nomorsep.'"
                            },
                            "data": {
                                "procedure": "'.$prosedur.'"
                            }
                       }';
            $msg= Request($request);
            echo "\n<br>Respon Set Prosedur DRG : ".$msg['metadata']['message'];
        }
    }
    
    function UpdateDataKlaim3($nomor_sep,$nomor_kartu,$tgl_masuk,$tgl_pulang,$jenis_rawat,$kelas_rawat,$adl_sub_acute,
                            $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                            $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg,
                            $tarif_poli_eks,$nama_dokter,$kode_tarif,$payor_id,$payor_cd,$cob_cd,$coder_nik,
                            $prosedur_non_bedah,$prosedur_bedah,$konsultasi,$tenaga_ahli,$keperawatan,$penunjang,
                            $radiologi,$laboratorium,$pelayanan_darah,$rehabilitasi,$kamar,$rawat_intensif,$obat,
                            $obat_kronis,$obat_kemoterapi,$alkes,$bmhp,$sewa_alat,$pemulasaraan_jenazah,$kantong_jenazah, 
                            $peti_jenazah,$plastik_erat,$desinfektan_jenazah,$mobil_jenazah,$desinfektan_mobil_jenazah,
                            $covid19_status_cd,$nomor_kartu_t,$episodes,$covid19_cc_ind,$sistole,$diastole,$cara_masuk){	
        $request ='{
                        "metadata": {
                            "method": "set_claim_data",
                            "nomor_sep": "'.$nomor_sep.'"
                        },
                        "data": {
                            "nomor_sep": "'.$nomor_sep.'",
                            "nomor_kartu": "'.$nomor_kartu.'",
                            "tgl_masuk": "'.$tgl_masuk.'",
                            "tgl_pulang": "'.$tgl_pulang.'",
                            "cara_masuk": "'.$cara_masuk.'",
                            "jenis_rawat": "'.$jenis_rawat.'",
                            "kelas_rawat": "'.$kelas_rawat.'",
                            "adl_sub_acute": "'.$adl_sub_acute.'",
                            "adl_chronic": "'.$adl_chronic.'",
                            "icu_indikator": "'.$icu_indikator.'",
                            "icu_los": "'.$icu_los.'",
                            "ventilator_hour": "'.$ventilator_hour.'",
                            "upgrade_class_ind": "'.$upgrade_class_ind.'",
                            "upgrade_class_class": "'.$upgrade_class_class.'",
                            "upgrade_class_los": "'.$upgrade_class_los.'",
                            "add_payment_pct": "'.$add_payment_pct.'",
                            "birth_weight": "'.$birth_weight.'",
                            "sistole": '.$sistole.',
                            "diastole": '.$diastole.',
                            "discharge_status": "'.$discharge_status.'",
                            "tarif_rs": {
                                "prosedur_non_bedah": "'.$prosedur_non_bedah.'",
                                "prosedur_bedah": "'.$prosedur_bedah.'",
                                "konsultasi": "'.$konsultasi.'",
                                "tenaga_ahli": "'.$tenaga_ahli.'",
                                "keperawatan": "'.$keperawatan.'",
                                "penunjang": "'.$penunjang.'",
                                "radiologi": "'.$radiologi.'",
                                "laboratorium": "'.$laboratorium.'",
                                "pelayanan_darah": "'.$pelayanan_darah.'",
                                "rehabilitasi": "'.$rehabilitasi.'",
                                "kamar": "'.$kamar.'",
                                "rawat_intensif": "'.$rawat_intensif.'",
                                "obat": "'.$obat.'",
                                "obat_kronis": "'.$obat_kronis.'",
                                "obat_kemoterapi": "'.$obat_kemoterapi.'",
                                "alkes": "'.$alkes.'",
                                "bmhp": "'.$bmhp.'",
                                "sewa_alat": "'.$sewa_alat.'"
                             },
                            "pemulasaraan_jenazah": "'.$pemulasaraan_jenazah.'", 
                            "kantong_jenazah": "'.$kantong_jenazah.'", 
                            "peti_jenazah": "'.$peti_jenazah.'", 
                            "plastik_erat": "'.$plastik_erat.'", 
                            "desinfektan_jenazah": "'.$desinfektan_jenazah.'", 
                            "mobil_jenazah": "'.$mobil_jenazah.'", 
                            "desinfektan_mobil_jenazah": "'.$desinfektan_mobil_jenazah.'", 
                            "covid19_status_cd": "'.$covid19_status_cd.'", 
                            "nomor_kartu_t": "'.$nomor_kartu_t.'", 
                            "episodes": "'.$episodes.'",
                            "covid19_cc_ind": "'.$covid19_cc_ind.'",
                            "tarif_poli_eks": "'.$tarif_poli_eks.'",
                            "nama_dokter": "'.$nama_dokter.'",
                            "kode_tarif": "'.$kode_tarif.'",
                            "payor_id": "'.$payor_id.'",
                            "payor_cd": "'.$payor_cd.'",
                            "cob_cd": "'.$cob_cd.'",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        //echo "Data : ".$request;
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_data_terkirim2", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_data_terkirim2","'".$nomor_sep."','".$coder_nik."'");
            SetDiagnosaDRG($nomor_sep, $diagnosa);
            SetProsedurDRG($nomor_sep, $procedure);
            if(GroupingDRG($nomor_sep)=="Ok"){
                InacBGToDRG($nomor_sep,$diagnosainacbg,$procedureinacbg);
                GroupingStage13($nomor_sep,$coder_nik);
            }
        }else{
            echo "\n<br>Respon Update Klaim : ".$msg['metadata']['message'];
        }
    }
    
    function UpdateDataProsedur($nomor_sep,$procedure,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method": "set_claim_data",
                            "nomor_sep": "'.$nomor_sep.'",
                        },
                        "data": {
                            "procedure": "'.$procedure.'",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Update Prosedur : ".$msg['metadata']['message'];
    }
    
    function HapusSemuaProsedur($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method": "set_claim_data",
                            "nomor_sep": "'.$nomor_sep.'"
                        },
                        "data": {
                            "procedure_inagrouper": "#",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Hapus Prosedur : ".$msg['metadata']['message'];
    }
    
    function HapusSemuaDiagnosa($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method": "set_claim_data",
                            "nomor_sep": "'.$nomor_sep.'"
                        },
                        "data": {
                            "diagnosa_inagrouper": "#",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Hapus Diangnosa : ".$msg['metadata']['message'];
    }
    
    function GroupingDRG($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"1",
                            "grouper":"idrg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Grouping DRG : ".$msg['metadata']['message'];
        $pesan="Gagal";
        if($msg['metadata']['message']=="Ok"){
            $pesan=$msg['metadata']['message'];
            $request ='{
                            "metadata": {
                                "method":"idrg_grouper_final"
                            },
                            "data": {
                                "nomor_sep":"'.$nomor_sep.'"
                            }
                       }';
            $msg= Request($request);
            echo "\n<br>Respon Final DRG : ".$msg['metadata']['message'];
        }
        return $pesan;
    }
    
    function GroupingStage1($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"1",
                            "grouper": "inacbg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_grouping_stage1", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_grouping_stage1","'".$nomor_sep."','".$msg['response_inacbg']['cbg']['code']."','".$msg['response_inacbg']['cbg']['description']."','".validangka($msg['response_inacbg']['tariff'])."'");
            FinalisasiKlaim($nomor_sep,$coder_nik);
        }else{
            echo "\n<br>Respon Grouping Inacbg : ".$msg['metadata']['message'];
        }
    }
    
    function GroupingStage1Internal($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"1",
                            "grouper": "inacbg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_grouping_stage1_internal", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_grouping_stage1_internal","'".$nomor_sep."','".$msg['response_inacbg']['cbg']['code']."','".$msg['response_inacbg']['cbg']['description']."','".validangka($msg['response_inacbg']['tariff'])."'");
            FinalisasiKlaim($nomor_sep,$coder_nik);
        }else{
            echo "\n<br>Respon Grouping INACBG : ".$msg['metadata']['message'];
        }
    }
    
    function InacBGToDRG($nomor_sep,$diagnosainacbg,$procedureinacbg){	
        $request ='{
                    "metadata": {
                        "method": "idrg_to_inacbg_import"
                    },
                    "data": {
                        "nomor_sep": "'.$nomor_sep.'"
                    }
                }';
        $msg= Request($request);
        echo "\n<br>Respon Import DRG To CBG : ".$msg['metadata']['message'];
        if($msg['metadata']['message']=="Ok"){
            if($diagnosainacbg!=""){
                $request ='{
                                "metadata": {
                                    "method": "inacbg_diagnosa_set",
                                    "nomor_sep": "'.$nomor_sep.'"
                                },
                                "data": {
                                    "diagnosa": "#"
                                }
                           }';
                $msg= Request($request);
                $request ='{
                                "metadata": {
                                    "method": "inacbg_diagnosa_set",
                                    "nomor_sep": "'.$nomor_sep.'"
                                },
                                "data": {
                                    "diagnosa": "'.$diagnosainacbg.'"
                                }
                           }';
                $msg= Request($request);
                echo "\n<br>Respon Set Diagnosa CBG : ".$msg['metadata']['message'];
            }
               
            if($procedureinacbg!=""){
                $request ='{
                                "metadata": {
                                    "method": "inacbg_procedure_set",
                                    "nomor_sep": "'.$nomor_sep.'"
                                },
                                "data": {
                                    "procedure": "#"
                                }
                           }';
                $msg= Request($request);
                $request ='{
                                "metadata": {
                                    "method": "inacbg_procedure_set",
                                    "nomor_sep": "'.$nomor_sep.'"
                                },
                                "data": {
                                    "procedure": "'.$procedureinacbg.'"
                                }
                           }';
                $msg= Request($request);
                echo "\n<br>Respon set Procedure INACBG : ".$msg['metadata']['message'];
            }
        }
    }
    
    function GroupingStage12($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"1",
                            "grouper": "inacbg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_grouping_stage12", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_grouping_stage12","'".$nomor_sep."','".$msg['response_inacbg']['cbg']['code']."','".$msg['response_inacbg']['cbg']['description']."','".validangka($msg['response_inacbg']['tariff'])."'");
            FinalisasiKlaim($nomor_sep,$coder_nik);
        }else{
            echo "\n<br>Respon Grouping INACBG : ".$msg['metadata']['message'];
        }
    }
    
    function GroupingStage13($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"1",
                            "grouper": "inacbg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            Hapus2("inacbg_grouping_stage12", "no_sep='".$nomor_sep."'");
            InsertData2("inacbg_grouping_stage12","'".$nomor_sep."','".$msg['response_inacbg']['cbg']['code']."','".$msg['response_inacbg']['cbg']['description']."','".validangka($msg['response_inacbg']['tariff'])."'");
            FinalisasiKlaim($nomor_sep,$coder_nik);
        }else{
            echo "\n<br>Respon Grouping INACBG : ".$msg['metadata']['message'];
        }
    }
    
    function GroupingStage2($nomor_sep,$special_cmg){	
        $request ='{
                        "metadata": {
                            "method":"grouper",
                            "stage":"2",
                            "grouper": "inacbg"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'",
                            "special_cmg": "'.$special_cmg.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
        echo "\n<br>Respon Grouping INACBG : ".$msg['metadata']['message'];
    }
    
    function FinalisasiKlaim($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"inacbg_grouper_final"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        $request ='{
                        "metadata": {
                            "method":"claim_final"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'",
                            "coder_nik": "'.$coder_nik.'"
                        }
                   }';
        $msg= Request($request);
        if($msg['metadata']['message']=="Ok"){
            KirimKlaimIndividualKeDC($nomor_sep);
        }else{
            echo "\n<br>Respon Final Klaim INACBG : ".$msg['metadata']['message'];
        }
    }
    
    function EditUlangKlaim($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method":"reedit_claim"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        //echo "\n<br>Respon Edit Ulang Klaim : ".$msg['metadata']['message'];
        $request ='{
                        "metadata": {
                            "method":"idrg_grouper_reedit"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        //echo "\n<br>Respon Edit Ulang Grouping IDRG : ".$msg['metadata']['message'];
        $request ='{
                        "metadata": {
                            "method":"inacbg_grouper_reedit"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        //echo "\n<br>Respon Edit Ulang Grouping INACBG : ".$msg['metadata']['message'];
    }
    
    function KirimKlaimPeriodeKeDC($start_dt,$stop_dt,$jenis_rawat){	
        $request ='{
                        "metadata": {
                            "method":"send_claim"
                        },
                        "data": {
                            "start_dt":"'.$start_dt.'",
                            "stop_dt":"'.$stop_dt.'",
                            "jenis_rawat":"'.$jenis_rawat.'",
                            "date_type":"2"
                        }
                   }';
        $msg= Request($request);
        echo "\n<br>Respon Kirim Ke Data Center : ".$msg['metadata']['message'];
    }
    
    function KirimKlaimIndividualKeDC($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method":"send_claim_individual"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function MenarikDataKlaimPeriode($start_dt,$stop_dt,$jenis_rawat){	
        $request ='{
                        "metadata": {
                            "method":"pull_claim"
                        },
                        "data": {
                            "start_dt":"'.$start_dt.'",
                            "stop_dt":"'.$stop_dt.'",
                            "jenis_rawat":"'.$jenis_rawat.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function MengambilDataDetailPerklaim($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method":"get_claim_data"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function MengambilSetatusPerklaim($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method":"get_claim_status"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function MenghapusKlaim($nomor_sep,$coder_nik){	
        $request ='{
                        "metadata": {
                            "method":"delete_claim"
                        },
                        "data": {
                            "nomor_sep":"'.$nomor_sep.'",
                            "coder_nik":"'.$coder_nik.'"
                        }
                  }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function CetakKlaim($nomor_sep){	
        $request ='{
                        "metadata": {
                            "method": "claim_print"
                        },
                        "data": {
                            "nomor_sep": "'.$nomor_sep.'"
                        }
                   }';
        $msg= Request($request);
        echo $msg['metadata']['message']."";
    }
    
    function Request($request){
        //echo "<br><br>".$request;
        $json = mc_encrypt ($request, getKey());  
        $header = array("Content-Type: application/x-www-form-urlencoded");        
        $ch = curl_init();
        curl_setopt($ch, CURLOPT_URL, getUrlWS());
        curl_setopt($ch, CURLOPT_HEADER, 0);
        curl_setopt($ch, CURLOPT_RETURNTRANSFER, 1);
        curl_setopt($ch, CURLOPT_HTTPHEADER,$header);
        curl_setopt($ch, CURLOPT_POST, 1);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $json);
        $response = curl_exec($ch);
        $galat    = curl_error($ch);
        curl_close($ch);
        if(($response===false)||($response=="")){
            return array("metadata"=>array("code"=>"500","message"=>"Gagal terhubung ke E-Klaim ".$galat));
        }
        $first = strpos($response, "\n")+1;
        $last = strrpos($response, "\n")-1;
        $hasilresponse = substr($response,$first,strlen($response) - $first - $last);
        $hasildecrypt = mc_decrypt($hasilresponse, getKey());
        //echo "<br><br>".$hasildecrypt;
        $msg = json_decode($hasildecrypt,true);
        if(!is_array($msg)){
            return array("metadata"=>array("code"=>"500","message"=>"Respon E-Klaim tidak dapat dibaca"));
        }
        return $msg;
    }
?>
