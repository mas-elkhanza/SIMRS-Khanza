<?php
    header("Content-type: application/x-msdownload");
    header("Content-Disposition: attachment; filename=LaporanGaji.xls");
    header("Pragma: no-cache");
    header("Expires: 0");
    
    include '../../../conf/conf.php';
    amankanHalaman();
    bukaIyemHalaman();
    $_sql         = "SELECT * FROM set_tahun";
    $hasil        = bukaquery($_sql);
    $baristahun   = mysqli_fetch_row($hasil);
    $tahun     = empty($baristahun[0])?date("Y"):$baristahun[0];
    $blnini    = empty($baristahun[1])?date("m"):$baristahun[1];
    $hari      = empty($baristahun[2])?date("d"):$baristahun[2];
    $bln_leng  = strlen($blnini);
    $bulan     = "0";
    if ($bln_leng==1){
       $bulan="0".$blnini;
    }else{
       $bulan=$blnini;
    }

    $bulanindex = empty($baristahun[1])?date("m"):$baristahun[1];

    $_sqllibur  = "select set_hari_libur.tanggal,set_hari_libur.ktg from set_hari_libur where set_hari_libur.tanggal like '%".$tahun."-".$bulan."%' ORDER BY set_hari_libur.tanggal";
    $hasillibur=bukaquery($_sqllibur);
    $jumlahlibur=mysqli_num_rows($hasillibur);
