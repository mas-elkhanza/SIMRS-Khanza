<?php
    // Logo instansi diambil saat dibutuhkan lalu disimpan di cache browser,
    // sehingga setiap halaman tidak lagi menyisipkan logo (base64) dan sesi tidak ikut membesar.
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_cache_limiter("");
    session_start();
    require_once("conf/conf.php");
    amankanHalaman();

    if(!isset($_SESSION["ses_eksekutif"])){
        http_response_code(403);
        exit();
    }
    session_write_close();

    $logo = (string)getOne("select setting.logo from setting");
    $info = ($logo=="")?false:@getimagesizefromstring($logo);
    if($info===false){
        http_response_code(404);
        exit();
    }
    header("Content-Type: ".$info["mime"]);
    header("Cache-Control: private, max-age=3600");
    header("Content-Length: ".strlen($logo));
    echo $logo;
?>