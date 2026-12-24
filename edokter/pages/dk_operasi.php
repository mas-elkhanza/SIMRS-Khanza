<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $kd = dk_kd();

    /* ------------------------------------------------ tanpa pasien: jadwal operasi dokter */
    if(!dk_ada_no_rawat()){
        $t1 = dk_tgl_get("tgl1", date("Y-m-d"));
        $t2 = dk_tgl_get("tgl2", date("Y-m-d", strtotime("+14 days")));
        $dt = dk_rows("select booking_operasi.no_rawat,booking_operasi.tanggal,booking_operasi.jam_mulai,booking_operasi.jam_selesai,booking_operasi.status,paket_operasi.nm_perawatan,ruang_ok.nm_ruang_ok,pasien.nm_pasien,pasien.no_rkm_medis ".
                      "from booking_operasi inner join reg_periksa on booking_operasi.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                      "left join paket_operasi on booking_operasi.kode_paket=paket_operasi.kode_paket left join ruang_ok on booking_operasi.kd_ruang_ok=ruang_ok.kd_ruang_ok ".
                      "where booking_operasi.kd_dokter=? and booking_operasi.tanggal between ? and ? order by booking_operasi.tanggal,booking_operasi.jam_mulai limit 300", "sss", array($kd, $t1, $t2));
        echo "<div class='block-header'><h2><center>JADWAL OPERASI</center></h2></div>";
        dk_flash_tampil();
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
    <div class="card"><div class="header"><h2>Jadwal operasi Anda</h2></div><div class="body">
        <form method="GET" action="index.php" style="margin-bottom:12px">
            <input type="hidden" name="act" value="DkOperasi">
            <div class="row clearfix">
                <?=dk_f("date", "tgl1", "Dari tanggal", $t1, array("col"=>"col-md-3 col-sm-6"))?>
                <?=dk_f("date", "tgl2", "Sampai tanggal", $t2, array("col"=>"col-md-3 col-sm-6"))?>
                <div class="col-md-3"><label>&nbsp;</label><br><button type="submit" class="btn btn-primary waves-effect">Tampilkan</button>
                    <a class="btn btn-default waves-effect" href="index.php?act=Kunjungan">Pilih pasien</a></div>
            </div>
        </form>
        <?=dk_tabel_buka(array("Tanggal", "Pasien", "Tindakan", "Ruang OK", "Status", "Aksi"))?>
        <?php
            foreach($dt as $r){
                $badge = $r["status"]==="Selesai" ? "hijau" : ($r["status"]==="Proses Operasi" ? "biru" : "kuning");
                echo "<tr><td align='center'>".dk_h(dk_tgl_indo($r["tanggal"])." ".dk_jam_tampil($r["jam_mulai"]))."</td><td>".dk_h($r["nm_pasien"])."<br><small>".dk_h($r["no_rkm_medis"])." | ".dk_h($r["no_rawat"])."</small></td>".
                     "<td>".dk_h($r["nm_perawatan"])."</td><td align='center'>".dk_h($r["nm_ruang_ok"])."</td><td align='center'><span class='dk-badge ".$badge."'>".dk_h($r["status"])."</span></td>".
                     "<td align='center'><a class='btn btn-xs btn-primary waves-effect' href='".dk_h(dk_url("DkOperasi", array("no_rawat"=>$r["no_rawat"])))."'>Buka</a></td></tr>";
            }
            if(count($dt)===0){ echo dk_kosong(6, "Tidak ada jadwal operasi pada rentang tanggal ini"); }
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
    $kembali = dk_url("DkOperasi", array("no_rawat"=>$nr));

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="booking"){
            $paket = dk_post("kode_paket", 15);
            $tgl   = dk_post_tgl("tanggal", "");
            $mulai = dk_post_jam("jam_mulai", "");
            $akhir = dk_post("jam_selesai", 8)==="" ? null : dk_post_jam("jam_selesai", "");
            $ruang = dk_post("kd_ruang_ok", 3);
            if($paket==="" || dk_one("select count(*) from paket_operasi where kode_paket=?", "s", array($paket), 0)<1){
                dk_flash("warning", "Pilih tindakan operasi dari hasil pencarian.");
            }elseif($tgl==="" || $mulai===""){
                dk_flash("warning", "Tanggal dan jam mulai wajib diisi.");
            }elseif($tgl<date("Y-m-d")){
                dk_flash("warning", "Tanggal operasi tidak boleh sebelum hari ini.");
            }elseif($akhir!==null && $akhir!=="" && $akhir<=$mulai){
                dk_flash("warning", "Jam selesai harus setelah jam mulai.");
            }elseif(dk_one("select count(*) from ruang_ok where kd_ruang_ok=?", "s", array($ruang), 0)<1){
                dk_flash("warning", "Pilih ruang operasi.");
            }else{
                $n = dk_exec("insert into booking_operasi(no_rawat,kode_paket,tanggal,jam_mulai,jam_selesai,status,kd_dokter,kd_ruang_ok) values(?,?,?,?,?,'Menunggu',?,?)", "sssssss", array($nr, $paket, $tgl, $mulai, $akhir, $kd, $ruang));
                if($n!==false){ dk_flash("success", "Jadwal operasi tersimpan."); }
                elseif(dk_errno()===1062){ dk_flash("warning", "Jadwal yang sama sudah ada."); }
                else{ dk_flash("danger", "Gagal menyimpan jadwal operasi."); }
            }
        }elseif($aksi==="hapus_booking"){
            $n = dk_exec("delete from booking_operasi where no_rawat=? and kode_paket=? and tanggal=? and jam_mulai=? and kd_dokter=? and status='Menunggu'", "sssss",
                         array($nr, dk_post("kode_paket", 15), dk_post_tgl("tanggal", ""), dk_post_jam("jam_mulai", ""), $kd));
            dk_flash($n ? "success" : "warning", $n ? "Jadwal operasi dihapus." : "Jadwal tidak dapat dihapus: bukan jadwal Anda atau sudah berjalan.");
        }elseif($aksi==="laporan"){
            $tglOp = dk_post("tgl_operasi", 19);
            $op    = dk_row("select tgl_operasi from operasi where no_rawat=? and tgl_operasi=? limit 1", "ss", array($nr, $tglOp));
            $pre   = dk_post("diagnosa_preop", 100);
            $post  = dk_post("diagnosa_postop", 100);
            $jar   = dk_post("jaringan_dieksekusi", 100);
            $lap   = dk_post("laporan_operasi", 20000);
            $pa    = dk_post_enum("permintaan_pa", array("Tidak", "Ya"), "Tidak");
            $impl  = dk_post("nomor_implan", 50);
            $selTg = dk_post_tgl("selesai_tgl", "");
            $selJm = dk_post_jam("selesai_jam", "");
            if($op===null){
                dk_flash("warning", "Data operasi tidak ditemukan pada kunjungan ini.");
            }elseif($lap===""){
                dk_flash("warning", "Isi laporan operasi masih kosong.");
            }elseif($selTg==="" || $selJm===""){
                dk_flash("warning", "Waktu selesai operasi wajib diisi.");
            }elseif($selTg." ".$selJm < $op["tgl_operasi"]){
                dk_flash("warning", "Waktu selesai tidak boleh sebelum waktu mulai operasi.");
            }else{
                $selesai = $selTg." ".$selJm;
                $ada = dk_one("select count(*) from laporan_operasi where no_rawat=? and tanggal=?", "ss", array($nr, $op["tgl_operasi"]), 0);
                if($ada>0){
                    $n = dk_exec("update laporan_operasi set diagnosa_preop=?,diagnosa_postop=?,jaringan_dieksekusi=?,selesaioperasi=?,permintaan_pa=?,nomor_implan=?,laporan_operasi=? where no_rawat=? and tanggal=?", "sssssssss",
                                 array($pre, $post, $jar, $selesai, $pa, $impl, $lap, $nr, $op["tgl_operasi"]));
                }else{
                    $n = dk_exec("insert into laporan_operasi(no_rawat,tanggal,diagnosa_preop,diagnosa_postop,jaringan_dieksekusi,selesaioperasi,permintaan_pa,nomor_implan,laporan_operasi) values(?,?,?,?,?,?,?,?,?)", "sssssssss",
                                 array($nr, $op["tgl_operasi"], $pre, $post, $jar, $selesai, $pa, $impl, $lap));
                }
                dk_flash($n!==false ? "success" : "danger", $n!==false ? "Laporan operasi tersimpan." : "Gagal menyimpan laporan operasi.");
            }
        }elseif($aksi==="hapus_laporan"){
            $n = dk_exec("delete from laporan_operasi where no_rawat=? and tanggal=?", "ss", array($nr, dk_post("tgl_operasi", 19)));
            dk_flash($n ? "success" : "warning", $n ? "Laporan operasi dihapus." : "Laporan tidak ditemukan.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkOperasi", "OPERASI");
    $ruang   = array();
    foreach(dk_rows("select kd_ruang_ok,nm_ruang_ok from ruang_ok order by nm_ruang_ok") as $r){
        $ruang[$r["kd_ruang_ok"]] = $r["nm_ruang_ok"];
    }
    $booking = dk_rows("select booking_operasi.kode_paket,booking_operasi.tanggal,booking_operasi.jam_mulai,booking_operasi.jam_selesai,booking_operasi.status,booking_operasi.kd_dokter,paket_operasi.nm_perawatan,ruang_ok.nm_ruang_ok from booking_operasi left join paket_operasi on booking_operasi.kode_paket=paket_operasi.kode_paket left join ruang_ok on booking_operasi.kd_ruang_ok=ruang_ok.kd_ruang_ok where booking_operasi.no_rawat=? order by booking_operasi.tanggal desc,booking_operasi.jam_mulai desc", "s", array($nr));
    $operasi = dk_rows("select operasi.tgl_operasi,operasi.kode_paket,paket_operasi.nm_perawatan,dokter.nm_dokter as operator,operasi.jenis_anasthesi,laporan_operasi.laporan_operasi,laporan_operasi.diagnosa_preop,laporan_operasi.diagnosa_postop,laporan_operasi.jaringan_dieksekusi,laporan_operasi.selesaioperasi,laporan_operasi.permintaan_pa,laporan_operasi.nomor_implan,(laporan_operasi.no_rawat is not null) as ada_laporan ".
                       "from operasi left join paket_operasi on operasi.kode_paket=paket_operasi.kode_paket left join dokter on operasi.operator1=dokter.kd_dokter ".
                       "left join laporan_operasi on laporan_operasi.no_rawat=operasi.no_rawat and laporan_operasi.tanggal=operasi.tgl_operasi where operasi.no_rawat=? order by operasi.tgl_operasi desc", "s", array($nr));
    $dilihat = array();   // supaya satu waktu operasi hanya muncul sekali walau paketnya banyak
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Jadwalkan Operasi</h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>" onsubmit="return document.getElementById('bk_kode').value!=='' || (alert('Pilih tindakan operasi dari hasil pencarian'), false);">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <input type="hidden" name="kode_paket" id="bk_kode" value="">
        <div class="row clearfix">
            <?=dk_f("text", "bk_cari", "Cari tindakan operasi", "", array("col"=>"col-md-12", "id"=>"bk_cari", "attr"=>"autocomplete='off'"))?>
            <div class="col-md-12"><div class="dk-pilih-list" id="bk_daftar" style="display:none"></div></div>
            <div class="col-md-12"><div class="form-group"><label>Dipilih</label><div id="bk_label" style="min-height:22px;font-weight:600">-</div></div></div>
            <?=dk_f("date", "tanggal", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "min"=>date("Y-m-d")))?>
            <?=dk_f("time", "jam_mulai", "Jam mulai", "08:00:00", array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
            <?=dk_f("time", "jam_selesai", "Jam selesai (perkiraan)", "", array("col"=>"col-md-3 col-sm-6", "step"=>1))?>
            <?=dk_f("select", "kd_ruang_ok", "Ruang operasi", "", array("col"=>"col-md-3 col-sm-6", "opts"=>$ruang))?>
            <?=dk_tombol_simpan("Simpan Jadwal", "booking")?>
        </div>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Jadwal Operasi Pasien Ini</h2></div><div class="body">
    <?=dk_tabel_buka(array("Tanggal", "Tindakan", "Ruang OK", "Status", "Aksi"))?>
    <?php
        foreach($booking as $b){
            $badge = $b["status"]==="Selesai" ? "hijau" : ($b["status"]==="Proses Operasi" ? "biru" : "kuning");
            $aksi  = "";
            if($rw["milik"] && $b["kd_dokter"]===$kd && $b["status"]==="Menunggu"){
                $aksi = dk_form_aksi("hapus_booking", $nr, array("kode_paket"=>$b["kode_paket"], "tanggal"=>$b["tanggal"], "jam_mulai"=>$b["jam_mulai"]), "Hapus", "btn-danger", "Hapus jadwal ini?");
            }
            echo "<tr><td align='center'>".dk_h(dk_tgl_indo($b["tanggal"])." ".dk_jam_tampil($b["jam_mulai"]))."</td><td>".dk_h($b["nm_perawatan"])."</td><td align='center'>".dk_h($b["nm_ruang_ok"])."</td>".
                 "<td align='center'><span class='dk-badge ".$badge."'>".dk_h($b["status"])."</span></td><td align='center'>".$aksi."</td></tr>";
        }
        if(count($booking)===0){ echo dk_kosong(5, "Belum ada jadwal operasi"); }
    ?>
    <?=dk_tabel_tutup()?>
</div></div>

<div class="card"><div class="header"><h2>Laporan Operasi</h2></div><div class="body">
<?php
    $templat = dk_rows("select no_template,nama_operasi from template_laporan_operasi order by nama_operasi limit 200");
    $no = 0;
    foreach($operasi as $o){
        if(isset($dilihat[$o["tgl_operasi"]])){ continue; }
        $dilihat[$o["tgl_operasi"]] = true;
        $no++;
        $id  = "lp".$no;
        $sel = $o["selesaioperasi"]!==null ? $o["selesaioperasi"] : $o["tgl_operasi"];
        echo "<div class='dk-hasil-box'><b>".dk_h(dk_tgl_indo(substr($o["tgl_operasi"], 0, 10))." ".dk_jam_tampil(substr($o["tgl_operasi"], 11)))."</b> &nbsp; ".dk_h($o["nm_perawatan"])." &nbsp; <small>Operator: ".dk_h($o["operator"])." | Anestesi: ".dk_h($o["jenis_anasthesi"])."</small> &nbsp; ".
             ($o["ada_laporan"] ? "<span class='dk-badge hijau'>Laporan ada</span>" : "<span class='dk-badge kuning'>Laporan belum ada</span>");
        if($rw["milik"]){
            echo " &nbsp; <button type='button' class='btn btn-xs btn-primary waves-effect' onclick=\"var e=document.getElementById('".$id."');e.style.display=(e.style.display==='none'?'block':'none');\">".($o["ada_laporan"] ? "Lihat / Ubah" : "Tulis Laporan")."</button>";
        }
        echo "<div id='".$id."' style='display:".($rw["milik"] ? "none" : "block").";margin-top:10px'>";
        if($rw["milik"]){
?>
        <form method="POST" action="<?=dk_h($kembali)?>">
            <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
            <input type="hidden" name="tgl_operasi" value="<?=dk_h($o["tgl_operasi"])?>">
            <div class="row clearfix">
                <div class="col-md-12"><div class="form-group"><label>Template laporan</label>
                    <select class="form-control ms dk-tpl" data-t="<?=$id?>"><option value="">- pilih template (mengisi kolom di bawah) -</option>
                    <?php foreach($templat as $t){ echo "<option value='".dk_h($t["no_template"])."'>".dk_h($t["nama_operasi"])."</option>"; } ?></select></div></div>
                <?=dk_f("text", "diagnosa_preop", "Diagnosa pre-operasi", (string)$o["diagnosa_preop"], array("col"=>"col-md-6", "max"=>100, "id"=>$id."_pre"))?>
                <?=dk_f("text", "diagnosa_postop", "Diagnosa post-operasi", (string)$o["diagnosa_postop"], array("col"=>"col-md-6", "max"=>100, "id"=>$id."_post"))?>
                <?=dk_f("text", "jaringan_dieksekusi", "Jaringan yang dieksisi", (string)$o["jaringan_dieksekusi"], array("col"=>"col-md-6", "max"=>100, "id"=>$id."_jar"))?>
                <?=dk_f("select", "permintaan_pa", "Dikirim ke PA", $o["permintaan_pa"]!==null ? $o["permintaan_pa"] : "Tidak", array("col"=>"col-md-3 col-sm-6", "opts"=>array("Tidak"=>"Tidak", "Ya"=>"Ya"), "id"=>$id."_pa"))?>
                <?=dk_f("text", "nomor_implan", "Nomor implan", (string)$o["nomor_implan"], array("col"=>"col-md-3 col-sm-6", "max"=>50))?>
                <?=dk_f("date", "selesai_tgl", "Selesai tanggal", substr($sel, 0, 10), array("col"=>"col-md-3 col-sm-6", "req"=>true, "id"=>$id."_st"))?>
                <?=dk_f("time", "selesai_jam", "Selesai jam", substr($sel, 11, 8), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1, "id"=>$id."_sj"))?>
                <?=dk_f("textarea", "laporan_operasi", "Laporan operasi", (string)$o["laporan_operasi"], array("col"=>"col-md-12", "max"=>20000, "rows"=>8, "req"=>true, "attr"=>"data-stt='1'", "id"=>$id."_lap"))?>
                <?=dk_tombol_simpan("Simpan Laporan", "laporan")?>
            </div>
        </form>
        <?php if($o["ada_laporan"]){ echo dk_form_aksi("hapus_laporan", $nr, array("tgl_operasi"=>$o["tgl_operasi"]), "Hapus Laporan", "btn-danger", "Hapus laporan operasi ini?"); } ?>
<?php
        }else{
            echo $o["ada_laporan"] ? "<div style='white-space:pre-wrap'>".dk_h($o["laporan_operasi"])."</div>" : "<i>Belum ada laporan operasi</i>";
        }
        echo "</div></div>";
    }
    if($no===0){ echo "<center>Belum ada data operasi (operasi dicatat oleh petugas kamar operasi) untuk kunjungan ini</center>"; }
?>
</div></div>
</div></div>
<?php if($rw["milik"]){ ?>
<script>
window.addEventListener("load", function(){
    dkPasang("bk_cari", "paket_op", "bk_daftar", function(it){
        document.getElementById("bk_kode").value = it.id;
        document.getElementById("bk_label").textContent = it.text;
    });
    Array.prototype.forEach.call(document.querySelectorAll(".dk-tpl"), function(s){
        s.addEventListener("change", function(){
            if(!s.value){ return; }
            var id = s.getAttribute("data-t");
            window.dkAjax("tpl_lapop", {kd: s.value}, function(r){
                if(!r || !r.length){ return; }
                var t = r[0];
                document.getElementById(id+"_pre").value  = t.diagnosa_preop || "";
                document.getElementById(id+"_post").value = t.diagnosa_postop || "";
                document.getElementById(id+"_jar").value  = t.jaringan_dieksisi || "";
                document.getElementById(id+"_pa").value   = t.permintaan_pa || "Tidak";
                document.getElementById(id+"_lap").value  = t.laporan_operasi || "";
            });
        });
    });
});
</script>
<?php } ?>
