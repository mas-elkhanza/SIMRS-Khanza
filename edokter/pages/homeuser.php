<?php 
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }

    if(isset($_SESSION["ses_dokter"])){
        $halaman = isset($_GET["act"])?$_GET["act"]:NULL;
        if(!isset($_SESSION["nm_dokter"])){
            $queryuser                      = @bukaquery2("select dokter.nm_dokter from dokter where dokter.kd_dokter='".validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20)."'");
            while($rsqueryuser = mysqli_fetch_array($queryuser)) {
                $_SESSION["nm_dokter"]      = $rsqueryuser["nm_dokter"];
            }
        }
    }else{
        JSRedirect("index.php?act=Home");
    }
?>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="robots" content="noindex,nofollow">
    <meta http-equiv="X-UA-Compatible" content="IE=Edge">
    <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <title>Selamat Datang di Aplikasi E-Dokter <?=htmlspecialchars($_SESSION["nama_instansi"]??"",ENT_QUOTES|ENT_SUBSTITUTE);?></title>
    <link rel="icon" href="favicon.ico" type="image/x-icon">
    <link href="css/style3.css" rel="stylesheet" type="text/css">
    <link href="css/style4.css" rel="stylesheet" type="text/css">
    <link href="plugins/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link href="plugins/node-waves/waves.min.css" rel="stylesheet" />
    <link href="plugins/animate-css/animate.min.css" rel="stylesheet" />
    <link href="plugins/jquery-datatable/skin/bootstrap/css/dataTables.bootstrap.css" rel="stylesheet">
    <link href="css/style2.css" rel="stylesheet">
    <link href="css/themes/theme-pink.min.css" rel="stylesheet" />
</head>
<body class="theme-pink">
    <div class="overlay"></div>
    <div class="search-bar">
        <div class="search-icon">
            <i class="material-icons">search</i>
        </div>
        <input type="text" placeholder="Mulai Menulis...">
        <div class="close-search">
            <i class="material-icons">close</i>
        </div>
    </div>
    <nav class="navbar">
        <div class="container-fluid">
            <div class="navbar-header">
                <a href="javascript:void(0);" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#navbar-collapse" aria-expanded="false"></a>
                <a href="javascript:void(0);" class="bars"></a>
                <a class="navbar-brand" href="index.php?act=HomeUser"><b>Aplikasi E-Dokter <?=htmlspecialchars($_SESSION["nama_instansi"]??"",ENT_QUOTES|ENT_SUBSTITUTE);?></b></a>
            </div>
        </div>
    </nav>
    <section>
        <!-- Left Sidebar -->
        <aside id="leftsidebar" class="sidebar">
            <div class="user-info">
                <div class="info-container">
                    <div class="name" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false"><?=htmlspecialchars($_SESSION["nm_dokter"]??"",ENT_QUOTES|ENT_SUBSTITUTE);?></div>
                    <div class="btn-group user-helper-dropdown">
                        <i class="material-icons" data-toggle="dropdown" aria-haspopup="true" aria-expanded="true">keyboard_arrow_down</i>
                        <ul class="dropdown-menu pull-right">
                            <li><a href="index.php?act=UpdatePassword"><i class="material-icons">person</i>Ubah Password</a></li>
                            <li><a href="pages/logout.php"><i class="material-icons">input</i>Log Out</a></li>
                        </ul>
                    </div>
                </div>
            </div>
            <div class="menu">
                <ul class="list">
                    <li class="header">MENU UTAMA</li>
                    <li <?=$halaman=="HomeUser"?"class='active'":""?>>
                        <a href="index.php?act=HomeUser">
                            <i class="material-icons">home</i>
                            <span>Dashboard</span>
                        </a>
                    </li>
                    <li <?=$halaman=="Pasien"?"class='active'":""?>>
                        <a href="index.php?act=Pasien">
                            <i class="material-icons">assignment_ind</i>
                            <span>Daftar Pasien</span>
                        </a>
                    </li>
                    <li <?=$halaman=="JadwalBooking"?"class='active'":""?>>
                        <a href="index.php?act=JadwalBooking">
                            <i class="material-icons">date_range</i>
                            <span>Jadwal Praktek & Booking</span>
                        </a>
                    </li>
                    <li <?=$halaman=="RujukanPoli"?"class='active'":""?>>
                        <a href="index.php?act=RujukanPoli">
                            <i class="material-icons">transfer_within_a_station</i>
                            <span>Rujukan Poli</span>
                        </a>
                    </li>
                    <li <?=$halaman=="RawatInap"?"class='active'":""?>>
                        <a href="index.php?act=RawatInap">
                            <i class="material-icons">local_hotel</i>
                            <span>Rawat Inap</span>
                        </a>
                    </li>
                    <li <?=$halaman=="JadwalOperasi"?"class='active'":""?>>
                        <a href="index.php?act=JadwalOperasi">
                            <i class="material-icons">event</i>
                            <span>Jadwal Operasi</span>
                        </a>
                    </li>
                    <div id="datakonsul"></div>
                </ul>
            </div>
            <!-- #Menu -->
            <!-- Footer -->
            <div class="legal">
                <div class="copyright">
                    &copy; 2010 - <?=date("Y");?> <a href="javascript:void(0);"><?=htmlspecialchars($_SESSION["nama_instansi"]??"",ENT_QUOTES|ENT_SUBSTITUTE);?></a>.
                </div>
            </div>
            <!-- #Footer -->
        </aside>
    </section>

    <section class="content">
        <div class="container-fluid">
            <?php actionPages();?>
        </div>
    </section>
    <script src="plugins/jquery/jquery.min.js"></script>
    <script src="plugins/bootstrap/js/bootstrap.min.js"></script>
    <script src="plugins/bootstrap-select/js/bootstrap-select.min.js"></script>
    <script src="plugins/jquery-slimscroll/jquery.slimscroll.js"></script>
    <script src="plugins/node-waves/waves.min.js"></script>
    <script src="plugins/jquery-countto/jquery.countTo.js"></script>
    <script src="plugins/jquery-datatable/jquery.dataTables.js"></script>
    <script src="plugins/jquery-datatable/skin/bootstrap/js/dataTables.bootstrap.js"></script>
    <script src="js/admin.js"></script>
    <script src="js/pages/tables/jquery-datatable.js"></script>
    <script src="js/pages/index.js"></script>
    <script src="js/demo.js"></script>
    <script src="conf/validator.js" type="text/javascript"></script>
    <script type="text/javascript"> 
        function loadKonsul(withBell){
            fetch('pages/listdatakonsul.php?act=<?=rawurlencode((string)$halaman);?>&bell=' + (withBell ? '1' : '0'))
                .then(function(response){ return response.text(); })
                .then(function(html){ 
                    document.getElementById('datakonsul').innerHTML = html; 
                });
        }

        window.onload = function(){
            loadKonsul(false);
            setInterval(function(){ loadKonsul(true); }, 600000);
        }
    </script>
</body>
</html>

