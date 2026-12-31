<?php
    require_once('conf/conf.php');
    amankanHalaman();
    if(isset($_GET["json"])||(!$GLOBALS["hybridsah"])){
        exit();
    }
    $nopermintaan = validTeks4((isset($_GET["nopermintaan"])?$_GET["nopermintaan"]:NULL),25);
    $nopermintaan = preg_replace("/^P[LK]/","",preg_replace("/[^A-Za-z0-9]/","",(string)$nopermintaan));
    if($nopermintaan==""){
        exit();
    }
    
    $curl = curl_init();
    curl_setopt_array($curl, array(
        CURLOPT_URL => "https://demo2.terassekawanbersama.co.id/ws/",
        CURLOPT_RETURNTRANSFER => true,
        CURLOPT_ENCODING => "",
        CURLOPT_MAXREDIRS => 10,
        CURLOPT_CONNECTTIMEOUT => 10,
        CURLOPT_TIMEOUT => 30,
        CURLOPT_FOLLOWLOCATION => true,
        CURLOPT_HTTP_VERSION => CURL_HTTP_VERSION_1_1,
        CURLOPT_CUSTOMREQUEST => "POST",
        CURLOPT_HTTPHEADER => array(
          "x-user: demo",
          "x-secret: 123qwe",
          "x-mod: auth",
          "x-cid: 4301202030080005"
        )
    ));

    $token        = json_decode((string)curl_exec($curl),true);
    curl_close($curl);
    
    echo "no_lab=$nopermintaan";
    $curl2 = curl_init();
    curl_setopt_array($curl2, array(
        CURLOPT_URL => "https://demo2.terassekawanbersama.co.id/ws/",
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