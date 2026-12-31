<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 session_start();
 if(!isset($_SESSION['ses_admin_kepegawaian'])){
     exit(header("Location:../../index.php"));
 }
 include '../../../conf/conf.php';
 amankanHalaman();
 $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
 $iyem = is_array($iyem)?$iyem:array();
?>
<html>
    <head>
        <link rel="icon" href="../../../favicon.ico" type="image/x-icon"/>
        <link href="../../css/default.css" rel="stylesheet" type="text/css" />
    </head>
    <body>
   <?php
        $_sql      = "SELECT * FROM set_tahun";
        $hasil     = bukaquery($_sql);
        $baris     = mysqli_fetch_row($hasil);
        $tahun     = empty($baris[0])?date("Y"):$baris[0];
        $blnini    = empty($baris[1])?date("m"):$baris[1];
        $bln_leng  = strlen($blnini);
        $bulan     = "0";
        if ($bln_leng==1){
            $bulan = "0".$blnini;
        }else{
            $bulan = $blnini;
        }	
        $keyword   = isset($iyem['keyword'])?$iyem['keyword']:"";
        $keyword   = validTeks($keyword);
        $_sql      = "SELECT pegawai.id,pegawai.nik,pegawai.nama,pegawai.departemen,sum(tindakan.jmlh),sum(tindakan.jm) FROM tindakan right OUTER JOIN pegawai ON tindakan.id=pegawai.id and tindakan.tgl like '%".$tahun."-".$bulan."%'
		      where pegawai.stts_aktif='AKTIF' and pegawai.jbtn like '%dokter spesialis%' and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%' or pegawai.departemen like '%".$keyword."%') group by pegawai.id order by pegawai.id ASC ";
        $hasil     = bukaquery($_sql);
        $jumlah    = mysqli_num_rows($hasil);
	$ttljm     = 0;
        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title><font color='999999'>Laporan Tindakan Dokter Spesialis Tahun ".$tahun." Bulan ".$bulan."</font></h1><br></caption>
                    <tr class='head'>
                        <td width='100px'><div align='center'>NIP</div></td>
                        <td width='250px'><div align='center'>Nama</div></td>
                        <td width='100px'><div align='center'>Departemen</div></td>
                        <td width='100px'><div align='center'>Jumlah Tindakan</div></td>
                        <td width='150px'><div align='center'>Ttl.JM Tindakan</div></td>
                    </tr>";
                    $tindakanpegawai = array();
                    $idpegawai       = array();
                    while($baris = mysqli_fetch_array($hasil)) {
                        $idpegawai[] = (int)$baris[0];
                    }
                    mysqli_data_seek($hasil,0);
                    if(count($idpegawai)>0){
                        $hasil2          = bukaquery("select tindakan.id,master_tindakan.nama,sum(tindakan.jmlh) from master_tindakan inner join tindakan on tindakan.tnd=master_tindakan.id where tindakan.id in (".implode(",",$idpegawai).") and tindakan.tgl like '%".$tahun."-".$bulan."%' group by tindakan.id,tindakan.tnd order by tindakan.id,tindakan.tnd");
                        while($baris2 = mysqli_fetch_array($hasil2)) {
                            $tindakanpegawai[$baris2[0]][] = array($baris2[1],$baris2[2]);
                        }
                    }
                    while($baris = mysqli_fetch_array($hasil)) {
			$ttljm=$ttljm+$baris[5];
                        echo "<tr class='isi'>
                                <td>$baris[1]&nbsp;</td>
                                <td>$baris[2]&nbsp;</td>
                                <td>$baris[3]&nbsp;</td>
                                <td>";
                        foreach((isset($tindakanpegawai[$baris[0]])?$tindakanpegawai[$baris[0]]:array()) as $baris2) {
                            echo "<table width='300px'><tr class='isi3'><td width='200px'>$baris2[0]&nbsp;</td><td>: $baris2[1]&nbsp;</td></tr></table>";
                        }
                        echo"&nbsp;
				</td>
                                <td>".formatDuit($baris[5])."&nbsp;</td>
                             </tr>";
                    }
            echo "</table>
                  <table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Jumlah Total JM : ".formatDuit($ttljm)."</div></td>                        
                    </tr>     
                 </table>";
        } 
    ?>
    </body>
</html>