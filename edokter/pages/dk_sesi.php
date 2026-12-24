<?php
    /* Endpoint ping dan sinyal tutup sesi (dipanggil dari js/dokter.js). */
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    header("Content-Type: application/json; charset=utf-8");
    header("Cache-Control: no-store, no-cache, must-revalidate, max-age=0");
    header("X-Robots-Tag: noindex");

    $aksi = (isset($_POST["aksi"]) && !is_array($_POST["aksi"])) ? (string)$_POST["aksi"] : "";
    if($_SERVER["REQUEST_METHOD"]!=="POST" || !isset($_SESSION["ses_dokter"])){
        http_response_code(401);
        echo json_encode(array("ok"=>false));
        exit;
    }
    if($aksi==="tutup"){
        $_SESSION["dk_tutup"] = time();
        echo json_encode(array("ok"=>true));
        exit;
    }
    if(!dk_sesi_periksa(true)){
        http_response_code(401);
        echo json_encode(array("ok"=>false));
        exit;
    }
    echo json_encode(array("ok"=>true));
?>
