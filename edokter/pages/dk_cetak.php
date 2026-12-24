<?php
    /* Cetak surat sakit / surat keterangan sehat. Hanya untuk dokter yang berhak atas kunjungannya. */
    require_once(__DIR__."/../conf/sesi.php");
    dk_mulai_sesi();
    require_once(__DIR__."/../conf/conf.php");
    require_once(__DIR__."/../conf/dokter_lib.php");
    header("X-Robots-Tag: noindex");
    header("Cache-Control: no-store");
    header("Content-Type: text/html; charset=utf-8");

    if(!isset($_SESSION["ses_dokter"]) || !dk_sesi_periksa(true)){
        http_response_code(401);
        echo "Silahkan login kembali.";
        exit;
    }
    $prm = dk_param();
    $j   = isset($prm["j"]) ? (string)$prm["j"] : "";
    $no  = isset($prm["no"]) ? (string)$prm["no"] : "";
    $nr  = isset($prm["nr"]) ? (string)$prm["nr"] : "";
    $rw  = dk_pasien($nr);
    if($rw===null || ($j!=="sakit" && $j!=="sehat")){
        http_response_code(404);
        echo "Surat tidak ditemukan.";
        exit;
    }
    if($j==="sakit"){
        $s = dk_row("select * from suratsakit where no_surat=? and no_rawat=?", "ss", array($no, $nr));
    }else{
        $s = dk_row("select * from surat_keterangan_sehat where no_surat=? and no_rawat=?", "ss", array($no, $nr));
    }
    if($s===null){
        http_response_code(404);
        echo "Surat tidak ditemukan.";
        exit;
    }
    $in   = dk_row("select nama_instansi,alamat_instansi,kabupaten,propinsi,kontak,email,logo from setting limit 1");
    $dok  = dk_row("select nm_dokter from dokter where kd_dokter=?", "s", array(dk_kd()));
    $logo = "";
    if($in!==null && $in["logo"]!==null && $in["logo"]!==""){
        $tipe = (new finfo(FILEINFO_MIME_TYPE))->buffer($in["logo"]);
        if(in_array($tipe, array("image/png", "image/jpeg", "image/gif"), true)){
            $logo = "data:".$tipe.";base64,".base64_encode($in["logo"]);
        }
    }
    $judul = $j==="sakit" ? "SURAT KETERANGAN SAKIT" : "SURAT KETERANGAN SEHAT";
    $kota  = $in!==null && $in["kabupaten"]!==null ? $in["kabupaten"] : "";
    $tglSurat = $j==="sakit" ? $s["tanggalawal"] : $s["tanggalsurat"];
    $umur  = dk_umur($rw);
    function dk_baris($label, $isi){ return "<tr><td style='width:34%'>".dk_h($label)."</td><td style='width:3%'>:</td><td>".dk_h($isi)."</td></tr>"; }
