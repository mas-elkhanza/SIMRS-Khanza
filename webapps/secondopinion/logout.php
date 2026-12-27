<?php
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    session_start();
    require_once "conf/command.php";
    if (cekSessiAdmin()){
        unset($_SESSION["ses_admin_secondopinion"]);
    }
    session_destroy();
    header("Location:index.php");
?>
