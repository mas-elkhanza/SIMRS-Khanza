<?php
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once("../conf/conf.php");
    amankanHalaman();
    bukaIyemHalaman(array("page"));
    header("Content-type: image/png");
    $_SESSION["Capcay_presensi"] = "";
    $gbr                         = imagecreate(200, 50);
    imagecolorallocate($gbr, 30, 144, 255);
    $color                       = imagecolorallocate($gbr, 253, 252, 252);
    $font                        = __DIR__."/../berkasrawat/blackjack.otf";
    $ukuran_font                 = 20;
    $posisi                      = 32;

    for($i=0;$i<=5;$i++) {
        $angka                   = random_int(0, 9);
        $_SESSION["Capcay_presensi"].= $angka;
        $kemiringan              = random_int(20, 30);
        imagettftext($gbr, $ukuran_font, $kemiringan, 8+15*$i, $posisi, $color, $font, $angka);
    }

    imagepng($gbr);
    imagedestroy($gbr);
?>