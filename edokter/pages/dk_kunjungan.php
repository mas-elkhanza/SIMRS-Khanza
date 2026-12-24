<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $kd      = dk_kd();
    $hariIni = date("Y-m-d");
    $tgl1    = dk_tgl_get("tgl1", $hariIni);
    $tgl2    = dk_tgl_get("tgl2", $hariIni);
    $jenis   = (isset($_GET["jenis"]) && in_array($_GET["jenis"], array("Ralan","Ranap"), true)) ? $_GET["jenis"] : "";
    $mode    = (isset($_GET["mode"]) && $_GET["mode"]==="dirawat") ? "dirawat" : "tanggal";
    $cari    = (isset($_GET["cari"]) && !is_array($_GET["cari"])) ? mb_substr(trim($_GET["cari"]), 0, 40, "UTF-8") : "";

    $milik = "(reg_periksa.kd_dokter=? or exists(select 1 from dpjp_ranap where dpjp_ranap.no_rawat=reg_periksa.no_rawat and dpjp_ranap.kd_dokter=?))";
    $sql   = "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.status_lanjut,reg_periksa.stts,".
             "reg_periksa.umurdaftar,reg_periksa.sttsumur,pasien.nm_pasien,pasien.jk,poliklinik.nm_poli,penjab.png_jawab,".
             "(select concat(bangsal.nm_bangsal,' / ',kamar_inap.kd_kamar) from kamar_inap inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar ".
             "inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal where kamar_inap.no_rawat=reg_periksa.no_rawat ".
             "order by kamar_inap.tgl_masuk desc,kamar_inap.jam_masuk desc limit 1) as kamar_terakhir,".
             "(select count(*) from kamar_inap where kamar_inap.no_rawat=reg_periksa.no_rawat and kamar_inap.stts_pulang='-') as masih_dirawat ".
             "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
             "left join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli left join penjab on reg_periksa.kd_pj=penjab.kd_pj ".
             "where ".$milik." ";
    $tipe  = "ss";
    $param = array($kd, $kd);
    if($mode==="dirawat"){
        $sql .= "and exists(select 1 from kamar_inap where kamar_inap.no_rawat=reg_periksa.no_rawat and kamar_inap.stts_pulang='-') ";
    }else{
        $sql   .= "and reg_periksa.tgl_registrasi between ? and ? ";
        $tipe  .= "ss";
        $param[] = $tgl1;
        $param[] = $tgl2;
    }
    if($jenis!==""){
        $sql    .= "and reg_periksa.status_lanjut=? ";
        $tipe   .= "s";
        $param[] = $jenis;
    }
    if($cari!==""){
        $like    = "%".addcslashes($cari, "%_\\")."%";
        $sql    .= "and (reg_periksa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ?) ";
        $tipe   .= "sss";
        array_push($param, $like, $like, $like);
    }
    $sql .= "order by reg_periksa.tgl_registrasi desc,reg_periksa.jam_reg desc limit 500";
    $data = dk_rows($sql, $tipe, $param);
?>
<div class="block-header">
    <h2><center>KUNJUNGAN PASIEN</center></h2>
</div>
<?php dk_flash_tampil(); ?>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <form method="GET" class="dk-filter">
                    <input type="hidden" name="act" value="Kunjungan">
                    <div class="row clearfix">
                        <?=dk_f("select", "mode", "Tampilkan", $mode, array("col"=>"col-md-3 col-sm-6", "opts"=>array("tanggal"=>"Berdasarkan tanggal registrasi", "dirawat"=>"Pasien ranap yang masih dirawat")))?>
                        <?=dk_f("date", "tgl1", "Dari tanggal", $tgl1, array("col"=>"col-md-2 col-sm-6"))?>
                        <?=dk_f("date", "tgl2", "Sampai tanggal", $tgl2, array("col"=>"col-md-2 col-sm-6"))?>
                        <?=dk_f("select", "jenis", "Jenis", $jenis, array("col"=>"col-md-2 col-sm-6", "opts"=>array(""=>"Semua", "Ralan"=>"Rawat Jalan", "Ranap"=>"Rawat Inap")))?>
                        <?=dk_f("text", "cari", "Cari (nama / No.RM / No.Rawat)", $cari, array("col"=>"col-md-3 col-sm-12", "max"=>40))?>
                    </div>
                    <button type="submit" class="btn btn-primary waves-effect"><i class="material-icons" style="font-size:16px;vertical-align:middle;">search</i> Tampilkan</button>
                </form>
            </div>
        </div>
        <div class="card">
            <div class="body">
                <?=dk_tabel_buka(array("Tanggal", "No.Rawat", "No.RM", "Nama Pasien", "JK/Umur", "Jenis", "Poli / Kamar", "Penjamin", "Status", "Buka"), "js-basic-example dataTable")?>
                <?php
                    foreach($data as $r){
                        $lokasi = ($r["status_lanjut"]==="Ranap" && $r["kamar_terakhir"]) ? $r["kamar_terakhir"] : $r["nm_poli"];
                        $badge  = ($r["status_lanjut"]==="Ranap")
                                    ? (((int)$r["masih_dirawat"]>0) ? "<span class='dk-badge biru'>Dirawat</span>" : "<span class='dk-badge'>Pulang</span>")
                                    : "<span class='dk-badge ".(($r["stts"]==="Sudah") ? "hijau" : "kuning")."'>".dk_h($r["stts"] ? $r["stts"] : "-")."</span>";
                        echo "<tr>".
                             "<td align='center'>".dk_h(dk_tgl_indo($r["tgl_registrasi"])." ".dk_jam_tampil($r["jam_reg"]))."</td>".
                             "<td align='center'>".dk_h($r["no_rawat"])."</td>".
                             "<td align='center'>".dk_h($r["no_rkm_medis"])."</td>".
                             "<td>".dk_h($r["nm_pasien"])."</td>".
                             "<td align='center'>".dk_h($r["jk"])." / ".dk_h($r["umurdaftar"]." ".$r["sttsumur"])."</td>".
                             "<td align='center'>".dk_h($r["status_lanjut"])."</td>".
                             "<td>".dk_h($lokasi)."</td>".
                             "<td>".dk_h($r["png_jawab"])."</td>".
                             "<td align='center'>".$badge."</td>".
                             "<td align='center'><a class='btn btn-primary btn-xs waves-effect' href='".dk_h(dk_url("PasienDetail", array("no_rawat"=>$r["no_rawat"])))."'>Buka</a></td>".
                             "</tr>";
                    }
                ?>
                <?=dk_tabel_tutup()?>
                <small>Menampilkan maksimal 500 kunjungan terbaru milik Anda (sebagai dokter pemeriksa atau DPJP ranap).</small>
            </div>
        </div>
    </div>
</div>
