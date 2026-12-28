<?php	
        ini_set("session.cookie_httponly","1");
        ini_set("session.cookie_samesite","Lax");
        ini_set("session.use_strict_mode","1");
        if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
            ini_set("session.cookie_secure","1");
        }
        session_start();
	session_destroy();
	require_once "conf/command.php";
	if (cekSessiAdmin())
	{
	    unset($_SESSION["ses_admin_gambarpemeriksaanendoskopifaringlaring"]);
	}
       
	header("Location:index.php");
	
?>
