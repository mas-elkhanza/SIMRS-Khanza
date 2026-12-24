<?php
    /*
     * Dekripsi balasan BPJS (PCare dan layanan BPJS lain yang membalas terenkripsi), setara
     * ApiBPJSEnc + ApiBPJSLZString + ApiPcare.Decrypt di service Java:
     *   kunci = SHA-256(consid + secret + timestamp), iv = 16 byte pertama kunci, AES-256-CBC (PKCS7),
     *   isi balasan dibuka lalu didekompresi LZString (decompressFromEncodedURIComponent).
     * Hanya dipakai dari CLI (di-require oleh lib.php / job), tidak menjalankan apa pun bila dibuka lewat web.
     */
    if(PHP_SAPI!=="cli"){ http_response_code(403); exit; }

    // Dekompresi LZString "URI component". Mengembalikan teks UTF-8, atau null bila data rusak.
    function br_lz_buka($masuk){
        $abjad = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+-$";
        $peta = array_flip(str_split($abjad));
        $masuk = str_replace(" ", "+", (string)$masuk);
        $panjang = strlen($masuk);
        if($panjang===0){ return null; }
        $ambil = function($i) use ($masuk, $peta, $panjang){
            return ($i < $panjang && isset($peta[$masuk[$i]])) ? $peta[$masuk[$i]] : 0;
        };
        $reset = 32;
        $val = $ambil(0); $pos = $reset; $idx = 1;
        // Membaca $n bit dari aliran data (bit terendah dahulu).
        $baca = function($n) use (&$val, &$pos, &$idx, $ambil, $reset){
            $bits = 0; $kuasa = 1; $maks = 1 << $n;
            while($kuasa !== $maks){
                $resb = $val & $pos;
                $pos >>= 1;
                if($pos===0){ $pos = $reset; $val = $ambil($idx++); }
                $bits |= ($resb > 0 ? 1 : 0) * $kuasa;
                $kuasa <<= 1;
            }
            return $bits;
        };
        $huruf = function($kode){ return pack("v", $kode); };   // satu satuan UTF-16LE (2 byte)

        $kamus = array(0=>"", 1=>"", 2=>"");
        $enlarge = 4; $ukuran = 4; $nbit = 3;
        $c = null;
        switch($baca(2)){
            case 0: $c = $huruf($baca(8)); break;
            case 1: $c = $huruf($baca(16)); break;
            default: return "";
        }
        $kamus[3] = $c;
        $w = $c;
        $hasil = $c;
        while(true){
            if($idx > $panjang){ return null; }
            $cc = $baca($nbit);
            switch($cc){
                case 0:
                    $kamus[$ukuran++] = $huruf($baca(8));
                    $cc = $ukuran - 1; $enlarge--;
                    break;
                case 1:
                    $kamus[$ukuran++] = $huruf($baca(16));
                    $cc = $ukuran - 1; $enlarge--;
                    break;
                case 2:
                    return mb_convert_encoding($hasil, "UTF-8", "UTF-16LE");
            }
            if($enlarge===0){ $enlarge = 1 << $nbit; $nbit++; }
            if(isset($kamus[$cc]) && $cc > 2){
                $entri = $kamus[$cc];
            }else if($cc===$ukuran){
                $entri = $w.substr($w, 0, 2);
            }else{
                return null;
            }
            $hasil .= $entri;
            $kamus[$ukuran++] = $w.substr($entri, 0, 2);
            $enlarge--;
            $w = $entri;
            if($enlarge===0){ $enlarge = 1 << $nbit; $nbit++; }
        }
    }

    // Membuka isi "response" terenkripsi dari BPJS. Mengembalikan teks JSON, atau null bila gagal.
    function br_bpjs_buka($sandi, $consid, $secret, $cap_waktu){
        $kunci = hash("sha256", $consid.$secret.$cap_waktu, true);
        $iv = substr($kunci, 0, 16);
        $mentah = base64_decode((string)$sandi, true);
        if($mentah===false || $mentah===""){ return null; }
        $teks = openssl_decrypt($mentah, "aes-256-cbc", $kunci, OPENSSL_RAW_DATA, $iv);
        if($teks===false){ return null; }
        return br_lz_buka($teks);
    }
?>
