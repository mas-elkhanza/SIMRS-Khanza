<?php
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    header("Content-type: image/png");
    header("Cache-Control: no-store, no-cache, must-revalidate, max-age=0");
    header("Pragma: no-cache");

    $lebar      = 220;
    $tinggi     = 64;
    $panjang    = 5;
    $huruf      = "ACDEFGHJKMNPRTUVWXY34679";
    $font       = __DIR__."/fonts/DejaVuSans-Bold.ttf";
    $pakaiTtf   = function_exists("imagettftext") && is_file($font);

    $kode = "";
    for($i=0;$i<$panjang;$i++){
        $kode .= $huruf[random_int(0, strlen($huruf)-1)];
    }
    $_SESSION["Capcay"]     = hash_hmac("sha256", $kode, session_id());
    $_SESSION["Capcay_exp"] = time()+180;

    $paletLatar = array(
        array(array(236,244,255), array(214,230,255)),
        array(array(238,250,244), array(212,242,226)),
        array(array(255,243,236), array(255,224,205)),
        array(array(246,240,255), array(228,216,252))
    );
    $paletHuruf = array(
        array(21,60,120), array(8,102,92), array(150,36,64), array(88,48,150), array(30,30,70)
    );

    $gbr = imagecreatetruecolor($lebar, $tinggi);
    imageantialias($gbr, true);
    $latar = $paletLatar[random_int(0, count($paletLatar)-1)];
    for($y=0;$y<$tinggi;$y++){
        $t = $y/($tinggi-1);
        $warna = imagecolorallocate(
            $gbr,
            (int)round($latar[0][0]+($latar[1][0]-$latar[0][0])*$t),
            (int)round($latar[0][1]+($latar[1][1]-$latar[0][1])*$t),
            (int)round($latar[0][2]+($latar[1][2]-$latar[0][2])*$t)
        );
        imageline($gbr, 0, $y, $lebar, $y, $warna);
    }

    for($i=0;$i<90;$i++){
        $titik = imagecolorallocatealpha($gbr, random_int(90,170), random_int(90,170), random_int(110,190), random_int(60,100));
        imagefilledellipse($gbr, random_int(0,$lebar), random_int(0,$tinggi), random_int(2,4), random_int(2,4), $titik);
    }

    imagesetthickness($gbr, 1);
    for($i=0;$i<4;$i++){
        $c      = $paletHuruf[random_int(0, count($paletHuruf)-1)];
        $garis  = imagecolorallocatealpha($gbr, $c[0], $c[1], $c[2], random_int(88,108));
        $x0     = random_int(0, 30);
        $y0     = random_int(8, $tinggi-8);
        $a      = random_int(6, 14);
        $p      = random_int(30, 60);
        $f      = random_int(0, 628)/100;
        $xs     = $x0;
        $ys     = (int)round($y0+sin($f)*$a);
        for($px=$x0+4;$px<$lebar;$px+=4){
            $yy = (int)round($y0+sin(($px/$p)*2*M_PI+$f)*$a);
            imageline($gbr, $xs, $ys, $px, $yy, $garis);
            $xs = $px;
            $ys = $yy;
        }
    }
    imagesetthickness($gbr, 1);

    $lapisan = imagecreatetruecolor($lebar, $tinggi);
    imagealphablending($lapisan, false);
    imagesavealpha($lapisan, true);
    imagefill($lapisan, 0, 0, imagecolorallocatealpha($lapisan, 0, 0, 0, 127));
    imagealphablending($lapisan, true);
    imageantialias($lapisan, true);

    $glyph  = array();
    $total  = 0;
    for($i=0;$i<$panjang;$i++){
        $ukuran = random_int(25, 29);
        $sudut  = random_int(-14, 14);
        $lbr    = 20;
        if($pakaiTtf){
            $kotak = imagettfbbox($ukuran, $sudut, $font, $kode[$i]);
            $lbr   = max($kotak[2], $kotak[4])-min($kotak[0], $kotak[6]);
        }
        $glyph[] = array($ukuran, $sudut, $lbr);
        $total  += $lbr;
    }
    $jarak  = max(3, (int)floor(($lebar-28-$total)/($panjang-1)));
    $x      = max(8, (int)floor(($lebar-$total-$jarak*($panjang-1))/2));
    for($i=0;$i<$panjang;$i++){
        $c      = $paletHuruf[random_int(0, count($paletHuruf)-1)];
        $warna  = imagecolorallocate($lapisan, $c[0], $c[1], $c[2]);
        if($pakaiTtf){
            imagettftext($lapisan, $glyph[$i][0], $glyph[$i][1], $x, random_int(41, 48), $warna, $font, $kode[$i]);
        }else{
            imagestring($lapisan, 5, $x, random_int(20, 32), $kode[$i], $warna);
        }
        $x += $glyph[$i][2]+$jarak;
    }

    $amplitudo  = random_int(2, 4);
    $periode    = random_int(38, 56);
    $fase       = random_int(0, 628)/100;
    for($kolom=0;$kolom<$lebar;$kolom++){
        $geser = (int)round(sin(($kolom/$periode)*2*M_PI+$fase)*$amplitudo);
        imagecopy($gbr, $lapisan, $kolom, $geser, $kolom, 0, 1, $tinggi);
    }
    imagedestroy($lapisan);

    imagepng($gbr);
    imagedestroy($gbr);
?>
