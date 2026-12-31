<?php
    require_once('conf/conf.php');
    amankanHalaman();
    if(!$GLOBALS["hybridsah"]){
        exit();
    }
    $nopermintaan = validTeks4((isset($_GET["nopermintaan"])?$_GET["nopermintaan"]:NULL),25);
    $json         = "";
    
    $qrypermintaan  = bukaquery("select permintaan_lab.noorder,permintaan_lab.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,permintaan_lab.tgl_permintaan,
        if(permintaan_lab.jam_permintaan='00:00:00','',permintaan_lab.jam_permintaan) as jam_permintaan,pasien.tgl_lahir,pasien.jk,pasien.alamat,pasien.no_ktp,
        if(permintaan_lab.tgl_sampel='0000-00-00','',permintaan_lab.tgl_sampel) as tgl_sampel,if(permintaan_lab.jam_sampel='00:00:00','',permintaan_lab.jam_sampel) as jam_sampel,
        if(permintaan_lab.tgl_hasil='0000-00-00','',permintaan_lab.tgl_hasil) as tgl_hasil,if(permintaan_lab.jam_hasil='00:00:00','',permintaan_lab.jam_hasil) as jam_hasil,
        permintaan_lab.dokter_perujuk,dokter.nm_dokter,poliklinik.nm_poli,pasien.no_tlp,penjab.png_jawab,pasien.no_peserta,
        TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) as tahun,(TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) div 12) * 12)) as bulan,TIMESTAMPDIFF(DAY, DATE_ADD(DATE_ADD(pasien.tgl_lahir,INTERVAL TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) YEAR), INTERVAL TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) - ((TIMESTAMPDIFF(MONTH, pasien.tgl_lahir, CURDATE()) div 12) * 12) MONTH), CURDATE()) as hari, 
        permintaan_lab.status,reg_periksa.kd_poli,permintaan_lab.diagnosa_klinis,permintaan_lab.informasi_tambahan 
        from permintaan_lab inner join reg_periksa inner join pasien inner join dokter inner join poliklinik inner join penjab
        on permintaan_lab.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj 
        and permintaan_lab.dokter_perujuk=dokter.kd_dokter and reg_periksa.kd_poli=poliklinik.kd_poli where permintaan_lab.noorder='$nopermintaan'");
    if($rsqrypermintaan = mysqli_fetch_array($qrypermintaan)){
        $pemeriksaan         = array();
        $qrydetailpermintaan = bukaquery("select permintaan_detail_permintaan_lab.id_template,template_laboratorium.Pemeriksaan,
            template_laboratorium.urut from permintaan_detail_permintaan_lab 
            inner join template_laboratorium on permintaan_detail_permintaan_lab.id_template=template_laboratorium.id_template 
            where permintaan_detail_permintaan_lab.noorder='$nopermintaan' order by template_laboratorium.kd_jenis_prw,template_laboratorium.urut desc");
        while ($rsqrydetailpermintaan = mysqli_fetch_array ($qrydetailpermintaan)){
            array_unshift($pemeriksaan,array(
                "id_pemeriksaan" => (int)$rsqrydetailpermintaan['id_template'],
                "status"         => "add"
            ));
        }
        $json  = json_encode(array(
                    "data_pasien" => array(
                        "no_rekam"      => $rsqrypermintaan['no_rkm_medis'],
                        "no_ref"        => $rsqrypermintaan['no_ktp'],
                        "no_bpjs"       => $rsqrypermintaan['no_peserta'],
                        "sebutan"       => ($rsqrypermintaan['jk']=="L"?"Tn":"Ny"),
                        "nama_pasien"   => $rsqrypermintaan['nm_pasien'],
                        "jenis_kelamin" => ($rsqrypermintaan['jk']=="L"?"0":"1"),
                        "tgl_lahir"     => $rsqrypermintaan['tgl_lahir'],
                        "y"             => (int)$rsqrypermintaan['tahun'],
                        "m"             => (int)$rsqrypermintaan['bulan'],
                        "d"             => (int)$rsqrypermintaan['hari'],
                        "jam"           => 0,
                        "alamat"        => $rsqrypermintaan['alamat'],
                        "telp"          => $rsqrypermintaan['no_tlp']
                    ),
                    "data_order" => array(
                        "status_pasien"   => ($rsqrypermintaan['status']=="ralan"?"0":"1"),
                        "ruang"           => $rsqrypermintaan['kd_poli'],
                        "dokter_pengirim" => $rsqrypermintaan['dokter_perujuk'],
                        "dokter_pk"       => (string)getOne("select set_pjlab.kd_dokterlab from set_pjlab"),
                        "bahasa"          => "id",
                        "diagnosa"        => $rsqrypermintaan['diagnosa_klinis'],
                        "cito"            => (strpos(strtolower($rsqrypermintaan['informasi_tambahan']),'cito')===false?0:1),
                        "golongan"        => "-"
                    ),
                    "pemeriksaan" => $pemeriksaan,
                    "no_lab"      => preg_replace("/^P[LK]/","",$rsqrypermintaan['noorder'])
                ),JSON_UNESCAPED_SLASHES|JSON_UNESCAPED_UNICODE|JSON_INVALID_UTF8_SUBSTITUTE);
    }
    
    if(!empty($json)){
        $curl = curl_init();
        curl_setopt_array($curl, array(
            CURLOPT_URL => "https://demo2.terassekawanbersama.co.id/ws/",
            CURLOPT_RETURNTRANSFER => true,
            CURLOPT_ENCODING => "",
            CURLOPT_MAXREDIRS => 10,
            CURLOPT_CONNECTTIMEOUT => 10,
            CURLOPT_TIMEOUT => 30,
            CURLOPT_FOLLOWLOCATION => true,
            CURLOPT_HTTP_VERSION => CURL_HTTP_VERSION_1_1,
            CURLOPT_CUSTOMREQUEST => "POST",
            CURLOPT_HTTPHEADER => array(
              "x-user: demo",
              "x-secret: 123qwe",
              "x-mod: auth",
              "x-cid: 4301202030080005"
            )
        ));

        $token = json_decode((string)curl_exec($curl),true);
        curl_close($curl);
        
        $curl2 = curl_init();
        curl_setopt_array($curl2, array(
            CURLOPT_URL => "https://demo2.terassekawanbersama.co.id/ws/",
            CURLOPT_RETURNTRANSFER => true,
            CURLOPT_ENCODING => "",
            CURLOPT_MAXREDIRS => 10,
            CURLOPT_CONNECTTIMEOUT => 10,
            CURLOPT_TIMEOUT => 30,
            CURLOPT_FOLLOWLOCATION => true,
            CURLOPT_HTTP_VERSION => CURL_HTTP_VERSION_1_1,
            CURLOPT_CUSTOMREQUEST => "POST",
            CURLOPT_POSTFIELDS => $json,
            CURLOPT_HTTPHEADER => array(
              "x-token:".(isset($token["token"])?$token["token"]:""),
              "x-mod: order"
            )
        ));
        
        $hasil    = curl_exec($curl2);
        curl_close($curl2);
        echo htmlspecialchars((string)$hasil);
        $response = json_decode((string)$hasil,true);
        if(isset($response["pesan"])&&(strpos(strtolower($response["pesan"]),'created')!==false)){
            echo"<meta http-equiv='refresh' content='1;URL=?aksi=SuksesKirim'>";
        }
    }
 ?>