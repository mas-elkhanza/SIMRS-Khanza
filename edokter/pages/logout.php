<?php	
     ini_set("session.cookie_httponly","1");
     session_start();
     $_SESSION["ses_dokter"]=null;
     unset($_SESSION["ses_dokter"]); 
     session_destroy();
     exit(header("Location:../index.php"));
?>
