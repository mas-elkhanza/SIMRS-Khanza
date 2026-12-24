<?php
    /*
     * Pengelolaan sesi E-Dokter.
     * - Cookie sesi mati saat browser ditutup (lifetime 0), httponly, samesite=Lax.
     * - Saat tab/link ditutup, browser mengirim sinyal "tutup" (pages/dk_sesi.php). Bila dalam
     *   DK_SESI_TUTUP_TUNGGU detik tidak ada halaman/ping baru, sesi otomatis diakhiri.
     * - Tab yang terbuka mengirim ping tiap 15 detik. Tanpa ping selama DK_SESI_MAKS_DIAM detik
     *   (tab mati, HP tertidur, sinyal tutup tidak terkirim) sesi juga diakhiri.
     */
    if(!defined('DK_SESI_TUTUP_TUNGGU')){
        define('DK_SESI_TUTUP_TUNGGU', 30);
    }
    if(!defined('DK_SESI_MAKS_DIAM')){
        define('DK_SESI_MAKS_DIAM', 600);
    }

    function dk_mulai_sesi(){
        if(session_status()===PHP_SESSION_NONE){
            $https = (!empty($_SERVER["HTTPS"]) && $_SERVER["HTTPS"]!=="off");
            $lama  = session_get_cookie_params();
            if(PHP_VERSION_ID>=70300){
                session_set_cookie_params(array(
                    "lifetime" => 0,
                    "path"     => $lama["path"],
                    "domain"   => $lama["domain"],
                    "secure"   => $https,
                    "httponly" => true,
                    "samesite" => "Lax"
                ));
            }else{
                session_set_cookie_params(0, $lama["path"]."; samesite=Lax", $lama["domain"], $https, true);
            }
            session_start();
        }
    }

    function dk_sesi_keluar(){
        $_SESSION["ses_dokter"] = null;
        unset($_SESSION["ses_dokter"], $_SESSION["nm_dokter"], $_SESSION["dk_tutup"], $_SESSION["dk_last"], $_SESSION["dk_csrf"], $_SESSION["dk_flash"]);
    }

    // $ping=true : permintaan dari tab yang masih terbuka (bukti hidup), sinyal tutup lama diabaikan.
    // Mengembalikan false bila sesi baru saja diakhiri karena tab ditutup / terlalu lama diam.
    function dk_sesi_periksa($ping = false){
        if(!isset($_SESSION["ses_dokter"])){
            return true;
        }
        $kini  = time();
        $tutup = isset($_SESSION["dk_tutup"]) ? (int)$_SESSION["dk_tutup"] : 0;
        $akhir = isset($_SESSION["dk_last"]) ? (int)$_SESSION["dk_last"] : $kini;
        $habis = ($kini-$akhir)>DK_SESI_MAKS_DIAM;
        $tutupLama = (!$ping && $tutup>0 && ($kini-$tutup)>DK_SESI_TUTUP_TUNGGU);
        if($habis || $tutupLama){
            dk_sesi_keluar();
            $_SESSION["dk_info_sesi"] = $tutupLama
                ? "Sesi sebelumnya sudah ditutup otomatis karena halaman ditutup. Silahkan login kembali."
                : "Sesi berakhir karena tidak aktif. Silahkan login kembali.";
            return false;
        }
        $_SESSION["dk_tutup"] = 0;
        $_SESSION["dk_last"]  = $kini;
        return true;
    }
?>
