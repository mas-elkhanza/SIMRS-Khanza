<?php
 ini_set("session.cookie_httponly","1");
 ini_set("session.cookie_samesite","Lax");
 ini_set("session.use_strict_mode","1");
 if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
     ini_set("session.cookie_secure","1");
 }
 session_start();
 if(!isset($_SESSION['ses_admin_kepegawaian'])||($_SESSION['ses_admin_kepegawaian']!="admin")){
     exit(header("Location:../../index.php"));
 }
    include '../../../conf/conf.php';
    amankanHalaman();
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanIndex.xls");
    header("Pragma: no-cache");
    header("Expires: 0");
?>
<html>
    <head>
        <link rel="icon" href="../../../favicon.ico" type="image/x-icon"/>
        <link href="../../css/default.css" rel="stylesheet" type="text/css" />
    </head>
    <body>

    <?php
        $_sqlthn         = "SELECT * FROM set_tahun";
        $hasilthn        = bukaquery($_sqlthn);
        $baristhn        = mysqli_fetch_row($hasilthn);
        $tahun           = empty($baristhn[0])?date("Y"):$baristhn[0];
        $blnini          = empty($baristhn[1])?date("m"):$baristhn[1];
        $hari            = empty($baristhn[2])?date("d"):$baristhn[2];
        $bln_leng        = strlen($blnini);
        $bulan           = "0";
        if ($bln_leng==1){
            $bulan="0".$blnini;
        }else{
            $bulan=$blnini;
        }

        $keyword = isset($iyem['keyword'])?$iyem['keyword']:"";
        $keyword = validTeks($keyword);
        $status  = validTeks(isset($iyem['status'])?trim($iyem['status']):"AKTIF");
        $_sql = "select pegawai.id,pegawai.nik,pegawai.nama,pegawai.jbtn,pegawai.pendidikan,pegawai.mulai_kerja,
                kelompok_jabatan.indek as indekkelompok,resiko_kerja.indek as indekresiko,emergency_index.indek as indekemergency,
                jnj_jabatan.indek as indekjabatan,CONCAT(FLOOR(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'),
                DATE_FORMAT(mulai_kerja, '%Y%m'))/12), ' Tahun ',MOD(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'), DATE_FORMAT(mulai_kerja, '%Y%m')),12), ' Bulan ') as lama,
                pendidikan.indek as index_pendidikan,(To_days('$tahun-$bulan-$hari')-to_days(mulai_kerja))/365 as masker,stts_kerja.indek as index_status,stts_kerja.hakcuti,
                pegawai.indek as index_struktural,pegawai.pengurang,pegawai.mulai_kontrak,CONCAT(FLOOR(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'),DATE_FORMAT(mulai_kontrak, '%Y%m'))/12), ' Tahun ',MOD(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'), DATE_FORMAT(mulai_kontrak, '%Y%m')),12), ' Bulan ') as lamakontrak,
                (To_days('$tahun-$bulan-$hari')-to_days(mulai_kontrak))/365 as maskon, pegawai.cuti_diambil,pegawai.dankes,
                pendidikan.gapok1,pendidikan.kenaikan,pendidikan.maksimal,(select ifnull(sum(ketidakhadiran.jml),0) from ketidakhadiran where ketidakhadiran.id=pegawai.id and ketidakhadiran.tgl like '%$tahun%' and ketidakhadiran.jns='C') as cutiabsen,(select ifnull(sum(pengajuan_cuti.jumlah),0) from pengajuan_cuti where pengajuan_cuti.tanggal_awal like '%$tahun%' and pengajuan_cuti.status='Disetujui' and pengajuan_cuti.nik=pegawai.nik) as cutiajuan,(select evaluasi_kinerja.indek from evaluasi_kinerja inner join evaluasi_kinerja_pegawai on evaluasi_kinerja_pegawai.kode_evaluasi=evaluasi_kinerja.kode_evaluasi where evaluasi_kinerja_pegawai.id=pegawai.id order by evaluasi_kinerja_pegawai.tahun desc,evaluasi_kinerja_pegawai.bulan desc limit 1) as indexevaluasi,(select pencapaian_kinerja.indek from pencapaian_kinerja inner join pencapaian_kinerja_pegawai on pencapaian_kinerja_pegawai.kode_pencapaian=pencapaian_kinerja.kode_pencapaian where pencapaian_kinerja_pegawai.id=pegawai.id order by pencapaian_kinerja_pegawai.tahun desc,pencapaian_kinerja_pegawai.bulan desc limit 1) as indexpencapaian,(select ifnull(sum(ambil_dankes.dankes),0) from ambil_dankes where ambil_dankes.id=pegawai.id and ambil_dankes.tanggal like '%$tahun%') as ambildankes
                from pegawai inner join pendidikan on pegawai.pendidikan=pendidikan.tingkat inner join stts_kerja on pegawai.stts_kerja=stts_kerja.stts
                inner join kelompok_jabatan on pegawai.kode_kelompok=kelompok_jabatan.kode_kelompok inner join resiko_kerja on pegawai.kode_resiko=resiko_kerja.kode_resiko
                inner join emergency_index on pegawai.kode_emergency=emergency_index.kode_emergency inner join jnj_jabatan on pegawai.jnj_jabatan=jnj_jabatan.kode
                where stts_aktif='$status' ".(!empty($keyword)?"and (pegawai.nik like '%".$keyword."%' or pegawai.nama like '%".$keyword."%' or pegawai.jbtn like '%".$keyword."%' or
                pegawai.pendidikan like '%".$keyword."%' or pegawai.mulai_kerja like '%".$keyword."%')":"")." order by pegawai.id ASC ";
        $hasil=bukaquery($_sql);
        $jumlah=mysqli_num_rows($hasil);

        if($jumlah!=0) {
            echo "<table width='2950px' border='1' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <caption><h1 class=title>DAFTAR INDEX PEGAWAI/KARYAWAN</h1></caption>
                    <tr class='head'>
                         <td width='80px'><div align='center'>NIP</div></td>
                         <td width='190px'><div align='center'>Nama</div></td>
                         <td width='100px'><div align='center'>Jabatan</div></td>
                         <td width='150px'><div align='center'>Pendidikan</div></td>
                         <td width='80px'><div align='center'>Mulai Kerja</div></td>
                         <td width='150px'><div align='center'>Lama Kerja</div></td>
                         <td width='80px'><div align='center'>Index Pendidikan</div></td>
                         <td width='80px'><div align='center'>Index Masa Kerja</div></td>
                         <td width='100px'><div align='center'>Index Status</div></td>
                         <td width='100px'><div align='center'>Index Jenjang Jabatan</div></td>
                         <td width='100px'><div align='center'>Index Kelompok Jabatan</div></td>
                         <td width='100px'><div align='center'>Index Resiko Kerjo</div></td>
                         <td width='100px'><div align='center'>Index Tingkat Emergency</div></td>
                         <td width='100px'><div align='center'>Index Evaluasi Kinerja</div></td>
                         <td width='100px'><div align='center'>Index Pencapaian Kinerja</div></td>
                         <td width='80px'><div align='center'>Index Struktural</div></td>
                         <td width='80px'><div align='center'>Pengurang</div></td>
                         <td width='100px'><div align='center'>Total Index</div></td>
                         <td width='80px'><div align='center'>Mulai Kontrak</div></td>
                         <td width='150px'><div align='center'>Lama Kontrak</div></td>
                         <td width='150px'><div align='center'>Gaji Pokok</div></td>
                         <td width='100px'><div align='center'>Hak Cuti</div></td>
                         <td width='100px'><div align='center'>Cuti Diambil</div></td>
                         <td width='100px'><div align='center'>Sisa Cuti</div></td>
                         <td width='100px'><div align='center'>DanKes</div></td>
                         <td width='100px'><div align='center'>Sisa DanKes</div></td>
                    </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        $gapok     = 0;
                        $gapok1    = $baris["gapok1"];
                        $kenaikan  = $baris["kenaikan"];
                        $maksimal  = $baris["maksimal"];

                        $ttlc      = $baris["cutiabsen"]+$baris["cuti_diambil"]+$baris["cutiajuan"];

                        $masa_kerja=0;
                        if($baris["masker"]<1){
                            $masa_kerja=0;
                        }else if(($baris["masker"]>=1)&&($baris["masker"]<2)){
                            $masa_kerja=2;
                        }else if(($baris["masker"]>=2)&&($baris["masker"]<3)){
                            $masa_kerja=4;
                        }else if(($baris["masker"]>=3)&&($baris["masker"]<4)){
                            $masa_kerja=6;
                        }else if(($baris["masker"]>=4)&&($baris["masker"]<5)){
                            $masa_kerja=8;
                        }else if(($baris["masker"]>=5)&&($baris["masker"]<6)){
                            $masa_kerja=10;
                        }else if(($baris["masker"]>=6)&&($baris["masker"]<7)){
                            $masa_kerja=12;
                        }else if($baris["masker"]>=7){
                            $masa_kerja=14;
                        }

                        if($baris["maskon"]<$maksimal){
                            $gapok=$gapok1+($kenaikan*round($baris["maskon"]));
                        }elseif($baris["maskon"]>=$maksimal){
                            $gapok=$gapok1+($kenaikan*$maksimal);
                        }

                        $indexevaluasi   = $baris["indexevaluasi"];
                        if(empty($indexevaluasi)){
                            $indexevaluasi=0;
                        }

                        $indexpencapaian = $baris["indexpencapaian"];
                        if(empty($indexpencapaian)){
                            $indexpencapaian=0;
                        }

                        $total=0;
                        if($baris["pengurang"]==0){
                            $total=($baris["index_pendidikan"]+$masa_kerja+$baris["index_status"]+$baris["index_struktural"]+
                                    $baris["indekjabatan"]+$baris["indekkelompok"]+$baris["indekresiko"]+$baris["indekemergency"]+
                                    $indexevaluasi+$indexpencapaian);
                        }else if($baris["pengurang"]>0){
                            $total=($baris["index_pendidikan"]+$masa_kerja+$baris["index_status"]+$baris["index_struktural"]+
                                    $baris["indekjabatan"]+$baris["indekkelompok"]+$baris["indekresiko"]+$baris["indekemergency"]+
                                    $indexevaluasi+$indexpencapaian)*($baris["pengurang"]/100);
                        }

                        echo "<tr class='isi'>
                                <td>".$baris["nik"]."</td>
                                <td>".$baris["nama"]."</td>
                                <td>".$baris["jbtn"]."</td>
                                <td>".$baris["pendidikan"]."</td>
                                <td align='center'>".$baris["mulai_kerja"]."</td>
                                <td align='center'>".$baris["lama"]."</td>
                                <td align='center'>".$baris["index_pendidikan"]."</td>
                                <td align='center'>$masa_kerja</td>
                                <td align='center'>".$baris["index_status"]."</td>
                                <td align='center'>".$baris["indekjabatan"]."</td>
                                <td align='center'>".$baris["indekkelompok"]."</td>
                                <td align='center'>".$baris["indekresiko"]."</td>
                                <td align='center'>".$baris["indekemergency"]."</td>
                                <td align='center'>".$indexevaluasi."</td>
                                <td align='center'>".$indexpencapaian."</td>
                                <td align='center'>".$baris["index_struktural"]."</td>
                                <td align='center'>".$baris["pengurang"]." %</td>
                                <td align='center'>$total</td>
                                <td align='center'>".$baris["mulai_kontrak"]."</td>
                                <td align='center'>".$baris["lamakontrak"]."</td>
                                <td>".formatDuit($gapok)."</td>
                                <td align='center'>".$baris["hakcuti"]."</td>
                                <td align='center'>$ttlc</td>
                                <td align='center'>".($baris["hakcuti"]-$ttlc)."</td>
                                <td>".formatDuit($baris["dankes"])."</td>
                                <td>".formatDuit($baris["dankes"]-$baris["ambildankes"])."</td>
                               </tr>";
                    }
            echo "</table>";
            echo("<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td><div align='left'>Data : $jumlah</div></td>
                    </tr>
                 </table>");

               } else {
                 echo "<table width='2950px' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                         <caption><h1 class=title>DAFTAR INDEX PEGAWAI/KARYAWAN</h1></caption>
                         <tr class='head'>
                              <td width='80px'><div align='center'>NIP</div></td>
                              <td width='190px'><div align='center'>Nama</div></td>
                              <td width='100px'><div align='center'>Jabatan</div></td>
                              <td width='150px'><div align='center'>Pendidikan</div></td>
                              <td width='80px'><div align='center'>Mulai Kerja</div></td>
                              <td width='150px'><div align='center'>Lama Kerja</div></td>
                              <td width='80px'><div align='center'>Index Pendidikan</div></td>
                              <td width='80px'><div align='center'>Index Masa Kerja</div></td>
                              <td width='100px'><div align='center'>Index Status</div></td>
                              <td width='100px'><div align='center'>Index Jenjang Jabatan</div></td>
                              <td width='100px'><div align='center'>Index Kelompok Jabatan</div></td>
                              <td width='100px'><div align='center'>Index Resiko Kerjo</div></td>
                              <td width='100px'><div align='center'>Index Tingkat Emergency</div></td>
                              <td width='100px'><div align='center'>Index Evaluasi Kinerja</div></td>
                              <td width='100px'><div align='center'>Index Pencapaian Kinerja</div></td>
                              <td width='80px'><div align='center'>Index Struktural</div></td>
                              <td width='80px'><div align='center'>Pengurang</div></td>
                              <td width='100px'><div align='center'>Total Index</div></td>
                              <td width='80px'><div align='center'>Mulai Kontrak</div></td>
                              <td width='150px'><div align='center'>Lama Kontrak</div></td>
                              <td width='150px'><div align='center'>Gaji Pokok</div></td>
                              <td width='100px'><div align='center'>Hak Cuti</div></td>
                              <td width='100px'><div align='center'>Cuti Diambil</div></td>
                              <td width='100px'><div align='center'>Sisa Cuti</div></td>
                              <td width='100px'><div align='center'>DanKes</div></td>
                              <td width='100px'><div align='center'>Sisa DanKes</div></td>
                         </tr>
                     </table>";
               }
    ?>

    </body>
</html>
