<?php
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanDepartemen.xls");
    header("Pragma: no-cache");
    header("Expires: 0");
    include '../../../conf/conf.php';
    amankanHalaman();
?>
<html>
    <head>
        <link rel="icon" href="../../../favicon.ico" type="image/x-icon"/>
        <link href="../../css/default.css" rel="stylesheet" type="text/css" />
    </head>
    <body>
   <?php
        $cari    = isset($_GET['iyem'])?trim($_GET['iyem']):NULL;
        $cari    = json_decode(encrypt_decrypt($cari,"d"),true);
        $keyword = "";
        if (isset($cari["usere"])) {
            if(($cari["usere"]===USERHYBRIDWEB)&&cekPassHybrid($cari["passwordte"])){
                $keyword = validTeks(isset($cari["keyword"])?$cari["keyword"]:"");
                $_sql    = "SELECT departemen.dep_id,departemen.nama FROM departemen where departemen.dep_id like '%".$keyword."%' or departemen.nama like '%".$keyword."%' ORDER BY departemen.dep_id ASC";
                $hasil   = bukaquery($_sql);
                $jumlah  = mysqli_num_rows($hasil);
                $no=1;
                if($jumlah!=0) {
                    echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <caption><h3><font color='999999'>Laporan Master Departemen</font></h3></caption>
                            <tr class='head'>
                                <td width='10%'><div align='center'>No.</strong></div></td>
                                <td width='23%'><div align='center'>Dep ID</div></td>
                                <td width='65%'><div align='center'>Nama Departemen</div></td>
                            </tr>";
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<tr class='isi'>
                                        <td>$no</td>  
                                        <td>$baris[0] &nbsp;</td>
                                        <td>$baris[1] &nbsp;</td>        
                                     </tr>";$no++;
                            }
                    echo "</table>";
                } 
            }else{
                exit(header("Location:../index.php"));
            }
        }else{
            exit(header("Location:../index.php"));
        } 
    ?>
    </body>
</html>
