<?php	
     ini_set("session.cookie_httponly","1");
     session_start();
     $_SESSION["ses_emcu"]=null;
     unset($_SESSION["ses_emcu"]); 
     session_destroy();
     exit(header("Location:../index.php"));
?>
