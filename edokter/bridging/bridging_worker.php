<?php
    /*
     * Worker trigger bridging (pengganti service Java KhanzaHMSService...). Hanya untuk CLI.
     *   php bridging_worker.php [--sekali] [--layanan=nama] [--bawel]
     * Baca conf/bridging_config.php. Mode bawaan "kering": tidak mengirim dan tidak mengubah database.
     * Satu worker saja yang boleh berjalan (kunci berkas), jadi aman dijalankan cron tiap menit dengan --sekali.
     */
    require_once(__DIR__."/lib.php");
    chdir(__DIR__);
    require_once(__DIR__."/../conf/conf.php"); // $db_hostname, $db_username, $db_password, $db_name (lingkup global)

    $opsi = array("sekali"=>false, "layanan"=>"", "bawel"=>false);
    foreach(array_slice($argv, 1) as $a){
        if($a==="--sekali"){ $opsi["sekali"] = true; }
        elseif($a==="--bawel"){ $opsi["bawel"] = true; }
        elseif(strpos($a, "--layanan=")===0){ $opsi["layanan"] = substr($a, 10); }
        else{ fwrite(STDERR, "Opsi tidak dikenal: ".$a."\n"); exit(2); }
    }
    define("BR_BAWEL", $opsi["bawel"]);

    $cfg = br_config();
    date_default_timezone_set($cfg["zona_waktu"]);

    $katalog = array(
        "mobilejkn_fktp" => array("berkas"=>"mobilejkn_fktp.php", "fungsi"=>"br_job_mobilejkn_fktp", "nama"=>"Mobile JKN FKTP (antrean non-BPJS)")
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

    br_log("worker", "INFO", "mulai, mode=".$cfg["mode"].($opsi["sekali"] ? ", sekali" : ", berulang tiap ".$cfg["interval"]." detik"));
    $status = array("mulai"=>date("c"), "mode"=>$cfg["mode"], "layanan"=>array());

    do{
        $awal = time();
        $aktif = 0;
        foreach($katalog as $kode => $info){
            if($opsi["layanan"]!=="" && $opsi["layanan"]!==$kode){ continue; }
            $lay = (isset($cfg["layanan"][$kode]) && is_array($cfg["layanan"][$kode])) ? $cfg["layanan"][$kode] : array();
            if(empty($lay["aktif"])){ continue; }
            $aktif++;
            require_once(__DIR__."/jobs/".$info["berkas"]);
            $hasil = null; $galat = "";
            try{
                $db = br_db();
                $hasil = call_user_func($info["fungsi"], array("db"=>$db, "lay"=>$lay, "cfg"=>$cfg));
                $db->close();
            }catch(Throwable $e){
                $galat = $e->getMessage();
                br_log($kode, "GALAT", $galat);
            }
            $status["layanan"][$kode] = array("nama"=>$info["nama"], "terakhir"=>date("c"), "hasil"=>$hasil, "galat"=>$galat);
        }
        if($aktif===0){
            br_log("worker", "INFO", "tidak ada layanan aktif di conf/bridging_config.php");
        }
        $status["siklus_terakhir"] = date("c");
        $status["siklus_detik"] = time()-$awal;
        br_status_tulis($status);
        if($opsi["sekali"] || $berhenti){ break; }
        $tunggu = max(1, $cfg["interval"] - (time()-$awal));
        while($tunggu-- > 0 && !$berhenti){ sleep(1); }
    }while(!$berhenti);

    br_log("worker", "INFO", "berhenti");
    flock($kunci, LOCK_UN);
?>
