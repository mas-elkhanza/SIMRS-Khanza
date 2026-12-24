<?php
    /* Pustaka bersama trigger bridging (hanya untuk CLI). */
    if(PHP_SAPI!=="cli"){
        http_response_code(403);
        exit("Hanya untuk dijalankan dari terminal.");
    }

    // Berkas data diberi akhiran .php dan baris pertama "exit" supaya tidak pernah terbaca bila dibuka lewat web.
    define("BR_KEPALA_PHP", "<?php exit; ?>\n");

    function br_baca_json($f){
        if(!is_file($f)){ return null; }
        $t = (string)@file_get_contents($f);
        if(strpos($t, BR_KEPALA_PHP)===0){ $t = substr($t, strlen(BR_KEPALA_PHP)); }
        $d = json_decode($t, true);
        return is_array($d) ? $d : null;
    }

    function br_config(){
        $berkas = __DIR__."/../conf/bridging_config.php";
        if(!is_file($berkas)){
            fwrite(STDERR, "Berkas conf/bridging_config.php belum ada. Salin dari conf/bridging_config.contoh.php\n");
            exit(2);
        }
        $c = include($berkas);
        if(!is_array($c)){
            fwrite(STDERR, "conf/bridging_config.php tidak valid.\n");
            exit(2);
        }
        $c = array_merge(array(
            "mode"=>"kering", "java_sudah_dimatikan"=>false, "interval"=>60, "zona_waktu"=>"Asia/Jakarta",
            "verifikasi_ssl"=>true, "timeout"=>30, "tanggal_mundur_hari"=>0, "layanan"=>array()
        ), $c);
        $c["interval"] = max(10, min(3600, (int)$c["interval"]));
        $c["timeout"]  = max(5, min(120, (int)$c["timeout"]));
        $c["tanggal_mundur_hari"] = max(0, min(30, (int)$c["tanggal_mundur_hari"]));
        if(!in_array($c["mode"], array("kering","kirim"), true)){
            fwrite(STDERR, "mode harus \"kering\" atau \"kirim\".\n");
            exit(2);
        }
        return $c;
    }

    function br_folder_log(){
        $f = __DIR__."/log";
        if(!is_dir($f)){ @mkdir($f, 0750, true); }
        return $f;
    }

    // Log TANPA data pribadi pasien (hanya no_rawat, kode, pesan balasan).
    function br_log($layanan, $level, $pesan){
        $baris = date("Y-m-d H:i:s")." [".$level."] ".$layanan.": ".preg_replace('/\s+/', ' ', (string)$pesan)."\n";
        $f = br_folder_log()."/bridging-".date("Ymd").".log.php";
        if(!is_file($f)){ @file_put_contents($f, BR_KEPALA_PHP); }
        @file_put_contents($f, $baris, FILE_APPEND | LOCK_EX);
        if(defined("BR_BAWEL") && BR_BAWEL){ echo $baris; }
    }

    // Ingatan sederhana per hari (berkas JSON di folder log) agar permintaan yang sudah diterima tidak diulang tiap siklus.
    function br_ingat_berkas($layanan){
        return br_folder_log()."/ingat-".preg_replace('/[^a-z0-9_]/', '', $layanan)."-".date("Ymd").".json.php";
    }

    function br_ingat_ada($layanan, $kunci){
        $d = br_baca_json(br_ingat_berkas($layanan));
        return is_array($d) && isset($d[$kunci]);
    }

    function br_ingat_simpan($layanan, $kunci){
        $f = br_ingat_berkas($layanan);
        $d = br_baca_json($f);
        if(!is_array($d)){ $d = array(); }
        $d[$kunci] = time();
        @file_put_contents($f, BR_KEPALA_PHP.json_encode($d), LOCK_EX);
        foreach(glob(br_folder_log()."/ingat-*.json.php") as $lama){ // hapus ingatan hari-hari lalu
            if(filemtime($lama) < time()-3*86400){ @unlink($lama); }
        }
    }

    function br_status_tulis($data){
        $tmp = br_folder_log()."/status.tmp.php";
        @file_put_contents($tmp, BR_KEPALA_PHP.json_encode($data, JSON_UNESCAPED_UNICODE|JSON_PRETTY_PRINT));
        @rename($tmp, br_folder_log()."/status.json.php");
    }

    /* ------------------------------------------------------------ database (prepared statement) */

    function br_db(){
        global $db_hostname, $db_username, $db_password, $db_name;
        mysqli_report(MYSQLI_REPORT_OFF);
        $k = @new mysqli($db_hostname, $db_username, $db_password, $db_name);
        if($k->connect_errno){
            throw new Exception("Koneksi database gagal: ".$k->connect_error);
        }
        $k->set_charset("utf8mb4");
        return $k;
    }

    function br_query($db, $sql, $tipe = "", $param = array()){
        $st = $db->prepare($sql);
        if(!$st){ throw new Exception("prepare: ".$db->error); }
        if($tipe!==""){ $st->bind_param($tipe, ...$param); }
        if(!$st->execute()){
            $errno = $st->errno; $err = $st->error; $st->close();
            return array(false, $errno, $err);
        }
        $rows = array();
        $meta = $st->result_metadata();
        if($meta){
            $res = $st->get_result();
            while($r = $res->fetch_assoc()){ $rows[] = $r; }
            $res->free();
        }
        $aff = $st->affected_rows;
        $st->close();
        return array(true, $aff, $rows);
    }

    function br_rows($db, $sql, $tipe = "", $param = array()){
        $h = br_query($db, $sql, $tipe, $param);
        if(!$h[0]){ throw new Exception("query: ".$h[2]); }
        return $h[2];
    }

    function br_satu($db, $sql, $tipe = "", $param = array(), $default = ""){
        $r = br_rows($db, $sql, $tipe, $param);
        if(!$r){ return $default; }
        $v = array_values($r[0]);
        return ($v[0]===null) ? $default : (string)$v[0];
    }

    // INSERT yang gagal karena kunci ganda mengembalikan false (seperti menyimpantf2 di Java).
    function br_sisip($db, $sql, $tipe, $param){
        $h = br_query($db, $sql, $tipe, $param);
        if(!$h[0]){
            if($h[1]!==1062){ br_log("db", "GALAT", "insert gagal ($h[1])"); }
            return false;
        }
        return true;
    }

    function br_hapus($db, $sql, $tipe, $param){
        $h = br_query($db, $sql, $tipe, $param);
        return $h[0];
    }

    /* ------------------------------------------------------------ HTTP */

    // Mengembalikan array(kode_http, isi_balasan, pesan_galat). kode_http=0 bila gagal terhubung.
    // $metode: GET, POST atau PUT. $badan = null untuk GET.
    function br_http($metode, $url, $header, $badan, $cfg){
        if(!preg_match('#^https?://#i', $url)){ return array(0, "", "URL tidak valid"); }
        if(!function_exists("curl_init")){ return array(0, "", "Ekstensi PHP curl belum aktif"); }
        $h = array();
        foreach($header as $k => $v){ $h[] = $k.": ".$v; }
        $ch = curl_init($url);
        $opsi = array(
            CURLOPT_HTTPHEADER => $h,
            CURLOPT_RETURNTRANSFER => true, CURLOPT_TIMEOUT => (int)$cfg["timeout"], CURLOPT_CONNECTTIMEOUT => 10,
            CURLOPT_FOLLOWLOCATION => false,
            CURLOPT_SSL_VERIFYPEER => !empty($cfg["verifikasi_ssl"]),
            CURLOPT_SSL_VERIFYHOST => !empty($cfg["verifikasi_ssl"]) ? 2 : 0,
            CURLOPT_PROTOCOLS => CURLPROTO_HTTP | CURLPROTO_HTTPS
        );
        if($metode==="POST"){ $opsi[CURLOPT_POST] = true; $opsi[CURLOPT_POSTFIELDS] = (string)$badan; }
        elseif($metode==="PUT"){ $opsi[CURLOPT_CUSTOMREQUEST] = "PUT"; $opsi[CURLOPT_POSTFIELDS] = (string)$badan; }
        curl_setopt_array($ch, $opsi);
        $isi  = curl_exec($ch);
        $kode = (int)curl_getinfo($ch, CURLINFO_HTTP_CODE);
        $err  = curl_error($ch);
        curl_close($ch);
        return array($kode, $isi===false ? "" : (string)$isi, $err);
    }

    function br_post($url, $header, $json, $cfg){
        return br_http("POST", $url, $header, $json, $cfg);
    }

    // metadata.code dan metadata.message dari balasan BPJS; code "" bila balasan tidak dikenali.
    function br_metadata($isi){
        $j = json_decode($isi, true);
        if(!is_array($j) || !isset($j["metadata"]) || !is_array($j["metadata"])){
            return array("", "balasan tidak dikenali");
        }
        $m = $j["metadata"];
        return array(isset($m["code"]) ? (string)$m["code"] : "", isset($m["message"]) ? (string)$m["message"] : "");
    }

    /* ------------------------------------------------------------ BPJS Mobile JKN */

    function br_header_mobilejkn($lay){
        $ts = (string)time();
        $ttd = base64_encode(hash_hmac("sha256", $lay["consid"]."&".$ts, $lay["secret"], true));
        return array(
            "Content-Type"    => "application/json",
            "X-cons-id"       => $lay["consid"],
            "X-timestamp"     => $ts,
            "X-signature"     => $ttd,
            "X-authorization" => "Basic ".base64_encode($lay["user"].":".$lay["pass"].":095"),
            "user_key"        => $lay["user_key"]
        );
    }

    // Header API Mobile JKN (antrean RS): tanpa X-authorization (beda dengan antrean FKTP).
    function br_header_apimobilejkn($lay){
        $ts = (string)time();
        return array(
            "Content-Type" => "application/json",
            "x-cons-id"    => $lay["consid"],
            "x-timestamp"  => $ts,
            "x-signature"  => base64_encode(hash_hmac("sha256", $lay["consid"]."&".$ts, $lay["secret"], true)),
            "user_key"     => $lay["user_key"]
        );
    }

    function br_hari_khanza($tanggal){
        $nama = array("AKHAD","SENIN","SELASA","RABU","KAMIS","JUMAT","SABTU");
        return $nama[(int)date("w", strtotime($tanggal))];
    }
?>