?>
<!DOCTYPE html>
<html lang="id"><head><meta charset="utf-8"><title><?=dk_h($judul." ".$no)?></title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
    body{font-family:"Times New Roman",serif;font-size:14px;color:#000;margin:0;background:#eee}
    .kertas{width:210mm;max-width:100%;box-sizing:border-box;margin:10px auto;background:#fff;padding:18mm 20mm;min-height:140mm}
    .kop{display:flex;align-items:center;border-bottom:3px double #000;padding-bottom:8px;margin-bottom:16px}
    .kop img{height:70px;margin-right:14px}
    .kop div{text-align:center;flex:1}
    .kop h2{margin:0;font-size:20px}
    .kop p{margin:2px 0;font-size:12px}
    h3{text-align:center;margin:10px 0 2px 0;text-decoration:underline}
    .nomor{text-align:center;margin-bottom:16px}
    table{border-collapse:collapse;width:100%}
    td{padding:3px 4px;vertical-align:top}
    .ttd{margin-top:30px;float:right;text-align:center;width:240px}
    .ttd .garis{margin-top:70px;font-weight:bold;text-decoration:underline}
    .alat{text-align:center;margin:10px}
    .alat button{padding:8px 22px;font-size:14px;cursor:pointer}
    @media print{body{background:#fff}.kertas{margin:0;box-shadow:none;width:auto;padding:0}.alat{display:none}}
</style></head><body>
<div class="alat"><button onclick="window.print()">Cetak</button></div>
<div class="kertas">
    <div class="kop">
        <?php if($logo!==""){ echo "<img src='".$logo."' alt='logo'>"; } ?>
        <div><h2><?=dk_h($in!==null ? $in["nama_instansi"] : "")?></h2>
        <p><?=dk_h($in!==null ? trim($in["alamat_instansi"]." ".$in["kabupaten"]." ".$in["propinsi"]) : "")?></p>
        <p><?=dk_h($in!==null ? trim("Kontak: ".$in["kontak"]." | E-mail: ".$in["email"]) : "")?></p></div>
    </div>
    <h3><?=dk_h($judul)?></h3>
    <div class="nomor">Nomor : <?=dk_h($no)?></div>
    <p>Yang bertanda tangan di bawah ini, dokter pemeriksa, menerangkan bahwa:</p>
    <table>
        <?=dk_baris("Nama", $rw["nm_pasien"])?>
        <?=dk_baris("Umur", $umur)?>
        <?=dk_baris("Jenis kelamin", $rw["jk"]==="L" ? "Laki-laki" : "Perempuan")?>
        <?=dk_baris("Alamat", $rw["alamat"])?>
        <?=dk_baris("No. Rekam Medis", $rw["no_rkm_medis"])?>
    </table>
    <?php if($j==="sakit"){ ?>
        <p style="margin-top:14px">Berdasarkan pemeriksaan yang telah dilakukan, yang bersangkutan dalam keadaan sakit dan perlu beristirahat selama
        <b><?=dk_h($s["lamasakit"])?></b>, terhitung mulai tanggal <b><?=dk_h(dk_tgl_indo($s["tanggalawal"]))?></b> sampai dengan <b><?=dk_h(dk_tgl_indo($s["tanggalakhir"]))?></b>.</p>
        <p>Demikian surat keterangan ini dibuat agar dapat dipergunakan sebagaimana mestinya.</p>
    <?php }else{ ?>
        <p style="margin-top:14px">Berdasarkan hasil pemeriksaan pada tanggal <b><?=dk_h(dk_tgl_indo($s["tanggalsurat"]))?></b> diperoleh:</p>
        <table>
            <?=dk_baris("Berat badan", $s["berat"]!=="" ? $s["berat"]." kg" : "-")?>
            <?=dk_baris("Tinggi badan", $s["tinggi"]!=="" ? $s["tinggi"]." cm" : "-")?>
            <?=dk_baris("Tekanan darah", $s["tensi"]!=="" ? $s["tensi"]." mmHg" : "-")?>
            <?=dk_baris("Suhu", $s["suhu"]!=="" ? $s["suhu"]." C" : "-")?>
            <?=dk_baris("Buta warna", $s["butawarna"])?>
        </table>
        <p>Kesimpulan: yang bersangkutan dinyatakan <b><?=dk_h(strtoupper($s["kesimpulan"]))?></b>.</p>
        <p>Surat keterangan ini dibuat untuk keperluan: <b><?=dk_h($s["keperluan"])?></b>.</p>
    <?php } ?>
    <div class="ttd">
        <?=dk_h($kota!=="" ? $kota.", " : "")?><?=dk_h(dk_tgl_indo($tglSurat))?><br>Dokter Pemeriksa
        <div class="garis"><?=dk_h($dok!==null ? $dok["nm_dokter"] : "")?></div>
    </div>
    <div style="clear:both"></div>
</div>
</body></html>
