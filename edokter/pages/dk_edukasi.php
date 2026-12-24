<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $rw = dk_pasien_halaman();
    if($rw===null){
        return;
    }
    $kd      = dk_kd();
    $nr      = $rw["no_rawat"];
    $kembali = dk_url("DkEdukasi", array("no_rawat"=>$nr));
    $T       = "pelaksanaan_informasi_edukasi";

    // pilihan enum dibaca dari skema (jumlah metode berbeda antar versi database)
    $metode  = dk_enum_nilai($T, "metode_edukasi");
    $verif   = dk_enum_nilai($T, "hasil_verifikasi");
    $status  = dk_enum_nilai($T, "status");
    $kepada  = dk_enum_nilai($T, "diberikan_pada");
    if(count($metode)===0){ $metode = array("Ceramah", "Diskusi", "Demonstrasi"); }
    if(count($verif)===0){ $verif = array("Sudah Mengerti", "Re-Edukasi", "Re-Demonstrasi"); }
    if(count($status)===0){ $status = array("Awal", "Ulang"); }
    if(count($kepada)===0){ $kepada = array("Pasien", "Keluarga", "Lain-lain"); }

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif(!$rw["milik"]){
            dk_flash("warning", "Kunjungan ini milik dokter lain.");
        }elseif($aksi==="simpan"){
            $tgl   = dk_post_tgl("tgl", "");
            $jam   = dk_post_jam("jam", "");
            $materi = dk_post("materi_edukasi", 1000);
            $lama  = dk_post("lama_edukasi", 10);
            if($tgl==="" || $jam===""){
                dk_flash("warning", "Tanggal dan jam edukasi wajib diisi.");
            }elseif($materi===""){
                dk_flash("warning", "Materi edukasi wajib diisi.");
            }else{
                $n = dk_exec("insert into ".$T."(no_rawat,tanggal,nik,materi_edukasi,keterangan,diberikan_pada,keterangan_diberikan_pada,lama_edukasi,metode_edukasi,hasil_verifikasi,status) values(?,?,?,?,?,?,?,?,?,?,?)", "sssssssssss",
                             array($nr, $tgl." ".$jam, $kd, $materi, dk_post("keterangan", 50), dk_post_enum("diberikan_pada", $kepada, $kepada[0]), dk_post("keterangan_diberikan_pada", 40), $lama,
                                   dk_post_enum("metode_edukasi", $metode, $metode[0]), dk_post_enum("hasil_verifikasi", $verif, $verif[0]), dk_post_enum("status", $status, $status[0])));
                if($n!==false){ dk_flash("success", "Edukasi tersimpan."); }
                elseif(dk_errno()===1062){ dk_flash("warning", "Edukasi pada tanggal dan jam yang sama sudah ada."); }
                else{ dk_flash("danger", "Gagal menyimpan edukasi."); }
            }
        }elseif($aksi==="hapus"){
            $n = dk_exec("delete from ".$T." where no_rawat=? and tanggal=? and nik=?", "sss", array($nr, dk_post("tanggal", 19), $kd));
            dk_flash($n ? "success" : "warning", $n ? "Edukasi dihapus." : "Edukasi tidak ditemukan atau bukan catatan Anda.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkEdukasi", "PELAKSANAAN INFORMASI DAN EDUKASI");
    $templat = dk_rows("select no_template,materi_edukasi,lama_edukasi,metode_edukasi from template_pelaksanaan_informasi_edukasi order by materi_edukasi limit 300");
    $data    = dk_rows("select pelaksanaan_informasi_edukasi.*,pegawai.nama as pemberi from pelaksanaan_informasi_edukasi left join pegawai on pelaksanaan_informasi_edukasi.nik=pegawai.nik where pelaksanaan_informasi_edukasi.no_rawat=? order by pelaksanaan_informasi_edukasi.tanggal desc", "s", array($nr));
    $opt = function($daftar){ $o = array(); foreach($daftar as $v){ $o[$v] = $v; } return $o; };
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Edukasi Baru</h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <div class="row clearfix">
            <?php if(count($templat)>0){ ?>
            <div class="col-md-12"><div class="form-group"><label for="edu_tpl">Template materi</label>
                <select class="form-control ms" id="edu_tpl"><option value="">- pilih template (mengisi materi, lama dan metode) -</option>
                <?php foreach($templat as $t){ echo "<option value='".dk_h($t["no_template"])."' data-materi='".dk_h($t["materi_edukasi"])."' data-lama='".dk_h($t["lama_edukasi"])."' data-metode='".dk_h($t["metode_edukasi"])."'>".dk_h(mb_substr((string)$t["materi_edukasi"], 0, 80, "UTF-8"))."</option>"; } ?></select></div></div>
            <?php } ?>
            <?=dk_f("date", "tgl", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true))?>
            <?=dk_f("time", "jam", "Jam", date("H:i:s"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
            <?=dk_f("select", "status", "Status edukasi", $status[0], array("col"=>"col-md-3 col-sm-6", "opts"=>$opt($status)))?>
            <?=dk_f("text", "lama_edukasi", "Lama (menit)", "", array("col"=>"col-md-3 col-sm-6", "max"=>10, "id"=>"edu_lama"))?>
            <?=dk_f("textarea", "materi_edukasi", "Materi edukasi", "", array("col"=>"col-md-12", "max"=>1000, "rows"=>4, "req"=>true, "attr"=>"data-stt='1'", "id"=>"edu_materi"))?>
            <?=dk_f("text", "keterangan", "Keterangan", "", array("col"=>"col-md-6", "max"=>50))?>
            <?=dk_f("select", "metode_edukasi", "Metode", $metode[0], array("col"=>"col-md-3 col-sm-6", "opts"=>$opt($metode), "id"=>"edu_metode"))?>
            <?=dk_f("select", "hasil_verifikasi", "Hasil verifikasi", $verif[0], array("col"=>"col-md-3 col-sm-6", "opts"=>$opt($verif)))?>
            <?=dk_f("select", "diberikan_pada", "Diberikan kepada", $kepada[0], array("col"=>"col-md-6 col-sm-6", "opts"=>$opt($kepada)))?>
            <?=dk_f("text", "keterangan_diberikan_pada", "Keterangan penerima", "", array("col"=>"col-md-6 col-sm-6", "max"=>40, "ph"=>"mis. nama keluarga"))?>
            <?=dk_tombol_simpan("Simpan Edukasi")?>
        </div>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Riwayat Edukasi Kunjungan Ini</h2></div><div class="body">
    <?=dk_tabel_buka(array("Tanggal", "Materi", "Diberikan kepada", "Metode", "Verifikasi", "Pemberi", "Aksi"))?>
    <?php
        foreach($data as $r){
            $aksi = ($rw["milik"] && $r["nik"]===$kd) ? dk_form_aksi("hapus", $nr, array("tanggal"=>$r["tanggal"]), "Hapus", "btn-danger", "Hapus edukasi ini?") : "";
            echo "<tr><td align='center'>".dk_h(dk_tgl_indo(substr($r["tanggal"], 0, 10))." ".dk_jam_tampil(substr($r["tanggal"], 11)))."<br><small>".dk_h($r["status"])." | ".dk_h($r["lama_edukasi"])." mnt</small></td>".
                 "<td>".nl2br(dk_h($r["materi_edukasi"])).($r["keterangan"]!=="" && $r["keterangan"]!==null ? "<br><small>".dk_h($r["keterangan"])."</small>" : "")."</td>".
                 "<td>".dk_h($r["diberikan_pada"]).($r["keterangan_diberikan_pada"]!=="" ? "<br><small>".dk_h($r["keterangan_diberikan_pada"])."</small>" : "")."</td>".
                 "<td align='center'>".dk_h($r["metode_edukasi"])."</td><td align='center'>".dk_h($r["hasil_verifikasi"])."</td><td>".dk_h($r["pemberi"])."</td><td align='center'>".$aksi."</td></tr>";
        }
        if(count($data)===0){ echo dk_kosong(7, "Belum ada edukasi pada kunjungan ini"); }
    ?>
    <?=dk_tabel_tutup()?>
</div></div>
</div></div>
<script>
window.addEventListener("load", function(){
    var s = document.getElementById("edu_tpl");
    if(!s){ return; }
    s.addEventListener("change", function(){
        var o = s.options[s.selectedIndex];
        if(!o || !o.value){ return; }
        document.getElementById("edu_materi").value = o.getAttribute("data-materi") || "";
        document.getElementById("edu_lama").value   = o.getAttribute("data-lama") || "";
        var m = document.getElementById("edu_metode"), v = o.getAttribute("data-metode") || "";
        for(var i = 0; i < m.options.length; i++){ if(m.options[i].value === v){ m.selectedIndex = i; } }
    });
});
</script>
