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
    $ranap   = ($rw["status_lanjut"]==="Ranap");
    $tbl     = $ranap ? "resume_pasien_ranap" : "resume_pasien";
    $kembali = dk_url("DkResume", array("no_rawat"=>$nr));

    // kolom teks bebas: kolom => [label, panjang maksimum, jumlah baris]
    if($ranap){
        $teks = array(
            "diagnosa_awal"=>array("Diagnosa awal masuk", 100, 1), "alasan"=>array("Alasan dirawat", 100, 1),
            "keluhan_utama"=>array("Keluhan utama / riwayat penyakit", 4000, 3), "pemeriksaan_fisik"=>array("Pemeriksaan fisik", 4000, 3),
            "jalannya_penyakit"=>array("Jalannya penyakit selama perawatan", 4000, 4), "pemeriksaan_penunjang"=>array("Pemeriksaan penunjang", 4000, 3),
            "hasil_laborat"=>array("Hasil laboratorium yang penting", 4000, 3), "tindakan_dan_operasi"=>array("Tindakan dan operasi", 4000, 3),
            "obat_di_rs"=>array("Obat selama di rumah sakit", 4000, 3), "alergi"=>array("Alergi", 100, 1),
            "diet"=>array("Diet selama perawatan", 4000, 2), "lab_belum"=>array("Hasil lab yang belum selesai", 4000, 2),
            "edukasi"=>array("Instruksi / edukasi (follow up)", 4000, 3), "obat_pulang"=>array("Obat pulang", 4000, 3)
        );
    }else{
        $teks = array(
            "keluhan_utama"=>array("Keluhan utama / riwayat penyakit", 4000, 3), "jalannya_penyakit"=>array("Jalannya penyakit / pemeriksaan", 4000, 4),
            "pemeriksaan_penunjang"=>array("Pemeriksaan penunjang", 4000, 3), "hasil_laborat"=>array("Hasil laboratorium yang penting", 4000, 3),
            "obat_pulang"=>array("Obat pulang", 4000, 3)
        );
    }
    $slotDx = array(
        array("kd_diagnosa_utama", "diagnosa_utama", "Diagnosa utama"), array("kd_diagnosa_sekunder", "diagnosa_sekunder", "Diagnosa sekunder 1"),
        array("kd_diagnosa_sekunder2", "diagnosa_sekunder2", "Diagnosa sekunder 2"), array("kd_diagnosa_sekunder3", "diagnosa_sekunder3", "Diagnosa sekunder 3"),
        array("kd_diagnosa_sekunder4", "diagnosa_sekunder4", "Diagnosa sekunder 4")
    );
    $slotPr = array(
        array("kd_prosedur_utama", "prosedur_utama", "Prosedur utama"), array("kd_prosedur_sekunder", "prosedur_sekunder", "Prosedur sekunder 1"),
        array("kd_prosedur_sekunder2", "prosedur_sekunder2", "Prosedur sekunder 2"), array("kd_prosedur_sekunder3", "prosedur_sekunder3", "Prosedur sekunder 3")
    );
    $enum = array();
    if($ranap){
        foreach(array("cara_keluar", "keadaan", "dilanjutkan") as $c){
            $enum[$c] = dk_enum_nilai($tbl, $c);
        }
    }else{
        $enum["kondisi_pulang"] = dk_enum_nilai($tbl, "kondisi_pulang");
    }
    $ket = $ranap ? array("cara_keluar"=>"ket_keluar", "keadaan"=>"ket_keadaan", "dilanjutkan"=>"ket_dilanjutkan") : array();

    $ada     = dk_row("select * from ".$tbl." where no_rawat=?", "s", array($nr));
    $milikku = ($ada===null || $ada["kd_dokter"]===$kd);

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="simpan"){
            if(!$milikku){
                dk_flash("warning", "Resume ini ditulis dokter lain, tidak dapat diubah.");
            }else{
                $nilai = array();
                $pesan = "";
                foreach($teks as $col => $t){
                    $nilai[$col] = dk_post($col, $t[1]);
                }
                foreach($enum as $col => $daftar){
                    $nilai[$col] = dk_post_enum($col, $daftar, $daftar[0]);
                }
                foreach($ket as $col => $kcol){
                    $nilai[$kcol] = dk_post($kcol, 50);
                }
                foreach($slotDx as $s){
                    $kode = dk_post($s[0], 10);
                    $nilai[$s[0]] = ""; $nilai[$s[1]] = "";
                    if($kode!==""){
                        $r = dk_row("select kd_penyakit,nm_penyakit from penyakit where kd_penyakit=?", "s", array($kode));
                        if($r===null){ $pesan = "Kode diagnosa ".$kode." tidak ditemukan."; break; }
                        $nilai[$s[0]] = $r["kd_penyakit"];
                        $nilai[$s[1]] = mb_substr($r["nm_penyakit"], 0, 80, "UTF-8");
                    }
                }
                if($pesan===""){
                    foreach($slotPr as $s){
                        $kode = dk_post($s[0], 8);
                        $nilai[$s[0]] = ""; $nilai[$s[1]] = "";
                        if($kode!==""){
                            $r = dk_row("select kode,deskripsi_panjang from icd9 where kode=?", "s", array($kode));
                            if($r===null){ $pesan = "Kode prosedur ".$kode." tidak ditemukan."; break; }
                            $nilai[$s[0]] = $r["kode"];
                            $nilai[$s[1]] = mb_substr($r["deskripsi_panjang"], 0, 80, "UTF-8");
                        }
                    }
                }
                $kontrol = null;
                if($pesan==="" && $ranap){
                    $kt = dk_post("kontrol_tgl", 10);
                    if($kt!==""){
                        if(!dk_tgl_ok($kt)){ $pesan = "Tanggal kontrol tidak valid."; }
                        else{ $kontrol = $kt." ".dk_post_jam("kontrol_jam", "08:00:00"); }
                    }
                }
                if($pesan===""){
                    if($nilai[$slotDx[0][0]]===""){ $pesan = "Diagnosa utama wajib diisi."; }
                }
                if($pesan!==""){
                    dk_flash("warning", $pesan);
                }else{
                    $kolom = array_keys($nilai);
                    $param = array_values($nilai);
                    $tipe  = str_repeat("s", count($param));
                    if($ranap){
                        $kolom[] = "kontrol"; $param[] = $kontrol; $tipe .= "s";
                    }
                    if($ada===null){
                        $n = dk_exec("insert into ".$tbl."(no_rawat,kd_dokter,".implode(",", $kolom).") values(?,?,".implode(",", array_fill(0, count($kolom), "?")).")", "ss".$tipe, array_merge(array($nr, $kd), $param));
                    }else{
                        $n = dk_exec("update ".$tbl." set ".implode("=?,", $kolom)."=? where no_rawat=? and kd_dokter=?", $tipe."ss", array_merge($param, array($nr, $kd)));
                    }
                    dk_flash($n!==false ? "success" : "danger", $n!==false ? "Resume medis tersimpan." : "Gagal menyimpan resume medis.");
                }
            }
        }elseif($aksi==="hapus"){
            $n = dk_exec("delete from ".$tbl." where no_rawat=? and kd_dokter=?", "ss", array($nr, $kd));
            dk_flash($n ? "success" : "warning", $n ? "Resume dihapus." : "Resume tidak ditemukan atau bukan tulisan Anda.");
        }
        dk_go($kembali);
        return;
    }

    // nilai awal: dari resume yang ada, atau disusun dari SOAP, diagnosa dan prosedur kunjungan ini
    $isi = array();
    if($ada!==null){
        $isi = $ada;
    }else{
        $stbl = $ranap ? "pemeriksaan_ranap" : "pemeriksaan_ralan";
        $sp   = dk_row("select keluhan,pemeriksaan,penilaian,alergi from ".$stbl." where no_rawat=? order by tgl_perawatan desc,jam_rawat desc limit 1", "s", array($nr));
        $sp1  = dk_row("select keluhan from ".$stbl." where no_rawat=? and keluhan<>'' order by tgl_perawatan,jam_rawat limit 1", "s", array($nr));
        $isi["keluhan_utama"]     = $sp1!==null ? $sp1["keluhan"] : "";
        $isi["jalannya_penyakit"] = $sp!==null ? trim($sp["pemeriksaan"]."\n".$sp["penilaian"]) : "";
        $isi["alergi"]            = $sp!==null ? $sp["alergi"] : "";
        $i = 0;
        foreach(dk_rows("select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? order by diagnosa_pasien.prioritas limit 5", "s", array($nr)) as $d){
            $isi[$slotDx[$i][0]] = $d["kd_penyakit"]; $isi[$slotDx[$i][1]] = $d["nm_penyakit"]; $i++;
        }
        $i = 0;
        foreach(dk_rows("select prosedur_pasien.kode,icd9.deskripsi_panjang from prosedur_pasien inner join icd9 on prosedur_pasien.kode=icd9.kode where prosedur_pasien.no_rawat=? order by prosedur_pasien.prioritas limit 4", "s", array($nr)) as $d){
            $isi[$slotPr[$i][0]] = $d["kode"]; $isi[$slotPr[$i][1]] = $d["deskripsi_panjang"]; $i++;
        }
    }
    function dk_v($isi, $col){ return isset($isi[$col]) && $isi[$col]!==null ? (string)$isi[$col] : ""; }

    dk_banner($rw, "DkResume", $ranap ? "RESUME MEDIS PASIEN RAWAT INAP" : "RESUME MEDIS PASIEN RAWAT JALAN");
    $dokterResume = $ada!==null ? dk_one("select nm_dokter from dokter where kd_dokter=?", "s", array($ada["kd_dokter"]), "") : "";
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
<div class="card"><div class="header"><h2>Resume Medis <?php if($ada!==null){ echo "<small>ditulis oleh ".dk_h($dokterResume)."</small>"; }else{ echo "<small>belum ada, nilai awal disusun dari SOAP, diagnosa dan prosedur</small>"; } ?></h2></div>
<div class="body">
<?php if(!$milikku || !$rw["milik"]){ ?><div class="alert alert-warning">Resume ini hanya dapat dilihat. Pengubahan hanya oleh dokter yang menulisnya.</div><?php } ?>
<form method="POST" action="<?=dk_h($kembali)?>" id="formResume">
    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
    <fieldset <?=($milikku && $rw["milik"]) ? "" : "disabled"?>>
    <div class="row clearfix">
    <?php foreach($teks as $col => $t){
        echo dk_f($t[2]>1 ? "textarea" : "text", $col, $t[0], dk_v($isi, $col), array("col"=>$t[2]>1 ? "col-md-12" : "col-md-6", "max"=>$t[1], "rows"=>$t[2], "attr"=>"data-stt='1'"));
    } ?>
    </div>
    <h5>Diagnosa (ICD-10)</h5>
    <div class="row clearfix">
    <?php foreach($slotDx as $i => $s){ ?>
        <div class="col-md-6"><div class="form-group"><label><?=dk_h($s[2])?><?=$i===0 ? " <span style='color:#e91e63'>*</span>" : ""?></label>
            <input type="text" class="form-control" id="dx_cari_<?=$i?>" placeholder="Cari kode / nama penyakit" autocomplete="off">
            <div class="dk-pilih-list" id="dx_daftar_<?=$i?>" style="display:none"></div>
            <input type="hidden" name="<?=$s[0]?>" id="dx_kode_<?=$i?>" value="<?=dk_h(dk_v($isi, $s[0]))?>">
            <div style="font-weight:600;min-height:20px"><span id="dx_label_<?=$i?>"><?=dk_h(dk_v($isi, $s[0])!=="" ? dk_v($isi, $s[0])." - ".dk_v($isi, $s[1]) : "")?></span>
              <a href="#" class="dk-kosongkan" data-i="dx_<?=$i?>" style="margin-left:8px;font-weight:400">kosongkan</a></div></div></div>
    <?php } ?>
    </div>
    <h5>Prosedur (ICD-9)</h5>
    <div class="row clearfix">
    <?php foreach($slotPr as $i => $s){ ?>
        <div class="col-md-6"><div class="form-group"><label><?=dk_h($s[2])?></label>
            <input type="text" class="form-control" id="pr_cari_<?=$i?>" placeholder="Cari kode / nama prosedur" autocomplete="off">
            <div class="dk-pilih-list" id="pr_daftar_<?=$i?>" style="display:none"></div>
            <input type="hidden" name="<?=$s[0]?>" id="pr_kode_<?=$i?>" value="<?=dk_h(dk_v($isi, $s[0]))?>">
            <div style="font-weight:600;min-height:20px"><span id="pr_label_<?=$i?>"><?=dk_h(dk_v($isi, $s[0])!=="" ? dk_v($isi, $s[0])." - ".dk_v($isi, $s[1]) : "")?></span>
              <a href="#" class="dk-kosongkan" data-i="pr_<?=$i?>" style="margin-left:8px;font-weight:400">kosongkan</a></div></div></div>
    <?php } ?>
    </div>
    <h5><?=$ranap ? "Keadaan keluar" : "Kondisi pulang"?></h5>
    <div class="row clearfix">
    <?php
        $label = array("kondisi_pulang"=>"Kondisi pulang", "cara_keluar"=>"Cara keluar", "keadaan"=>"Keadaan keluar", "dilanjutkan"=>"Dilanjutkan");
        foreach($enum as $col => $daftar){
            $opts = array();
            foreach($daftar as $v){ $opts[$v] = $v; }
            echo dk_f("select", $col, $label[$col], dk_v($isi, $col)!=="" ? dk_v($isi, $col) : $daftar[0], array("col"=>"col-md-3 col-sm-6", "opts"=>$opts));
            if(isset($ket[$col])){
                echo dk_f("text", $ket[$col], "Keterangan", dk_v($isi, $ket[$col]), array("col"=>"col-md-3 col-sm-6", "max"=>50));
            }
        }
        if($ranap){
            $kt = dk_v($isi, "kontrol");
            echo dk_f("date", "kontrol_tgl", "Tanggal kontrol", $kt!=="" && $kt!=="0000-00-00 00:00:00" ? substr($kt, 0, 10) : "", array("col"=>"col-md-3 col-sm-6"));
            echo dk_f("time", "kontrol_jam", "Jam kontrol", $kt!=="" && $kt!=="0000-00-00 00:00:00" ? substr($kt, 11, 8) : "08:00:00", array("col"=>"col-md-3 col-sm-6", "step"=>1));
        }
    ?>
    </div>
    <div class="row clearfix" style="margin-top:12px"><?=dk_tombol_simpan("Simpan Resume")?></div>
    </fieldset>
