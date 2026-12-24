<?php
    /* Endpoint pencarian (JSON) untuk halaman modul dokter. Hanya untuk dokter yang sudah login. */
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    require_once(__DIR__."/../conf/conf.php");
    require_once(__DIR__."/../conf/dokter_lib.php");
    header("Content-Type: application/json; charset=utf-8");
    header("Cache-Control: no-store, no-cache, must-revalidate, max-age=0");
    header("X-Robots-Tag: noindex");

    if(!isset($_SESSION["ses_dokter"]) || !dk_sesi_periksa(true)){
        http_response_code(401);
        echo "[]";
        exit;
    }

    $q    = (isset($_GET["q"]) && !is_array($_GET["q"])) ? (string)$_GET["q"] : "";
    $term = (isset($_GET["term"]) && !is_array($_GET["term"])) ? mb_substr(trim($_GET["term"]), 0, 40, "UTF-8") : "";
    $kode = (isset($_GET["kd"]) && !is_array($_GET["kd"])) ? mb_substr(trim($_GET["kd"]), 0, 20, "UTF-8") : "";
    $like = "%".addcslashes($term, "%_\\")."%";
    $out  = array();

    switch($q){
        case "icd10":
            foreach(dk_rows("select kd_penyakit as id,nm_penyakit as nama from penyakit where kd_penyakit like ? or nm_penyakit like ? order by kd_penyakit limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "text"=>$r["id"]." - ".$r["nama"]);
            }
            break;
        case "icd9":
            foreach(dk_rows("select kode as id,deskripsi_panjang as nama from icd9 where kode like ? or deskripsi_panjang like ? order by kode limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "text"=>$r["id"]." - ".$r["nama"]);
            }
            break;
        case "prw_ralan":
            foreach(dk_rows("select kd_jenis_prw as id,nm_perawatan as nama,total_byrdr as tarif from jns_perawatan where status='1' and (kd_jenis_prw like ? or nm_perawatan like ?) order by nm_perawatan limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "text"=>$r["id"]." - ".$r["nama"]." (Rp ".number_format((float)$r["tarif"], 0, ",", ".").")");
            }
            break;
        case "prw_ranap":
            foreach(dk_rows("select kd_jenis_prw as id,nm_perawatan as nama,total_byrdr as tarif from jns_perawatan_inap where status='1' and (kd_jenis_prw like ? or nm_perawatan like ?) order by nm_perawatan limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "text"=>$r["id"]." - ".$r["nama"]." (Rp ".number_format((float)$r["tarif"], 0, ",", ".").")");
            }
            break;
        case "obat":
            foreach(dk_rows("select databarang.kode_brng as id,databarang.nama_brng as nama,ifnull(kodesatuan.satuan,'') as satuan,ifnull(databarang.kapasitas,1) as kapasitas from databarang left join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where databarang.status='1' and (databarang.kode_brng like ? or databarang.nama_brng like ?) order by databarang.nama_brng limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "nama"=>$r["nama"], "satuan"=>$r["satuan"], "kapasitas"=>(float)$r["kapasitas"], "text"=>$r["nama"]." (".$r["id"].") ".$r["satuan"]);
            }
            break;
        case "lab":
            foreach(dk_rows("select kd_jenis_prw as id,nm_perawatan as nama from jns_perawatan_lab where status='1' and kategori='PK' and (kd_jenis_prw like ? or nm_perawatan like ?) order by nm_perawatan limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "nama"=>$r["nama"], "text"=>$r["id"]." - ".$r["nama"]);
            }
            break;
        case "lab_tpl":
            foreach(dk_rows("select id_template as id,Pemeriksaan as nama,satuan from template_laboratorium where kd_jenis_prw=? order by urut,id_template", "s", array($kode)) as $r){
                $out[] = array("id"=>$r["id"], "text"=>$r["nama"].($r["satuan"]!=="" ? " (".$r["satuan"].")" : ""));
            }
            break;
        case "rad":
            foreach(dk_rows("select kd_jenis_prw as id,nm_perawatan as nama from jns_perawatan_radiologi where status='1' and (kd_jenis_prw like ? or nm_perawatan like ?) order by nm_perawatan limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "nama"=>$r["nama"], "text"=>$r["id"]." - ".$r["nama"]);
            }
            break;
        case "paket_op":
            foreach(dk_rows("select kode_paket as id,nm_perawatan as nama from paket_operasi where kode_paket like ? or nm_perawatan like ? order by nm_perawatan limit 30", "ss", array($like, $like)) as $r){
                $out[] = array("id"=>$r["id"], "nama"=>$r["nama"], "text"=>$r["id"]." - ".$r["nama"]);
            }
            break;
        case "tpl_lapop":
            $r = dk_row("select no_template,nama_operasi,diagnosa_preop,diagnosa_postop,jaringan_dieksisi,permintaan_pa,laporan_operasi from template_laporan_operasi where no_template=?", "s", array($kode));
            if($r!==null){
                $out[] = $r;
            }
            break;
    }
    echo json_encode($out, JSON_UNESCAPED_UNICODE | JSON_INVALID_UTF8_SUBSTITUTE);
?>
