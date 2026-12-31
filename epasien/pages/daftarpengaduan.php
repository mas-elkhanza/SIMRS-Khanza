<?php
    ob_start();
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once('../conf/conf.php');
    amankanHalaman();
    if(!isset($_SESSION["ses_pasien"])){
        exit();
    }
?>

<table class="table table-hover dataTable">
    <body>
    <?php 
        $sqlpengaduan    = "SELECT DATE_FORMAT(pengaduan.tanggal,'%d/%m/%y %H:%i:%s')as tanggal,pengaduan.pesan,balasan_pengaduan.pesan_balasan FROM pengaduan left join balasan_pengaduan on pengaduan.id=balasan_pengaduan.id_pengaduan where pengaduan.no_rkm_medis='".cleankar(encrypt_decrypt($_SESSION["ses_pasien"],"d"))."' ORDER BY pengaduan.tanggal limit 30";
        $resultpengaduan = bukaquery2($sqlpengaduan);
        while($rowpengaduan = mysqli_fetch_array($resultpengaduan)) {
            echo "<tr class='col-blue-grey'>
                   <td align='left'>".$rowpengaduan["pesan"]."<br/>(".$rowpengaduan["tanggal"].")</td>
                 </tr>";
            $balasan=$rowpengaduan["pesan_balasan"];
            if(!empty($balasan)){
                echo "<tr class='col-pink'>
                        <td align='right'>$balasan</td>
                      </tr>";
            }
        }

        if(mysqli_num_rows($resultpengaduan)==0){
            echo "<tr class='col-blue-grey'>
                   <td align='center'>Kosong</td>
                 </tr>";
        }
    ?>
    </body>
</table>
    

