<?php
    // Foto pasien diambil sekali oleh server lalu disimpan di cache browser,
    // sehingga setiap halaman tidak lagi mengambil dan menyisipkan foto (base64).
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_cache_limiter("");
    session_start();
    require_once('conf/conf.php');
    amankanHalaman();

    if(!isset($_SESSION["ses_pasien"])){
        http_response_code(403);
        exit();
    }
    $photo = isset($_SESSION["photo"])?$_SESSION["photo"]:"";
    $jk    = isset($_SESSION["jk"])?$_SESSION["jk"]:"";
    session_write_close();

    $foto  = ($photo=="")?false:@file_get_contents($photo,false,stream_context_create(["http"=>["timeout"=>10]]));
    if(($foto===false)||($foto=="")){
        $foto = @file_get_contents(($jk=="L")?"images/userlaki.png":"images/userperempuan.png");
    }
    $info  = ($foto===false)?false:@getimagesizefromstring($foto);
    if($info===false){
        http_response_code(404);
        exit();
    }
    header("Content-Type: ".$info["mime"]);
    header("Cache-Control: private, max-age=3600");
    header("Content-Length: ".strlen($foto));
    echo $foto;
?>
