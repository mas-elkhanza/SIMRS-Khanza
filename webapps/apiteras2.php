<?php
    require_once('conf/conf.php');
    // F-15 (#194): endpoint ini memicu pengiriman PHI ke server vendor dan
    // WAJIB autentik. Hanya pemanggil internal bertoken (iyemhybrid valid ->
    // $GLOBALS["hybridsah"] dari conf.php, atau header X-Khanza-Token cocok
    // env KHANZA_TERAS_TOKEN) yang boleh lewat. Tanpa token yang benar:
    // 403 dan TIDAK ada panggilan keluar sama sekali.
    $tokenTerasEnv = getenv("KHANZA_TERAS_TOKEN");
    $tokenDiterima = (!empty($GLOBALS["hybridsah"]));
    if((!$tokenDiterima)&&($tokenTerasEnv!==false)&&(trim((string)$tokenTerasEnv)!=="")){
        $headerToken = isset($_SERVER["HTTP_X_KHANZA_TOKEN"])?(string)$_SERVER["HTTP_X_KHANZA_TOKEN"]:"";
        $tokenDiterima = hash_equals((string)$tokenTerasEnv, $headerToken);
    }
    unset($tokenTerasEnv);
    if(!$tokenDiterima){
        http_response_code(403);
        exit("Akses ditolak: token tidak valid.");
    }
    // Kredensial vendor per instalasi dari env (default MATI bila kosong).
    $terasUser   = getenv("KHANZA_TERAS_USER");
    $terasSecret = getenv("KHANZA_TERAS_SECRET");
    $terasCid    = getenv("KHANZA_TERAS_CID");
    if(($terasUser===false)||($terasSecret===false)||($terasCid===false)||(trim((string)$terasUser)==="")||(trim((string)$terasSecret)==="")||(trim((string)$terasCid)==="")){
        http_response_code(503);
        exit("Integrasi Teras belum dikonfigurasi (env KHANZA_TERAS_USER/SECRET/CID).");
    }
    $terasUrl    = getenv("KHANZA_TERAS_URL");
    if(($terasUrl===false)||(trim((string)$terasUrl)==="")){ $terasUrl = "https://demo2.terassekawanbersama.co.id/ws/"; }
    if(isset($_GET["json"])){
        exit();
    }
    $nopermintaan = validTeks4((isset($_GET["nopermintaan"])?$_GET["nopermintaan"]:NULL),25);
    $nopermintaan = preg_replace("/^P[LK]/","",preg_replace("/[^A-Za-z0-9]/","",(string)$nopermintaan));
    if($nopermintaan==""){
        exit();
    }
    
    $curl = curl_init();
    curl_setopt_array($curl, array(
        CURLOPT_URL => $terasUrl,
        CURLOPT_RETURNTRANSFER => true,
        CURLOPT_ENCODING => "",
        CURLOPT_MAXREDIRS => 10,
        CURLOPT_CONNECTTIMEOUT => 10,
        CURLOPT_TIMEOUT => 30,
        CURLOPT_FOLLOWLOCATION => true,
        CURLOPT_HTTP_VERSION => CURL_HTTP_VERSION_1_1,
        CURLOPT_CUSTOMREQUEST => "POST",
        CURLOPT_HTTPHEADER => array(
          "x-user: ".$terasUser,
          "x-secret: ".$terasSecret,
          "x-mod: auth",
          "x-cid: ".$terasCid
        )
    ));

    $token        = json_decode((string)curl_exec($curl),true);
    curl_close($curl);
    
    echo "no_lab=$nopermintaan";
    $curl2 = curl_init();
    curl_setopt_array($curl2, array(
        CURLOPT_URL => $terasUrl,
        CURLOPT_RETURNTRANSFER => true,
        CURLOPT_ENCODING => "",
        CURLOPT_MAXREDIRS => 10,
        CURLOPT_CONNECTTIMEOUT => 10,
        CURLOPT_TIMEOUT => 30,
        CURLOPT_FOLLOWLOCATION => true,
        CURLOPT_HTTP_VERSION => CURL_HTTP_VERSION_1_1,
        CURLOPT_CUSTOMREQUEST => "POST",
        CURLOPT_HTTPHEADER => array(
          "x-token:".(isset($token["token"])?$token["token"]:""),
          "x-mod: get_hasil",
          "x-noo:$nopermintaan"
        )
    ));

    $response = (string)curl_exec($curl2);
    curl_close($curl2);
    $hasil    = json_decode($response,true);
    if(isset($hasil["status"])&&($hasil["status"]==1)){
        echo"<meta http-equiv='refresh' content='1;URL=?json=".urlencode($response)."'>";
    }
 ?>