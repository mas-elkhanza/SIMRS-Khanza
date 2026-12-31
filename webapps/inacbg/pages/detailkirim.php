<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
    <div class="entry">        
        <?php
            echo "";
            $codernik       = validTeks(isset($iyem['codernik'])?$iyem['codernik']:NULL);
            $corona         = validTeks(isset($iyem['corona'])?$iyem['corona']:NULL);
            $norawat        = validTeks(isset($iyem['norawat'])?$iyem['norawat']:NULL);
            $tahunawal      = validTeks(isset($iyem['tahunawal'])?$iyem['tahunawal']:NULL);
            $bulanawal      = validTeks(isset($iyem['bulanawal'])?$iyem['bulanawal']:NULL);
            $tanggalawal    = validTeks(isset($iyem['tanggalawal'])?$iyem['tanggalawal']:NULL);
            $tahunakhir     = validTeks(isset($iyem['tahunakhir'])?$iyem['tahunakhir']:NULL);
            $bulanakhir     = validTeks(isset($iyem['bulanakhir'])?$iyem['bulanakhir']:NULL);
            $tanggalakhir   = validTeks(isset($iyem['tanggalakhir'])?$iyem['tanggalakhir']:NULL);  
            $action         = validTeks(isset($_GET['action'])?$_GET['action']:NULL);
            $carabayar      = validTeks(isset($iyem['carabayar'])?str_replace("_"," ",$iyem['carabayar']):NULL);
            $statuskirim    = validTeks(isset($iyem['statuskirim'])?str_replace("_"," ",$iyem['statuskirim']):NULL);
            $_sql           = "select reg_periksa.no_reg,reg_periksa.no_rawat,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,
                               reg_periksa.kd_dokter,dokter.nm_dokter,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,
                               pasien.umur,pasien.tgl_lahir,poliklinik.nm_poli,reg_periksa.status_lanjut,reg_periksa.umurdaftar,reg_periksa.sttsumur,
                               reg_periksa.p_jawab,reg_periksa.almt_pj,reg_periksa.hubunganpj,reg_periksa.biaya_reg,reg_periksa.stts_daftar,penjab.png_jawab 
                               from reg_periksa inner join dokter inner join pasien inner join poliklinik inner join penjab 
                               on reg_periksa.kd_dokter=dokter.kd_dokter and reg_periksa.no_rkm_medis=pasien.no_rkm_medis 
                               and reg_periksa.kd_pj=penjab.kd_pj and reg_periksa.kd_poli=poliklinik.kd_poli where reg_periksa.no_rawat='$norawat' ";
            $hasil        = bukaquery($_sql);
            $baris        = mysqli_fetch_array($hasil);
            if(!$baris){
                exit("Data registrasi tidak ditemukan..!!");
            }
            $no_rkm_medis = $baris["no_rkm_medis"];
            $nm_pasien    = $baris["nm_pasien"];
            $umurdaftar   = $baris["umurdaftar"];
            $sttsumur     = $baris["sttsumur"];
            $tgl_lahir    = $baris["tgl_lahir"];
            $jk           = $baris["jk"];
            $almt_pj      = $baris["almt_pj"];
            $norawat      = $baris["no_rawat"];
            $tgl_registrasi = $baris["tgl_registrasi"];
            $jam_reg      = $baris["jam_reg"];
            $nm_poli      = $baris["nm_poli"];
            $nm_dokter2   ="";
            $a=1;
            $hasildokter=bukaquery("select dokter.nm_dokter from dpjp_ranap inner join dokter on dpjp_ranap.kd_dokter=dokter.kd_dokter where dpjp_ranap.no_rawat='".$baris["no_rawat"]."'");
            while($barisdokter = mysqli_fetch_array($hasildokter)) {
                if($a==1){
                    $nm_dokter2=$barisdokter["nm_dokter"];
                }else{
                    $nm_dokter2=$nm_dokter2."#".$barisdokter["nm_dokter"];
                }                
                $a++;
            } 
            
            $nm_dokter    = "";
            if(!empty($nm_dokter2)){
                $nm_dokter=$nm_dokter2;
            }else{
                $nm_dokter= $baris["nm_dokter"];
            }
            $status_lanjut  = $baris["status_lanjut"];
            $png_jawab    = $baris["png_jawab"];
            $sistole = "120";
            $diastole = "90";
            $jnsrawat="1";
            if($status_lanjut=="Ranap"){
                $jnsrawat="1";
                $tensi=explode("/", (string)getOne("select pemeriksaan_ranap.tensi from pemeriksaan_ranap where pemeriksaan_ranap.no_rawat='".$baris["no_rawat"]."' order by pemeriksaan_ranap.tgl_perawatan desc,pemeriksaan_ranap.jam_rawat desc"));
                if(!empty($tensi[0])){
                    $sistole=$tensi[0];
                }
                if(!empty($tensi[1])){
                    $diastole=$tensi[1];
                }
            }else{
                $jnsrawat="2";
                $tensi=explode("/", (string)getOne("select pemeriksaan_ralan.tensi from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='".$baris["no_rawat"]."' order by pemeriksaan_ralan.tgl_perawatan desc,pemeriksaan_ralan.jam_rawat desc"));
                if(!empty($tensi[0])){
                    $sistole=$tensi[0];
                }
                if(!empty($tensi[1])){
                    $diastole=$tensi[1];
                }
            }

            $nosep="";
            if($corona=="BukanCorona"){
                $nosep=getOne("select bridging_sep.no_sep from bridging_sep where no_rawat='$norawat' and bridging_sep.jnspelayanan='1'");
                if(empty($nosep)){
                    $nosep=getOne("select bridging_sep.no_sep from bridging_sep where no_rawat='$norawat' and bridging_sep.jnspelayanan='2'");
                    if(empty($nosep)){
                        $nosep=getOne("select bridging_sep_internal.no_sep from bridging_sep_internal where no_rawat='$norawat' order by CONVERT(RIGHT(bridging_sep_internal.no_sep,6),signed) desc limit 1");
                        if(empty($nosep)){
                            $nosep=getOne("select inacbg_klaim_baru2.no_sep from inacbg_klaim_baru2 where inacbg_klaim_baru2.no_rawat='$norawat'");
                        }
                    }
                }
            }else if($corona=="PasienCorona"){
                $nosep=getOne("select no_klaim from inacbg_noklaim_corona where no_rawat='$norawat'");
                if(empty($nosep)){
                    $nosep= GenerateNomorCovid();
                    Tambah3("inacbg_noklaim_corona","'$norawat','$nosep'");
                }
            }
            
            $datasep     = mysqli_fetch_array(bukaquery("select bridging_sep.klsnaik,bridging_sep.asal_rujukan,bridging_sep.klsrawat from bridging_sep where bridging_sep.no_sep='$nosep'"));
            $naikkelas   = ($datasep?$datasep["klsnaik"]:"");
            $asalrujukan = ($datasep?$datasep["asal_rujukan"]:"");
            if(empty($naikkelas)||empty($asalrujukan)){
                $datasepinternal = mysqli_fetch_array(bukaquery("select bridging_sep_internal.klsnaik,bridging_sep_internal.asal_rujukan from bridging_sep_internal where bridging_sep_internal.no_rawat='$norawat'"));
                if(empty($naikkelas)){
                    $naikkelas   = ($datasepinternal?$datasepinternal["klsnaik"]:"");
                }
                if(empty($asalrujukan)){
                    $asalrujukan = ($datasepinternal?$datasepinternal["asal_rujukan"]:"");
                }
            }
            
            if($asalrujukan=="1. Faskes 1"){
                $asalrujukan="<option value='gp'>Rujukan FKTP</option>";
            }else if($asalrujukan=="2. Faskes 2(RS)"){
                $asalrujukan="<option value='hosp-trans'>Rujukan FKRTL</option>";
            }else{
                $asalrujukan="<option value='other'>Lain-lain</option>";
            }
            
            $upgrade_class_ind="0";
            if(!empty($naikkelas)){
                $upgrade_class_ind="1";
                if($naikkelas=="1"){
                    $naikkelas="vvip";
                }else if($naikkelas=="2"){
                    $naikkelas="vip";
                }else if($naikkelas=="3"){
                    $naikkelas="kelas_1";
                }else if($naikkelas=="4"){
                    $naikkelas="kelas_2";
                }else{
                    $naikkelas="";
                }   
            }else{
                $naikkelas="";
            }
            
            echo "<input type=hidden name=no_rawat value='$norawat'>
                  <input type=hidden name=tgl_registrasi value='$tgl_registrasi $jam_reg'>
                  <input type=hidden name=tgl_lahir value='$tgl_lahir'>
                  <input type=hidden name=nm_pasien value='".htmlspecialchars($nm_pasien,ENT_QUOTES)."'>
                  <input type=hidden name=jnsrawat value='$jnsrawat'>
                  <input type=hidden name=jk value='$jk'>
                  <input type=hidden name=codernik value='$codernik'>";
            echo "<div align='center' class='link'>
                      <a href='?act=KlaimBaruManual2&iyem=".encrypt_decrypt(json_encode(array("codernik"=>$codernik,"tahunawal"=>$tahunawal,"bulanawal"=>$bulanawal,"tanggalawal"=>$tanggalawal,"tahunakhir"=>$tahunakhir,"bulanakhir"=>$bulanakhir,"tanggalakhir"=>$tanggalakhir,"carabayar"=>str_replace(" ","_",$carabayar),"statuskirim"=>str_replace(" ","_",$statuskirim))),"e")."'>| List Data |</a>
                  </div>";
        ?>
        <input name="carabayar" type="hidden" value="<?php echo $carabayar;?>">
        <input name="statuskirim" type="hidden" value="<?php echo $statuskirim;?>">
        <div style="width: 100%; height: 87%; overflow: auto;">
        <table width="100%" align="center">
            <tr class="head">
                <td width="25%" >No.Rawat</td><td width="">:</td>
                <td width="75%"><?php echo $norawat;?></td>
            </tr>
            <tr class="head">
                <td width="25%" >No.RM</td><td width="">:</td>
                <td width="75%"><?php echo $no_rkm_medis;?></td>
            </tr>
            <tr class="head">
                <td width="25%">Nama Pasien</td><td width="">:</td>
                <td width="75%"><?php echo $nm_pasien.", ".$umurdaftar." ".$sttsumur;?></td>
            </tr>
            <tr class="head">
                <td width="25%">Jenis Kelamin</td><td width="">:</td>
                <td width="75%"><?php echo $jk;?></td>
            </tr>
            <tr class="head">
                <td width="25%">Alamat</td><td width="">:</td>
                <td width="75%"><?php echo $almt_pj;?></td>
            </tr>
            <tr class="head">
                <td width="25%">Tgl.Registrasi</td><td width="">:</td>
                <td width="75%"><?php echo $tgl_registrasi." ".$jam_reg;?></td>
            </tr>   
            <tr class="head">
                <td width="25%">Poliklinik</td><td width="">:</td>
                <td width="75%"><?php echo $nm_poli;?></td>
            </tr> 
            <tr class="head">
                <td width="25%">Dokter</td><td width="">:</td>
                <td width="75%"><?php echo $nm_dokter;?></td>
            </tr> 
            <tr class="head">
                <td width="25%">Status</td><td width="">:</td>
                <td width="75%"><?php echo $status_lanjut." (".$png_jawab.")";?></td>
            </tr>   
            <tr class="head">
                <td width="41%" >No.SEP</td><td width="">:</td>
                <td width="57%">
                    <input name="nosep" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $nosep;?>" size="40" maxlength="40" pattern="[A-Z0-9-]{1,40}" title=" A-Z0-9- (Maksimal 40 karakter)" autocomplete="off" required>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >No.Kartu</td><td width="">:</td>
                <td width="57%">
                    <input name="nokartu" class="text" type=text class="inputbox" value="<?php echo getOne("select no_peserta from pasien where no_rkm_medis='$no_rkm_medis'");?>" size="40" maxlength="40" pattern="[A-Z0-9-]{1,40}" title=" A-Z0-9- (Maksimal 40 karakter)" autocomplete="off" required>
                </td>
            </tr>
            
            <tr class="head">
                <td width="41%" >Cara Masuk</td><td width="">:</td>
                <td width="57%">
                    <select name="cara_masuk" class="text2">
                       <?php echo $asalrujukan;?>
                       <option value="gp">Rujukan FKTP</option>
                       <option value="hosp-trans">Rujukan FKRTL</option>
                       <option value="mp">Rujukan Spesialis</option>
                       <option value="outp">Dari Rawat Jalan</option>
                       <option value="inp">Dari Rawat Inap</option>
                       <option value="emd">Dari Rawat Darurat</option>
                       <option value="born">Lahir Di RS</option>
                       <option value="nursing">Rujukan Panti Jompo</option>
                       <option value="psych">Rujukan Dari RS Jiwa</option>
                       <option value="rehab">Rujukan Fasilitas Rehab</option>
                       <option value="other">Lain-lain</option>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Tgl.Keluar</td><td width="">:</td>
                <td width="57%">
                    <input name="keluar" class="text" type=text class="inputbox" 
                        value="<?php if($status_lanjut=="Ralan"){
                                         echo $tgl_registrasi." 23:59:59";
                                     }else{
                                         $keluarpasien = getOne("select concat(kamar_inap.tgl_keluar,' ',kamar_inap.jam_keluar) from kamar_inap where kamar_inap.no_rawat='".$norawat."' order by kamar_inap.tgl_keluar desc limit 1");
                                         if(empty($keluarpasien)){
                                             $keluarpasien = $tgl_registrasi." 23:59:59";
                                         }else if($keluarpasien=="0000-00-00 00:00:00"){
                                             $keluarpasien = $tgl_registrasi." 23:59:59";
                                         }
                                         echo $keluarpasien;
                                     }
                                ?>" size="15" maxlength="20">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Kelas Rawat</td><td width="">:</td>
                <td width="57%">
                    <select name="kelas_rawat" class="text3">
                        <?php if($status_lanjut=="Ralan"){
                                  echo "<option value='3'>Kelas Reguler</option>
                                        <option value='1'>Kelas Eksekutif</option>";                            
                              }else{
                                  $kelas=($datasep?$datasep["klsrawat"]:"");
                                  echo "<option value='$kelas'>Kelas $kelas</option>
                                        <option value='1'>Kelas 1</option>
                                        <option value='2'>Kelas 2</option>
                                        <option value='3'>Kelas 3</option>";
                              }
                        ?>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >ADL Sub Acute</td><td width="">:</td>
                <td width="57%">
                    <select name="adl_sub_acute" class="text3">                            
                        <option value=""></option>
                        <?php 
                            for($i=12; $i<=60; $i++){                        
                               echo "<option value=$i>$i</option>";
                            }
                        ?>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >ADL Chronic</td><td width="">:</td>
                <td width="57%">
                    <select name="adl_chronic" class="text3">                            
                        <option value=""></option>
                        <?php 
                            for($i=12; $i<=60; $i++){                        
                               echo "<option value=$i>$i</option>";
                            }
                        ?>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >ICU Indikator</td><td width="">:</td>
                <td width="57%">
                    <select name="icu_indikator" class="text3">
                       <option value="0">0</option>
                       <option value="1">1</option>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >ICU Los</td><td width="">:</td>
                <td width="57%">
                    <input name="icu_los" class="text" type="text" class="inputbox" value="0" size="5" maxlength="5" pattern="[0-9]{1,5}" title=" 0-9 (Maksimal 5 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Jumlah Jam Penggunaan Ventilator di ICU</td><td width="">:</td>
                <td width="57%">
                    <input name="ventilator_hour" class="text" type="text" class="inputbox" value="0" size="5" maxlength="5" pattern="[0-9]{1,5}" title=" 0-9 (Maksimal 5 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Indikator Upgrade Kelas</td><td width="">:</td>
                <td width="57%">
                    <select name="upgrade_class_ind" class="text3">
                       <option value="<?php echo $upgrade_class_ind;?>"><?php echo $upgrade_class_ind;?></option>
                       <option value="0">0</option>
                       <option value="1">1</option>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Naik ke Kelas</td><td width="">:</td>
                <td width="57%">
                    <select name="upgrade_class_class" class="text2">
                       <option value="<?php echo $naikkelas;?>"><?php echo $naikkelas;?></option>
                       <option value="kelas_1">Kelas 1</option>
                       <option value="kelas_2">Kelas 2</option>
                       <option value="vip">Kelas VIP</option>
                       <option value="vvip">Kelas VVIP</option>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Lama Hari Naik Kelas</td><td width="">:</td>
                <td width="57%">
                    <input name="upgrade_class_los" class="text" type="text" class="inputbox" value="0" size="5" maxlength="5" pattern="[0-9]{1,5}" title=" 0-9 (Maksimal 5 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Tambahan</td><td width="">:</td>
                <td width="57%">
                    <input name="add_payment_pct" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Berat Saat Lahir</td><td width="">:</td>
                <td width="57%">
                    <input name="birth_weight" class="text" type="text" class="inputbox" value="<?php echo getOne("select pasien_bayi.berat_badan from pasien_bayi where pasien_bayi.no_rkm_medis='".$no_rkm_medis."'"); ?>" size="5" maxlength="5" pattern="[0-9]{1,5}" title=" 0-9 (Maksimal 5 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Sistole</td><td width="">:</td>
                <td width="57%">
                    <input name="sistole" class="text" type="text" class="inputbox" value="<?php echo $sistole; ?>" size="5" maxlength="3" pattern="[0-9]{1,3}" title=" 0-9 (Maksimal 3 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Diastole</td><td width="">:</td>
                <td width="57%">
                    <input name="diastole" class="text" type="text" class="inputbox" value="<?php echo $diastole; ?>" size="5" maxlength="3" pattern="[0-9]{1,3}" title=" 0-9 (Maksimal 3 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Status Pulang</td><td width="">:</td>
                <td width="57%">
                    <select name="discharge_status" class="text2">
                        <?php 
                            $sttspulang = explode("|",(string)getOne("select group_concat(distinct kamar_inap.stts_pulang separator '|') from kamar_inap where kamar_inap.no_rawat='".$norawat."'"));
                            if(in_array("Sembuh",$sttspulang)){
                                echo "<option value='1'>Atas persetujuan dokter</option>";
                            }else if(in_array("Sehat",$sttspulang)){
                                echo "<option value='1'>Atas persetujuan dokter</option>";
                            }else if(in_array("Rujuk",$sttspulang)){
                                echo "<option value='2'>Dirujuk</option>";
                            }else if(in_array("APS",$sttspulang)){
                                echo "<option value='3'>Atas permintaan sendiri</option>";
                            }else if(in_array("Pulang Paksa",$sttspulang)){
                                echo "<option value='3'>Atas permintaan sendiri</option>";
                            }else if(in_array("Meninggal",$sttspulang)){
                                echo "<option value='4'>Meninggal</option>";
                            }else if(in_array("+",$sttspulang)){
                                echo "<option value='4'>Meninggal</option>";
                            }else if(in_array("Atas Persetujuan Dokter",$sttspulang)){
                                echo "<option value='1'>Atas persetujuan dokter</option>";
                            }else if(in_array("Atas Permintaan Sendiri",$sttspulang)){
                                echo "<option value='3'>Atas permintaan sendiri</option>";
                            }else if(in_array("Lain-lain",$sttspulang)){
                                echo "<option value='5'>Lain-lain</option>";
                            }else{
                                echo "<option value='1'>Atas persetujuan dokter</option>";
                            }
                        ?>
                        <option value="1">Atas persetujuan dokter</option>
                        <option value="2">Dirujuk</option>
                        <option value="3">Atas permintaan sendiri</option>
                        <option value="4">Meninggal</option>
                        <option value="5">Lain-lain</option>
                    </select> 
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Diagnosa IDRG</td><td width="">:</td>
                <td width="57%">
                    <input name="diagnosa" class="text" type=text class="inputbox" 
                           value="<?php  
                                        $penyakit="";
                                        $a=1;
                                        $hasilpenyakit=bukaquery("select diagnosa_pasien.kd_penyakit from diagnosa_pasien where diagnosa_pasien.no_rawat='".$norawat."' order by diagnosa_pasien.prioritas asc");
                                        while($barispenyakit = mysqli_fetch_array($hasilpenyakit)) {
                                            if($a==1){
                                                $penyakit=$barispenyakit["kd_penyakit"];
                                            }else{
                                                $penyakit=$penyakit."#".$barispenyakit["kd_penyakit"];
                                            }                
                                            $a++;
                                        }
                                        echo $penyakit;
                                  ?>" size="60" maxlength="100">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Prosedur IDRG</td><td width="">:</td>
                <td width="57%">
                    <input name="procedure" class="text" type=text class="inputbox" 
                        value="<?php  
                                    $prosedur="";
                                    $a=1;
                                    $hasilprosedur=bukaquery("select prosedur_pasien.kode,prosedur_pasien.jumlah from prosedur_pasien where prosedur_pasien.no_rawat='".$norawat."' order by prosedur_pasien.prioritas asc");
                                    while($barisprosedur = mysqli_fetch_array($hasilprosedur)) {
                                        if($a==1){
                                            $prosedur=$barisprosedur["kode"].(($barisprosedur["jumlah"]=="1")?"":"+".$barisprosedur["jumlah"]);
                                        }else{
                                            $prosedur=$prosedur."#".$barisprosedur["kode"].(($barisprosedur["jumlah"]=="1")?"":"+".$barisprosedur["jumlah"]);
                                        }                
                                        $a++;
                                    } 
                                    echo $prosedur;
                              ?>" size="60" maxlength="100">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Diagnosa INACBG</td><td width="">:</td>
                <td width="57%">
                    <input name="diagnosainacbg" class="text" type=text class="inputbox" 
                           value="<?php  
                                        $penyakit="";
                                        $a=1;
                                        $hasilpenyakit=bukaquery("select diagnosa_pasien.kd_penyakit from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where penyakit.im='0' and diagnosa_pasien.no_rawat='".$norawat."' order by diagnosa_pasien.prioritas asc");
                                        while($barispenyakit = mysqli_fetch_array($hasilpenyakit)) {
                                            if($a==1){
                                                $penyakit=$barispenyakit["kd_penyakit"];
                                            }else{
                                                $penyakit=$penyakit."#".$barispenyakit["kd_penyakit"];
                                            }                
                                            $a++;
                                        }
                                        echo $penyakit;
                                  ?>" size="60" maxlength="100">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Prosedur INACBG</td><td width="">:</td>
                <td width="57%">
                    <input name="procedureinacbg" class="text" type=text class="inputbox" 
                        value="<?php  
                                    $prosedur="";
                                    $a=1;
                                    $hasilprosedur=bukaquery("select prosedur_pasien.kode,prosedur_pasien.jumlah from prosedur_pasien inner join icd9 on prosedur_pasien.kode=icd9.kode where icd9.im='0' and prosedur_pasien.no_rawat='".$norawat."' order by prosedur_pasien.prioritas asc");
                                    while($barisprosedur = mysqli_fetch_array($hasilprosedur)) {
                                        if($a==1){
                                            $prosedur=$barisprosedur["kode"].(($barisprosedur["jumlah"]=="1")?"":"+".$barisprosedur["jumlah"]);
                                        }else{
                                            $prosedur=$prosedur."#".$barisprosedur["kode"].(($barisprosedur["jumlah"]=="1")?"":"+".$barisprosedur["jumlah"]);
                                        }                
                                        $a++;
                                    } 
                                    echo $prosedur;
                              ?>" size="60" maxlength="100">
                </td>
            </tr>
            <?php 
                $prosedur_non_bedah=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ralan Dokter Paramedis' and billing.nm_perawatan not like '%terapi%'")+
                                    getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ranap Dokter Paramedis' and billing.nm_perawatan not like '%terapi%'");
                if($prosedur_non_bedah==""){
                    $prosedur_non_bedah="0";
                }
                $prosedur_bedah=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Operasi'");
                if($prosedur_bedah==""){
                    $prosedur_bedah="0";
                }
                $konsultasi=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ranap Dokter'")+
                             getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ralan Dokter'"));
                if($konsultasi==""){
                    $konsultasi="0";
                }
                $tenaga_ahli=0;
                if($tenaga_ahli==""){
                    $tenaga_ahli="0";
                }
                $keperawatan=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ranap Paramedis'")+
                              getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ralan Paramedis'"));
                if($keperawatan==""){
                    $keperawatan="0";
                }
                $radiologi=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Radiologi'");
                if($radiologi==""){
                    $radiologi="0";
                }
                $laboratorium=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Laborat'");
                if($laboratorium==""){
                    $laboratorium="0";
                }
                $kamar=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Kamar'")+getOne("select biaya_reg from reg_periksa where no_rawat='".$norawat."'"));
                if($kamar==""){
                    $kamar="0";
                }
                $obat_kronis=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.nm_perawatan like '%kronis%' and billing.no_rawat='".$norawat."' and billing.status='Obat'");
                $obat_kemoterapi=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.nm_perawatan like '%kemo%' and billing.no_rawat='".$norawat."' and billing.status='Obat'");
                $obat=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Obat'")+
                       getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Retur Obat'")+
                       getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Resep Pulang'")-$obat_kronis-$obat_kemoterapi);
                if($obat==""){
                    $obat="0";
                }
                if($obat_kemoterapi==""){
                    $obat_kemoterapi="0";
                }        
                if($obat_kronis==""){
                    $obat_kronis="0";
                }
                $bmhp=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Tambahan'");
                if($bmhp==""){
                    $bmhp="0";
                }
                $sewa_alat=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Harian'")+
                            getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Service'"));
                if($sewa_alat==""){
                    $sewa_alat="0";
                }
                $rehabilitasi=getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ralan Dokter Paramedis' and billing.nm_perawatan like '%terapi%'")+
                              getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.status='Ranap Dokter Paramedis' and billing.nm_perawatan like '%terapi%'");
                if($rehabilitasi==""){
                    $rehabilitasi="0";
                }
                $pelayanan_darah=(getOne("select if(sum(billing.totalbiaya)='','0',sum(billing.totalbiaya)) from billing where billing.no_rawat='".$norawat."' and billing.nm_perawatan like '%tranfusi darah%'"));
                if($pelayanan_darah==""){
                    $pelayanan_darah="0";
                }
            ?>
            <tr class="head">
                <td width="41%" >Biaya Prosedur Non Bedah</td><td width="">:</td>
                <td width="57%">
                    <input name="prosedur_non_bedah" class="text" type="text" class="inputbox" value="<?php echo $prosedur_non_bedah; ?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Prosedur Bedah</td><td width="">:</td>
                <td width="57%">
                    <input name="prosedur_bedah" class="text" type="text" class="inputbox" value="<?php echo $prosedur_bedah; ?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Konsultasi</td><td width="">:</td>
                <td width="57%">
                    <input name="konsultasi" class="text" type="text" class="inputbox" value="<?php echo $konsultasi; ?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Tenaga Ahli</td><td width="">:</td>
                <td width="57%">
                    <input name="tenaga_ahli" class="text" type="text" class="inputbox" value="<?php echo $tenaga_ahli; ?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Keperawatan</td><td width="">:</td>
                <td width="57%">
                    <input name="keperawatan" class="text" type="text" class="inputbox" value="<?php echo $keperawatan; ?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Penunjang</td><td width="">:</td>
                <td width="57%">
                    <input name="penunjang" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Radiologi</td><td width="">:</td>
                <td width="57%">
                    <input name="radiologi" class="text" type="text" class="inputbox" value="<?php echo $radiologi;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Laboratorium</td><td width="">:</td>
                <td width="57%">
                    <input name="laboratorium" class="text" type="text" class="inputbox" value="<?php echo $laboratorium;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Pelayanan Darah</td><td width="">:</td>
                <td width="57%">
                    <input name="pelayanan_darah" class="text" type="text" class="inputbox" value="<?php echo $pelayanan_darah;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Rehabilitasi</td><td width="">:</td>
                <td width="57%">
                    <input name="rehabilitasi" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Kamar</td><td width="">:</td>
                <td width="57%">
                    <input name="kamar" class="text" type="text" class="inputbox" value="<?php echo $kamar;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Rawat Intensif</td><td width="">:</td>
                <td width="57%">
                    <input name="rawat_intensif" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Obat</td><td width="">:</td>
                <td width="57%">
                    <input name="obat" class="text" type="text" class="inputbox" value="<?php echo $obat;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Obat Kronis</td><td width="">:</td>
                <td width="57%">
                    <input name="obat_kronis" class="text" type="text" class="inputbox" value="<?php echo $obat_kronis;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Obat Kemoterapi</td><td width="">:</td>
                <td width="57%">
                    <input name="obat_kemoterapi" class="text" type="text" class="inputbox" value="<?php echo $obat_kemoterapi;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Alkes</td><td width="">:</td>
                <td width="57%">
                    <input name="alkes" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya BMHP</td><td width="">:</td>
                <td width="57%">
                    <input name="bmhp" class="text" type="text" class="inputbox" value="<?php echo $bmhp;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Biaya Sewa Alat</td><td width="">:</td>
                <td width="57%">
                    <input name="sewa_alat" class="text" type="text" class="inputbox" value="<?php echo $sewa_alat;?>" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Tarif Poli Eksekutif</td><td width="">:</td>
                <td width="57%">
                    <input name="tarif_poli_eks" class="text" type="text" class="inputbox" value="0" size="20" maxlength="15" pattern="[0-9]{1,15}" title=" 0-9 (Maksimal 15 karakter)" autocomplete="off">
                </td>
            </tr>
            <tr class="head">
                <td width="41%" >Nama Dokter</td><td width="">:</td>
                <td width="57%">
                    <select name="nama_dokter" class="text2">
                       <option value="<?php echo $nm_dokter;?>"><?php echo $nm_dokter;?></option>
                       <?php        
                            $hasildokter=bukaquery("select dokter.nm_dokter from dokter order by dokter.nm_dokter asc");
                            while($barisdokter = mysqli_fetch_array($hasildokter)) {
                                echo "<option value=\"".htmlspecialchars($barisdokter["nm_dokter"],ENT_QUOTES)."\">".$barisdokter["nm_dokter"]."</option>";
                            }
                       ?>
                    </select> 
                </td>
            </tr>
            <?php
                if($corona=="PasienCorona"){
                    $hasilcorona=bukaquery(
                            "select pemulasaraan_jenazah,if(pemulasaraan_jenazah='Ya',1,0) as ytpemulasaraan_jenazah, 
                            kantong_jenazah,if(kantong_jenazah='Ya',1,0) as ytkantong_jenazah, 
                            peti_jenazah,if(peti_jenazah='Ya',1,0) as ytpeti_jenazah,  
                            plastik_erat,if(plastik_erat='Ya',1,0) as ytplastik_erat,  
                            desinfektan_jenazah,if(desinfektan_jenazah='Ya',1,0) as ytdesinfektan_jenazah,   
                            mobil_jenazah,if(mobil_jenazah='Ya',1,0) as ytmobil_jenazah,    
                            desinfektan_mobil_jenazah,if(desinfektan_mobil_jenazah='Ya',1,0) as ytdesinfektan_mobil_jenazah,  
                            covid19_status_cd,if(covid19_status_cd='ODP',1,if(covid19_status_cd='PDP',2,3)) as ytcovid19_status_cd, 
                            nomor_kartu_t, episodes1, episodes2,episodes3, episodes4, episodes5, episodes6, 
                            covid19_cc_ind,if(covid19_cc_ind='Ya',1,0) as ytcovid19_cc_ind 
                            from perawatan_corona where no_rawat='".$norawat."'");
                    while($bariscorona = mysqli_fetch_array($hasilcorona)) {
                        echo "<tr class='head'>
                                <td width='41%' >Dilakukan Pemulasaran Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='pemulasaraan_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytpemulasaraan_jenazah"]."'>".$bariscorona["pemulasaraan_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Kantong Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='kantong_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytkantong_jenazah"]."'>".$bariscorona["kantong_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Peti Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='peti_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytpeti_jenazah"]."'>".$bariscorona["peti_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Plastik Erat</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='plastik_erat' class='text3'>
                                       <option value='".$bariscorona["ytplastik_erat"]."'>".$bariscorona["plastik_erat"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Desinfektan Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='desinfektan_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytdesinfektan_jenazah"]."'>".$bariscorona["desinfektan_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Mobil Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='mobil_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytmobil_jenazah"]."'>".$bariscorona["mobil_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Menggunakan Desinfektan Mobil Jenazah</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='desinfektan_mobil_jenazah' class='text3'>
                                       <option value='".$bariscorona["ytdesinfektan_mobil_jenazah"]."'>".$bariscorona["desinfektan_mobil_jenazah"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Status Covid/Corona</td><td width=''>:</td>
                                <td width='57%'>
                                    <select name='covid19_status_cd' class='text3'>
                                       <option value='".$bariscorona["ytcovid19_status_cd"]."'>".$bariscorona["covid19_status_cd"]."</option>
                                       <option value='1'>ODP</option>
                                       <option value='2'>PDP</option>
                                       <option value='3'>Positif</option>
                                    </select> 
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >No.Jaminan/NIK/KITAS/KITAP/PASPOR/JKN</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='nomor_kartu_t' class='text' type='text' class='inputbox' value='".$bariscorona["nomor_kartu_t"]."' size='40' maxlength='40' pattern='[A-Z0-9-]{1,40}' title=' A-Z0-9- (Maksimal 40 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang ICU Dengan Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes1' class='text' type='text' class='inputbox' value='".$bariscorona["episodes1"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang ICU Tanpa Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes2' class='text' type='text' class='inputbox' value='".$bariscorona["episodes2"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang Isolasi Tekanan Negatif Dengan Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes3' class='text' type='text' class='inputbox' value='".$bariscorona["episodes3"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang Isolasi Tekanan Negatif Tanpa Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes4' class='text' type='text' class='inputbox' value='".$bariscorona["episodes4"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang Isolasi Non Tekanan Negatif Dengan Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes5' class='text' type='text' class='inputbox' value='".$bariscorona["episodes5"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Jumlah Hari Penggunaan Ruang Isolasi Non Tekanan Negatif Tanpa Ventilator</td><td width=''>:</td>
                                <td width='57%'>
                                    <input name='episodes6' class='text' type='text' class='inputbox' value='".$bariscorona["episodes6"]."' size='7' maxlength='3' pattern='[0-9]{1,3}' title=' 0-9 (Maksimal 3 karakter)' autocomplete='off'>
                                </td>
                            </tr>
                            <tr class='head'>
                                <td width='41%' >Ada Comorbid/Complexity/Penyerta</td><td width=''>?</td>
                                <td width='57%'>
                                    <select name='covid19_cc_ind' class='text3'>
                                       <option value='".$bariscorona["ytcovid19_cc_ind"]."'>".$bariscorona["covid19_cc_ind"]."</option>
                                       <option value='1'>Ya</option>
                                       <option value='0'>Tidak</option>
                                    </select> 
                                </td>
                            </tr>";
                    }
                        
                }
            ?>
        </table>                
        </div>
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $norawat           = validTeks(trim(isset($_POST['no_rawat'])?$_POST['no_rawat']:""));
                $tgl_registrasi    = validTeks3(trim(isset($_POST['tgl_registrasi'])?$_POST['tgl_registrasi']:""));
                $codernik          = validTeks(trim(isset($_POST['codernik'])?$_POST['codernik']:""));
                $nosep             = validTeks(trim(isset($_POST['nosep'])?$_POST['nosep']:""));
                $nokartu           = validTeks(trim(isset($_POST['nokartu'])?$_POST['nokartu']:""));
                $nm_pasien         = validTeks(trim(isset($_POST['nm_pasien'])?$_POST['nm_pasien']:""));
                $keluar            = validTeks3(trim(isset($_POST['keluar'])?$_POST['keluar']:""));
                $kelas_rawat       = validTeks(trim(isset($_POST['kelas_rawat'])?$_POST['kelas_rawat']:""));
                $cara_masuk        = validTeks(trim(isset($_POST['cara_masuk'])?$_POST['cara_masuk']:""));
                $adl_sub_acute     = validTeks(trim(isset($_POST['adl_sub_acute'])?$_POST['adl_sub_acute']:""));
                $adl_chronic       = validTeks(trim(isset($_POST['adl_chronic'])?$_POST['adl_chronic']:""));
                $icu_indikator     = validTeks(trim(isset($_POST['icu_indikator'])?$_POST['icu_indikator']:""));
                $icu_los           = validTeks(trim(isset($_POST['icu_los'])?$_POST['icu_los']:""));
                $ventilator_hour   = validTeks(trim(isset($_POST['ventilator_hour'])?$_POST['ventilator_hour']:""));
                $upgrade_class_ind = validTeks(trim(isset($_POST['upgrade_class_ind'])?$_POST['upgrade_class_ind']:""));
                $upgrade_class_class = validTeks(trim(isset($_POST['upgrade_class_class'])?$_POST['upgrade_class_class']:""));
                $upgrade_class_los = validTeks(trim(isset($_POST['upgrade_class_los'])?$_POST['upgrade_class_los']:""));
                $add_payment_pct   = validTeks(trim(isset($_POST['add_payment_pct'])?$_POST['add_payment_pct']:""));
                $birth_weight      = validTeks(trim(isset($_POST['birth_weight'])?$_POST['birth_weight']:""));
                $discharge_status  = validTeks(trim(isset($_POST['discharge_status'])?$_POST['discharge_status']:""));
                $diagnosa          = validTeks9(trim(isset($_POST['diagnosa'])?$_POST['diagnosa']:""),50);
                $procedure         = validTeks9(trim(isset($_POST['procedure'])?$_POST['procedure']:""),50);
                $diagnosainacbg    = validTeks9(trim(isset($_POST['diagnosainacbg'])?$_POST['diagnosainacbg']:""),50);
                $procedureinacbg   = validTeks9(trim(isset($_POST['procedureinacbg'])?$_POST['procedureinacbg']:""),50);
                $prosedur_non_bedah = validTeks(trim(isset($_POST['prosedur_non_bedah'])?$_POST['prosedur_non_bedah']:""));
                $prosedur_bedah    = validTeks(trim(isset($_POST['prosedur_bedah'])?$_POST['prosedur_bedah']:""));
                $konsultasi        = validTeks(trim(isset($_POST['konsultasi'])?$_POST['konsultasi']:""));
                $tenaga_ahli       = validTeks(trim(isset($_POST['tenaga_ahli'])?$_POST['tenaga_ahli']:""));
                $keperawatan       = validTeks(trim(isset($_POST['keperawatan'])?$_POST['keperawatan']:""));
                $penunjang         = validTeks(trim(isset($_POST['penunjang'])?$_POST['penunjang']:""));
                $radiologi         = validTeks(trim(isset($_POST['radiologi'])?$_POST['radiologi']:""));
                $laboratorium      = validTeks(trim(isset($_POST['laboratorium'])?$_POST['laboratorium']:""));
                $pelayanan_darah   = validTeks(trim(isset($_POST['pelayanan_darah'])?$_POST['pelayanan_darah']:""));
                $rehabilitasi      = validTeks(trim(isset($_POST['rehabilitasi'])?$_POST['rehabilitasi']:""));
                $kamar             = validTeks(trim(isset($_POST['kamar'])?$_POST['kamar']:""));
                $rawat_intensif    = validTeks(trim(isset($_POST['rawat_intensif'])?$_POST['rawat_intensif']:""));
                $obat              = validTeks(trim(isset($_POST['obat'])?$_POST['obat']:""));
                $obat_kronis       = validTeks(trim(isset($_POST['obat_kronis'])?$_POST['obat_kronis']:""));
                $obat_kemoterapi   = validTeks(trim(isset($_POST['obat_kemoterapi'])?$_POST['obat_kemoterapi']:""));
                $alkes             = validTeks(trim(isset($_POST['alkes'])?$_POST['alkes']:""));
                $bmhp              = validTeks(trim(isset($_POST['bmhp'])?$_POST['bmhp']:""));
                $sewa_alat         = validTeks(trim(isset($_POST['sewa_alat'])?$_POST['sewa_alat']:""));
                $tarif_poli_eks    = validTeks(trim(isset($_POST['tarif_poli_eks'])?$_POST['tarif_poli_eks']:""));
                $nama_dokter       = validTeks(trim(isset($_POST['nama_dokter'])?$_POST['nama_dokter']:""));
                $jk                = validTeks(trim(isset($_POST['jk'])?$_POST['jk']:""));
                $tgl_lahir         = validTeks(trim(isset($_POST['tgl_lahir'])?$_POST['tgl_lahir']:""));
                $jnsrawat          = validTeks(trim(isset($_POST['jnsrawat'])?$_POST['jnsrawat']:""));
                $sistole           = validTeks(trim(isset($_POST['sistole'])?$_POST['sistole']:""));
                $diastole          = validTeks(trim(isset($_POST['diastole'])?$_POST['diastole']:""));
                $carabayar         = validTeks6(trim(isset($_POST['carabayar'])?$_POST['carabayar']:""),30);
                $statuskirim       = validTeks6(trim(isset($_POST['statuskirim'])?$_POST['statuskirim']:""),30);
                $gender            = "";
                if($jk=="L"){
                    $gender="1";
                }else{
                    $gender="2";
                }
                
                if($corona=="PasienCorona"){
                    $pemulasaraan_jenazah       = validTeks(trim(isset($_POST['pemulasaraan_jenazah'])?$_POST['pemulasaraan_jenazah']:""));
                    $kantong_jenazah            = validTeks(trim(isset($_POST['kantong_jenazah'])?$_POST['kantong_jenazah']:""));
                    $peti_jenazah               = validTeks(trim(isset($_POST['peti_jenazah'])?$_POST['peti_jenazah']:""));
                    $plastik_erat               = validTeks(trim(isset($_POST['plastik_erat'])?$_POST['plastik_erat']:""));
                    $desinfektan_jenazah        = validTeks(trim(isset($_POST['desinfektan_jenazah'])?$_POST['desinfektan_jenazah']:""));
                    $mobil_jenazah              = validTeks(trim(isset($_POST['mobil_jenazah'])?$_POST['mobil_jenazah']:""));
                    $desinfektan_mobil_jenazah  = validTeks(trim(isset($_POST['desinfektan_mobil_jenazah'])?$_POST['desinfektan_mobil_jenazah']:""));
                    $covid19_status_cd          = validTeks(trim(isset($_POST['covid19_status_cd'])?$_POST['covid19_status_cd']:""));
                    $nomor_kartu_t              = validTeks(trim(isset($_POST['nomor_kartu_t'])?$_POST['nomor_kartu_t']:""));
                    $episodes1                  = validTeks(trim(isset($_POST['episodes1'])?$_POST['episodes1']:""));
                    $episodes2                  = validTeks(trim(isset($_POST['episodes2'])?$_POST['episodes2']:""));
                    $episodes3                  = validTeks(trim(isset($_POST['episodes3'])?$_POST['episodes3']:""));
                    $episodes4                  = validTeks(trim(isset($_POST['episodes4'])?$_POST['episodes4']:""));
                    $episodes5                  = validTeks(trim(isset($_POST['episodes5'])?$_POST['episodes5']:""));
                    $episodes6                  = validTeks(trim(isset($_POST['episodes6'])?$_POST['episodes6']:""));
                    $covid19_cc_ind             = validTeks(trim(isset($_POST['covid19_cc_ind'])?$_POST['covid19_cc_ind']:""));
                    $episodes                   = ($episodes1==0?"":"1;$episodes1#").($episodes2==0?"":"2;$episodes2#").($episodes3==0?"":"3;$episodes3#").($episodes4==0?"":"4;$episodes4#").($episodes5==0?"":"5;$episodes5#").($episodes6==0?"":"6;$episodes6#");  
                    $episodes                   = substr($episodes, 0, -1); 
                    
                    if ((!empty($norawat))&&(!empty($nosep))&&(!empty($nokartu))&&(!empty($nomor_kartu_t))) {        
                        MenghapusKlaim($nosep,$codernik);
                        BuatKlaimBaru2($nokartu,$nosep,$no_rkm_medis,$nm_pasien,$tgl_lahir." 00:00:00", $gender,$norawat);
                        EditUlangKlaim($nosep);
                        UpdateDataKlaim3($nosep,$nokartu,$tgl_registrasi,$keluar,$jnsrawat,$kelas_rawat,$adl_sub_acute,
                            $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                            $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg, 
                            $tarif_poli_eks,$nama_dokter,getKelasRS(),"71","COVID-19","#",$codernik,
                            $prosedur_non_bedah,$prosedur_bedah,$konsultasi,$tenaga_ahli,$keperawatan,$penunjang,
                            $radiologi,$laboratorium,$pelayanan_darah,$rehabilitasi,$kamar,$rawat_intensif,$obat,
                            $obat_kronis,$obat_kemoterapi,$alkes,$bmhp,$sewa_alat,$pemulasaraan_jenazah,$kantong_jenazah, 
                            $peti_jenazah,$plastik_erat,$desinfektan_jenazah,$mobil_jenazah,$desinfektan_mobil_jenazah,
                            $covid19_status_cd,$nomor_kartu_t,$episodes,$covid19_cc_ind,$sistole,$diastole,$cara_masuk);
                        echo "<meta http-equiv='refresh' content='1;URL=?act=KlaimBaruManual2&iyem=".encrypt_decrypt(json_encode(array("tahunawal"=>$tahunawal,"bulanawal"=>$bulanawal,"tanggalawal"=>$tanggalawal,"tahunakhir"=>$tahunakhir,"bulanakhir"=>$bulanakhir,"tanggalakhir"=>$tanggalakhir,"codernik"=>$codernik,"carabayar"=>str_replace(" ","_",$carabayar),"statuskirim"=>str_replace(" ","_",$statuskirim))),"e")."'>";
                    }else if ((empty($norawat))||(empty($nosep))||(empty($nokartu))||(empty($nomor_kartu_t))){
                        echo 'Semua field harus isi..!!!';
                    }
                }else{
                    if ((!empty($norawat))&&(!empty($nosep))&&(!empty($nokartu))) {    
                        BuatKlaimBaru2($nokartu,$nosep,$no_rkm_medis,$nm_pasien,$tgl_lahir." 00:00:00", $gender,$norawat);
                        EditUlangKlaim($nosep);
                        if(UpdateDataKlaim2(
                                $nosep,$nokartu,$tgl_registrasi,$keluar,$jnsrawat,$kelas_rawat,$adl_sub_acute,
                                $adl_chronic,$icu_indikator,$icu_los,$ventilator_hour,$upgrade_class_ind,$upgrade_class_class,
                                $upgrade_class_los,$add_payment_pct,$birth_weight,$discharge_status,$diagnosa,$procedure,$diagnosainacbg,$procedureinacbg,  
                                $tarif_poli_eks,$nama_dokter,getKelasRS(),"3","JKN","#",$codernik,
                                $prosedur_non_bedah,$prosedur_bedah,$konsultasi,$tenaga_ahli,$keperawatan,$penunjang,
                                $radiologi,$laboratorium,$pelayanan_darah,$rehabilitasi,$kamar,$rawat_intensif,$obat,
                                $obat_kronis,$obat_kemoterapi,$alkes,$bmhp,$sewa_alat,$sistole,$diastole,$cara_masuk
                            )=="Berhasil"){
                            echo "<meta http-equiv='refresh' content='1;URL=?act=KlaimBaruManual2&iyem=".encrypt_decrypt(json_encode(array("tahunawal"=>$tahunawal,"bulanawal"=>$bulanawal,"tanggalawal"=>$tanggalawal,"tahunakhir"=>$tahunakhir,"bulanakhir"=>$bulanakhir,"tanggalakhir"=>$tanggalakhir,"codernik"=>$codernik,"carabayar"=>str_replace(" ","_",$carabayar),"statuskirim"=>str_replace(" ","_",$statuskirim))),"e")."'>";
                        }   
                    }else if ((empty($norawat))||(empty($nosep))||(empty($nokartu))){
                        echo 'Semua field harus isi..!!!';
                    }
                }   
            }
        ?>         
    </div>
    <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;Simpan&nbsp;&nbsp;"></div>
    </form>
</div>

