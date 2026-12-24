<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $kd = dk_kd();

    /* ------------------------------------------------ tanpa pasien: daftar surat pasien dokter */
    if(!dk_ada_no_rawat()){
        $t1 = dk_tgl_get("tgl1", date("Y-m-d", strtotime("-30 days")));
        $t2 = dk_tgl_get("tgl2", date("Y-m-d"));
        $milik = "(reg_periksa.kd_dokter=? or exists(select 1 from dpjp_ranap where dpjp_ranap.no_rawat=reg_periksa.no_rawat and dpjp_ranap.kd_dokter=?))";
        $ds = dk_rows("select suratsakit.no_surat,suratsakit.tanggalawal as tgl,suratsakit.no_rawat,pasien.nm_pasien,'Surat Sakit' as jenis from suratsakit inner join reg_periksa on suratsakit.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where ".$milik." and suratsakit.tanggalawal between ? and ? ".
                      "union all select surat_keterangan_sehat.no_surat,surat_keterangan_sehat.tanggalsurat,surat_keterangan_sehat.no_rawat,pasien.nm_pasien,'Surat Sehat' from surat_keterangan_sehat inner join reg_periksa on surat_keterangan_sehat.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where ".$milik." and surat_keterangan_sehat.tanggalsurat between ? and ? order by tgl desc limit 300",
                      "ssssssss", array($kd, $kd, $t1, $t2, $kd, $kd, $t1, $t2));
        echo "<div class='block-header'><h2><center>SURAT SAKIT / SEHAT</center></h2></div>";
        dk_flash_tampil();
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
    <div class="card"><div class="header"><h2>Surat pasien Anda</h2></div><div class="body">
        <form method="GET" action="index.php" style="margin-bottom:12px">
            <input type="hidden" name="act" value="DkSurat">
            <div class="row clearfix">
                <?=dk_f("date", "tgl1", "Dari tanggal", $t1, array("col"=>"col-md-3 col-sm-6"))?>
                <?=dk_f("date", "tgl2", "Sampai tanggal", $t2, array("col"=>"col-md-3 col-sm-6"))?>
                <div class="col-md-3"><label>&nbsp;</label><br><button type="submit" class="btn btn-primary waves-effect">Tampilkan</button>
                    <a class="btn btn-default waves-effect" href="index.php?act=Kunjungan">Pilih pasien</a></div>
            </div>
        </form>
        <?=dk_tabel_buka(array("No.Surat", "Jenis", "Tanggal", "Pasien", "Aksi"))?>
        <?php
            foreach($ds as $r){
                echo "<tr><td align='center'>".dk_h($r["no_surat"])."</td><td align='center'>".dk_h($r["jenis"])."</td><td align='center'>".dk_h(dk_tgl_indo($r["tgl"]))."</td>".
                     "<td>".dk_h($r["nm_pasien"])."<br><small>".dk_h($r["no_rawat"])."</small></td>".
                     "<td align='center'><a class='btn btn-xs btn-primary waves-effect' href='".dk_h(dk_url("DkSurat", array("no_rawat"=>$r["no_rawat"])))."'>Buka</a></td></tr>";
            }
            if(count($ds)===0){ echo dk_kosong(5, "Tidak ada surat pada rentang tanggal ini"); }
        ?>
        <?=dk_tabel_tutup()?>
    </div></div>
</div></div>
<?php
        return;
    }

    /* ------------------------------------------------ dengan pasien */
    $rw = dk_pasien_halaman();
    if($rw===null){
        return;
    }
    $nr      = $rw["no_rawat"];
    $kembali = dk_url("DkSurat", array("no_rawat"=>$nr));

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="simpan_sakit"){
            $awal  = dk_post_tgl("tanggalawal", "");
            $akhir = dk_post_tgl("tanggalakhir", "");
            if($awal==="" || $akhir===""){
                dk_flash("warning", "Tanggal awal dan akhir wajib diisi.");
            }elseif($akhir<$awal){
                dk_flash("warning", "Tanggal akhir tidak boleh sebelum tanggal awal.");
            }else{
                $hari = (int)round((strtotime($akhir)-strtotime($awal))/86400)+1;
                if($hari>365){
                    dk_flash("warning", "Lama istirahat terlalu panjang.");
                }else{
                    $ok = false;
                    for($coba=0; $coba<5 && !$ok; $coba++){
                        $no = dk_nomor("suratsakit", "no_surat", "SKS".str_replace("-", "", $awal), 3, "suratsakit.tanggalawal=?", "s", array($awal));
                        $n  = dk_exec("insert into suratsakit(no_surat,no_rawat,tanggalawal,tanggalakhir,lamasakit) values(?,?,?,?,?)", "sssss", array($no, $nr, $awal, $akhir, $hari." Hari"));
                        if($n!==false){ $ok = true; }
                        elseif(dk_errno()!==1062){ break; }
                    }
                    dk_flash($ok ? "success" : "danger", $ok ? "Surat sakit ".$no." tersimpan." : "Gagal menyimpan surat sakit.");
                }
            }
        }elseif($aksi==="simpan_sehat"){
            $tgl = dk_post_tgl("tanggalsurat", date("Y-m-d"));
            $berat = dk_post("berat", 20); $tinggi = dk_post("tinggi", 20); $tensi = dk_post("tensi", 20); $suhu = dk_post("suhu", 20);
            $buta  = dk_post_enum("butawarna", array("Tidak", "Ya"), "Tidak");
            $kes   = dk_post_enum("kesimpulan", array("Sehat", "Tidak Sehat"), "Sehat");
            $perlu = dk_post("keperluan", 100);
            if($berat!=="" && !preg_match('/^[0-9]{1,3}$/', $berat) || $tinggi!=="" && !preg_match('/^[0-9]{1,3}$/', $tinggi)){
                dk_flash("warning", "Berat dan tinggi badan harus berupa angka (maksimal 3 digit).");
            }elseif($tensi!=="" && !preg_match('/^[0-9]{2,3}\/[0-9]{2,3}$/', $tensi)){
                dk_flash("warning", "Tensi harus berformat 120/80.");
            }elseif($suhu!=="" && !preg_match('/^[0-9]{2}(\.[0-9])?$/', $suhu)){
                dk_flash("warning", "Suhu harus berformat 36.5.");
            }elseif($perlu===""){
                dk_flash("warning", "Keperluan wajib diisi.");
            }else{
                $ok = false;
                for($coba=0; $coba<5 && !$ok; $coba++){
                    $no = dk_nomor("surat_keterangan_sehat", "no_surat", "SKD".str_replace("-", "", $tgl), 3, "surat_keterangan_sehat.tanggalsurat=?", "s", array($tgl));
                    $n  = dk_exec("insert into surat_keterangan_sehat(no_surat,no_rawat,tanggalsurat,berat,tinggi,tensi,suhu,butawarna,keperluan,kesimpulan) values(?,?,?,?,?,?,?,?,?,?)", "ssssssssss",
                                  array($no, $nr, $tgl, $berat, $tinggi, $tensi, $suhu, $buta, $perlu, $kes));
                    if($n!==false){ $ok = true; }
                    elseif(dk_errno()!==1062){ break; }
                }
                dk_flash($ok ? "success" : "danger", $ok ? "Surat keterangan sehat ".$no." tersimpan." : "Gagal menyimpan surat keterangan sehat.");
            }
        }elseif($aksi==="hapus_sakit"){
            $n = dk_exec("delete from suratsakit where no_surat=? and no_rawat=?", "ss", array(dk_post("no_surat", 17), $nr));
            dk_flash($n ? "success" : "warning", $n ? "Surat sakit dihapus." : "Surat tidak ditemukan.");
        }elseif($aksi==="hapus_sehat"){
            $n = dk_exec("delete from surat_keterangan_sehat where no_surat=? and no_rawat=?", "ss", array(dk_post("no_surat", 17), $nr));
            dk_flash($n ? "success" : "warning", $n ? "Surat keterangan sehat dihapus." : "Surat tidak ditemukan.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkSurat", "SURAT SAKIT / SURAT KETERANGAN SEHAT");
    $sakit = dk_rows("select no_surat,tanggalawal,tanggalakhir,lamasakit from suratsakit where no_rawat=? order by tanggalawal desc,no_surat desc", "s", array($nr));
    $sehat = dk_rows("select no_surat,tanggalsurat,keperluan,kesimpulan from surat_keterangan_sehat where no_rawat=? order by tanggalsurat desc,no_surat desc", "s", array($nr));
    $stbl  = ($rw["status_lanjut"]==="Ranap") ? "pemeriksaan_ranap" : "pemeriksaan_ralan";
    $vt    = dk_row("select tensi,suhu_tubuh,berat,tinggi from ".$stbl." where no_rawat=? order by tgl_perawatan desc,jam_rawat desc limit 1", "s", array($nr));
    $awalDef = date("Y-m-d");
?>
<div class="row clearfix">
<div class="col-lg-6 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Surat Sakit Baru</h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <div class="row clearfix">
            <?=dk_f("date", "tanggalawal", "Tanggal awal istirahat", $awalDef, array("col"=>"col-md-6 col-sm-6", "req"=>true))?>
            <?=dk_f("date", "tanggalakhir", "Tanggal akhir istirahat", $awalDef, array("col"=>"col-md-6 col-sm-6", "req"=>true))?>
            <?=dk_tombol_simpan("Simpan Surat Sakit", "simpan_sakit")?>
        </div>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Surat Sakit</h2></div><div class="body">
    <?=dk_tabel_buka(array("No.Surat", "Tanggal", "Lama", "Aksi"))?>
    <?php
        foreach($sakit as $r){
            $cetak = "<a class='btn btn-xs btn-primary waves-effect' target='_blank' rel='noopener' href='".dk_h("pages/dk_cetak.php?iyem=".rawurlencode(encrypt_decrypt(json_encode(array("j"=>"sakit", "no"=>$r["no_surat"], "nr"=>$nr)), "e")))."'>Cetak</a> ";
            echo "<tr><td align='center'>".dk_h($r["no_surat"])."</td><td align='center'>".dk_h(dk_tgl_indo($r["tanggalawal"])." s.d. ".dk_tgl_indo($r["tanggalakhir"]))."</td><td align='center'>".dk_h($r["lamasakit"])."</td>".
                 "<td align='center'>".$cetak.($rw["milik"] ? dk_form_aksi("hapus_sakit", $nr, array("no_surat"=>$r["no_surat"]), "Hapus", "btn-danger", "Hapus surat ini?") : "")."</td></tr>";
        }
        if(count($sakit)===0){ echo dk_kosong(4, "Belum ada surat sakit"); }
    ?>
    <?=dk_tabel_tutup()?>
</div></div>
</div>
<div class="col-lg-6 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Surat Keterangan Sehat Baru</h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <div class="row clearfix">
            <?=dk_f("date", "tanggalsurat", "Tanggal surat", date("Y-m-d"), array("col"=>"col-md-6 col-sm-6", "req"=>true))?>
            <?=dk_f("text", "keperluan", "Keperluan", "", array("col"=>"col-md-6 col-sm-6", "max"=>100, "req"=>true))?>
            <?=dk_f("text", "berat", "Berat badan (kg)", $vt!==null && preg_match('/^[0-9]{1,3}$/', (string)$vt["berat"]) ? $vt["berat"] : "", array("col"=>"col-md-3 col-xs-6", "max"=>3, "attr"=>"inputmode='numeric'"))?>
            <?=dk_f("text", "tinggi", "Tinggi badan (cm)", $vt!==null && preg_match('/^[0-9]{1,3}$/', (string)$vt["tinggi"]) ? $vt["tinggi"] : "", array("col"=>"col-md-3 col-xs-6", "max"=>3, "attr"=>"inputmode='numeric'"))?>
            <?=dk_f("text", "tensi", "Tensi", $vt!==null && preg_match('/^[0-9]{2,3}\/[0-9]{2,3}$/', (string)$vt["tensi"]) ? $vt["tensi"] : "", array("col"=>"col-md-3 col-xs-6", "max"=>8, "ph"=>"120/80"))?>
            <?=dk_f("text", "suhu", "Suhu (C)", $vt!==null && preg_match('/^[0-9]{2}(\.[0-9])?$/', (string)$vt["suhu_tubuh"]) ? $vt["suhu_tubuh"] : "", array("col"=>"col-md-3 col-xs-6", "max"=>4, "ph"=>"36.5"))?>
            <?=dk_f("select", "butawarna", "Buta warna", "Tidak", array("col"=>"col-md-6 col-sm-6", "opts"=>array("Tidak"=>"Tidak", "Ya"=>"Ya")))?>
            <?=dk_f("select", "kesimpulan", "Kesimpulan", "Sehat", array("col"=>"col-md-6 col-sm-6", "opts"=>array("Sehat"=>"Sehat", "Tidak Sehat"=>"Tidak Sehat")))?>
            <?=dk_tombol_simpan("Simpan Surat Sehat", "simpan_sehat")?>
        </div>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Surat Keterangan Sehat</h2></div><div class="body">
    <?=dk_tabel_buka(array("No.Surat", "Tanggal", "Kesimpulan", "Aksi"))?>
    <?php
        foreach($sehat as $r){
            $cetak = "<a class='btn btn-xs btn-primary waves-effect' target='_blank' rel='noopener' href='".dk_h("pages/dk_cetak.php?iyem=".rawurlencode(encrypt_decrypt(json_encode(array("j"=>"sehat", "no"=>$r["no_surat"], "nr"=>$nr)), "e")))."'>Cetak</a> ";
            echo "<tr><td align='center'>".dk_h($r["no_surat"])."</td><td align='center'>".dk_h(dk_tgl_indo($r["tanggalsurat"]))."</td><td align='center'>".dk_h($r["kesimpulan"])."<br><small>".dk_h($r["keperluan"])."</small></td>".
                 "<td align='center'>".$cetak.($rw["milik"] ? dk_form_aksi("hapus_sehat", $nr, array("no_surat"=>$r["no_surat"]), "Hapus", "btn-danger", "Hapus surat ini?") : "")."</td></tr>";
        }
        if(count($sehat)===0){ echo dk_kosong(4, "Belum ada surat keterangan sehat"); }
    ?>
    <?=dk_tabel_tutup()?>
</div></div>
</div>
</div>
