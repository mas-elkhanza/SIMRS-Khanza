<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $rw = dk_pasien_halaman();
    if($rw===null){
        return;
    }
    $nr      = $rw["no_rawat"];
    $kembali = dk_url("DkDiagnosa", array("no_rawat"=>$nr));
    $statusDef = ($rw["status_lanjut"]==="Ranap") ? "Ranap" : "Ralan";

    if(dk_is_post()){
        $aksi   = dk_post("dk_aksi", 20);
        $status = dk_post_enum("status", array("Ralan","Ranap"), $statusDef);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="tambah_dx"){
            $kode = dk_post("kd_penyakit", 15);
            if($kode==="" || dk_one("select count(*) from penyakit where kd_penyakit=?", "s", array($kode), 0)<1){
                dk_flash("warning", "Pilih diagnosa dari hasil pencarian terlebih dahulu.");
            }else{
                $prioritas = (int)dk_one("select ifnull(max(prioritas),0)+1 from diagnosa_pasien where no_rawat=? and status=?", "ss", array($nr, $status), 1);
                $lama      = (int)dk_one("select count(*) from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rkm_medis=? and diagnosa_pasien.kd_penyakit=?", "ss", array($rw["no_rkm_medis"], $kode), 0);
                $n = dk_exec("insert into diagnosa_pasien(no_rawat,kd_penyakit,status,prioritas,status_penyakit) values(?,?,?,?,?)", "sssis", array($nr, $kode, $status, $prioritas, $lama>0 ? "Lama" : "Baru"));
                if($n!==false){
                    dk_flash("success", "Diagnosa ditambahkan.");
                }elseif(dk_errno()===1062){
                    dk_flash("warning", "Diagnosa tersebut sudah ada pada kunjungan ini.");
                }else{
                    dk_flash("danger", "Gagal menambah diagnosa.");
                }
            }
        }elseif($aksi==="hapus_dx"){
            $n = dk_exec("delete from diagnosa_pasien where no_rawat=? and kd_penyakit=? and status=?", "sss", array($nr, dk_post("kd_penyakit", 15), $status));
            dk_flash($n ? "success" : "warning", $n ? "Diagnosa dihapus." : "Diagnosa tidak ditemukan.");
        }elseif($aksi==="tambah_pr"){
            $kode = dk_post("kode", 8);
            if($kode==="" || dk_one("select count(*) from icd9 where kode=?", "s", array($kode), 0)<1){
                dk_flash("warning", "Pilih prosedur dari hasil pencarian terlebih dahulu.");
            }else{
                $prioritas = (int)dk_one("select ifnull(max(prioritas),0)+1 from prosedur_pasien where no_rawat=? and status=?", "ss", array($nr, $status), 1);
                $n = dk_exec("insert into prosedur_pasien(no_rawat,kode,status,prioritas,jumlah) values(?,?,?,?,?)", "sssis", array($nr, $kode, $status, $prioritas, "1"));
                if($n!==false){
                    dk_flash("success", "Prosedur ditambahkan.");
                }elseif(dk_errno()===1062){
                    dk_flash("warning", "Prosedur tersebut sudah ada pada kunjungan ini.");
                }else{
                    dk_flash("danger", "Gagal menambah prosedur.");
                }
            }
        }elseif($aksi==="hapus_pr"){
            $n = dk_exec("delete from prosedur_pasien where no_rawat=? and kode=? and status=?", "sss", array($nr, dk_post("kode", 8), $status));
            dk_flash($n ? "success" : "warning", $n ? "Prosedur dihapus." : "Prosedur tidak ditemukan.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkDiagnosa", "DIAGNOSA & PROSEDUR");
    $dx = dk_rows("select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit,diagnosa_pasien.status,diagnosa_pasien.prioritas,diagnosa_pasien.status_penyakit from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? order by diagnosa_pasien.status,diagnosa_pasien.prioritas", "s", array($nr));
    $pr = dk_rows("select prosedur_pasien.kode,icd9.deskripsi_panjang,prosedur_pasien.status,prosedur_pasien.prioritas from prosedur_pasien inner join icd9 on prosedur_pasien.kode=icd9.kode where prosedur_pasien.no_rawat=? order by prosedur_pasien.status,prosedur_pasien.prioritas", "s", array($nr));
?>
<div class="row clearfix">
    <div class="col-lg-6 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2>Diagnosa (ICD-10)</h2></div>
            <div class="body">
                <form method="POST" action="<?=dk_h($kembali)?>" onsubmit="return document.getElementById('dx_kode').value!=='' || (alert('Pilih diagnosa dari hasil pencarian'), false);">
                    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
                    <input type="hidden" name="kd_penyakit" id="dx_kode" value="">
                    <div class="row clearfix">
                        <?=dk_f("text", "dx_cari", "Cari kode / nama penyakit", "", array("col"=>"col-md-12", "id"=>"dx_cari", "attr"=>"autocomplete='off' data-stt='1'"))?>
                        <div class="col-md-12"><div class="dk-pilih-list" id="dx_daftar" style="display:none"></div></div>
                        <div class="col-md-12"><div class="form-group"><label>Dipilih</label><div id="dx_label" style="min-height:22px;font-weight:600">-</div></div></div>
                        <?=dk_f("select", "status", "Status", $statusDef, array("col"=>"col-md-4 col-sm-6", "opts"=>array("Ralan"=>"Ralan", "Ranap"=>"Ranap")))?>
                        <?=dk_tombol_simpan("Tambah Diagnosa", "tambah_dx")?>
                    </div>
                </form>
                <?=dk_tabel_buka(array("Kode", "Diagnosa", "Status", "Prioritas", "Kasus", "Aksi"))?>
                <?php
                    foreach($dx as $d){
                        echo "<tr><td align='center'>".dk_h($d["kd_penyakit"])."</td><td>".dk_h($d["nm_penyakit"])."</td><td align='center'>".dk_h($d["status"])."</td><td align='center'>".dk_h($d["prioritas"])."</td><td align='center'>".dk_h($d["status_penyakit"])."</td>".
                             "<td align='center'>".dk_form_aksi("hapus_dx", $nr, array("kd_penyakit"=>$d["kd_penyakit"], "status"=>$d["status"]), "Hapus", "btn-danger", "Hapus diagnosa ini?")."</td></tr>";
                    }
                    if(count($dx)===0){ echo dk_kosong(6, "Belum ada diagnosa"); }
                ?>
                <?=dk_tabel_tutup()?>
            </div>
        </div>
    </div>
    <div class="col-lg-6 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2>Prosedur (ICD-9)</h2></div>
            <div class="body">
                <form method="POST" action="<?=dk_h($kembali)?>" onsubmit="return document.getElementById('pr_kode').value!=='' || (alert('Pilih prosedur dari hasil pencarian'), false);">
                    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
                    <input type="hidden" name="kode" id="pr_kode" value="">
                    <div class="row clearfix">
                        <?=dk_f("text", "pr_cari", "Cari kode / nama prosedur", "", array("col"=>"col-md-12", "id"=>"pr_cari", "attr"=>"autocomplete='off'"))?>
                        <div class="col-md-12"><div class="dk-pilih-list" id="pr_daftar" style="display:none"></div></div>
                        <div class="col-md-12"><div class="form-group"><label>Dipilih</label><div id="pr_label" style="min-height:22px;font-weight:600">-</div></div></div>
                        <?=dk_f("select", "status", "Status", $statusDef, array("col"=>"col-md-4 col-sm-6", "id"=>"pr_status", "opts"=>array("Ralan"=>"Ralan", "Ranap"=>"Ranap")))?>
                        <?=dk_tombol_simpan("Tambah Prosedur", "tambah_pr")?>
                    </div>
                </form>
                <?=dk_tabel_buka(array("Kode", "Prosedur", "Status", "Prioritas", "Aksi"))?>
                <?php
                    foreach($pr as $d){
                        echo "<tr><td align='center'>".dk_h($d["kode"])."</td><td>".dk_h($d["deskripsi_panjang"])."</td><td align='center'>".dk_h($d["status"])."</td><td align='center'>".dk_h($d["prioritas"])."</td>".
                             "<td align='center'>".dk_form_aksi("hapus_pr", $nr, array("kode"=>$d["kode"], "status"=>$d["status"]), "Hapus", "btn-danger", "Hapus prosedur ini?")."</td></tr>";
                    }
                    if(count($pr)===0){ echo dk_kosong(5, "Belum ada prosedur"); }
                ?>
                <?=dk_tabel_tutup()?>
            </div>
        </div>
    </div>
</div>
<script>
    window.addEventListener("load", function(){
        dkPasang("dx_cari", "icd10", "dx_daftar", function(it){
            document.getElementById("dx_kode").value = it.id;
            document.getElementById("dx_label").textContent = it.text;
        });
        dkPasang("pr_cari", "icd9", "pr_daftar", function(it){
            document.getElementById("pr_kode").value = it.id;
            document.getElementById("pr_label").textContent = it.text;
        });
    });
</script>
