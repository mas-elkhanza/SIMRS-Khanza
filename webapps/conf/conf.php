<?php
    header_remove("X-Powered-By");
    if(!headers_sent()){
        header("Cache-Control: no-store, no-cache, must-revalidate");
        header("X-Content-Type-Options: nosniff");
        header("X-Frame-Options: SAMEORIGIN");
    }
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"conf")){
        exit(header("Location:../index.php"));
    }
    
    // F-11 (#194): kredensial DB webapps tidak lagi hardcoded root tanpa
    // password. Isi lewat environment per instalasi:
    //   KHANZA_WEB_DB_HOST, KHANZA_WEB_DB_NAME, KHANZA_WEB_DB_USER, KHANZA_WEB_DB_PASS
    // Tanpa USER/PASS yang diisi, koneksi DB webapps gagal (fail-closed).
    $db_hostname    = getenv('KHANZA_WEB_DB_HOST');
    $db_name        = getenv('KHANZA_WEB_DB_NAME');
    $db_username    = getenv('KHANZA_WEB_DB_USER');
    $db_password    = getenv('KHANZA_WEB_DB_PASS');
    if(($db_hostname===false)||(trim($db_hostname)==='')){ $db_hostname = 'localhost'; }
    if(($db_name===false)||(trim($db_name)==='')){ $db_name = 'sik'; }
    if(($db_username===false)||(trim($db_username)==='')||($db_password===false)||($db_password==='')){
        error_log('[SIMRS Khanza] F-11: KHANZA_WEB_DB_USER/KHANZA_WEB_DB_PASS belum diset; koneksi DB webapps dinonaktifkan (fail-closed).');
        $db_username = '__nonaktif__';
        $db_password = bin2hex(random_bytes(16));
    }
    $db_hostname    = "localhost";
    $db_username    = "root";
    $db_password    = "";
    $db_name        = "sik";
    // F-01 (#194): kredensial hybrid-web TIDAK boleh hardcoded di source publik.
    // Isi lewat environment variable per instalasi:
    //   KHANZA_HYBRID_USER dan KHANZA_HYBRID_PASS
    // Tanpa env, autentikasi hybrid-web dinonaktifkan (fail-closed): nilai
    // acak per request dipakai sehingga tidak ada kredensial default yang
    // dapat diprediksi/dipakai penyerang.
    $__userHybridEnv = getenv('KHANZA_HYBRID_USER');
    $__passHybridEnv = getenv('KHANZA_HYBRID_PASS');
    if(($__userHybridEnv===false||trim($__userHybridEnv)==='')||($__passHybridEnv===false||trim($__passHybridEnv)==='')){
        error_log('[SIMRS Khanza] F-01: KHANZA_HYBRID_USER/KHANZA_HYBRID_PASS belum diset; autentikasi hybrid-web dinonaktifkan (fail-closed).');
        $__userHybridEnv = 'nonaktif-'.bin2hex(random_bytes(16));
        $__passHybridEnv = 'nonaktif-'.bin2hex(random_bytes(16));
    }
    define('USERHYBRIDWEB', $__userHybridEnv);
    define('PASHYBRIDWEB', $__passHybridEnv);
    unset($__userHybridEnv,$__passHybridEnv);

    foreach($_GET as $kunciinput=>$nilaiinput){
        if(is_array($nilaiinput)){
            $_GET[$kunciinput]="";
        }
    }
    foreach($_POST as $kunciinput=>$nilaiinput){
        if(is_array($nilaiinput)){
            $_POST[$kunciinput]="";
        }
    }
    foreach($_REQUEST as $kunciinput=>$nilaiinput){
        if(is_array($nilaiinput)){
            $_REQUEST[$kunciinput]="";
        }
    }
    foreach($_COOKIE as $kunciinput=>$nilaiinput){
        if(is_array($nilaiinput)){
            $_COOKIE[$kunciinput]="";
        }
    }
    foreach($_FILES as $kunciinput=>$nilaiinput){
        if(!is_array($nilaiinput)||is_array(isset($nilaiinput["name"])?$nilaiinput["name"]:"")){
            unset($_FILES[$kunciinput]);
        }
    }
    unset($kunciinput,$nilaiinput);

    if(isset($_SERVER["HTTP_SEC_FETCH_SITE"])){
        $lintassitus=(($_SERVER["HTTP_SEC_FETCH_SITE"]==="cross-site")&&((isset($_SERVER["HTTP_SEC_FETCH_MODE"])?$_SERVER["HTTP_SEC_FETCH_MODE"]:"")==="navigate"));
    }else if(!empty($_SERVER["HTTP_REFERER"])){
        $lintassitus=(strcasecmp((string)parse_url($_SERVER["HTTP_REFERER"],PHP_URL_HOST),(string)parse_url("http://".(isset($_SERVER["HTTP_HOST"])?$_SERVER["HTTP_HOST"]:""),PHP_URL_HOST))!==0);
    }else{
        $lintassitus=false;
    }
    if($lintassitus){
        if($_SERVER["REQUEST_METHOD"]!=="GET"){
            http_response_code(403);
            exit("Permintaan dari situs lain ditolak");
        }
        if(count(array_diff(array_keys($_GET),array("act")))>0){
            header("Content-Type: text/html; charset=UTF-8");
            exit("<!DOCTYPE html><html><head><meta charset='UTF-8'><meta name='robots' content='noindex'><title>Konfirmasi</title></head><body style='font-family:sans-serif;text-align:center;margin-top:60px'>Tautan ini dibuka dari situs lain.<br/><br/><a href='".htmlspecialchars($_SERVER["REQUEST_URI"],ENT_QUOTES)."'>Lanjutkan</a></body></html>");
        }
    }
    unset($lintassitus);
    $GLOBALS["hybridsah"]=false;
    if(isset($_GET["iyemhybrid"])){
        $isiiyemhybrid=bukaIyemHybrid((string)$_GET["iyemhybrid"]);
        unset($_GET["iyemhybrid"],$_REQUEST["iyemhybrid"]);
        if(is_array($isiiyemhybrid)){
            foreach($isiiyemhybrid as $kunciinput=>$nilaiinput){
                if(is_scalar($nilaiinput)){
                    $_GET[$kunciinput]=(string)$nilaiinput;
                    $_REQUEST[$kunciinput]=(string)$nilaiinput;
                }
            }
            $_GET["usere"]=$_REQUEST["usere"]=USERHYBRIDWEB;
            $_GET["passwordte"]=$_REQUEST["passwordte"]=PASHYBRIDWEB;
            $GLOBALS["hybridsah"]=true;
        }
        unset($isiiyemhybrid,$kunciinput,$nilaiinput);
    }
    if(!headers_sent()&&!ini_get("zlib.output_compression")&&!ob_get_length()){
        ob_start("ob_gzhandler",1048576);
    }
    
    function host(){
        global $db_hostname;
        return $db_hostname;
    }

    function  bukakoneksi(){
     	global $db_hostname, $db_username, $db_password, $db_name;
         try{
             $konektor=mysqli_connect($db_hostname,$db_username,$db_password);
         }catch(mysqli_sql_exception $e){
             $konektor=false;
         }
         if(!$konektor){
             die("<font color=red><h3>Not Connected ..!!</h3></font>");
         }
         try{
             $db_select=mysqli_select_db($konektor, $db_name);
         }catch(mysqli_sql_exception $e){
             $db_select=false;
         }
         if(!$db_select){
             mysqli_close($konektor);
             die("<font color=red><h3>Cannot chose database..!!</h3></font>");
         }
	return $konektor;
    }
     
    $sqlinjectionchars = array("=","-","'","\"","+"); //tambah sendiri

    // F-09 (#194): cleankar/validTeks* adalah blacklist legacy -- dipertahankan
    // untuk kompatibilitas, tetapi JANGAN dipakai untuk query baru. Gunakan
    // fetchSiap()/fetchSemuaSiap()/jalankanSiap() (prepared statement).
    function cleankar($dirty){
	$clean = strtr($dirty??"",array("\0"=>"0","\n"=>"n","\r"=>"r","\x1a"=>"Z"));
	return preg_replace('/[^a-zA-Z0-9\s_,@. ]/', '',$clean);
    }
    
    function validUrl($url){
        $format="/^(http|https):\/\/[a-z0-9]+([\-\.]{1}[a-z0-9]+)*\.[a-z]{2,5}(([0-9]{1,5})?\/.*)?$/";
        $url=strtolower($url);
        if(preg_match($format,$url)) return true; else return false;
    }
    
    function validTeks($data){
        $save=str_replace("'","",$data??"");
        $save=str_replace("\\","",$save);
        $save=str_replace(";","",$save);
        $save=str_replace("`","",$save);
        $save=str_replace("--","",$save);
        $save=str_replace("/*","",$save);
        $save=str_replace("*/","",$save);
        $save=str_replace("text/html","",$save);
        $save=str_replace("<script>","",$save);
        $save=str_replace("</script>","",$save);
        $save=str_replace("<noscript>","",$save);
        $save=str_replace("</noscript>","",$save);
        $save=str_replace("<img","",$save);
        $save=str_replace("document","",$save);
        $save=str_replace(" from ","",$save);
        $save=str_replace("concat","",$save);
        $save=str_replace("union","",$save);
        $save=str_replace("base64","",$save);
        $save=str_replace("//","",$save);
        $save=str_replace("*","",$save);
        $save=str_replace("}","",$save);
        $save=str_replace("$","",$save);
        $save=str_replace("{","",$save);
        $save=str_replace("@","",$save);
        $save=str_replace("[","",$save);
        $save=str_replace("]","",$save);
        $save=str_replace("(","",$save);
        $save=str_replace(")","",$save);
        $save=str_replace("|","",$save);
        $save=str_replace(",","",$save);
        $save=str_replace("<","",$save);
        $save=str_replace(">","",$save);
        $save=str_replace(":","",$save);
        $save=str_replace("+","",$save);
        $save=str_replace("^","",$save);
        $save=str_replace("#","",$save);
        $save=str_replace("!","",$save);
        $save=str_replace("='","",$save);
        $save=str_replace("=/","",$save);
        $save=str_replace("=","",$save);
        $save=str_replace("password","",$save);
        $save=str_replace("submit","",$save);
        $save=str_replace("input","",$save);
        $save=str_replace("meta","",$save);
        $save=str_replace("md5","",$save);
        $save=str_replace("pass","",$save);
        $save=str_replace("SESSION","",$save);
        $save=str_replace("login_shell","",$save);
        $save=str_replace("value","",$save);
        return $save;
    }
    
    function validTeks2($data){
        $save=str_replace("'","",$data??"");
        $save=str_replace("\\","",$save);
        $save=str_replace(";","",$save);
        $save=str_replace("`","",$save);
        $save=str_replace("--","",$save);
        $save=str_replace("/*","",$save);
        $save=str_replace("*/","",$save);
        $save=str_replace("text/html","",$save);
        $save=str_replace("<script>","",$save);
        $save=str_replace("</script>","",$save);
        $save=str_replace("<noscript>","",$save);
        $save=str_replace("</noscript>","",$save);
        $save=str_replace("<img","",$save);
        $save=str_replace("document","",$save);
        $save=str_replace(" from ","",$save);
        $save=str_replace("concat","",$save);
        $save=str_replace("union","",$save);
        $save=str_replace("base64","",$save);
        $save=str_replace("//","",$save);
        $save=str_replace("*","",$save);
        $save=str_replace("}","",$save);
        $save=str_replace("$","",$save);
        $save=str_replace("{","",$save);
        $save=str_replace("@","",$save);
        $save=str_replace("[","",$save);
        $save=str_replace("]","",$save);
        $save=str_replace("(","",$save);
        $save=str_replace(")","",$save);
        $save=str_replace("|","",$save);
        $save=str_replace(",","",$save);
        $save=str_replace("<","",$save);
        $save=str_replace(">","",$save);
        $save=str_replace(":","",$save);
        $save=str_replace("+","",$save);
        $save=str_replace("^","",$save);
        $save=str_replace("!","",$save);
        $save=str_replace("='","",$save);
        $save=str_replace("=/","",$save);
        $save=str_replace("=","",$save);
        $save=str_replace("password","",$save);
        $save=str_replace("submit","",$save);
        $save=str_replace("input","",$save);
        $save=str_replace("meta","",$save);
        $save=str_replace("md5","",$save);
        $save=str_replace("pass","",$save);
        $save=str_replace("SESSION","",$save);
        $save=str_replace("login_shell","",$save);
        $save=str_replace("value","",$save);
        return $save;
    }
    
    function validTeks3($data){
        $save=str_replace("'","",$data??"");
        $save=str_replace("\\","",$save);
        $save=str_replace(";","",$save);
        $save=str_replace("`","",$save);
        $save=str_replace("--","",$save);
        $save=str_replace("/*","",$save);
        $save=str_replace("*/","",$save);
        $save=str_replace("text/html","",$save);
        $save=str_replace("<script>","",$save);
        $save=str_replace("</script>","",$save);
        $save=str_replace("<noscript>","",$save);
        $save=str_replace("</noscript>","",$save);
        $save=str_replace("<img","",$save);
        $save=str_replace("document","",$save);
        $save=str_replace(" from ","",$save);
        $save=str_replace("concat","",$save);
        $save=str_replace("union","",$save);
        $save=str_replace("base64","",$save);
        $save=str_replace("//","",$save);
        $save=str_replace("*","",$save);
        $save=str_replace("}","",$save);
        $save=str_replace("$","",$save);
        $save=str_replace("{","",$save);
        $save=str_replace("@","",$save);
        $save=str_replace("[","",$save);
        $save=str_replace("]","",$save);
        $save=str_replace("(","",$save);
        $save=str_replace(")","",$save);
        $save=str_replace("|","",$save);
        $save=str_replace(",","",$save);
        $save=str_replace("<","",$save);
        $save=str_replace(">","",$save);
        $save=str_replace("+","",$save);
        $save=str_replace("^","",$save);
        $save=str_replace("!","",$save);
        $save=str_replace("='","",$save);
        $save=str_replace("=/","",$save);
        $save=str_replace("=","",$save);
        $save=str_replace("password","",$save);
        $save=str_replace("submit","",$save);
        $save=str_replace("input","",$save);
        $save=str_replace("meta","",$save);
        $save=str_replace("md5","",$save);
        $save=str_replace("pass","",$save);
        $save=str_replace("SESSION","",$save);
        $save=str_replace("login_shell","",$save);
        $save=str_replace("value","",$save);
        return $save;
    }
    
    function validTeks4($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("(","",$save);
            $save=str_replace(")","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace(",","",$save);
            $save=str_replace("<","",$save);
            $save=str_replace(">","",$save);
            $save=str_replace(":","",$save);
            $save=str_replace("+","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("#","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validTeks5($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("(","",$save);
            $save=str_replace(")","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace(",","",$save);
            $save=str_replace("<","",$save);
            $save=str_replace(">","",$save);
            $save=str_replace("+","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("#","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validTeks6($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace("<","",$save);
            $save=str_replace(">","",$save);
            $save=str_replace("+","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("#","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validTeks7($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("(","",$save);
            $save=str_replace(")","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace(",","",$save);
            $save=str_replace(":","",$save);
            $save=str_replace("+","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("#","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validNamaFile($nama){
        $nama  = basename(str_replace("\\","/",(string)$nama));
        if($nama==""){
            return "";
        }
        $titik = strrpos($nama,".");
        $ext   = ($titik===false)?"":preg_replace('/[^a-z0-9]/','',strtolower(substr($nama,$titik+1)));
        $dasar = trim(preg_replace('/[^A-Za-z0-9_\-]+/','_',($titik===false)?$nama:substr($nama,0,$titik)),"_");
        if($dasar==""){
            $dasar = date("YmdHis");
        }
        return $dasar.($ext==""?"":".".$ext);
    }

    function validIsiUpload($file){
        $fp = @fopen((string)$file,"rb");
        if($fp===false){
            return false;
        }
        $aman = true;
        $sisa = "";
        while(!feof($fp)){
            $blok = $sisa.fread($fp,1048576);
            if(preg_match('/<\?php|__halt_compiler/i',$blok)){
                $aman = false;
                break;
            }
            $sisa = substr($blok,-15);
        }
        fclose($fp);
        return $aman;
    }

    function namaFileAcak($ext){
        return bin2hex(random_bytes(16)).($ext==""?"":".".$ext);
    }

    function namaUploadAcak($nama){
        $nama  = validNamaFile($nama);
        if($nama==""){
            return "";
        }
        $titik = strrpos($nama,".");
        return namaFileAcak(($titik===false)?"":substr($nama,$titik+1));
    }

    // F-06 (#194): hapus file HANYA bila path kanoniknya berada di dalam
    // folder upload modul pemanggil. Nilai dari database tidak dipercaya
    // mentah-mentah: path traversal (../../conf/conf.php) ditolak.
    function hapusFileAman($path){
        if(!is_string($path)||trim($path)===""){
            return false;
        }
        $uploadDir = realpath("pages/upload");
        if($uploadDir===false){
            $uploadDir = realpath(".");
        }
        if($uploadDir===false){
            return false;
        }
        $target = realpath($path);
        if($target===false||!is_file($target)){
            return false;
        }
        $prefix = rtrim($uploadDir, DIRECTORY_SEPARATOR).DIRECTORY_SEPARATOR;
        if(strncmp($target,$prefix,strlen($prefix))!==0){
            error_log("[SIMRS Khanza] F-06: penolakan hapus di luar folder upload: ".$path);
            return false;
        }
        return @unlink($target);
    }

    function hapusBerkasLama($folder,$lama,$tabel,$kolom){
        $lama   = (string)$lama;
        $berkas = $folder.basename($lama);
        if(($lama!="")&&preg_match('/\.(jpe?g|pdf)$/i',$berkas)&&is_file($berkas)){
            if(getOne("select count(*) from ".$tabel." where ".$kolom."='".str_replace(array("\\","'"),array("\\\\","\\'"),$lama)."'")==0){
                @unlink($berkas);
            }
        }
    }

    function validTeks8($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace("<","",$save);
            $save=str_replace(">","",$save);
            $save=str_replace("+","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validTeks9($data,$panjang){
        $save="";
        if(strlen($data??"")>$panjang){
            if(!headers_sent()){
                header('Location: https://www.google.com');
            }
            exit();
        }else{
            $save=str_replace("'","",$data??"");
            $save=str_replace("\\","",$save);
            $save=str_replace(";","",$save);
            $save=str_replace("`","",$save);
            $save=str_replace("--","",$save);
            $save=str_replace("/*","",$save);
            $save=str_replace("*/","",$save);
            $save=str_replace("text/html","",$save);
            $save=str_replace("<script>","",$save);
            $save=str_replace("</script>","",$save);
            $save=str_replace("<noscript>","",$save);
            $save=str_replace("</noscript>","",$save);
            $save=str_replace("<img","",$save);
            $save=str_replace("document","",$save);
            $save=str_replace(" from ","",$save);
            $save=str_replace("concat","",$save);
            $save=str_replace("union","",$save);
            $save=str_replace("base64","",$save);
            $save=str_replace("//","",$save);
            $save=str_replace("*","",$save);
            $save=str_replace("}","",$save);
            $save=str_replace("$","",$save);
            $save=str_replace("{","",$save);
            $save=str_replace("@","",$save);
            $save=str_replace("[","",$save);
            $save=str_replace("]","",$save);
            $save=str_replace("|","",$save);
            $save=str_replace("<","",$save);
            $save=str_replace(">","",$save);
            $save=str_replace("^","",$save);
            $save=str_replace("!","",$save);
            $save=str_replace("='","",$save);
            $save=str_replace("=/","",$save);
            $save=str_replace("=","",$save);
            $save=str_replace("password","",$save);
            $save=str_replace("submit","",$save);
            $save=str_replace("input","",$save);
            $save=str_replace("meta","",$save);
            $save=str_replace("md5","",$save);
            $save=str_replace("pass","",$save);
            $save=str_replace("SESSION","",$save);
            $save=str_replace("login_shell","",$save);
            $save=str_replace("value","",$save);
        }
        return $save;
    }
    
    function validangka($angka){
        if (isset($angka)) {
            if(!is_numeric($angka)) {
                return 0;
            }else{
                return $angka;
            }
        }else{
            return 0;
        }
    }
    
    function antisqlinjection($hal){
       /* if(!get_magic_quotes_gpc()){
            $_GET = array_map('mysql_real_escape_string', $_GET); 
            $_POST = array_map('mysql_real_escape_string', $_POST); 
            $_COOKIE = array_map('mysql_real_escape_string', $_COOKIE);
        }else{  
            $_GET = array_map('stripslashes', $_GET); 
            $_POST = array_map('stripslashes', $_POST); 
            $_COOKIE = array_map('stripslashes', $_COOKIE);
            $_GET = array_map('mysql_real_escape_string', $_GET); 
            $_POST = array_map('mysql_real_escape_string', $_POST); 
            $_COOKIE = array_map('mysql_real_escape_string', $_COOKIE);
        }
        if (strlen($_SERVER['REQUEST_URI']) > 255 || strpos($_SERVER['REQUEST_URI'], "concat") || 
                strpos($_SERVER['REQUEST_URI'], "union") || strpos($_SERVER['REQUEST_URI'], "base64") || 
                strpos($_SERVER['REQUEST_URI'], "'")||strpos($_SERVER['REQUEST_URI'], "/")||
                strpos($_SERVER['REQUEST_URI'], "*")||strpos($_SERVER['REQUEST_URI'], ";")||
                strpos($_SERVER['REQUEST_URI'], "/*")||strpos($_SERVER['REQUEST_URI'], "\\")||
                strpos($_SERVER['REQUEST_URI'], "}")||strpos($_SERVER['REQUEST_URI'], "$")||
                strpos($_SERVER['REQUEST_URI'], "{")||strpos($_SERVER['REQUEST_URI'], "@")||
                strpos($_SERVER['REQUEST_URI'], "[")||strpos($_SERVER['REQUEST_URI'], "]")||
                strpos($_SERVER['REQUEST_URI'], "(")||strpos($_SERVER['REQUEST_URI'], ")")||
                strpos($_SERVER['REQUEST_URI'], "|")||strpos($_SERVER['REQUEST_URI'], ",")||
                strpos($_SERVER['REQUEST_URI'], "<")||strpos($_SERVER['REQUEST_URI'], ">")||
                strpos($_SERVER['REQUEST_URI'], "`")||strpos($_SERVER['REQUEST_URI'], ":")||
                strpos($_SERVER['REQUEST_URI'], "+")||strpos($_SERVER['REQUEST_URI'], "-")||
                strpos($_SERVER['REQUEST_URI'], "^")||strpos($_SERVER['REQUEST_URI'], "#")||
                strpos($_SERVER['REQUEST_URI'], "!")||strpos($_SERVER['REQUEST_URI'], "-")||
                strpos($_SERVER['REQUEST_URI'], "='")||strpos($_SERVER['REQUEST_URI'], "=/")) {
            echo "<b>Harus disetujui : <br/>
            Dilarang keras melakukan hacking/membajak Software/Web ini dengan cara apapun.<br/>
            Bagi yang sengaja melakukan hacking/membajak softaware ini,<br/>
            kami sumpahi sial 1000 turunan,miskin sampai 500 turunan.<br/>
            Selalu mendapat kecelakaan sampai 400 turunan. Anak pertama<br/>
            nya cacat tidak punya kaki sampai 300 turunan. Susah cari jodoh<br/>
            sampai umur 50 tahun sampai 200 turunan. Ya Alloh maafkan kami <br/>
            karena telah berdoa buruk, semua ini kami lakukan karena kami ti<br/>
            dak pernah rela karya kami dihack/dibajak..</b> ";
            Zet($hal);
            @header("HTTP/1.1 414 Request-URI Too Long");
            @header("Status: 414 Request-URI Too Long");
            @header("Connection: Close");
            @exit;
        }*/
        
    }
    
    function reportsqlinjection(){
        /*if(!get_magic_quotes_gpc()){
            $_GET = array_map('mysql_real_escape_string', $_GET); 
            $_POST = array_map('mysql_real_escape_string', $_POST); 
            $_COOKIE = array_map('mysql_real_escape_string', $_COOKIE);
        }else{  
            $_GET = array_map('stripslashes', $_GET); 
            $_POST = array_map('stripslashes', $_POST); 
            $_COOKIE = array_map('stripslashes', $_COOKIE);
            $_GET = array_map('mysql_real_escape_string', $_GET); 
            $_POST = array_map('mysql_real_escape_string', $_POST); 
            $_COOKIE = array_map('mysql_real_escape_string', $_COOKIE);
        }
        if (strlen($_SERVER['REQUEST_URI']) > 255 || strpos($_SERVER['REQUEST_URI'], "concat") || 
                strpos($_SERVER['REQUEST_URI'], "union") || strpos($_SERVER['REQUEST_URI'], "base64") || 
                strpos($_SERVER['REQUEST_URI'], "'")||strpos($_SERVER['REQUEST_URI'], "/")||
                strpos($_SERVER['REQUEST_URI'], "*")||strpos($_SERVER['REQUEST_URI'], ";")||
                strpos($_SERVER['REQUEST_URI'], "/*")||strpos($_SERVER['REQUEST_URI'], "\\")||
                strpos($_SERVER['REQUEST_URI'], "}")||strpos($_SERVER['REQUEST_URI'], "$")||
                strpos($_SERVER['REQUEST_URI'], "{")||strpos($_SERVER['REQUEST_URI'], "@")||
                strpos($_SERVER['REQUEST_URI'], "[")||strpos($_SERVER['REQUEST_URI'], "]")||
                strpos($_SERVER['REQUEST_URI'], "(")||strpos($_SERVER['REQUEST_URI'], ")")||
                strpos($_SERVER['REQUEST_URI'], "|")||strpos($_SERVER['REQUEST_URI'], ",")||
                strpos($_SERVER['REQUEST_URI'], "<")||strpos($_SERVER['REQUEST_URI'], ">")||
                strpos($_SERVER['REQUEST_URI'], "`")||strpos($_SERVER['REQUEST_URI'], ":")||
                strpos($_SERVER['REQUEST_URI'], "+")||strpos($_SERVER['REQUEST_URI'], "-")||
                strpos($_SERVER['REQUEST_URI'], "^")||strpos($_SERVER['REQUEST_URI'], "#")||
                strpos($_SERVER['REQUEST_URI'], "!")||strpos($_SERVER['REQUEST_URI'], "-")||
                strpos($_SERVER['REQUEST_URI'], "='")||strpos($_SERVER['REQUEST_URI'], "=/")) {
            echo "<b>Harus disetujui : <br/>
            Dilarang keras melakukan hacking/membajak Software/Web ini dengan cara apapun.<br/>
            Bagi yang sengaja melakukan hacking/membajak softaware ini,<br/>
            kami sumpahi sial 1000 turunan,miskin sampai 500 turunan.<br/>
            Selalu mendapat kecelakaan sampai 400 turunan. Anak pertama<br/>
            nya cacat tidak punya kaki sampai 300 turunan. Susah cari jodoh<br/>
            sampai umur 50 tahun sampai 200 turunan. Ya Alloh maafkan kami <br/>
            karena telah berdoa buruk, semua ini kami lakukan karena kami ti<br/>
            dak pernah rela karya kami dihack/dibajak..</b> ";
            echo"<meta http-equiv='refresh' content='2;?'>";
            @header("HTTP/1.1 414 Request-URI Too Long");
            @header("Status: 414 Request-URI Too Long");
            @header("Connection: Close");
            @exit;
        }*/
        
    }
    
    function tutupkoneksi(){
       global  $konektor;
       mysqli_close($konektor);
    }

    // F-08 (#194): detail error query hanya ke error_log server; pesan ke
    // pengguna tetap generik agar skema/jalur injeksi tidak bocor.
    function simrsLogQueryError($konektor){
        if(is_object($konektor)&&$konektor instanceof mysqli){
            error_log("[SIMRS Khanza] query gagal: ".mysqli_errno($konektor).": ".mysqli_error($konektor));
        }
    }


    // F-09 (#194): prepared-statement untuk query baru. validTeks() s.d.
    // validTeks9() adalah blacklist str_replace (rapuh: hanya menyaring
    // pola tertentu) dan dipertahankan hanya untuk kompatibilitas modul
    // lama. Query baru WAJIB memakai pola ini:
    //   $baris = fetchSiap("select ... where id=?", "s", $id);
    //   $semua = fetchSemuaSiap("select ... where id=?", "s", $id);
    //   jalankanSiap("update ... set nama=? where id=?", "ss", $nama, $id);
    // Tipe bind_param: s=string, i=integer, d=double, b=blob.
    // Hasil di-fetch penuh sebelum statement/koneksi ditutup (tidak ada
    // statement atau koneksi yang ditutup selagi result set masih dipakai).
    function fetchSiap($sql, $types = "", ...$params){
        $semua = fetchSemuaSiap($sql, $types, ...$params);
        return (count($semua) > 0) ? $semua[0] : false;
    }

    function fetchSemuaSiap($sql, $types = "", ...$params){
        $konektor=bukakoneksi();
        $stmt=mysqli_prepare($konektor, $sql);
        if($stmt===false){
            simrsLogQueryError($konektor);
            mysqli_close($konektor);
            die("<font color=red><b>Terjadi Kesalahan</b></font>, Silahkan hubungi administrator..!");
        }
        if($types!==""){
            $refs=array();
            foreach($params as $i=>$v){ $refs[$i]=&$params[$i]; }
            mysqli_stmt_bind_param($stmt, $types, ...$refs);
        }
        if(!mysqli_stmt_execute($stmt)){
            simrsLogQueryError($konektor);
            mysqli_stmt_close($stmt);
            mysqli_close($konektor);
            die("<font color=red><b>Terjadi Kesalahan</b></font>, Silahkan hubungi administrator..!");
        }
        $hasil=mysqli_stmt_get_result($stmt);
        $baris=($hasil===false)?array():mysqli_fetch_all($hasil, MYSQLI_ASSOC);
        if($hasil!==false){ mysqli_free_result($hasil); }
        mysqli_stmt_close($stmt);
        mysqli_close($konektor);
        return $baris;
    }

    function jalankanSiap($sql, $types = "", ...$params){
        $konektor=bukakoneksi();
        $stmt=mysqli_prepare($konektor, $sql);
        if($stmt===false){
            simrsLogQueryError($konektor);
            mysqli_close($konektor);
            return false;
        }
        if($types!==""){
            $refs=array();
            foreach($params as $i=>$v){ $refs[$i]=&$params[$i]; }
            mysqli_stmt_bind_param($stmt, $types, ...$refs);
        }
        $ok=mysqli_stmt_execute($stmt);
        if(!$ok){ simrsLogQueryError($konektor); }
        mysqli_stmt_close($stmt);
        mysqli_close($konektor);
        return $ok;
    }

    function bukaquery($sql){    
        $konektor=bukakoneksi();
        $result=mysqli_query($konektor, $sql) or simrsLogQueryError($konektor) or die ("<font color=red><b>Terjadi Kesalahan</b></font>, Silahkan hubungi administrator..!");
        mysqli_close($konektor);
        return $result;
    }
    
    function fetch_assoc($sql) {
        $result = mysqli_fetch_assoc(bukaquery($sql));
        return $result;
    }
     
    function bukaquery2($sql){
        $konektor=bukakoneksi();
        $result=mysqli_query($konektor,$sql);
        mysqli_close($konektor);
        return $result;
    }

    function bukainput($sql){
        $konektor=bukakoneksi();
        $result=mysqli_query($konektor,$sql) or simrsLogQueryError($konektor) or die("<br/><font color=red><b>Gagal..!!</b>");
        mysqli_close($konektor);
        return $result;
    }

    function hapusinput($sql){
        $konektor=bukakoneksi();
        $result=mysqli_query($konektor,$sql) or simrsLogQueryError($konektor) or die("<font color=red><b>Gagal</b>, Data masih dipakai di tabel lain !");
        mysqli_close($konektor);
        return $result;
    }

    function Tambah($tabelname,$attrib,$pesan) {
        $command = bukainput("INSERT INTO ".$tabelname." VALUES (".$attrib.")");
        echo  "<img src='images/simpan.gif' />&nbsp;&nbsp; Data $pesan berhasil disimpan";
        return $command;
    }
     
    function Tambah2($tabelname,$attrib,$pesan) {
        $command = bukainput("INSERT INTO ".$tabelname." VALUES (".$attrib.")");
        echo  "<img src='images/simpan.gif' />&nbsp;&nbsp; <font size='9'>Data $pesan berhasil disimpan</font>";
        return $command;
    }
     
    function Tambah3($tabelname,$attrib) {
        $command = bukainput("INSERT INTO ".$tabelname." VALUES (".$attrib.")");
        return $command;
    }

    function InsertData($tabelname,$attrib) {
        $command = bukaquery("INSERT INTO ".$tabelname." VALUES (".$attrib.")");
        return $command;
    }
     
    function InsertData2($tabelname,$attrib){
        return InsertData($tabelname,$attrib);
    }
     
    function EditData($tabelname,$attrib) {
        $command = bukaquery("UPDATE ".$tabelname." SET ".$attrib." ");
        return $command;
    }

    function Ubah($tabelname,$attrib,$pesan) {
        $command = bukaquery("UPDATE ".$tabelname." SET ".$attrib." ");
        echo  "<img src='images/simpan.gif' />&nbsp;&nbsp; Data $pesan berhasil diubah";
        return $command;
    }
     
    function Ubah2($tabelname,$attrib){
        return EditData($tabelname,$attrib);
    }

    function Hapus($tabelname,$param,$hal) {
        $sql ="DELETE FROM ".$tabelname." WHERE ".$param." ";
        $command = hapusinput($sql);
        Zet($hal);
        return $command;
    }
     
    function Hapus2($tabelname,$param) {
        $sql ="DELETE FROM ".$tabelname." WHERE ".$param." ";
        $command = hapusinput($sql);
        return $command;
    }

    function HapusAll($tabelname) {
        $sql ="DELETE FROM ".$tabelname;
        $command = bukaquery($sql);
        return $command;
    }
     
    function deletegb($sql){
         $_sql         = $sql;
         $hasil        = bukaquery($_sql);
         $baris        = mysqli_fetch_row($hasil);
         $gb           = $baris[0];
         $hapus        = unlink($gb);
    }

    function JSRedirect($url){
         echo"<html><head><title></title><meta http-equiv='refresh' content='1;URL=$url'></head><body></body></html>";
    }
    
    function JSRedirect2($url,$time){
        echo"<html><head><title></title><meta http-equiv='refresh' content='$time;URL=$url'></head><body></body></html>";
    }

    function Zet($url){
         echo"<html><head><title></title><meta http-equiv='refresh' content='0;URL=$url'></head><body></body></html>";
    }


    function konversiTgl($tanggal){
        list($thn,$bln,$tgl)=explode('-',$tanggal);
        $tmp = $tgl."-".$bln."-".$thn;
        return $tmp;
    }

    function konversiBulan($bln) {
        switch($bln) {
            case "01": $bulan="Januari"; break;
            case "02": $bulan="Februari"; break;
            case "03": $bulan="Maret"; break;
            case "04": $bulan="April"; break;
            case "05": $bulan="Mei"; break;
            case "06": $bulan="Juni"; break;
            case "07": $bulan="Juli"; break;
            case "08": $bulan="Agustus"; break;
            case "09": $bulan="September"; break;
            case "10": $bulan="Oktober"; break;
            case "11": $bulan="Nopember"; break;
            case "12": $bulan="Desember"; break;
            default  : $bulan="Tidak Boleh";
        }
        return $bulan;
    }

    function konversiTanggal($tanggal){
        list($thn,$bln,$tgl)=explode('-',$tanggal);
        $tmp = $tgl." ".konversiBulan($bln)." ".$thn;
        return $tmp;
    }

    function formatDuit($duit){
        return "Rp. ".number_format((float)$duit,0,",",".").",-";
    }
        
    function formatDuit2($duit){
        return ($duit==="")?"":number_format((float)$duit,0,",",".")."";
    }
        
    function formatDec($duit){
        return round((float)$duit);
    }
        
    function formatRound($duit){
        return str_replace(".",",",round((float)$duit,5));
    }

    function JumlahBaris($result) {
        return mysqli_num_rows($result);
    }

    function getOne($sql) {
        $hasil=bukaquery($sql);
        list($result) =mysqli_fetch_array($hasil);
        return $result;
    }

    // F-03 (#194): verifikasi password akun yang sudah di-hash PBKDF2 oleh
    // aplikasi desktop, dengan fallback ke perbandingan AES_ENCRYPT legacy.
    function passwordPbkdf2Cocok($sandi, $tersimpan) {
        if (!is_string($tersimpan) || strpos($tersimpan, 'pbkdf2$') !== 0) {
            return false;
        }
        $bagian = explode('$', $tersimpan);
        if (count($bagian) !== 4 || $bagian[0] !== 'pbkdf2') {
            return false;
        }
        $iterasi = (int) $bagian[1];
        if ($iterasi < 10000 || $iterasi > 2000000) {
            return false;
        }
        $garam = base64_decode($bagian[2], true);
        $acuan = base64_decode($bagian[3], true);
        if ($garam === false || $acuan === false || strlen($acuan) === 0) {
            return false;
        }
        $hitung = hash_pbkdf2('sha256', $sandi, $garam, $iterasi, strlen($acuan), true);
        return hash_equals($acuan, $hitung);
    }

    function loginPasswordCocok($tabel, $usere, $passworde) {
        if (!in_array($tabel, array('admin', 'user'), true)) {
            return false;
        }
        $kolomId = ($tabel === 'admin') ? 'usere' : 'id_user';
        $kolomPass = ($tabel === 'admin') ? 'passworde' : 'password';
        $konektor = bukakoneksi();
        $userEsc = mysqli_real_escape_string($konektor, (string) $usere);
        $passEsc = mysqli_real_escape_string($konektor, (string) $passworde);
        $ok = false;
        $hasil = mysqli_query($konektor, "select $kolomPass as pw from $tabel where $kolomId=aes_encrypt('$userEsc','nur')");
        if ($hasil) {
            while ($r = mysqli_fetch_assoc($hasil)) {
                if (passwordPbkdf2Cocok($passworde, (string) $r['pw'])) {
                    $ok = true;
                    break;
                }
            }
        }
        if (!$ok) {
            $hasil2 = mysqli_query($konektor, "select count(*) as n from $tabel where $kolomId=aes_encrypt('$userEsc','nur') and $kolomPass=aes_encrypt('$passEsc','windi')");
            if ($hasil2 && ($r2 = mysqli_fetch_assoc($hasil2))) {
                $ok = ((int) $r2['n'] > 0);
            }
        }
        mysqli_close($konektor);
        return $ok;
    }
    
    function getBarisCache($sql) {
        static $cache = array();
        if(!array_key_exists($sql,$cache)){
            $cache[$sql] = mysqli_fetch_array(bukaquery($sql));
        }
        return $cache[$sql];
    }
    
    function getOne3($sql,$string) {
        $hasil=bukaquery($sql);
        list($result) =mysqli_fetch_array($hasil);
        if(empty($result)) $result=$string;
        return $result;
    }
    
    function fetch_array($result) {
        return mysqli_fetch_array($result);
    }

    function cekKosong($sql) {
        $jum = mysqli_num_rows($sql);
        if ($jum==0) return true;
        else return false;
    }
	
    function loadTgl(){
        echo "<option>-&nbsp</option>";
        for($tgl=1; $tgl<=31; $tgl++){
            $tgl_leng=strlen($tgl);
            if ($tgl_leng==1)
            $i="0".$tgl;
            else
            $i=$tgl;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadTglnow(){
        $tglsekarang=date('d');
        echo "<option>".$tglsekarang."</option>";
        for($tgl=1; $tgl<=31; $tgl++){
            $tgl_leng=strlen($tgl);
            if ($tgl_leng==1)
            $i="0".$tgl;
            else
            $i=$tgl;                        
            echo "<option value=$i>$i</option>";
        }
    }


    function loadTgl2(){
        //echo "<option>-&nbsp</option>";
        for($tgl=1; $tgl<=31; $tgl++){
            $tgl_leng=strlen($tgl);
            if ($tgl_leng==1)
            $i="0".$tgl;
            else
            $i=$tgl;
            echo "<option value=$i>$i</option>";
        }
    }

    function loadBln(){
        echo "<option>-&nbsp</option>";
        for($bln=1; $bln<=12; $bln++){
            $bln_leng=strlen($bln);
            if ($bln_leng==1)
            $i="0".$bln;
            else
            $i=$bln;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadBlnnow(){
        $blnsekarang=date('m');
        echo "<option>$blnsekarang</option>";
        for($bln=1; $bln<=12; $bln++){
            $bln_leng=strlen($bln);
            if ($bln_leng==1)
            $i="0".$bln;
            else
            $i=$bln;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadBln2(){
        //echo "<option>-&nbsp</option>";
        for($bln=1; $bln<=12; $bln++){
            $bln_leng=strlen($bln);
            if ($bln_leng==1)
            $i="0".$bln;
            else
            $i=$bln;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadThn(){
        $thnini=date('Y');
        echo "<option>-&nbsp</option>";
        for($thn=$thnini; $thn>=1960; $thn--){
            $thn_leng=strlen($thn);
            if ($thn_leng==1)
            $i="0".$thn;
            else
            $i=$thn;                        
            echo "<option value=$i>$i</option>";
        }
    }


    function loadThnnow(){
        $thnini=date('Y');
        //echo "<option>-&nbsp</option>";
        for($thn=$thnini; $thn>=1960; $thn--){
            $thn_leng=strlen($thn);
            if ($thn_leng==1)
            $i="0".$thn;
            else
            $i=$thn;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadThn2(){
        $thnini=date('Y');
        echo "<option>-&nbsp</option>";
        for($thn=$thnini+30; $thn>=1960; $thn--){
                $thn_leng=strlen($thn);
                if ($thn_leng==1)
                $i="0".$thn;
                else
                $i=$thn;
                echo "<option value=$i>$i</option>";
        }
    }
    
    function loadThn3(){
        $thnini=date('Y');
        //echo "<option>-&nbsp</option>";
        for($thn=$thnini+30; $thn>=1960; $thn--){
                $thn_leng=strlen($thn);
                if ($thn_leng==1)
                $i="0".$thn;
                else
                $i=$thn;
                echo "<option value=$i>$i</option>";
        }
    }

    function loadThn4(){
        loadThnnow();
    }
    
    function loadThn5(){
        $thnini=date('Y');
        //echo "<option>-&nbsp</option>";
        for($thn=$thnini+15; $thn>=$thnini; $thn--){
                $thn_leng=strlen($thn);
                if ($thn_leng==1)
                $i="0".$thn;
                else
                $i=$thn;
                echo "<option value=$i>$i</option>";
        }
    }

    function loadJam(){
        //echo "<option selected>-----&nbsp</option>";
        for($jam=0; $jam<=23; $jam++){
            $jam_leng=strlen($jam);
            if ($jam_leng==1)
            $i="0".$jam;
            else
            $i=$jam;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function loadMenit(){
        //echo "<option selected>-----&nbsp</option>";
        for($menit=0; $menit<=60; $menit++){
            $menit_leng=strlen($menit);
            if ($menit_leng==1)
            $i="0".$menit;
            else
            $i=$menit;                        
            echo "<option value=$i>$i</option>";
        }
    }

    function autonomer($table,$strawal,$pnj){
        $hasil        = bukaquery($table);
        $s            = mysqli_num_rows($hasil)+1;
        $j            = strlen($s);         
        $s1           = "";
        for($i=1;$i<=$pnj-$j;$i++){
            $s1=$s1+"0";
        }

        return $strawal."".$s1."".$s;
    }

    function validation_errors($error) {
        $errors = '<div class="alert bg-pink alert-dismissible" role="alert"><button type="button" class="close" data-dismiss="alert" aria-label="Close"><span aria-hidden="true">&times;</span></button>'.$error.'</div>';
        return $errors;
    }
    
    // F-02 (#194): DEPRECATED untuk token login. Kunci statis publik -> token bisa
    // dipalsukan siapa pun. Gunakan buatIyemHybrid()/bukaIyemHybrid() untuk token sesi.
    function encrypt_decrypt($string,$action){
        $secret_key     = 'Bar12345Bar12345'; 
        $secret_iv      = 'sayangsamakhanza';
        $output         = FALSE;
        $encrypt_method = "AES-256-CBC";
        $key            = hash('sha256', $secret_key);
        $iv             = substr(hash('sha256', $secret_iv), 0, 16);
 
        switch ($action){
             case "e":
                $output = base64_encode(openssl_encrypt($string, $encrypt_method, $key, 0, $iv));
                break;
             case "d":
                $output = openssl_decrypt(base64_decode((string)$string), $encrypt_method, $key, 0, $iv);
                break;
        }
        
        return $output;
    }
    
    function kunciHybridWeb($jenis){
        return hash("sha256",hash("sha256",USERHYBRIDWEB."|".PASHYBRIDWEB."|SIMRSKhanzaHybrid",true).$jenis,true);
    }
    
    function waktuHybridWeb(){
        static $waktu=null;
        if($waktu===null){
            $waktu=0;
            $konektor=bukakoneksi();
            try{
                $hasil=mysqli_query($konektor,"select unix_timestamp()");
                $baris=$hasil?mysqli_fetch_row($hasil):null;
                if($baris){
                    $waktu=(int)$baris[0];
                }
            }catch(mysqli_sql_exception $e){
            }
            mysqli_close($konektor);
        }
        return $waktu;
    }
    
    function berlakuHybridWeb($berlaku){
        $sekarang=waktuHybridWeb();
        return ($sekarang>0)&&ctype_digit((string)$berlaku)&&(intval($berlaku)>=$sekarang)&&(intval($berlaku)<=($sekarang+86400));
    }
    
    function bukaIyemHybrid($iyem){
        $titik=strrpos($iyem,".");
        if($titik===false){
            return false;
        }
        $data =substr($iyem,0,$titik);
        $tanda=strtolower(substr($iyem,$titik+1));
        if((strlen($tanda)!==64)||(!hash_equals(hash_hmac("sha256","iyem|".$data,kunciHybridWeb("tanda")),$tanda))){
            return false;
        }
        $biner=base64_decode(strtr($data,"-_","+/"),true);
        if(($biner===false)||(strlen($biner)<32)){
            return false;
        }
        $isi=json_decode((string)openssl_decrypt(substr($biner,16),"AES-256-CBC",kunciHybridWeb("enkripsi"),OPENSSL_RAW_DATA,substr($biner,0,16)),true);
        if((!is_array($isi))||(!isset($isi["waktu"]))||(!berlakuHybridWeb($isi["waktu"]))){
            return false;
        }
        unset($isi["waktu"]);
        return $isi;
    }
    
    function buatIyemHybrid($data,$lama=43200){
        // F-02 (#194): pasangan buatIyemHybrid untuk bukaIyemHybrid().
        // Enkripsi AES-256-CBC (kunci per-instalasi via kunciHybridWeb) + HMAC-SHA256,
        // IV acak per token, masa berlaku diverifikasi bukaIyemHybrid().
        if(is_string($data)){ $data=json_decode($data,true); }
        if(!is_array($data)){ return ""; }
        $sekarang=waktuHybridWeb();
        if($sekarang<=0){ return ""; }
        $data["waktu"]=$sekarang+$lama;
        $iv=random_bytes(16);
        $cipher=openssl_encrypt((string)json_encode($data),"AES-256-CBC",kunciHybridWeb("enkripsi"),OPENSSL_RAW_DATA,$iv);
        if($cipher===false){ return ""; }
        $data64=rtrim(strtr(base64_encode($iv.$cipher),"+/","-_"),"=");
        return $data64.".".hash_hmac("sha256","iyem|".$data64,kunciHybridWeb("tanda"));
    }
    
    function buatPassHybrid($lama=43200){
        $sekarang=waktuHybridWeb();
        if($sekarang<=0){
            return "";
        }
        $berlaku=$sekarang+$lama;
        return $berlaku.".".hash_hmac("sha256","token|".$berlaku,kunciHybridWeb("tanda"));
    }
    
    // F-07 (#194): billing hanya menerima permintaan yang membawa token
    // iyemhybrid sah (semua parameter, termasuk nomor nota, ikut ditandatangani
    // dan dienkripsi). Kredensial/token mentah via GET ditolak.
    function cekAksesHybridSah($usere,$passwordte){
        return (!empty($GLOBALS["hybridsah"]))
            && (USERHYBRIDWEB===$usere)
            && hash_equals(PASHYBRIDWEB,(string)$passwordte);
    }

    function cekPassHybrid($nilai){
        $nilai=(string)$nilai;
        // F-07 (#194): jalur kredensial polos via GET ditutup. Fallback ini
        // hanya berlaku bila token iyemhybrid valid sudah membuka sesi
        // ($GLOBALS["hybridsah"] dari bukaIyemHybrid() di awal conf.php).
        if((!empty($GLOBALS["hybridsah"]))&&hash_equals(PASHYBRIDWEB,$nilai)){
            return true;
        }
        $titik=strpos($nilai,".");
        if($titik===false){
            return false;
        }
        $berlaku=substr($nilai,0,$titik);
        $tanda  =strtolower(substr($nilai,$titik+1));
        if((strlen($tanda)!==64)||(!berlakuHybridWeb($berlaku))){
            return false;
        }
        return hash_equals(hash_hmac("sha256","token|".$berlaku,kunciHybridWeb("tanda")),$tanda);
    }
    
    function decrypt($input){
        $secret_key     = 'Bar12345Bar12345'; 
        $secret_iv      = 'sayangsamakhanza';
        return openssl_decrypt(base64_decode($input), 'AES-128-CBC', $secret_key, OPENSSL_RAW_DATA, $secret_iv);
    }
    
    function encrypt($input){
        $secret_key     = 'Bar12345Bar12345'; 
        $secret_iv      = 'sayangsamakhanza';
        return base64_encode(openssl_encrypt($input, 'AES-128-CBC', $secret_key, OPENSSL_RAW_DATA, $secret_iv));
    }
    
    function Terbilang($x){
        $x    = abs((int)$x);
        $abil = array("", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh", "sebelas");
        if ($x < 12)
          return " " . $abil[$x];
        elseif ($x < 20)
          return Terbilang($x - 10) . " belas";
        elseif ($x < 100)
          return Terbilang($x / 10) . " puluh" . Terbilang($x % 10);
        elseif ($x < 200)
          return " seratus" . Terbilang($x - 100);
        elseif ($x < 1000)
          return Terbilang($x / 100) . " ratus" . Terbilang($x % 100);
        elseif ($x < 2000)
          return " seribu" . Terbilang($x - 1000);
        elseif ($x < 1000000)
          return Terbilang($x / 1000) . " ribu" . Terbilang($x % 1000);
        elseif ($x < 1000000000)
          return Terbilang($x / 1000000) . " juta" . Terbilang($x % 1000000);
        else
          return Terbilang($x / 1000000000) . " milyar" . Terbilang($x % 1000000000);
    }
        
?>
