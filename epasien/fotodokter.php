<?php
    // Foto dokter untuk halaman depan diambil server lalu disimpan di cache browser,
    // sehingga tidak lagi disisipkan (base64) ke halaman maupun disimpan di session.
    require_once('conf/conf.php');
    amankanHalaman();

    $kd    = validTeks4((isset($_GET["kd"])?$_GET["kd"]:""),20);
    $photo = ($kd=="")?"":(string)getOne("select pegawai.photo from dokter inner join pegawai on dokter.kd_dokter=pegawai.nik where dokter.status='1' and dokter.kd_dokter='".$kd."'");
    if(($photo=="")||(strpos($photo,"..")!==false)){
        http_response_code(404);
        exit();
    }
    $foto  = @file_get_contents("http://".host()."/webapps/penggajian/".str_replace("%2F","/",rawurlencode($photo)),false,stream_context_create(["http"=>["timeout"=>10]]));
    $info  = ($foto===false)?false:@getimagesizefromstring($foto);
    if($info===false){
        http_response_code(404);
        exit();
    }
    header("Content-Type: ".$info["mime"]);
    header("Cache-Control: public, max-age=86400");
    header("Content-Length: ".strlen($foto));
    echo $foto;
?>
