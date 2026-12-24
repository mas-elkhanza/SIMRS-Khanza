<?php
    /*
     * Dikte suara (Speech-to-Text) memakai Whisper lokal.
     *   GET  ?cek=1            -> {"aktif":bool,"token":"...","maks_detik":n}
     *   POST audio + dk_token  -> {"ok":true,"teks":"..."} atau {"ok":false,"pesan":"..."}
     * Hanya untuk dokter yang sudah login. Audio tidak disimpan; berkas sementara selalu dihapus.
     */
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    require_once(__DIR__."/../conf/dokter_lib.php");
    header("Content-Type: application/json; charset=utf-8");
    header("Cache-Control: no-store, no-cache, must-revalidate, max-age=0");
    header("X-Robots-Tag: noindex");
    header("X-Content-Type-Options: nosniff");

    function stt_keluar($kode, $data){
        http_response_code($kode);
        echo json_encode($data, JSON_UNESCAPED_UNICODE);
        exit;
    }

    function stt_gagal($kode, $pesan){
        stt_keluar($kode, array("ok"=>false, "pesan"=>$pesan));
    }

    function stt_config(){
        $berkas = __DIR__."/../conf/stt_config.php";
        $bawaan = array(
            "aktif"=>false, "mode"=>"server", "server_tipe"=>"whispercpp",
            "server_url"=>"http://127.0.0.1:8080/inference", "server_model"=>"",
            "cli_bin"=>"", "cli_model"=>"", "ffmpeg_bin"=>"ffmpeg", "bahasa"=>"id", "prompt"=>"",
            "maks_detik"=>90, "maks_byte"=>8388608, "batas_waktu"=>120, "maks_per_jam"=>120
        );
        if(is_file($berkas)){
            $isi = include($berkas);
            if(is_array($isi)){
                $bawaan = array_merge($bawaan, $isi);
            }
        }
        $bawaan["maks_detik"]   = max(5, min(300, (int)$bawaan["maks_detik"]));
        $bawaan["maks_byte"]    = max(65536, min(33554432, (int)$bawaan["maks_byte"]));
        $bawaan["batas_waktu"]  = max(10, min(600, (int)$bawaan["batas_waktu"]));
        $bawaan["maks_per_jam"] = max(1, min(2000, (int)$bawaan["maks_per_jam"]));
        $bawaan["bahasa"]       = preg_match('/^[a-z]{2,3}$/', (string)$bawaan["bahasa"]) ? $bawaan["bahasa"] : "id";
        return $bawaan;
    }

    // Menjalankan program TANPA shell (argumen berupa array), dengan batas waktu. Mengembalikan [kode_keluar, stdout].
    function stt_jalankan($perintah, $batas){
        $desc = array(1=>array("pipe","w"), 2=>array("pipe","w"));
        $proses = @proc_open($perintah, $desc, $pipa, null, null, array("bypass_shell"=>true));
        if(!is_resource($proses)){
            return array(-1, "");
        }
        stream_set_blocking($pipa[1], false);
        stream_set_blocking($pipa[2], false);
        $keluar = "";
        $mulai = time();
        while(true){
            $status = proc_get_status($proses);
            $keluar .= (string)stream_get_contents($pipa[1]);
            stream_get_contents($pipa[2]);
            if(!$status["running"]){ break; }
            if((time()-$mulai) > $batas){
                proc_terminate($proses, 9);
                fclose($pipa[1]); fclose($pipa[2]); proc_close($proses);
                return array(-2, "");
            }
            usleep(100000);
        }
        $keluar .= (string)stream_get_contents($pipa[1]);
        $kode = $status["exitcode"];
        fclose($pipa[1]); fclose($pipa[2]);
        $tutup = proc_close($proses);
        if($kode<0){ $kode = $tutup; }
        return array($kode, $keluar);
    }

    function stt_bersihkan($teks){
        $teks = preg_replace('/\[[^\]]*\]|\([^)]*\)/u', " ", (string)$teks); // [BLANK_AUDIO], (musik), dll
        $teks = preg_replace('/\s+/u', " ", $teks);
        $teks = trim($teks);
        return mb_substr($teks, 0, 3000, "UTF-8");
    }

    function stt_server($cfg, $wav){
        if(!function_exists("curl_init")){ return array(false, "Ekstensi PHP curl belum aktif."); }
        $url = (string)$cfg["server_url"];
        if(!preg_match('#^https?://#i', $url)){ return array(false, "server_url tidak valid."); }
        $isi = array("file"=>new CURLFile($wav, "audio/wav", "rekam.wav"), "language"=>$cfg["bahasa"], "response_format"=>"json", "temperature"=>"0");
        if($cfg["prompt"]!==""){ $isi["prompt"] = $cfg["prompt"]; }
        if($cfg["server_tipe"]==="openai"){
            $isi["model"] = $cfg["server_model"]!=="" ? $cfg["server_model"] : "whisper-1";
        }
        $ch = curl_init($url);
        curl_setopt_array($ch, array(
            CURLOPT_POST => true, CURLOPT_POSTFIELDS => $isi, CURLOPT_RETURNTRANSFER => true,
            CURLOPT_TIMEOUT => (int)$cfg["batas_waktu"], CURLOPT_CONNECTTIMEOUT => 5,
            CURLOPT_FOLLOWLOCATION => false,
            CURLOPT_PROTOCOLS => CURLPROTO_HTTP | CURLPROTO_HTTPS
        ));
        $balas = curl_exec($ch);
        $kode  = (int)curl_getinfo($ch, CURLINFO_HTTP_CODE);
        $err   = curl_error($ch);
        curl_close($ch);
        if($balas===false || $kode<200 || $kode>=300){
            error_log("dk_stt: server Whisper gagal (HTTP ".$kode.") ".$err);
            return array(false, "Server Whisper tidak dapat dihubungi atau menolak permintaan.");
        }
        $j = json_decode($balas, true);
        if(!is_array($j) || !isset($j["text"]) || !is_string($j["text"])){
            error_log("dk_stt: balasan Whisper tidak dikenal");
            return array(false, "Balasan Whisper tidak dikenali.");
        }
        return array(true, $j["text"]);
    }

    function stt_cli($cfg, $wav){
        if($cfg["cli_bin"]==="" || !is_file($cfg["cli_bin"]) || $cfg["cli_model"]==="" || !is_file($cfg["cli_model"])){
            error_log("dk_stt: cli_bin / cli_model tidak ditemukan");
            return array(false, "Program atau model Whisper belum terpasang.");
        }
        $arg = array($cfg["cli_bin"], "-m", $cfg["cli_model"], "-f", $wav, "-l", $cfg["bahasa"], "-nt", "-np");
        if($cfg["prompt"]!==""){ $arg[] = "--prompt"; $arg[] = $cfg["prompt"]; }
        list($kode, $out) = stt_jalankan($arg, (int)$cfg["batas_waktu"]);
        if($kode!==0){
            error_log("dk_stt: whisper-cli gagal, kode ".$kode);
            return array(false, $kode===-2 ? "Pengolahan suara terlalu lama." : "Whisper gagal memproses rekaman.");
        }
        return array(true, $out);
    }

    // ---------------------------------------------------------------- akses
    if(!isset($_SESSION["ses_dokter"])){
        stt_gagal(401, "Silahkan login.");
    }
    if(!dk_sesi_periksa(true)){
        stt_gagal(401, "Sesi berakhir.");
    }
    $cfg = stt_config();

    if($_SERVER["REQUEST_METHOD"]==="GET"){
        if(isset($_GET["cek"])){
            stt_keluar(200, array("aktif"=>(bool)$cfg["aktif"], "token"=>dk_token(), "maks_detik"=>$cfg["maks_detik"]));
        }
        stt_gagal(405, "Metode tidak diizinkan.");
    }
    if($_SERVER["REQUEST_METHOD"]!=="POST"){
        stt_gagal(405, "Metode tidak diizinkan.");
    }
    if(!$cfg["aktif"]){
        stt_gagal(503, "Dikte suara belum diaktifkan.");
    }
    if(!dk_token_ok()){
        stt_gagal(403, "Token tidak valid. Muat ulang halaman.");
    }

    // batas permintaan per sesi
    $kini = time();
    $riwayat = (isset($_SESSION["dk_stt"]) && is_array($_SESSION["dk_stt"])) ? $_SESSION["dk_stt"] : array();
    $riwayat = array_values(array_filter($riwayat, function($t) use ($kini){ return ($kini-(int)$t) < 3600; }));
    if(count($riwayat)>0 && ($kini-(int)end($riwayat)) < 2){
        stt_gagal(429, "Terlalu cepat. Tunggu sebentar.");
    }
    if(count($riwayat) >= $cfg["maks_per_jam"]){
        stt_gagal(429, "Batas dikte per jam tercapai.");
    }
    $riwayat[] = $kini;
    $_SESSION["dk_stt"] = $riwayat;
    session_write_close(); // pengolahan suara bisa lama; jangan menahan permintaan lain dari sesi ini

    // ---------------------------------------------------------------- berkas unggahan
    if(!isset($_FILES["audio"]) || !is_array($_FILES["audio"]) || is_array($_FILES["audio"]["tmp_name"])){
        stt_gagal(400, "Tidak ada rekaman.");
    }
    $f = $_FILES["audio"];
    if($f["error"]===UPLOAD_ERR_INI_SIZE || $f["error"]===UPLOAD_ERR_FORM_SIZE){
        stt_gagal(413, "Rekaman terlalu besar.");
    }
    if($f["error"]!==UPLOAD_ERR_OK || !is_uploaded_file($f["tmp_name"])){
        stt_gagal(400, "Unggahan gagal.");
    }
    if($f["size"]<=0 || $f["size"]>$cfg["maks_byte"]){
        stt_gagal(413, "Rekaman terlalu besar atau kosong.");
    }
    $fi   = new finfo(FILEINFO_MIME_TYPE);
    $mime = strtolower((string)$fi->file($f["tmp_name"]));
    $ekstensi = array(
        "audio/webm"=>"webm", "video/webm"=>"webm", "audio/ogg"=>"ogg", "application/ogg"=>"ogg",
        "audio/mp4"=>"m4a", "video/mp4"=>"m4a", "audio/x-m4a"=>"m4a", "audio/mpeg"=>"mp3",
        "audio/wav"=>"wav", "audio/x-wav"=>"wav", "audio/vnd.wave"=>"wav", "audio/aac"=>"aac"
    );
    if(!isset($ekstensi[$mime])){
        stt_gagal(415, "Format rekaman tidak didukung.");
    }

    // ---------------------------------------------------------------- konversi dan transkripsi
    $dasar = rtrim(sys_get_temp_dir(), "/\\")."/dkstt_".bin2hex(random_bytes(8));
    $masuk = $dasar.".".$ekstensi[$mime];
    $wav   = $dasar."_16k.wav"; // nama berbeda dari $masuk (bila unggahan sudah .wav)
    $hasil = null; $pesan = "Gagal memproses rekaman.";
    try{
        if(!@move_uploaded_file($f["tmp_name"], $masuk)){
            stt_gagal(500, "Gagal menyimpan sementara.");
        }
        list($kode, $x) = stt_jalankan(array(
            $cfg["ffmpeg_bin"], "-nostdin", "-y", "-v", "error", "-protocol_whitelist", "file",
            "-t", (string)$cfg["maks_detik"], "-i", $masuk, "-vn", "-ac", "1", "-ar", "16000", "-c:a", "pcm_s16le", $wav
        ), (int)$cfg["batas_waktu"]);
        if($kode!==0 || !is_file($wav) || filesize($wav)<1000){
            error_log("dk_stt: ffmpeg gagal, kode ".$kode);
            $pesan = $kode===-1 ? "ffmpeg belum terpasang di server." : "Rekaman tidak dapat dibaca.";
        }else{
            list($okk, $teks) = ($cfg["mode"]==="cli") ? stt_cli($cfg, $wav) : stt_server($cfg, $wav);
            if($okk){ $hasil = stt_bersihkan($teks); }else{ $pesan = $teks; }
        }
    }finally{
        if(is_file($masuk)){ @unlink($masuk); }
        if(is_file($wav)){ @unlink($wav); }
    }
    if($hasil===null){
        stt_gagal(502, $pesan);
    }
    stt_keluar(200, array("ok"=>true, "teks"=>$hasil));
?>
