<?php	
     require_once(__DIR__.'/../conf/sesi.php');
     dk_mulai_sesi();
     $_SESSION["ses_dokter"]=null;
     unset($_SESSION["ses_dokter"]); 
     session_destroy();
     exit(header("Location:../index.php"));
?>
