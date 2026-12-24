<?php
    /*
     * Worker trigger bridging (pengganti service Java KhanzaHMSService...). Hanya untuk CLI.
     *   php bridging_worker.php [--sekali] [--paksa] [--layanan=nama] [--bawel]
     * Baca conf/bridging_config.php. Mode bawaan "kering": tidak mengirim dan tidak mengubah database.
     * Tiap layanan punya jadwal sendiri (FKTP tiap "interval" detik = 60; ERM tiap 300 detik, PCare 600, Satu Sehat 240, bisa diubah dengan "interval" di
     * pengaturan layanan). Jadwal mengikuti jam dinding. --paksa menjalankan layanan aktif sekarang juga, tanpa menunggu jadwal.
     * Satu worker saja yang boleh berjalan (kunci berkas), jadi aman dijalankan cron tiap menit dengan --sekali.
     */
    require_once(__DIR__."/lib.php");
    chdir(__DIR__);
    require_once(__DIR__."/../conf/conf.php"); // $db_hostname, $db_username, $db_password, $db_name (lingkup global)

    $opsi = array("sekali"=>false, "paksa"=>false, "layanan"=>"", "bawel"=>false);
    foreach(array_slice($argv, 1) as $a){
        if($a==="--sekali"){ $opsi["sekali"] = true; }
        elseif($a==="--bawel"){ $opsi["bawel"] = true; }
        elseif($a==="--paksa"){ $opsi["paksa"] = true; }
        elseif(strpos($a, "--layanan=")===0){ $opsi["layanan"] = substr($a, 10); }
        else{ fwrite(STDERR, "Opsi tidak dikenal: ".$a."\n"); exit(2); }
    }
    define("BR_BAWEL", $opsi["bawel"]);

    $cfg = br_config();
    date_default_timezone_set($cfg["zona_waktu"]);

    $katalog = array(
        "mobilejkn_fktp" => array("berkas"=>"mobilejkn_fktp.php", "fungsi"=>"br_job_mobilejkn_fktp", "nama"=>"Mobile JKN FKTP (antrean non-BPJS)", "interval"=>0),
        "mobilejkn_erm"  => array("berkas"=>"mobilejkn_erm.php",  "fungsi"=>"br_job_mobilejkn_erm",  "nama"=>"Mobile JKN ERM (antrean JKN, task 1-7, batal)", "interval"=>300),
        "pcare"          => array("berkas"=>"pcare.php",          "fungsi"=>"br_job_pcare",          "nama"=>"PCare (pendaftaran, kunjungan, obat, tindakan)", "interval"=>600),
        "satusehat"      => array("berkas"=>"satusehat.php",      "fungsi"=>"br_job_satusehat",      "nama"=>"Satu Sehat (Encounter, Condition, Observation TTV)", "interval"=>240)
    );
    if($opsi["layanan"]!=="" && !isset($katalog[$opsi["layanan"]])){
        fwrite(STDERR, "Layanan tidak dikenal. Pilihan: ".implode(", ", array_keys($katalog))."\n");
        exit(2);
    }

    if($cfg["mode"]==="kirim" && empty($cfg["java_sudah_dimatikan"])){
        fwrite(STDERR, "Mode \"kirim\" ditolak: isi \"java_sudah_dimatikan\" => true setelah service Java layanan terkait dimatikan.\n"
                      ."Bila Java dan PHP jalan bersamaan, data terkirim ganda ke BPJS/Kemenkes.\n");
        exit(3);
    }

    $kunci = fopen(br_folder_log()."/worker.lock", "c");
    if(!$kunci || !flock($kunci, LOCK_EX | LOCK_NB)){
        fwrite(STDERR, "Worker lain sedang berjalan.\n");
        exit(4);
    }

    $berhenti = false;
    if(function_exists("pcntl_async_signals") && function_exists("pcntl_signal")){
        pcntl_async_signals(true);
        pcntl_signal(SIGTERM, function() use (&$berhenti){ $berhenti = true; });
        pcntl_signal(SIGINT,  function() use (&$berhenti){ $berhenti = true; });
    }

    br_log("worker", "INFO", "mulai, mode=".$cfg["mode"].($opsi["sekali"] ? ", sekali" : ", berulang"));
    $status = array("mulai"=>date("c"), "mode"=>$cfg["mode"], "layanan"=>array());
    $lama = br_baca_json(br_folder_log()."/status.json.php");
    if(is_array($lama) && isset($lama["layanan"]) && is_array($lama["layanan"])){
        $status["layanan"] = $lama["layanan"]; // mengingat jadwal terakhir (penting untuk mode --sekali lewat cron)
    }

    do{
        $awal = time();
        $aktif = 0; $jalan = 0;
        foreach($katalog as $kode => $info){
            if($opsi["layanan"]!=="" && $opsi["layanan"]!==$kode){ continue; }
            $lay = (isset($cfg["layanan"][$kode]) && is_array($cfg["layanan"][$kode])) ? $cfg["layanan"][$kode] : array();
            if(empty($lay["aktif"])){ continue; }
            $aktif++;
            $iv = isset($lay["interval"]) ? (int)$lay["interval"] : ($info["interval"]>0 ? $info["interval"] : $cfg["interval"]);
            $iv = max(10, min(3600, $iv));
            $slot = intdiv($awal, $iv);
            $slotLama = (isset($status["layanan"][$kode]["slot"]) && (int)$status["layanan"][$kode]["interval"]===$iv) ? (int)$status["layanan"][$kode]["slot"] : -1;
            if(!$opsi["paksa"] && $slot===$slotLama){ continue; }
            $jalan++;
            require_once(__DIR__."/jobs/".$info["berkas"]);
            $hasil = null; $galat = "";
            try{
                $db = br_db();
                $hasil = call_user_func($info["fungsi"], array("db"=>$db, "lay"=>$lay, "cfg"=>$cfg, "paksa"=>$opsi["paksa"]));
                $db->close();
            }catch(Throwable $e){
                $galat = $e->getMessage();
                br_log($kode, "GALAT", $galat);
            }
            $status["layanan"][$kode] = array("nama"=>$info["nama"], "terakhir"=>date("c"), "interval"=>$iv, "slot"=>$slot, "hasil"=>$hasil, "galat"=>$galat);
        }
        if($aktif===0){
            br_log("worker", "INFO", "tidak ada layanan aktif di conf/bridging_config.php");
        }
        if($jalan>0 || $aktif===0){
            $status["siklus_terakhir"] = date("c");
            $status["siklus_detik"] = time()-$awal;
        }
        $status["detak"] = date("c"); // tanda worker masih hidup (dibaca halaman Status Bridging)
        br_status_tulis($status);
        if($opsi["sekali"] || $berhenti){ break; }
        $tunggu = 5;
        while($tunggu-- > 0 && !$berhenti){ sleep(1); }
    }while(!$berhenti);

    br_log("worker", "INFO", "berhenti");
    flock($kunci, LOCK_UN);
?>