</form>
<?php if($ada!==null && $ada["kd_dokter"]===$kd && $rw["milik"]){ ?>
    <div style="margin-top:12px"><?=dk_form_aksi("hapus", $nr, array(), "Hapus Resume", "btn-danger", "Hapus resume medis ini?")?></div>
<?php } ?>
</div></div>
</div></div>
<script>
window.addEventListener("load", function(){
    function pasang(jenis, q, n){
        for(var i = 0; i < n; i++){
            (function(i){
                dkPasang(jenis+"_cari_"+i, q, jenis+"_daftar_"+i, function(it){
                    document.getElementById(jenis+"_kode_"+i).value = it.id;
                    document.getElementById(jenis+"_label_"+i).textContent = it.text;
                });
            })(i);
        }
    }
    pasang("dx", "icd10", <?=count($slotDx)?>);
    pasang("pr", "icd9", <?=count($slotPr)?>);
    Array.prototype.forEach.call(document.querySelectorAll(".dk-kosongkan"), function(a){
        a.addEventListener("click", function(e){
            e.preventDefault();
            var i = a.getAttribute("data-i");
            var j = i.split("_");
            document.getElementById(j[0]+"_kode_"+j[1]).value = "";
            document.getElementById(j[0]+"_label_"+j[1]).textContent = "";
        });
    });
});
</script>
