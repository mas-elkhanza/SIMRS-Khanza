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
    $kembali = dk_url("DkCatatan", array("no_rawat"=>$nr));

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="simpan"){
            $catatan = dk_post("catatan", 700);
            if($catatan===""){
                dk_flash("warning", "Isi catatan masih kosong.");
            }else{
                $n = dk_exec("insert into catatan_perawatan(tanggal,jam,no_rawat,kd_dokter,catatan) values(?,?,?,?,?)", "sssss",
                             array(dk_post_tgl("tanggal", date("Y-m-d")), dk_post_jam("jam", date("H:i:s")), $nr, $kd, $catatan));
                dk_flash($n!==false ? "success" : "danger", $n!==false ? "Catatan tersimpan." : "Gagal menyimpan catatan.");
            }
        }elseif($aksi==="hapus"){
            $n = dk_exec("delete from catatan_perawatan where no_rawat=? and tanggal=? and jam=? and kd_dokter=?", "ssss",
                         array($nr, dk_post_tgl("tanggal", ""), dk_post_jam("jam", ""), $kd));
            dk_flash($n ? "success" : "warning", $n ? "Catatan dihapus." : "Catatan tidak ditemukan atau bukan catatan Anda.");
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkCatatan", "CATATAN DOKTER");
    $data = dk_rows("select catatan_perawatan.tanggal,catatan_perawatan.jam,catatan_perawatan.kd_dokter,catatan_perawatan.catatan,dokter.nm_dokter from catatan_perawatan left join dokter on catatan_perawatan.kd_dokter=dokter.kd_dokter where catatan_perawatan.no_rawat=? order by catatan_perawatan.tanggal desc,catatan_perawatan.jam desc", "s", array($nr));
?>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2>Tambah Catatan Dokter</h2></div>
            <div class="body">
                <form method="POST" action="<?=dk_h($kembali)?>">
                    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
                    <div class="row clearfix">
                        <?=dk_f("date", "tanggal", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true))?>
                        <?=dk_f("time", "jam", "Jam", date("H:i:s"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
                        <?=dk_f("textarea", "catatan", "Catatan", "", array("col"=>"col-md-12", "max"=>700, "rows"=>4, "req"=>true, "attr"=>"data-stt='1'"))?>
                        <?=dk_tombol_simpan()?>
                    </div>
                </form>
            </div>
        </div>
        <div class="card">
            <div class="header"><h2>Riwayat Catatan Dokter</h2></div>
            <div class="body">
                <?=dk_tabel_buka(array("Tanggal", "Dokter", "Catatan", "Aksi"))?>
                <?php
                    foreach($data as $r){
                        $aksi = ($r["kd_dokter"]===$kd) ? dk_form_aksi("hapus", $nr, array("tanggal"=>$r["tanggal"], "jam"=>$r["jam"]), "Hapus", "btn-danger", "Hapus catatan ini?") : "";
                        echo "<tr><td align='center'>".dk_h(dk_tgl_indo($r["tanggal"])." ".dk_jam_tampil($r["jam"]))."</td><td>".dk_h($r["nm_dokter"])."</td><td>".nl2br(dk_h($r["catatan"]))."</td><td align='center'>".$aksi."</td></tr>";
                    }
                    if(count($data)===0){ echo dk_kosong(4, "Belum ada catatan"); }
                ?>
                <?=dk_tabel_tutup()?>
            </div>
        </div>
    </div>
</div>
