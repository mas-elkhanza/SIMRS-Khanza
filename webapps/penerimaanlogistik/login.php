<?php
    include_once "conf/command.php";
    require_once('../conf/conf.php');
    
    $usere      = trim(isset($_GET['usere']))?trim($_GET['usere']):NULL;
    $passwordte = trim(isset($_GET['passwordte']))?trim($_GET['passwordte']):NULL;
    $url        = "index.php?act=Home";
    if ($_GET['act']=="login"){
        if((USERHYBRIDWEB==$usere)&&(PASHYBRIDWEB==$passwordte)){
            session_start();
            session_regenerate_id(true);
            $_SESSION['ses_admin_penerimaanlogistik']="admin";
            $_SESSION['nofaktur']=validTeks($_GET['nofaktur']);
            $url = "index.php?act=Kamera";			
        }else{
            session_start();
            session_destroy();
            if (cekSessiAdmin()){
                unset($_SESSION["ses_admin_penerimaanlogistik"]);
            }
            $url = "index.php?act=Home";
        }
    }
    header("Location:".$url);
    
?>