?>
<html>
    <head>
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
                $_sql = "select pegawai.id,pegawai.nik,pegawai.nama,pegawai.jbtn,pegawai.pendidikan,pegawai.mulai_kerja,pegawai.wajibmasuk,departemen.nama as departemen,
                        kelompok_jabatan.indek as indekkelompok,resiko_kerja.indek as indekresiko,emergency_index.indek as indekemergency,jnj_jabatan.nama as jnj_jabatan,
                        jnj_jabatan.indek as indekjabatan,jnj_jabatan.tnj,pegawai.indexins,CONCAT(FLOOR(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'),
                        DATE_FORMAT(mulai_kerja, '%Y%m'))/12), ' Tahun ',MOD(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'), DATE_FORMAT(mulai_kerja, '%Y%m')),12), ' Bulan ') as lama,
                        pendidikan.indek as index_pendidikan,(To_days('$tahun-$bulan-$hari')-to_days(mulai_kerja))/365 as masker,stts_kerja.indek as index_status,
                        pegawai.indek as index_struktural,pegawai.pengurang,pegawai.mulai_kontrak,CONCAT(FLOOR(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'),DATE_FORMAT(mulai_kontrak, '%Y%m'))/12), ' Tahun ',MOD(PERIOD_DIFF(DATE_FORMAT('$tahun-$bulan-$hari', '%Y%m'), DATE_FORMAT(mulai_kontrak, '%Y%m')),12), ' Bulan ') as lamakontrak,
                        (To_days('$tahun-$bulan-$hari')-to_days(mulai_kontrak))/365 as maskon, pegawai.cuti_diambil,pegawai.dankes,
                        (select (pembagian_akte.persen/100)*set_akte.bagian_kry from pembagian_akte,set_akte where pembagian_akte.id=pegawai.id and set_akte.tahun='".$tahun."' and set_akte.bulan='".$bulanindex."') as rk_akte,
                        (select sum(ketidakhadiran.jml) from ketidakhadiran where ketidakhadiran.id=pegawai.id and ketidakhadiran.tgl like '%".$tahun."-".$bulan."%' and ketidakhadiran.jns='A') as rk_alpa,
                        (select sum(ketidakhadiran.jml) from ketidakhadiran where ketidakhadiran.id=pegawai.id and ketidakhadiran.tgl like '%".$tahun."-".$bulan."%' and ketidakhadiran.jns='C') as rk_cuti,
                        (select sum(pengajuan_cuti.jumlah) from pengajuan_cuti where pengajuan_cuti.tanggal_awal like '%".$tahun."-".$bulan."%' and pengajuan_cuti.status='Disetujui' and pengajuan_cuti.nik=pegawai.nik) as rk_cutiaju,
                        (select evaluasi_kinerja.indek from evaluasi_kinerja inner join evaluasi_kinerja_pegawai on evaluasi_kinerja_pegawai.kode_evaluasi=evaluasi_kinerja.kode_evaluasi where evaluasi_kinerja_pegawai.id=pegawai.id order by evaluasi_kinerja_pegawai.tahun desc,evaluasi_kinerja_pegawai.bulan desc limit 1) as rk_evaluasi,
                        (select count(rekap_presensi.id) from rekap_presensi where rekap_presensi.id=pegawai.id and rekap_presensi.jam_datang like '%".$tahun."-".$bulan."%') as rk_hadir,
                        (select sum(ketidakhadiran.jml) from ketidakhadiran where ketidakhadiran.id=pegawai.id and ketidakhadiran.tgl like '%".$tahun."-".$bulan."%' and ketidakhadiran.jns='I') as rk_izin,
                        (select sum(jasa_lain.bsr_jasa) from jasa_lain where jasa_lain.id=pegawai.id and jasa_lain.thn='".$tahun."' and jasa_lain.bln='".$bulanindex."') as rk_jasalain,
                        (select sum(jgmlm.jml) from jgmlm where jgmlm.id=pegawai.id and jgmlm.tgl like '%".$tahun."-".$bulan."%') as rk_jgmlm,
                        (select sum(tindakan.jm) from tindakan where tindakan.id=pegawai.id and tindakan.tgl like '%".$tahun."-".$bulan."%') as rk_jm,
                        (select kasift.id from kasift where kasift.id=pegawai.id) as rk_ksid,
                        (select kasift.jmlks from kasift where kasift.id=pegawai.id) as rk_ksjml,
                        (select kasift.bsr from kasift where kasift.id=pegawai.id) as rk_ksbsr,
                        (select sum(presensi.lembur) from presensi where presensi.id=pegawai.id and presensi.tgl like '%".$tahun."-".$bulan."%' and presensi.jns='HB') as rk_lemburhb,
                        (select sum(presensi.lembur) from presensi where presensi.id=pegawai.id and presensi.tgl like '%".$tahun."-".$bulan."%' and presensi.jns='HR') as rk_lemburhr,
                        (select pencapaian_kinerja.indek from pencapaian_kinerja inner join pencapaian_kinerja_pegawai on pencapaian_kinerja_pegawai.kode_pencapaian=pencapaian_kinerja.kode_pencapaian where pencapaian_kinerja_pegawai.id=pegawai.id order by pencapaian_kinerja_pegawai.tahun desc,pencapaian_kinerja_pegawai.bulan desc limit 1) as rk_pencapaian,
                        (select potongan.jamsostek from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptjamsostek,
                        (select potongan.dansos from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptdansos,
                        (select potongan.simwajib from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptsimwajib,
                        (select potongan.angkop from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptangkop,
                        (select potongan.angla from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptangla,
                        (select potongan.telpri from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_pttelpri,
                        (select potongan.pajak from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptpajak,
                        (select potongan.pribadi from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptpribadi,
                        (select potongan.lain from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptlain,
                        (select potongan.bpjs from potongan where potongan.id=pegawai.id and potongan.tahun='".$tahun."' and potongan.bulan='".$bulanindex."') as rk_ptbpjs,
                        (select (pembagian_resume.persen/100)*set_resume.pendapatan_resume from pembagian_resume,set_resume where pembagian_resume.id=pegawai.id and set_resume.tahun='".$tahun."' and set_resume.bulan='".$bulanindex."') as rk_resume,
                        (select sum(ketidakhadiran.jml) from ketidakhadiran where ketidakhadiran.id=pegawai.id and ketidakhadiran.tgl like '%".$tahun."-".$bulan."%' and ketidakhadiran.jns='S') as rk_sakit,
                        (select sum(tambahjaga.jml) from tambahjaga where tambahjaga.id=pegawai.id and tambahjaga.tgl like '%".$tahun."-".$bulan."%') as rk_tambahjaga,
                        (select (pembagian_tuslah.persen/100)*set_tuslah.pendapatan_tuslah from pembagian_tuslah,set_tuslah where pembagian_tuslah.id=pegawai.id and set_tuslah.tahun='".$tahun."' and set_tuslah.bulan='".$bulanindex."') as rk_tuslah
                        from pegawai inner join pendidikan inner join stts_kerja inner join kelompok_jabatan inner join resiko_kerja inner join emergency_index
                        inner join jnj_jabatan inner join departemen on pegawai.departemen=departemen.dep_id and pegawai.pendidikan=pendidikan.tingkat and pegawai.stts_kerja=stts_kerja.stts and pegawai.jnj_jabatan=jnj_jabatan.kode
                        and pegawai.kode_kelompok=kelompok_jabatan.kode_kelompok and pegawai.kode_resiko=resiko_kerja.kode_resiko and pegawai.kode_emergency=emergency_index.kode_emergency
                        where pegawai.stts_aktif='AKTIF' and pegawai.nik like '%".$keyword."%' or pegawai.stts_aktif='AKTIF' and pegawai.nama like '%".$keyword."%' 
                        or pegawai.stts_aktif='AKTIF' and pegawai.jbtn like '%".$keyword."%' or pegawai.stts_aktif='AKTIF' and pegawai.pendidikan like '%".$keyword."%' 
                        or pegawai.stts_aktif='AKTIF' and jnj_jabatan.nama like '%".$keyword."%' or pegawai.stts_aktif='AKTIF' and departemen.nama like '%".$keyword."%' order by pegawai.id ASC ";
                $hasil=bukaquery($_sql);
                $jumlah=mysqli_num_rows($hasil);

                        $ttlgapok=0;
                        $ttltnjjbtn=0;
                        $ttltnjtnj=0;
                        $ttltmbhjgmlm=0;
                        $ttltmbahanjg=0;
                        $ttltnjhadir=0;
                        $ttljmlgaji=0;
                        $ttllemburhb=0;
                        $ttllemburhr=0;
                        $ttltotal=0;
                        $ttlindexjaga=0;
                        $ttlttlinsentif=0;
                        $ttljm=0;
                        $ttljmltmb=0;
                        $ttlttlgaji=0;
                        $ttljamsostek=0;
                        $ttlbpjs=0;
                        $ttldansos=0;
                        $ttlsimwajib=0;
                        $ttlangkop=0;
                        $ttlangla=0;
                        $ttltelpri=0;
                        $ttlpajak=0;
                        $ttlpribadi=0;
                        $ttllain=0;
                        $ttlttlditerima=0;
                        $ttljasalain=0;
                if(mysqli_num_rows($hasil)!=0) {
                    echo "<table width='5000px' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                            <caption><h3><font color='999999'>Laporan Penggajian Karyawan Tahun ".$tahun." Bulan ".$bulan."</font></h3></caption>
                            <tr class='head'>
                                 <td valign='top' width='80px'><div align='center'><font >NIP</font></div></td>
                                 <td valign='top'  width='180px'><div align='center'><font >Nama</font></div></td>
                                 <td valign='top'  width='100px'><div align='center'><font >Jabatan</font></div></td>
                                 <td valign='top'  width='60px'><div align='center'><font >Kode Jenjang</font></div></td>
                                 <td valign='top'  width='60px'><div align='center'><font >Depart</font></div></td>
                                 <td valign='top'  width='60px'><div align='center'><font >Kode Index</font></div></td>
                                 <td valign='top'  width='60px'><div align='center'><font >Index Kary</font></div></td>
                                 <td valign='top'  width='200px'><div align='center'><font >Jumlah Hari</font></div></td>
                                 <td valign='top'  width='70px'><div align='center'><font >Jml.Index Lembur</font></div></td>
                                 <td valign='top'  width='910px'><div align='center'><font >Gaji & Tunjangan diterima</font></div></td>
                                 <td valign='top'  width='310px'><div align='center'><font >Lembur Diterima</font></div></td>
                                 <td valign='top'  width='760px'><div align='center'><font >Tambahan Gaji Diterima</font></div></td>
                                 <td valign='top'  width='100px'><div align='center'><font  color='green'>Total Gaji</font></div></td>
                                 <td valign='top'  width='920px'><div align='center'><font >Potongan Gaji</font></div></td>
                                 <td valign='top'  width='100px'><div align='center'><font  color='green'>Total Gaji Diterima</font></div></td>
                            </tr>";
                            $_sql2         = "SELECT normal-$jumlahlibur,jmlhr,normal FROM set_tahun";
                            $hasil2        = bukaquery($_sql2);
                            $baris2        = mysqli_fetch_row($hasil2);
                            $_sql17  ="SELECT tnj from set_jgmlm ";
                            $hasil17 =bukaquery($_sql17);
                            $baris17 = mysqli_fetch_array($hasil17);
                            $_sql19  ="SELECT tnj from set_hadir ";
                            $hasil19 =bukaquery($_sql19);
                            $baris19 = mysqli_fetch_array($hasil19);
                            $_sql20  ="SELECT tnj from set_lemburhb";
                            $hasil20 =bukaquery($_sql20);
                            $baris20 = mysqli_fetch_array($hasil20);
                            $_sql21  ="SELECT tnj from set_lemburhr";
                            $hasil21 =bukaquery($_sql21);
                            $baris21 = mysqli_fetch_array($hasil21);
                            $_sqlpassum ="select sum(jumpasien.jml) from jumpasien where thn='".$tahun."' and bln='".$bulanindex."'";
                            $hasilpassum =bukaquery($_sqlpassum);
                            $barispassum = mysqli_fetch_array($hasilpassum);
                            $indexpassum=$barispassum[0];
                            $datajumpasien  = array();
                            if(!empty($indexpassum)){
                                $hasilprefetch = bukaquery("select jumpasien.id,(jumpasien.jml/$indexpassum)*100 from jumpasien where jumpasien.thn='".$tahun."' and jumpasien.bln='".$bulanindex."'");
                                while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                    $datajumpasien[$barisprefetch[0]] = $barisprefetch[1];
                                }
                            }
                            $datawarung     = array();
                            $bagianwarung   = getOne("select set_warung.bagian_kry from set_warung where set_warung.tahun='".$tahun."' and set_warung.bulan='".$bulanindex."'");
                            if($bagianwarung!==null){
                                $hasilprefetch = bukaquery("select pembagian_warung.id from pembagian_warung");
                                while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                    $datawarung[$barisprefetch[0]] = true;
                                }
                            }
                            $dataindexins   = array();
                            $totalinsentif  = getOne("select set_insentif.total_insentif from set_insentif where set_insentif.tahun='".$tahun."' and set_insentif.bulan='".$bulanindex."'");
                            if($totalinsentif!==null){
                                $hasilprefetch = bukaquery("select indexins.dep_id,indexins.persen from indexins");
                                while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                    $dataindexins[$barisprefetch[0]] = $barisprefetch[1];
                                }
                            }
                            $datajadwal     = array();
                            $hasilprefetch  = bukaquery("select jadwal_pegawai.id,(if(h1='',0,1)+if(h2='',0,1)+if(h3='',0,1)+if(h4='',0,1)+if(h5='',0,1)+if(h6='',0,1)+if(h7='',0,1)+if(h8='',0,1)+if(h9='',0,1)+if(h10='',0,1)+if(h11='',0,1)+if(h12='',0,1)+if(h13='',0,1)+if(h14='',0,1)+if(h15='',0,1)+if(h16='',0,1)+if(h17='',0,1)+if(h18='',0,1)+if(h19='',0,1)+if(h20='',0,1)+if(h21='',0,1)+if(h22='',0,1)+if(h23='',0,1)+if(h24='',0,1)+if(h25='',0,1)+if(h26='',0,1)+if(h27='',0,1)+if(h28='',0,1)+if(h29='',0,1)+if(h30='',0,1)+if(h31='',0,1)) from jadwal_pegawai where jadwal_pegawai.tahun='$tahun' and jadwal_pegawai.bulan='$bulan'");
                            while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                $datajadwal[$barisprefetch[0]] = $barisprefetch[1];
                            }
                            $datatnjharian  = array();
                            $hasilprefetch  = bukaquery("select master_tunjangan_harian.nama,master_tunjangan_harian.tnj,master_tunjangan_harian.id,(select master_tunjangan_bulanan.tnj from master_tunjangan_bulanan inner join harian_kurangi_bulanan inner join pnm_tnj_bulanan on master_tunjangan_bulanan.id=harian_kurangi_bulanan.bulanan and pnm_tnj_bulanan.id_tnj=harian_kurangi_bulanan.bulanan where harian_kurangi_bulanan.harian=master_tunjangan_harian.id and pnm_tnj_bulanan.id=pnm_tnj_harian.id limit 1) as pengurang,pnm_tnj_harian.id as idpegawai from pnm_tnj_harian inner join master_tunjangan_harian on pnm_tnj_harian.id_tnj=master_tunjangan_harian.id order by pnm_tnj_harian.id,pnm_tnj_harian.id_tnj");
                            while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                $datatnjharian[$barisprefetch["idpegawai"]][] = $barisprefetch;
                            }
                            $datatnjbulanan = array();
                            $hasilprefetch  = bukaquery("select master_tunjangan_bulanan.nama,master_tunjangan_bulanan.tnj,pnm_tnj_bulanan.id as idpegawai from pnm_tnj_bulanan inner join master_tunjangan_bulanan on pnm_tnj_bulanan.id_tnj=master_tunjangan_bulanan.id order by pnm_tnj_bulanan.id,pnm_tnj_bulanan.id_tnj");
                            while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                $datatnjbulanan[$barisprefetch["idpegawai"]][] = $barisprefetch;
                            }
                            $datatindakan   = array();
                            $hasilprefetch  = bukaquery("select master_tindakan.nama,sum(tindakan.jm),tindakan.id as idpegawai from master_tindakan inner join tindakan on tindakan.tnd=master_tindakan.id where tindakan.tgl like '%".$tahun."-".$bulan."%' group by tindakan.id,tindakan.tnd order by tindakan.id,tindakan.tnd");
                            while($barisprefetch = mysqli_fetch_array($hasilprefetch)) {
                                $datatindakan[$barisprefetch["idpegawai"]][] = $barisprefetch;
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                $_sqlgp    = "SELECT `gapok1`, `kenaikan`, `maksimal`
                                  from pendidikan  where tingkat='".$baris["pendidikan"]."' ";
                                  $barisgp = getBarisCache($_sqlgp);
                                  $gapokgp    = 0;
                                  @$gapok1    = $barisgp["gapok1"];
                                  @$kenaikan  = $barisgp["kenaikan"];
                                  @$maksimal  = $barisgp["maksimal"];

                                  if($baris["maskon"]<$maksimal){
                                     $gapokgp=$gapok1+($kenaikan*round($baris["maskon"]));
                                  }elseif($baris["maskon"]>=$maksimal){
                                     $gapokgp=$gapok1+($kenaikan*$maksimal);
                                  }

                                  $masa_kerja=0;
                                    if(validangka($baris["masker"])<1){
                                        $masa_kerja=0;
                                    }else if((validangka($baris["masker"])>=1)&&(validangka($baris["masker"])<2)){
                                        $masa_kerja=2;
                                    }else if((validangka($baris["masker"])>=2)&&(validangka($baris["masker"])<3)){
                                        $masa_kerja=4;
                                    }else if((validangka($baris["masker"])>=3)&&(validangka($baris["masker"])<4)){
                                        $masa_kerja=6;
                                    }else if((validangka($baris["masker"])>=4)&&(validangka($baris["masker"])<5)){
                                        $masa_kerja=8;
                                    }else if((validangka($baris["masker"])>=5)&&(validangka($baris["masker"])<6)){
                                        $masa_kerja=10;
                                    }else if((validangka($baris["masker"])>=6)&&(validangka($baris["masker"])<7)){
                                        $masa_kerja=12;
                                    }else if(validangka($baris["masker"])>=7){
                                        $masa_kerja=14;
                                    }

                                  $indexevaluasi= $baris["rk_evaluasi"];
                                  if(empty($indexevaluasi)){
                                    $indexevaluasi=0;
                                  }

                                  $indexpencapaian= $baris["rk_pencapaian"];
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
                                  $ttltotal=$ttltotal+$total;

                                 $jmlmsk         = isset($baris2[0])?$baris2[0]:0;
                                     if($baris["wajibmasuk"]==-1){
                                         $jmlmsk=0;
                                     }else if($baris["wajibmasuk"]==-2){
                                         $jmlmsk=(isset($baris2[1])?$baris2[1]:0)-4;
                                     }else if($baris["wajibmasuk"]==-3){
                                         $jmlmsk=(isset($baris2[1])?$baris2[1]:0)-2-$jumlahlibur;
                                     }else if($baris["wajibmasuk"]==-4){
                                         $jmlmsk=isset($baris2[2])?$baris2[2]:0;
                                     }else if($baris["wajibmasuk"]==-5){
                                         $jmlmsk=isset($datajadwal[$baris[0]])?$datajadwal[$baris[0]]:null;
                                     }else if($baris["wajibmasuk"]!=0){
                                         $jmlmsk=$baris["wajibmasuk"];
                                     }


                                    $baris3 = array($baris["rk_jgmlm"]);
                                    $jgmlm    = isset($baris3[0])?$baris3[0]:0;
                                    $sisamlm=(isset($baris3[0])?$baris3[0]:0)-0;

                                    $baris4 = array($baris["rk_alpa"]);
                                    $ttla     = isset($baris4[0])?$baris4[0]:0;

                                    $baris5 = array($baris["rk_sakit"]);
                                    $ttls     = isset($baris5[0])?$baris5[0]:0;

                                    $baris6 = array($baris["rk_cuti"]);
                                    $ttlc     = (isset($baris6[0])?$baris6[0]:0)+$baris["rk_cutiaju"];

                                    $baris7 = array($baris["rk_izin"]);
                                    $ttli     = isset($baris7[0])?$baris7[0]:0;

                                    $baris8 = array($baris["rk_tambahjaga"]);
                                    $ttltmb   = isset($baris8[0])?$baris8[0]:0;

                                    $ttln=$baris["rk_hadir"]+$ttltmb;
                                    $tmbh=$ttltmb;

                                    $baris9 = isset($baris["rk_ksid"])?array($baris["rk_ksid"],$baris["rk_ksjml"],$baris["rk_ksbsr"]):null;

                                    $ks   = isset($baris9[1])?$baris9[1]:0;
                                    $bsrkasift=isset($baris9[2])?$baris9[2]:0;
                                    if(isset($baris9[1])){
                                        $ks=$baris9[1];
                                    }else{
                                        $ks=$ttln;
                                    }
                                    $ttlkasift=$ks*$bsrkasift;

                                    $baris10 = array($baris["rk_lemburhb"]);
                                        $hb   = isset($baris10[0])?$baris10[0]:0;

                                    $baris11 = array($baris["rk_lemburhr"]);
                        $hr   = isset($baris11[0])?$baris11[0]:0;

                                    $gapok=0;
                                    if(empty ($gapokgp)){
                                        $gapok=0;
                                    }else {
                                        $gapok=$gapokgp;
                                    }
                                    $ttlgapok=$ttlgapok+$gapok;

                                    $tnjjbtn=0;
                                    if(empty ($baris["tnj"])){
                                        $tnjjbtn=0;
                                    }else {
                                        $tnjjbtn=$baris["tnj"];
                                    }
                                    $ttltnjjbtn=$ttltnjjbtn+$tnjjbtn;

                                    $tmbhjgmlm = $sisamlm*$baris17[0];
                                    $ttltmbhjgmlm=$ttltmbhjgmlm+$tmbhjgmlm;

                                    $_sql18  ="SELECT tnj from set_jgtambah where pendidikan='".$baris["pendidikan"]."' ";
                                    $baris18 = getBarisCache($_sql18);
                                    $tmbahanjg =0;
                        $alpha=(isset($baris18[0])?$baris18[0]:0)*$ttla;
                                        if(($tmbh>0)){
                                             $tmbahanjg=$tmbh*(isset($baris18[0])?$baris18[0]:0);
                                        }

                                    $ttltmbahanjg=$ttltmbahanjg+$tmbahanjg;

                                    $tnjhadir =0;
                                    if(($ttln>=$jmlmsk)&&($jmlmsk!=0)){
                            $tnjhadir=(isset($baris19[0])?$baris19[0]:0);
                       }
                                    $ttltnjhadir=$ttltnjhadir+$tnjhadir;

                                    //potongan kurang kehadiran 25.000
                                    $ptg_krghadir=0;
                                    if($ttln<$jmlmsk){
                                        $ptg_krghadir=25000;
                                    }

                        $lemburhb=$hb*(isset($baris20[0])?$baris20[0]:0);
                                    $ttllemburhb=$ttllemburhb+$lemburhb;

                        $lemburhr=$hr*(isset($baris21[0])?$baris21[0]:0);
                                    $ttllemburhr=$ttllemburhr+$lemburhr;

                                    $_sql22  ="SELECT ($ttln/sum(n))*100 from indekref where kdindex='".$baris["indexins"]."'";


                                    $baris22 = getBarisCache($_sql22);
                                    $indexjaga=round((isset($baris22[0])?$baris22[0]:0),2);

                                    /*if($baris[0]=="1"){
                                        $indexjaga=0;
                                    }*/
                                    $ttlindexjaga=$ttlindexjaga+$indexjaga;

                                    $indexpas=0;

                                    if(isset($datajumpasien[$baris[0]])){
                                        $indexpas = $datajumpasien[$baris[0]];
                                    }  

                                    $ttlindex=$total+$indexjaga+$indexpas;

                                    $baris24 = array($baris["rk_jm"]);
                        $jm   = (isset($baris24[0])?$baris24[0]:0);
                                    $ttljm=$ttljm+$jm;

                                    $baris26 = array($baris["rk_jasalain"]);

                                    $baris27 = array($baris["rk_akte"]);

                                    $baris28 = array($baris["rk_resume"]);

                                    $baris29 = array($baris["rk_tuslah"]);

                                    $jlwarung = 0;
                                    if(isset($datawarung[$baris[0]])){
                                        $barissumindex = getBarisCache("select sum(indextotal.ttl) from indextotal where indextotal.kdindex='".$baris["indexins"]."'");
                                        if(!empty($barissumindex[0])){
                                            $jlwarung = ((float)(string)$ttlindex/$barissumindex[0])*$bagianwarung;
                                        }
                                    }

                                    $jl   = (isset($baris26[0])?$baris26[0]:0)+
                                                (isset($baris27[0])?$baris27[0]:0)+
                                                (isset($baris28[0])?$baris28[0]:0)+
                                                (isset($baris29[0])?$baris29[0]:0)+
                                                $jlwarung;
                                        $ttljasalain=$ttljasalain+$jl;


                                echo "<tr class='isi'>
                                         <td valign='top' >".$baris["nik"]."&nbsp;</td>
                                         <td valign='top' >".$baris["nama"]."&nbsp;</td>
                                         <td valign='top' >".$baris["jbtn"]."&nbsp;</td>
                                         <td valign='top' >".$baris["jnj_jabatan"]."&nbsp;</td>
                                         <td valign='top' >".$baris["departemen"]."&nbsp;</td>
                                         <td valign='top' >".$baris["indexins"]."&nbsp;</td>
                                         <td valign='top' >".$total."&nbsp;</td>
                                         <td valign='top' >
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD valign='top'  width='20px'>WJB</TD>
                                                 <TD valign='top'  width='20px'>N</TD>
                                                 <TD valign='top'  width='20px'>+/-</TD>
                                                 <TD valign='top'  width='20px'>MLM</TD>
                                                 <TD valign='top'  width='20px'>+/-</TD>
                                                 <TD valign='top'  width='20px'>KS</TD>
                                                 <TD valign='top'  width='20px'>A</TD>
                                                 <TD valign='top'  width='20px'>S</TD>
                                                 <TD valign='top'  width='20px'>C</TD>
                                                 <TD valign='top'  width='20px'>I</TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >$jmlmsk&nbsp;</TD>
                                                 <TD valign='top' >$ttln&nbsp;</TD>
                                                 <TD valign='top' >$tmbh&nbsp;</TD>
                                                 <TD valign='top' >$jgmlm&nbsp;</TD>
                                                 <TD valign='top' >$sisamlm&nbsp;</TD>
                                                 <TD valign='top' >$ks&nbsp;</TD>
                                                 <TD valign='top' >$ttla&nbsp;</TD>
                                                 <TD valign='top' >$ttls&nbsp;</TD>
                                                 <TD valign='top' >$ttlc&nbsp;</TD>
                                                 <TD valign='top' >$ttli&nbsp;</TD>
                                               </TR>
                                             </table>
                                         </td>
                                         <td valign='top'>
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD valign='top'  width='20px'>HB</TD>
                                                 <TD valign='top'  width='20px'>HR</TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >$hb&nbsp;</TD>
                                                 <TD valign='top' >$hr&nbsp;</TD>
                                               </TR>
                                             </table>
                                          </td>
                                          <td valign='top'>
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD  valign='top' width='100px'>Gaji Pokok</TD>
                                                 <TD  valign='top' width='100px'>Tnj.Jabatan</TD>
                                                 <TD  valign='top' width='100px'>Tunjangan</TD>
                                                 <TD  valign='top' width='100px'>Tmbh.Jg.Mlm</TD>
                                                 <TD  valign='top' width='100px'>Tmbh.jaga</TD>
                                                 <TD  valign='top' width='100px'>Tnj.Kehadiran</TD>
                                                 <TD  valign='top' width='120px'><i>Jml.Gaji & Tunj</i></TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >".formatDuit($gapok)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($tnjjbtn)."&nbsp;</TD>
                                                 <TD valign='top' >
                                                    <table width='100%' cellpadding='0' cellspacing='0' valign='top'>";
                                                    echo "<tr class='isi3'><td  valign='top'  width='150px'>Tunjangan KaSift</td><td  valign='top' >: ".formatDuit($ttlkasift)."</td></tr>";
                                                     $tnjtnj=0;
                                                    foreach((isset($datatnjharian[$baris[0]])?$datatnjharian[$baris[0]]:array()) as $baris16) {
                                                        $tunjanganpengurang=0;
                                                        $barispengurang=array("tnj"=>$baris16["pengurang"]);
                                                        $tunjanganpengurang=isset($barispengurang["tnj"])?$barispengurang["tnj"]:0;						
                                                            $nilaitunjangan=0;
                                                            $nilaitunjangan=($ttln*(isset($baris16[1])?$baris16[1]:0))-$tunjanganpengurang;
                                                            if($nilaitunjangan<0){
                                                                $nilaitunjangan=0;
                                                            }

                                                        $tnjtnj=$tnjtnj+$nilaitunjangan;
                                                        echo "<tr class='isi3'><td valign='top'  width='150px'>$baris16[0]&nbsp;</td><td valign='top' >: ".formatDuit($nilaitunjangan)."&nbsp;</td></tr>";
                                                    }

                                                    $tnjtnjbln=0;
                                                    foreach((isset($datatnjbulanan[$baris[0]])?$datatnjbulanan[$baris[0]]:array()) as $baris50) {
                                                        $tnjtnjbln=$tnjtnjbln+$baris50[1];
                                                        echo "<tr class='isi3'><td valign='top'  width='150px'>$baris50[0]</td><td valign='top' >: ".formatDuit($baris50[1])."</td></tr>";
                                                    }

                                                    $ttltnjtnj=$ttltnjtnj+$tnjtnj+$tnjtnjbln+$ttlkasift;
                                                    $ttljmlgaji=$ttljmlgaji+$gapok+$tnjjbtn+$tnjtnj+$tnjtnjbln+$ttlkasift+$tmbhjgmlm+$tmbahanjg+$tnjhadir;
                                                    echo"
                                                    </table>
                                                 </TD>
                                                 <TD valign='top' >".formatDuit($tmbhjgmlm)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($tmbahanjg)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($tnjhadir)."&nbsp;</TD>
                                                 <TD valign='top' ><i>".formatDuit($gapok+$tnjjbtn+$tnjtnj+$tnjtnjbln+$ttlkasift+$tmbhjgmlm+$tmbahanjg+$tnjhadir)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                         </td>
                                         <td valign='top' >
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD  valign='top' width='100px'>Hari/Libur Biasa</TD>
                                                 <TD  valign='top' width='100px'>Hari Raya</TD>
                                                 <TD  valign='top' width='100px'><i>Jumlah Lembur</i></TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >".formatDuit($lemburhb)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($lemburhr)."&nbsp;</TD>
                                                 <TD valign='top' ><i>".formatDuit($lemburhb+$lemburhr)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                          </td>
                                          <td valign='top'>
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD  valign='top' width='65px'>Index Kary</TD>
                                                 <TD  valign='top' width='65px'>Index Jaga</TD>
                                                 <TD  valign='top' width='65px'>Total Index</TD>
                                                 <TD  valign='top' width='100px'>Total Insentif</TD>
                                                 <TD  valign='top' width='100px'>Tindakan Medis :</TD>
                                                 <TD  valign='top' width='100px'>Jasa Lain</TD>
                                                 <TD  valign='top' width='100px'><i>Jml.Tambahan</i></TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >$total&nbsp;</TD>
                                                 <TD valign='top' >$indexjaga&nbsp;</TD>
                                                 <TD valign='top' >$ttlindex&nbsp;</TD>
                                                 <TD  valign='top' width='100px'>";
                                                    $ttlinsentif = null;
                                                    if(isset($dataindexins[$baris["indexins"]])){
                                                        $barissumindex = getBarisCache("select sum(indextotal.ttl) from indextotal where indextotal.kdindex='".$baris["indexins"]."'");
                                                        if(!empty($barissumindex[0])){
                                                            $ttlinsentif = ((float)(string)$ttlindex/$barissumindex[0])*(($dataindexins[$baris["indexins"]]/100)*$totalinsentif);
                                                        }
                                                    }
                                                    $ttlttlinsentif=$ttlttlinsentif+$ttlinsentif;
                                                    $jmltmb=$ttlinsentif+$jm+$jl;
                                                    $ttljmltmb=$ttljmltmb+$jmltmb;

                                                    $ttlgaji=$jmltmb+$lemburhb+$lemburhr+$gapok+$tnjjbtn+$tnjtnj+$tnjtnjbln+$ttlkasift+$tmbhjgmlm+$tmbahanjg+$tnjhadir;
                                                    $ttlttlgaji=$ttlttlgaji+$ttlgaji;
                                                    echo formatDuit($ttlinsentif)."
                                                 &nbsp;</TD>
                                                 <TD  valign='top' >
                                                  <table width='100%' cellpadding='0' cellspacing='0' valign='top'>";
                                                    foreach((isset($datatindakan[$baris[0]])?$datatindakan[$baris[0]]:array()) as $baris30) {
                                                     echo "<tr class='isi3'><td  valign='top' width='150px'>$baris30[0]&nbsp;</td><td  valign='top' >: ".formatDuit($baris30[1])."&nbsp;</td></tr>";
                                                 }
                                           echo " </table>
                                                 </TD>
                                                 <TD valign='top' >".formatDuit($jl)."</TD>
                                                 <TD valign='top' ><i>".formatDuit($jmltmb)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                          </td>
                                          <td valign='top' ><font  color='green'><i>".formatDuit($ttlgaji)."</i></font></td>
                                          <td valign='top' >";
                                                $baris25 = array($baris["rk_ptjamsostek"],$baris["rk_ptdansos"],$baris["rk_ptsimwajib"],$baris["rk_ptangkop"],$baris["rk_ptangla"],$baris["rk_pttelpri"],$baris["rk_ptpajak"],$baris["rk_ptpribadi"],$baris["rk_ptlain"],$baris["rk_ptbpjs"]);
                                                $jamsostek   = isset($baris25[0])?$baris25[0]:0;
                                                    $dansos      = isset($baris25[1])?$baris25[1]:0;
                                                    $simwajib    = isset($baris25[2])?$baris25[2]:0;
                                                    $angkop      = isset($baris25[3])?$baris25[3]:0;
                                                    $angla       = isset($baris25[4])?$baris25[4]:0;
                                                    $telpri      = isset($baris25[5])?$baris25[5]:0;
                                                    $pajak       = isset($baris25[6])?$baris25[6]:0;
                                                    $pribadi     = isset($baris25[7])?$baris25[7]:0;
                                                    $lain        = isset($baris25[8])?$baris25[8]:0;
                                                    $bpjs        = isset($baris25[9])?$baris25[9]:0;

                                                    $ttljamsostek=$ttljamsostek+$jamsostek;
                                                    $ttldansos=$ttldansos+$dansos;
                                                    $ttlsimwajib=$ttlsimwajib+$simwajib;
                                                    $ttlangkop=$ttlangkop+$angkop;
                                                    $ttlangla=$ttlangla+$angla;
                                                    $ttltelpri=$ttltelpri+$telpri;
                                                    $ttlpajak=$ttlpajak+$pajak;
                                                    $ttlpribadi=$ttlpribadi+$pribadi;
                                                    $ttllain=$ttllain+$lain;
                                                    $ttlbpjs=$ttlbpjs+$bpjs;

                                                $ttlditerima=$ttlgaji-($bpjs+$jamsostek+$dansos+$simwajib+$angkop+$angla+$telpri+$pajak+$pribadi+$lain);
                                                $ttlttlditerima=$ttlttlditerima+$ttlditerima;
                                         echo "
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi'>
                                                 <TD  valign='top' width='100px'>BPJS</TD>
                                                 <TD  valign='top' width='100px'>Jamsostek</TD>
                                                 <TD  valign='top' width='100px'>Dana Sosial</TD>
                                                 <TD  valign='top' width='100px'>Simp.Wajib</TD>
                                                 <TD  valign='top' width='100px'>Ang.Koperasi</TD>
                                                 <TD  valign='top' width='100px'>Ang.Lain</TD>
                                                 <TD  valign='top' width='100px'>Telp.Pribadi</TD>
                                                 <TD  valign='top' width='100px'>Pajak</TD>
                                                 <TD  valign='top' width='100px'>Pribadi</TD>
                                                 <TD  valign='top' width='100px'>Potongan Lain</TD>
                                               </TR>
                                               <TR class='isi'>
                                                 <TD valign='top' >".formatDuit($bpjs)."</TD>
                                                 <TD valign='top' >".formatDuit($jamsostek)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($dansos)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($simwajib)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($angkop)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($angla)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($telpri)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($pajak)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($pribadi)."&nbsp;</TD>
                                                 <TD valign='top' >".formatDuit($lain)."&nbsp;</TD>
                                             </table>
                                          </td>
                                          <TD valign='top' ><font  color='green'><i>".formatDuit($ttlditerima)."</i></font></TD>
                                       </tr>";
                            }
                    $ttlttlindex=$ttlindexjaga+$ttltotal;
                    echo "<tr class='head'>
                                 <td valign='top'  COLSPAN='9'><div align='right'>Total :&nbsp; </div></td>
                                 <td valign='top' >
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi5'>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttlgapok)."&nbsp;</TD>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttltnjjbtn)."&nbsp;</TD>
                                                 <TD valign='top'  width='300px'>".formatDuit($ttltnjtnj)."&nbsp;</TD>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttltmbhjgmlm)."&nbsp;</TD>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttltmbahanjg)."&nbsp;</TD>
                                                 <TD  valign='top' width='100px'>".formatDuit($ttltnjhadir)."&nbsp;</TD>
                                                 <TD valign='top'  width='120px'><i>".formatDuit($ttljmlgaji)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                 </td>
                                 <td valign='top' >
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi5'>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttllemburhb)."&nbsp;</TD>
                                                 <TD valign='top'  width='100px'>".formatDuit($ttllemburhr)."&nbsp;</TD>
                                                 <TD valign='top'  width='100px'><i>".formatDuit($ttllemburhb+$ttllemburhr)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                 </td>
                                 <td valign='top' >
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi5'>
                                                 <TD valign='top' width='65px'>$ttltotal&nbsp;</TD>
                                                 <TD valign='top' width='65px'>$ttlindexjaga&nbsp;</TD>
                                                 <TD valign='top' width='65px'>$ttlttlindex&nbsp;</TD>
                                                 <TD valign='top' width='105px'>".formatDuit($ttlttlinsentif)."&nbsp;</TD>
                                                 <TD valign='top' width='250px'>".formatDuit($ttljm)."&nbsp;</TD>
                                                 <TD valign='top' width='105px'>".formatDuit($ttljasalain)."</TD>
                                                 <TD valign='top' width='105px'><i>".formatDuit($ttljmltmb)."</i>&nbsp;</TD>
                                               </TR>
                                             </table>
                                 </td>
                                 <td valign='top' width='100px'><div align='center'><font  color='green'><i>".formatDuit($ttlttlgaji)."</i></font></div></td>
                                 <td valign='top'>
                                             <table width='100%' cellpadding='0' cellspacing='0' valign='top'>
                                               <TR class='isi5'>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlbpjs)."</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttljamsostek)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttldansos)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlsimwajib)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlangkop)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlangla)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttltelpri)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlpajak)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttlpribadi)."&nbsp;</TD>
                                                 <TD valign='top' width='100px'>".formatDuit($ttllain)."&nbsp;</TD>
                                             </table>
                                 </td>
                                 <TD valign='top'><font  color='green'><i>".formatDuit($ttlttlditerima)."</i></font>&nbsp;</TD>
                            </tr>
                          </table>";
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
