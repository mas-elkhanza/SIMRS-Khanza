<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 session_start();
 require_once('conf/command.php');
 require_once('../conf/conf.php');
 amankanHalaman();
 //halaman riwayat dan berkas pegawai dibuka langsung dari Khanza dengan keyword, nik dan kategori polos
 bukaIyemHalaman(in_array((isset($_GET["act"])?$_GET["act"]:""),array("ListRiwayatPenghargaan","ListRiwayatSuratPeringatan","ListRiwayatSeminar","ListRiwayatGaji","ListRiwayatPendidikan","ListRiwayatPangkat","ListRiwayatPenelitian","ListPerpustakaanPenelitian","DetailBerkasPegawai"),true)?array("keyword","nik","kategori"):array());
 header("Expires: Mon, 26 Jul 1997 05:00:00 GMT"); 
 header("Last-Modified: ".gmdate("D, d M Y H:i:s")." GMT"); 
 header("Cache-Control: no-store, no-cache, must-revalidate"); 
 header("Cache-Control: post-check=0, pre-check=0", false);
 header("Pragma: no-cache"); // HTTP/1.0
?>

<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title><?php title();?></title>
    <link href="css/default.css" rel="stylesheet" type="text/css" />
    <script type="text/javascript" src="conf/validator.js"></script>
    <script>
        function PopupCenter(pageURL, title,w,h) {
            var left = (screen.width/2)-(w/2);
            var top = (screen.height/2)-(h/2);
            var targetWin = window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=no, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
            
        }
    </script>
</head>
<body>
    <div id="mainContent">
        <?php actionPages();?>
    </div>    
</body>
</html>

