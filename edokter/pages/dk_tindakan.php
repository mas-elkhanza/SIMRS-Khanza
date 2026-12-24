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
    $kembali = dk_url("DkTindakan", array("no_rawat"=>$nr));
    $notaRalan = dk_one("select count(*) from nota_jalan where no_rawat=?", "s", array($nr), 0)>0;
    $notaRanap = dk_one("select count(*) from nota_inap where no_rawat=?", "s", array($nr), 0)>0;

    if(dk_is_post()){
        $aksi  = dk_post("dk_aksi", 20);
        $jenis = dk_post_enum("jenis", array("ralan","ranap"), "ralan");
        $tbl   = ($jenis==="ranap") ? "rawat_inap_dr" : "rawat_jl_dr";
        $nota  = ($jenis==="ranap") ? $notaRanap : $notaRalan;
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($nota){
            dk_flash("warning", "Nota sudah dibuat untuk kunjungan ini, tindakan tidak dapat diubah.");
        }elseif($aksi==="tambah"){
            $kode = dk_post("kd_jenis_prw", 15);
            $tgl  = dk_post_tgl("tgl_perawatan", date("Y-m-d"));
            $jam  = dk_post_jam("jam_rawat", date("H:i:s"));
            if($jenis==="ranap"){
                $n = dk_exec("insert into rawat_inap_dr(no_rawat,kd_jenis_prw,kd_dokter,tgl_perawatan,jam_rawat,material,bhp,tarif_tindakandr,kso,menejemen,biaya_rawat) ".
                             "select ?,kd_jenis_prw,?,?,?,material,bhp,tarif_tindakandr,kso,menejemen,total_byrdr from jns_perawatan_inap where kd_jenis_prw=? and status='1'", "sssss", array($nr, $kd, $tgl, $jam, $kode));
            }else{
                $n = dk_exec("insert into rawat_jl_dr(no_rawat,kd_jenis_prw,kd_dokter,tgl_perawatan,jam_rawat,material,bhp,tarif_tindakandr,kso,menejemen,biaya_rawat,stts_bayar) ".
                             "select ?,kd_jenis_prw,?,?,?,material,bhp,tarif_tindakandr,kso,menejemen,total_byrdr,'Belum' from jns_perawatan where kd_jenis_prw=? and status='1'", "sssss", array($nr, $kd, $tgl, $jam, $kode));
            }
            if($n){
                dk_flash("success", "Tindakan ditambahkan.");
            }elseif($n===false && dk_errno()===1062){
                dk_flash("warning", "Tindakan yang sama pada tanggal dan jam tersebut sudah ada.");
            }elseif($n===0){
                dk_flash("warning", "Tindakan tidak ditemukan atau tidak aktif. Pilih dari hasil pencarian.");
            }else{
                dk_flash("danger", "Gagal menambah tindakan.");
            }
        }elseif($aksi==="hapus"){
            $syarat = ($jenis==="ranap") ? "" : " and stts_bayar='Belum'";
            $n = dk_exec("delete from ".$tbl." where no_rawat=? and kd_jenis_prw=? and kd_dokter=? and tgl_perawatan=? and jam_rawat=?".$syarat, "sssss",
                         array($nr, dk_post("kd_jenis_prw", 15), $kd, dk_post_tgl("tgl", ""), dk_post_jam("jam", "")));
            dk_flash($n ? "success" : "warning", $n ? "Tindakan dihapus." : "Tindakan tidak ditemukan, bukan milik Anda, atau sudah dibayar.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkTindakan", "TINDAKAN DOKTER");
    $ralan = dk_rows("select rawat_jl_dr.kd_jenis_prw,jns_perawatan.nm_perawatan,rawat_jl_dr.tgl_perawatan,rawat_jl_dr.jam_rawat,rawat_jl_dr.biaya_rawat,rawat_jl_dr.stts_bayar,rawat_jl_dr.kd_dokter,dokter.nm_dokter from rawat_jl_dr inner join jns_perawatan on rawat_jl_dr.kd_jenis_prw=jns_perawatan.kd_jenis_prw inner join dokter on rawat_jl_dr.kd_dokter=dokter.kd_dokter where rawat_jl_dr.no_rawat=? order by rawat_jl_dr.tgl_perawatan desc,rawat_jl_dr.jam_rawat desc", "s", array($nr));
    $ranap = dk_rows("select rawat_inap_dr.kd_jenis_prw,jns_perawatan_inap.nm_perawatan,rawat_inap_dr.tgl_perawatan,rawat_inap_dr.jam_rawat,rawat_inap_dr.biaya_rawat,'' as stts_bayar,rawat_inap_dr.kd_dokter,dokter.nm_dokter from rawat_inap_dr inner join jns_perawatan_inap on rawat_inap_dr.kd_jenis_prw=jns_perawatan_inap.kd_jenis_prw inner join dokter on rawat_inap_dr.kd_dokter=dokter.kd_dokter where rawat_inap_dr.no_rawat=? order by rawat_inap_dr.tgl_perawatan desc,rawat_inap_dr.jam_rawat desc", "s", array($nr));
    $blok  = array(
        array("ralan", "Tindakan Rawat Jalan", $ralan, $notaRalan, "prw_ralan"),
        array("ranap", "Tindakan Rawat Inap", $ranap, $notaRanap, "prw_ranap")
    );
?>
<div class="row clearfix">
<?php foreach($blok as $b){ list($jn, $judul, $data, $nota, $q) = $b; ?>
    <div class="col-lg-6 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2><?=dk_h($judul)?></h2></div>
            <div class="body">
                <?php if($nota){ ?>
                    <div class="alert alert-warning">Nota sudah dibuat, tindakan tidak dapat ditambah atau dihapus.</div>
                <?php }else{ ?>
                <form method="POST" action="<?=dk_h($kembali)?>" onsubmit="return document.getElementById('<?=$jn?>_kode').value!=='' || (alert('Pilih tindakan dari hasil pencarian'), false);">
                    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
                    <input type="hidden" name="jenis" value="<?=$jn?>">
                    <input type="hidden" name="kd_jenis_prw" id="<?=$jn?>_kode" value="">
                    <div class="row clearfix">
                        <?=dk_f("text", $jn."_cari", "Cari tindakan", "", array("col"=>"col-md-12", "id"=>$jn."_cari", "attr"=>"autocomplete='off'"))?>
                        <div class="col-md-12"><div class="dk-pilih-list" id="<?=$jn?>_daftar" style="display:none"></div></div>
                        <div class="col-md-12"><div class="form-group"><label>Dipilih</label><div id="<?=$jn?>_label" style="min-height:22px;font-weight:600">-</div></div></div>
                        <?=dk_f("date", "tgl_perawatan", "Tanggal", date("Y-m-d"), array("col"=>"col-md-6 col-sm-6", "id"=>$jn."_tgl"))?>
                        <?=dk_f("time", "jam_rawat", "Jam", date("H:i:s"), array("col"=>"col-md-6 col-sm-6", "id"=>$jn."_jam", "step"=>1))?>
                        <?=dk_tombol_simpan("Tambah Tindakan", "tambah")?>
                    </div>
                </form>
                <?php } ?>
                <?=dk_tabel_buka(array("Tanggal", "Tindakan", "Dokter", "Biaya (Rp)", "Aksi"))?>
                <?php
                    foreach($data as $r){
                        $aksi = "";
                        if(!$nota && $r["kd_dokter"]===$kd && $r["stts_bayar"]!=="Sudah"){
                            $aksi = dk_form_aksi("hapus", $nr, array("jenis"=>$jn, "kd_jenis_prw"=>$r["kd_jenis_prw"], "tgl"=>$r["tgl_perawatan"], "jam"=>$r["jam_rawat"]), "Hapus", "btn-danger", "Hapus tindakan ini?");
                        }
                        echo "<tr><td align='center'>".dk_h(dk_tgl_indo($r["tgl_perawatan"])." ".dk_jam_tampil($r["jam_rawat"]))."</td><td>".dk_h($r["nm_perawatan"])."</td><td>".dk_h($r["nm_dokter"])."</td>".
                             "<td align='right'>".dk_h(number_format((float)$r["biaya_rawat"], 0, ",", "."))."</td><td align='center'>".$aksi."</td></tr>";
                    }
                    if(count($data)===0){ echo dk_kosong(5, "Belum ada tindakan"); }
                ?>
                <?=dk_tabel_tutup()?>
            </div>
        </div>
    </div>
<?php } ?>
</div>
<script>
    window.addEventListener("load", function(){
        <?php foreach($blok as $b){ if(!$b[3]){ ?>
        dkPasang("<?=$b[0]?>_cari", "<?=$b[4]?>", "<?=$b[0]?>_daftar", function(it){
            document.getElementById("<?=$b[0]?>_kode").value = it.id;
            document.getElementById("<?=$b[0]?>_label").textContent = it.text;
        });
        <?php } } ?>
    });
</script>
