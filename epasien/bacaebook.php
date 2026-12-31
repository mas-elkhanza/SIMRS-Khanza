<?php
    // Proxy ebook: browser tidak bisa menjangkau server RS, jadi file diambil
    // oleh server web lewat host() (tunnel) lalu diteruskan ke browser.
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once('conf/conf.php');
    amankanHalaman();

    if(!isset($_SESSION["ses_pasien"])){
        exit(header("Location:index.php"));
    }

    $kode   = cleankar(isset($_GET["kode"])?$_GET["kode"]:"");
    $berkas = ($kode=="")?"":getOne("select perpustakaan_ebook.berkas from perpustakaan_ebook where perpustakaan_ebook.kode_ebook='".$kode."'");
    if(($berkas=="")||(strpos($berkas,"..")!==false)){
        http_response_code(404);
        exit("Ebook tidak ditemukan");
    }

    $url  = "http://".host()."/webapps/ebook/".str_replace("%2F","/",rawurlencode($berkas));
    $data = @fopen($url,"rb",false,stream_context_create(["http"=>["timeout"=>30]]));
    if($data===false){
        http_response_code(404);
        exit("Ebook tidak dapat diambil dari server");
    }
    $panjang = "";
    foreach((isset($http_response_header)?$http_response_header:array()) as $headerebook){
        if(stripos($headerebook,"Content-Length:")===0){
            $panjang = trim(substr($headerebook,15));
        }
    }

    $ext  = strtolower(pathinfo($berkas,PATHINFO_EXTENSION));
    $mime = ["pdf"=>"application/pdf","epub"=>"application/epub+zip","jpg"=>"image/jpeg","jpeg"=>"image/jpeg","png"=>"image/png"];
    header("Content-Type: ".(isset($mime[$ext])?$mime[$ext]:"application/octet-stream"));
    header("Content-Disposition: inline; filename=\"".basename($berkas)."\"");
    if(ctype_digit($panjang)){
        header("Content-Length: ".$panjang);
    }
    fpassthru($data);
    fclose($data);
?>
