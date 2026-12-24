<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $kd = dk_kd();

    /* ------------------------------------------------ tanpa pasien: daftar permintaan lab dokter */
    if(!dk_ada_no_rawat()){
        $t1 = dk_tgl_get("tgl1", date("Y-m-d", strtotime("-7 days")));
        $t2 = dk_tgl_get("tgl2", date("Y-m-d"));
        $dt = dk_rows("select permintaan_lab.noorder,permintaan_lab.tgl_permintaan,permintaan_lab.jam_permintaan,permintaan_lab.no_rawat,permintaan_lab.status,permintaan_lab.tgl_sampel,permintaan_lab.tgl_hasil,pasien.nm_pasien,pasien.no_rkm_medis ".
                      "from permintaan_lab inner join reg_periksa on permintaan_lab.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                      "where permintaan_lab.dokter_perujuk=? and permintaan_lab.tgl_permintaan between ? and ? order by permintaan_lab.tgl_permintaan desc,permintaan_lab.jam_permintaan desc limit 300", "sss", array($kd, $t1, $t2));
        echo "<div class='block-header'><h2><center>PERMINTAAN LABORATORIUM</center></h2></div>";
        dk_flash_tampil();
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
    <div class="card"><div class="header"><h2>Permintaan yang Anda buat</h2></div><div class="body">
        <form method="GET" action="index.php" style="margin-bottom:12px">
            <input type="hidden" name="act" value="DkLab">
            <div class="row clearfix">
                <?=dk_f("date", "tgl1", "Dari tanggal", $t1, array("col"=>"col-md-3 col-sm-6"))?>
                <?=dk_f("date", "tgl2", "Sampai tanggal", $t2, array("col"=>"col-md-3 col-sm-6"))?>
                <div class="col-md-3"><label>&nbsp;</label><br><button type="submit" class="btn btn-primary waves-effect">Tampilkan</button>
                    <a class="btn btn-default waves-effect" href="index.php?act=Kunjungan">Pilih pasien</a></div>
            </div>
        </form>
        <?=dk_tabel_buka(array("No.Order", "Tanggal", "Pasien", "Status", "Aksi"))?>
        <?php
            foreach($dt as $r){
                if(!dk_nol_tgl($r["tgl_hasil"])){ $st = "<span class='dk-badge hijau'>Hasil keluar</span>"; }
                elseif(!dk_nol_tgl($r["tgl_sampel"])){ $st = "<span class='dk-badge biru'>Sampel diambil</span>"; }
                else{ $st = "<span class='dk-badge kuning'>Menunggu sampel</span>"; }
                echo "<tr><td align='center'>".dk_h($r["noorder"])."</td><td align='center'>".dk_h(dk_tgl_indo($r["tgl_permintaan"])." ".dk_jam_tampil($r["jam_permintaan"]))."</td>".
                     "<td>".dk_h($r["nm_pasien"])."<br><small>".dk_h($r["no_rkm_medis"])." | ".dk_h($r["no_rawat"])."</small></td><td align='center'>".$st."</td>".
                     "<td align='center'><a class='btn btn-xs btn-primary waves-effect' href='".dk_h(dk_url("DkLab", array("no_rawat"=>$r["no_rawat"])))."'>Buka</a></td></tr>";
            }
            if(count($dt)===0){ echo dk_kosong(5, "Tidak ada permintaan pada rentang tanggal ini"); }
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
    $kembali = dk_url("DkLab", array("no_rawat"=>$nr));
    $statusR = dk_status_kecil($rw);

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="simpan"){
            $tgl   = dk_post_tgl("tgl_permintaan", date("Y-m-d"));
            $jam   = dk_post_jam("jam_permintaan", date("H:i:s"));
            $info  = dk_post("informasi_tambahan", 60);
            $diag  = dk_post("diagnosa_klinis", 80);
            $lab   = dk_post_arr("lab");        // lab[KODE][tpl][] = id_template
            $pesan = "";
            $paket = array();
            foreach($lab as $kode => $x){
                $kode = (string)$kode;
                if(dk_one("select count(*) from jns_perawatan_lab where kd_jenis_prw=? and status='1' and kategori='PK'", "s", array($kode), 0)<1){
                    $pesan = "Pemeriksaan ".$kode." tidak ditemukan atau tidak aktif.";
                    break;
                }
                $semua = array();
                foreach(dk_rows("select id_template from template_laboratorium where kd_jenis_prw=?", "s", array($kode)) as $t){
                    $semua[(string)$t["id_template"]] = true;
                }
                $pilih = array();
                if(isset($x["tpl"]) && is_array($x["tpl"])){
                    foreach($x["tpl"] as $idt){
                        if(isset($semua[(string)$idt])){
                            $pilih[(string)$idt] = true;
                        }
                    }
                }
                if(count($semua)>0 && count($pilih)===0){
                    $pesan = "Pilih minimal satu item pemeriksaan untuk ".$kode.".";
                    break;
                }
                $paket[$kode] = array_keys($pilih);
            }
            if($pesan==="" && count($paket)===0){
                $pesan = "Belum ada pemeriksaan yang dipilih.";
            }
            if($pesan!==""){
                dk_flash("warning", $pesan);
            }else{
                $noorder = "";
                $ok = false;
                for($coba=0; $coba<5 && !$ok; $coba++){
                    dk_begin();
                    $noorder = dk_nomor("permintaan_lab", "noorder", "PK".str_replace("-", "", $tgl), 4, "permintaan_lab.tgl_permintaan=?", "s", array($tgl));
                    $n = dk_exec("insert into permintaan_lab(noorder,no_rawat,tgl_permintaan,jam_permintaan,tgl_sampel,jam_sampel,tgl_hasil,jam_hasil,dokter_perujuk,status,informasi_tambahan,diagnosa_klinis) values(?,?,?,?,?,?,?,?,?,?,?,?)", "ssssssssssss",
                                 array($noorder, $nr, $tgl, $jam, "0000-00-00", "00:00:00", "0000-00-00", "00:00:00", $kd, $statusR, $info, $diag));
                    if($n===false){
                        $dup = (dk_errno()===1062);
                        dk_rollback();
                        if($dup){ continue; }
                        break;
                    }
                    $sukses = true;
                    foreach($paket as $kode => $tpls){
                        if(dk_exec("insert into permintaan_pemeriksaan_lab(noorder,kd_jenis_prw,stts_bayar) values(?,?,'Belum')", "ss", array($noorder, $kode))===false){ $sukses = false; break; }
                        foreach($tpls as $idt){
                            if(dk_exec("insert into permintaan_detail_permintaan_lab(noorder,kd_jenis_prw,id_template,stts_bayar) values(?,?,?,'Belum')", "ssi", array($noorder, $kode, (int)$idt))===false){ $sukses = false; break 2; }
                        }
                    }
                    if($sukses){ dk_commit(); $ok = true; }else{ dk_rollback(); break; }
                }
                dk_flash($ok ? "success" : "danger", $ok ? "Permintaan lab ".$noorder." tersimpan." : "Gagal menyimpan permintaan lab, tidak ada data yang tersimpan.");
            }
        }elseif($aksi==="batal"){
            $noorder = dk_post("noorder", 15);
            dk_begin();
            $ada = dk_one("select count(*) from permintaan_lab where noorder=? and no_rawat=? and dokter_perujuk=? and tgl_sampel='0000-00-00'", "sss", array($noorder, $nr, $kd), 0);
            if($ada>0){
                $g = dk_exec("delete from permintaan_detail_permintaan_lab where noorder=?", "s", array($noorder))!==false
                  && dk_exec("delete from permintaan_pemeriksaan_lab where noorder=?", "s", array($noorder))!==false
                  && dk_exec("delete from permintaan_lab where noorder=? and dokter_perujuk=? and tgl_sampel='0000-00-00'", "ss", array($noorder, $kd))!==false;
                if($g){ dk_commit(); dk_flash("success", "Permintaan lab dibatalkan."); }
                else{ dk_rollback(); dk_flash("danger", "Gagal membatalkan permintaan."); }
            }else{
                dk_rollback();
                dk_flash("warning", "Permintaan tidak dapat dibatalkan: bukan permintaan Anda atau sampel sudah diambil.");
            }
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkLab", "PERMINTAAN LABORATORIUM");
    $order = dk_rows("select permintaan_lab.noorder,permintaan_lab.tgl_permintaan,permintaan_lab.jam_permintaan,permintaan_lab.tgl_sampel,permintaan_lab.tgl_hasil,permintaan_lab.dokter_perujuk,permintaan_lab.informasi_tambahan,permintaan_lab.diagnosa_klinis,dokter.nm_dokter from permintaan_lab left join dokter on permintaan_lab.dokter_perujuk=dokter.kd_dokter where permintaan_lab.no_rawat=? order by permintaan_lab.tgl_permintaan desc,permintaan_lab.jam_permintaan desc", "s", array($nr));
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Permintaan Lab Baru <small>(<?=dk_h($statusR)?>)</small></h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>" id="formLab">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <div class="row clearfix">
            <?=dk_f("date", "tgl_permintaan", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true))?>
            <?=dk_f("time", "jam_permintaan", "Jam", date("H:i:s"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
            <?=dk_f("text", "diagnosa_klinis", "Diagnosa klinis", "", array("col"=>"col-md-6", "max"=>80, "attr"=>"data-stt='1'"))?>
            <?=dk_f("text", "informasi_tambahan", "Informasi tambahan", "", array("col"=>"col-md-12", "max"=>60))?>
        </div>
        <h5>Pemeriksaan</h5>
        <div class="form-group"><input type="text" class="form-control" id="lab_cari" placeholder="Cari nama / kode pemeriksaan lab (min. 2 huruf)" autocomplete="off">
            <div class="dk-pilih-list" id="lab_daftar" style="display:none"></div></div>
        <div id="lab_terpilih"></div>
        <div class="row clearfix" style="margin-top:12px"><?=dk_tombol_simpan("Kirim Permintaan Lab")?></div>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Permintaan pada kunjungan ini</h2></div><div class="body">
<?php
    foreach($order as $o){
        if(!dk_nol_tgl($o["tgl_hasil"])){ $st = "<span class='dk-badge hijau'>Hasil keluar</span>"; }
        elseif(!dk_nol_tgl($o["tgl_sampel"])){ $st = "<span class='dk-badge biru'>Sampel diambil</span>"; }
        else{ $st = "<span class='dk-badge kuning'>Menunggu sampel</span>"; }
        echo "<div class='dk-hasil-box'><b>".dk_h($o["noorder"])."</b> &nbsp; ".dk_h(dk_tgl_indo($o["tgl_permintaan"])." ".dk_jam_tampil($o["jam_permintaan"]))." &nbsp; ".$st." &nbsp; <small>".dk_h($o["nm_dokter"])."</small>";
        if($rw["milik"] && $o["dokter_perujuk"]===$kd && dk_nol_tgl($o["tgl_sampel"])){
            echo " &nbsp; ".dk_form_aksi("batal", $nr, array("noorder"=>$o["noorder"]), "Batalkan", "btn-danger", "Batalkan permintaan ini?");
        }
        if($o["diagnosa_klinis"]!=="" || $o["informasi_tambahan"]!==""){
            echo "<br><small>Diagnosa klinis: ".dk_h($o["diagnosa_klinis"])." | Info: ".dk_h($o["informasi_tambahan"])."</small>";
        }
        echo "<ul style='margin:8px 0 0 0'>";
        foreach(dk_rows("select permintaan_pemeriksaan_lab.kd_jenis_prw,jns_perawatan_lab.nm_perawatan from permintaan_pemeriksaan_lab inner join jns_perawatan_lab on permintaan_pemeriksaan_lab.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw where permintaan_pemeriksaan_lab.noorder=?", "s", array($o["noorder"])) as $p){
            $item = array();
            foreach(dk_rows("select template_laboratorium.Pemeriksaan from permintaan_detail_permintaan_lab inner join template_laboratorium on permintaan_detail_permintaan_lab.id_template=template_laboratorium.id_template where permintaan_detail_permintaan_lab.noorder=? and permintaan_detail_permintaan_lab.kd_jenis_prw=? order by template_laboratorium.urut", "ss", array($o["noorder"], $p["kd_jenis_prw"])) as $t){
                $item[] = dk_h($t["Pemeriksaan"]);
            }
            echo "<li>".dk_h($p["nm_perawatan"]).(count($item)>0 ? " <small>(".implode(", ", $item).")</small>" : "")."</li>";
        }
        echo "</ul></div>";
    }
    if(count($order)===0){ echo "<center>Belum ada permintaan laboratorium pada kunjungan ini</center>"; }
?>
<small>Hasil pemeriksaan yang sudah keluar dapat dilihat pada tab Lab di Ringkasan Pasien.</small>
</div></div>
</div></div>
<?php if($rw["milik"]){ ?>
<script>
window.addEventListener("load", function(){
    var dipilih = {};
    var wadah = document.getElementById("lab_terpilih");
    function esc(t){ return window.dkEsc ? window.dkEsc(t) : String(t).replace(/[&<>"']/g, function(c){ return {"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]; }); }
    function tambah(it){
        if(dipilih[it.id]){ return; }
        dipilih[it.id] = true;
        var w = document.createElement("div");
        w.className = "dk-hasil-box";
        w.innerHTML = "<b>"+esc(it.text)+"</b> <button type='button' class='btn btn-xs btn-danger waves-effect' style='margin-left:8px'>Hapus</button><div class='tpl' style='margin-top:6px'><i>Memuat item pemeriksaan...</i></div>";
        wadah.appendChild(w);
        w.querySelector("button").addEventListener("click", function(){ delete dipilih[it.id]; w.parentNode.removeChild(w); });
        window.dkAjax("lab_tpl", {kd: it.id}, function(items){
            var h = "";
            // penanda agar pemeriksaan tetap terkirim walau tanpa item template
            h += "<input type='hidden' name='lab["+esc(it.id)+"][ada]' value='1'>";
            if(!items.length){ h += "<small>Tidak ada rincian item.</small>"; }
            items.forEach(function(t){
                h += "<div class='checkbox' style='margin:2px 0'><label><input type='checkbox' checked name='lab["+esc(it.id)+"][tpl][]' value='"+esc(t.id)+"'> "+esc(t.text)+"</label></div>";
            });
            w.querySelector(".tpl").innerHTML = h;
        });
    }
    dkPasang("lab_cari", "lab", "lab_daftar", tambah);
});
</script>
<?php } ?>
