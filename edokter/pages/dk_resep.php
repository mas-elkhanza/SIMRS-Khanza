<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $kd = dk_kd();

    /* ------------------------------------------------ tanpa pasien: daftar resep milik dokter */
    if(!dk_ada_no_rawat()){
        $t1 = dk_tgl_get("tgl1", date("Y-m-d", strtotime("-7 days")));
        $t2 = dk_tgl_get("tgl2", date("Y-m-d"));
        $dt = dk_rows("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,resep_obat.status,resep_obat.tgl_perawatan,resep_obat.tgl_penyerahan,pasien.nm_pasien,pasien.no_rkm_medis ".
                      "from resep_obat inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                      "where resep_obat.kd_dokter=? and resep_obat.tgl_peresepan between ? and ? order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc limit 300", "sss", array($kd, $t1, $t2));
        echo "<div class='block-header'><h2><center>RESEP OBAT</center></h2></div>";
        dk_flash_tampil();
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
    <div class="card"><div class="header"><h2>Resep yang Anda tulis</h2></div><div class="body">
        <form method="GET" action="index.php" class="form-inline" style="margin-bottom:12px">
            <input type="hidden" name="act" value="DkResep">
            <div class="row clearfix">
                <?=dk_f("date", "tgl1", "Dari tanggal", $t1, array("col"=>"col-md-3 col-sm-6"))?>
                <?=dk_f("date", "tgl2", "Sampai tanggal", $t2, array("col"=>"col-md-3 col-sm-6"))?>
                <div class="col-md-3"><label>&nbsp;</label><br><button type="submit" class="btn btn-primary waves-effect">Tampilkan</button>
                    <a class="btn btn-default waves-effect" href="index.php?act=Kunjungan">Pilih pasien</a></div>
            </div>
        </form>
        <?=dk_tabel_buka(array("No.Resep", "Tanggal", "Pasien", "Status", "Aksi"))?>
        <?php
            foreach($dt as $r){
                if(!dk_nol_tgl($r["tgl_penyerahan"])){ $st = "<span class='dk-badge hijau'>Diserahkan</span>"; }
                elseif(!dk_nol_tgl($r["tgl_perawatan"])){ $st = "<span class='dk-badge biru'>Divalidasi apotek</span>"; }
                else{ $st = "<span class='dk-badge kuning'>Menunggu apotek</span>"; }
                echo "<tr><td align='center'>".dk_h($r["no_resep"])."</td><td align='center'>".dk_h(dk_tgl_indo($r["tgl_peresepan"])." ".dk_jam_tampil($r["jam_peresepan"]))."</td>".
                     "<td>".dk_h($r["nm_pasien"])."<br><small>".dk_h($r["no_rkm_medis"])." | ".dk_h($r["no_rawat"])."</small></td><td align='center'>".$st."<br><small>".dk_h($r["status"])."</small></td>".
                     "<td align='center'><a class='btn btn-xs btn-primary waves-effect' href='".dk_h(dk_url("DkResep", array("no_rawat"=>$r["no_rawat"])))."'>Buka</a></td></tr>";
            }
            if(count($dt)===0){ echo dk_kosong(5, "Tidak ada resep pada rentang tanggal ini"); }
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
    $kembali = dk_url("DkResep", array("no_rawat"=>$nr));
    $statusR = dk_status_kecil($rw);

    if(dk_is_post()){
        $aksi = dk_post("dk_aksi", 20);
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="simpan"){
            $tgl = dk_post_tgl("tgl_peresepan", date("Y-m-d"));
            $jam = dk_post_jam("jam_peresepan", date("H:i:s"));
            $ob  = dk_post_arr("ob");
            $rc  = dk_post_arr("rc");
            $pesan  = "";
            $baris  = array();   // resep_dokter
            $racik  = array();   // resep_dokter_racikan + detail
            foreach($ob as $o){
                $kode = isset($o["kode"]) ? $o["kode"] : "";
                if($kode===""){ continue; }
                $b = dk_row("select kode_brng,ifnull(kapasitas,1) as kapasitas from databarang where kode_brng=? and status='1'", "s", array($kode));
                $j = dk_angka(isset($o["jml"]) ? $o["jml"] : "");
                if($b===null){ $pesan = "Obat ".$kode." tidak ditemukan atau tidak aktif."; break; }
                if($j===null || $j<=0){ $pesan = "Jumlah obat ".$kode." harus berupa angka lebih dari 0."; break; }
                if(!empty($o["kecil"]) && (float)$b["kapasitas"]>0){
                    $j = $j/(float)$b["kapasitas"];
                }
                $baris[] = array($kode, $j, mb_substr(isset($o["aturan"]) ? $o["aturan"] : "", 0, 150, "UTF-8"));
            }
            $nomorRacik = 0;
            if($pesan===""){
                foreach($rc as $r){
                    $nama = isset($r["nama"]) ? $r["nama"] : "";
                    if($nama===""){ continue; }
                    $metode = isset($r["kd_racik"]) ? $r["kd_racik"] : "";
                    $jdr    = dk_angka(isset($r["jml_dr"]) ? $r["jml_dr"] : "");
                    if(dk_one("select count(*) from metode_racik where kd_racik=?", "s", array($metode), 0)<1){ $pesan = "Metode racikan ".$nama." tidak valid."; break; }
                    if($jdr===null || $jdr<=0 || $jdr!=floor($jdr)){ $pesan = "Jumlah racikan ".$nama." harus bilangan bulat lebih dari 0."; break; }
                    $det = array();
                    $dd  = isset($r["det"]) && is_array($r["det"]) ? $r["det"] : array();
                    foreach($dd as $d){
                        $kode = isset($d["kode"]) ? $d["kode"] : "";
                        if($kode===""){ continue; }
                        $b  = dk_row("select kode_brng,ifnull(kapasitas,1) as kapasitas from databarang where kode_brng=? and status='1'", "s", array($kode));
                        $kg = dk_angka(isset($d["kandungan"]) ? $d["kandungan"] : "");
                        $p1 = dk_angka(isset($d["p1"]) && $d["p1"]!=="" ? $d["p1"] : "1");
                        $p2 = dk_angka(isset($d["p2"]) && $d["p2"]!=="" ? $d["p2"] : "1");
                        if($b===null){ $pesan = "Obat racikan ".$kode." tidak ditemukan atau tidak aktif."; break 2; }
                        if($kg===null || $kg<=0){ $pesan = "Kandungan obat ".$kode." pada racikan ".$nama." harus berupa angka lebih dari 0."; break 2; }
                        if($p1===null || $p2===null || $p2<=0){ $pesan = "Nilai P1/P2 pada racikan ".$nama." tidak valid."; break 2; }
                        $kap = (float)$b["kapasitas"]>0 ? (float)$b["kapasitas"] : 1.0;
                        $det[] = array($kode, $p1, $p2, rtrim(rtrim(number_format($kg, 4, ".", ""), "0"), "."), round(($jdr*$kg)/$kap, 8));
                    }
                    if(count($det)===0){ $pesan = "Racikan ".$nama." belum berisi obat."; break; }
                    $nomorRacik++;
                    $racik[] = array((string)$nomorRacik, mb_substr($nama, 0, 100, "UTF-8"), $metode, (int)$jdr, mb_substr(isset($r["aturan"]) ? $r["aturan"] : "", 0, 150, "UTF-8"), mb_substr(isset($r["ket"]) ? $r["ket"] : "", 0, 50, "UTF-8"), $det);
                }
            }
            if($pesan===""){
                if(count($baris)+count($racik)===0){ $pesan = "Belum ada obat yang diisi."; }
                elseif($nomorRacik>99){ $pesan = "Jumlah racikan terlalu banyak."; }
            }
            if($pesan!==""){
                dk_flash("warning", $pesan);
            }else{
                $noresep = "";
                $ok = false;
                for($coba=0; $coba<5 && !$ok; $coba++){
                    dk_begin();
                    $tglKode = str_replace("-", "", $tgl);
                    $noresep = dk_nomor("resep_obat", "no_resep", $tglKode, 4, "resep_obat.tgl_peresepan=? or resep_obat.tgl_perawatan=?", "ss", array($tgl, $tgl));
                    $n = dk_exec("insert into resep_obat(no_resep,tgl_perawatan,jam,no_rawat,kd_dokter,tgl_peresepan,jam_peresepan,status,tgl_penyerahan,jam_penyerahan) values(?,?,?,?,?,?,?,?,?,?)", "ssssssssss",
                                 array($noresep, "0000-00-00", "00:00:00", $nr, $kd, $tgl, $jam, $statusR, "0000-00-00", "00:00:00"));
                    if($n===false){
                        $dup = (dk_errno()===1062);
                        dk_rollback();
                        if($dup){ continue; }
                        break;
                    }
                    $sukses = true;
                    foreach($baris as $b){
                        if(dk_exec("insert into resep_dokter(no_resep,kode_brng,jml,aturan_pakai) values(?,?,?,?)", "ssds", array($noresep, $b[0], $b[1], $b[2]))===false){ $sukses = false; break; }
                    }
                    if($sukses){
                        foreach($racik as $r){
                            if(dk_exec("insert into resep_dokter_racikan(no_resep,no_racik,nama_racik,kd_racik,jml_dr,aturan_pakai,keterangan) values(?,?,?,?,?,?,?)", "ssssiss", array($noresep, $r[0], $r[1], $r[2], $r[3], $r[4], $r[5]))===false){ $sukses = false; break; }
                            foreach($r[6] as $d){
                                if(dk_exec("insert into resep_dokter_racikan_detail(no_resep,no_racik,kode_brng,p1,p2,kandungan,jml) values(?,?,?,?,?,?,?)", "sssddsd", array($noresep, $r[0], $d[0], $d[1], $d[2], $d[3], $d[4]))===false){ $sukses = false; break 2; }
                            }
                        }
                    }
                    if($sukses){
                        dk_commit();
                        $ok = true;
                    }else{
                        dk_rollback();
                        break;
                    }
                }
                dk_flash($ok ? "success" : "danger", $ok ? "Resep ".$noresep." tersimpan dan diteruskan ke apotek." : "Gagal menyimpan resep, tidak ada data yang tersimpan.");
            }
        }elseif($aksi==="hapus"){
            $noresep = dk_post("no_resep", 14);
            dk_begin();
            $ada = dk_one("select count(*) from resep_obat where no_resep=? and no_rawat=? and kd_dokter=? and tgl_perawatan='0000-00-00'", "sss", array($noresep, $nr, $kd), 0);
            if($ada>0){
                $g = dk_exec("delete from resep_dokter_racikan_detail where no_resep=?", "s", array($noresep))!==false
                  && dk_exec("delete from resep_dokter_racikan where no_resep=?", "s", array($noresep))!==false
                  && dk_exec("delete from resep_dokter where no_resep=?", "s", array($noresep))!==false
                  && dk_exec("delete from resep_obat where no_resep=? and kd_dokter=? and tgl_perawatan='0000-00-00'", "ss", array($noresep, $kd))!==false;
                if($g){ dk_commit(); dk_flash("success", "Resep dihapus."); }
                else{ dk_rollback(); dk_flash("danger", "Gagal menghapus resep."); }
            }else{
                dk_rollback();
                dk_flash("warning", "Resep tidak dapat dihapus: bukan resep Anda atau sudah divalidasi apotek.");
            }
        }
        dk_go($kembali);
        return;
    }

    dk_banner($rw, "DkResep", "RESEP OBAT");
    $metode  = array();
    foreach(dk_rows("select kd_racik,nm_racik from metode_racik order by nm_racik") as $m){
        $metode[$m["kd_racik"]] = $m["nm_racik"];
    }
    $aturan  = dk_rows("select aturan from master_aturan_pakai order by aturan limit 100");
    $resep   = dk_rows("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.kd_dokter,resep_obat.tgl_perawatan,resep_obat.tgl_penyerahan,dokter.nm_dokter from resep_obat left join dokter on resep_obat.kd_dokter=dokter.kd_dokter where resep_obat.no_rawat=? order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc", "s", array($nr));
?>
<div class="row clearfix"><div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
<?php if($rw["milik"]){ ?>
<div class="card"><div class="header"><h2>Resep Baru <small>(<?=dk_h($statusR)?>)</small></h2></div><div class="body">
    <form method="POST" action="<?=dk_h($kembali)?>" id="formResep">
        <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
        <div class="row clearfix">
            <?=dk_f("date", "tgl_peresepan", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true))?>
            <?=dk_f("time", "jam_peresepan", "Jam", date("H:i:s"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
        </div>
        <h5>Obat non racikan</h5>
        <div id="ob_wrap"></div>
        <button type="button" class="btn btn-default btn-sm waves-effect" id="ob_tambah">+ Tambah baris obat</button>
        <h5 style="margin-top:22px">Obat racikan</h5>
        <div id="rc_wrap"></div>
        <button type="button" class="btn btn-default btn-sm waves-effect" id="rc_tambah">+ Tambah racikan</button>
        <div class="row clearfix" style="margin-top:18px"><?=dk_tombol_simpan("Simpan Resep")?></div>
        <datalist id="dl_aturan"><?php foreach($aturan as $a){ echo "<option value='".dk_h($a["aturan"])."'>"; } ?></datalist>
    </form>
</div></div>
<?php } ?>
<div class="card"><div class="header"><h2>Resep pada kunjungan ini</h2></div><div class="body">
<?php
    foreach($resep as $r){
        if(!dk_nol_tgl($r["tgl_penyerahan"])){ $st = "<span class='dk-badge hijau'>Diserahkan</span>"; }
        elseif(!dk_nol_tgl($r["tgl_perawatan"])){ $st = "<span class='dk-badge biru'>Divalidasi apotek</span>"; }
        else{ $st = "<span class='dk-badge kuning'>Menunggu apotek</span>"; }
        echo "<div class='dk-hasil-box'><b>".dk_h($r["no_resep"])."</b> &nbsp; ".dk_h(dk_tgl_indo($r["tgl_peresepan"])." ".dk_jam_tampil($r["jam_peresepan"]))." &nbsp; ".$st." &nbsp; <small>".dk_h($r["nm_dokter"])."</small>";
        if($rw["milik"] && $r["kd_dokter"]===$kd && dk_nol_tgl($r["tgl_perawatan"])){
            echo " &nbsp; ".dk_form_aksi("hapus", $nr, array("no_resep"=>$r["no_resep"]), "Hapus", "btn-danger", "Hapus resep ini?");
        }
        echo dk_tabel_buka(array("Obat", "Jumlah", "Aturan Pakai"));
        $n = 0;
        foreach(dk_rows("select databarang.nama_brng,resep_dokter.jml,ifnull(kodesatuan.satuan,'') as satuan,resep_dokter.aturan_pakai from resep_dokter inner join databarang on resep_dokter.kode_brng=databarang.kode_brng left join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_dokter.no_resep=?", "s", array($r["no_resep"])) as $o){
            echo "<tr><td>".dk_h($o["nama_brng"])."</td><td align='right'>".dk_h(rtrim(rtrim(number_format((float)$o["jml"], 3, ".", ""), "0"), "."))." ".dk_h($o["satuan"])."</td><td>".dk_h($o["aturan_pakai"])."</td></tr>";
            $n++;
        }
        foreach(dk_rows("select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,metode_racik.nm_racik,resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,resep_dokter_racikan.keterangan from resep_dokter_racikan left join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_dokter_racikan.no_resep=? order by convert(resep_dokter_racikan.no_racik,signed)", "s", array($r["no_resep"])) as $c){
            $isi = array();
            foreach(dk_rows("select databarang.nama_brng,resep_dokter_racikan_detail.kandungan from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=?", "ss", array($r["no_resep"], $c["no_racik"])) as $d){
                $isi[] = dk_h($d["nama_brng"])." (".dk_h($d["kandungan"]).")";
            }
            echo "<tr><td><b>Racikan ".dk_h($c["no_racik"]).": ".dk_h($c["nama_racik"])."</b> <small>".dk_h($c["nm_racik"])."</small><br><small>".implode(", ", $isi)."</small></td><td align='right'>".dk_h($c["jml_dr"])."</td><td>".dk_h($c["aturan_pakai"])."</td></tr>";
            $n++;
        }
        if($n===0){ echo dk_kosong(3, "Resep kosong"); }
        echo dk_tabel_tutup()."</div>";
    }
    if(count($resep)===0){ echo "<center>Belum ada resep pada kunjungan ini</center>"; }
?>
</div></div>
</div></div>
<?php if($rw["milik"]){ ?>
<script>
window.addEventListener("load", function(){
    var METODE = <?=json_encode($metode, JSON_UNESCAPED_UNICODE)?>;
    var nOb = 0, nRc = 0;
    function el(tag, attrs, html){
        var e = document.createElement(tag);
        for(var k in (attrs||{})){ e.setAttribute(k, attrs[k]); }
        if(html !== undefined){ e.innerHTML = html; }
        return e;
    }
    function tanya(e){ e.preventDefault(); }

    function tambahObat(){
        var i = nOb++;
        var w = el("div", {"class":"dk-baris-obat", "id":"ob_"+i});
        w.innerHTML =
            "<div class='row clearfix'>"+
            "<div class='col-md-5'><div class='form-group'><label>Obat</label><input type='text' class='form-control' id='ob_cari_"+i+"' placeholder='Cari nama / kode obat' autocomplete='off'>"+
            "<div class='dk-pilih-list' id='ob_daftar_"+i+"' style='display:none'></div>"+
            "<input type='hidden' name='ob["+i+"][kode]' id='ob_kode_"+i+"'><div id='ob_label_"+i+"' style='font-weight:600;min-height:20px'></div></div></div>"+
            "<div class='col-md-2 col-xs-6'><div class='form-group'><label>Jumlah</label><input type='text' inputmode='decimal' class='form-control' name='ob["+i+"][jml]' placeholder='0'></div></div>"+
            "<div class='col-md-4 col-xs-6'><div class='form-group'><label>Aturan pakai</label><input type='text' list='dl_aturan' maxlength='150' class='form-control' name='ob["+i+"][aturan]' placeholder='3 x 1 sesudah makan'></div></div>"+
            "<div class='col-md-1 col-xs-12'><label>&nbsp;</label><br><button type='button' class='btn btn-xs btn-danger waves-effect' id='ob_hapus_"+i+"'>Hapus</button></div>"+
            "</div>"+
            "<div class='checkbox' style='margin:0 0 8px 0'><label><input type='checkbox' name='ob["+i+"][kecil]' value='1'> jumlah dalam satuan kecil (dibagi kapasitas)</label></div>";
        document.getElementById("ob_wrap").appendChild(w);
        dkPasang("ob_cari_"+i, "obat", "ob_daftar_"+i, function(it){
            document.getElementById("ob_kode_"+i).value = it.id;
            document.getElementById("ob_label_"+i).textContent = it.text;
        });
        document.getElementById("ob_hapus_"+i).addEventListener("click", function(){ w.parentNode.removeChild(w); });
    }

    function tambahDetail(r, rcWrap){
        var j = rcWrap.dataset.nd = (parseInt(rcWrap.dataset.nd||"0",10)+1);
        var id = r+"_"+j;
        var d = el("div", {"class":"dk-baris-obat", "id":"rd_"+id});
        d.innerHTML =
            "<div class='row clearfix'>"+
            "<div class='col-md-4'><div class='form-group'><label>Obat</label><input type='text' class='form-control' id='rd_cari_"+id+"' placeholder='Cari obat' autocomplete='off'>"+
            "<div class='dk-pilih-list' id='rd_daftar_"+id+"' style='display:none'></div>"+
            "<input type='hidden' name='rc["+r+"][det]["+j+"][kode]' id='rd_kode_"+id+"'><div id='rd_label_"+id+"' style='font-weight:600;min-height:20px'></div></div></div>"+
            "<div class='col-md-2 col-xs-4'><div class='form-group'><label>P1</label><input type='text' inputmode='decimal' class='form-control' name='rc["+r+"][det]["+j+"][p1]' value='1'></div></div>"+
            "<div class='col-md-2 col-xs-4'><div class='form-group'><label>P2</label><input type='text' inputmode='decimal' class='form-control' name='rc["+r+"][det]["+j+"][p2]' value='1'></div></div>"+
            "<div class='col-md-2 col-xs-4'><div class='form-group'><label>Kandungan</label><input type='text' inputmode='decimal' class='form-control' name='rc["+r+"][det]["+j+"][kandungan]' placeholder='mg'></div></div>"+
            "<div class='col-md-2 col-xs-12'><label>&nbsp;</label><br><button type='button' class='btn btn-xs btn-danger waves-effect' id='rd_hapus_"+id+"'>Hapus</button></div>"+
            "</div>";
        document.getElementById("rd_isi_"+r).appendChild(d);
        dkPasang("rd_cari_"+id, "obat", "rd_daftar_"+id, function(it){
            document.getElementById("rd_kode_"+id).value = it.id;
            document.getElementById("rd_label_"+id).textContent = it.text;
        });
        document.getElementById("rd_hapus_"+id).addEventListener("click", function(){ d.parentNode.removeChild(d); });
    }

    function tambahRacik(){
        var r = nRc++;
        var opt = "";
        for(var k in METODE){ opt += "<option value='"+k+"'>"+METODE[k].replace(/</g,"&lt;")+"</option>"; }
        var w = el("div", {"class":"dk-hasil-box", "id":"rc_"+r});
        w.innerHTML =
            "<div class='row clearfix'>"+
            "<div class='col-md-4'><div class='form-group'><label>Nama racikan</label><input type='text' class='form-control' maxlength='100' name='rc["+r+"][nama]' placeholder='Racikan batuk'></div></div>"+
            "<div class='col-md-2 col-sm-6'><div class='form-group'><label>Metode</label><select class='form-control ms' name='rc["+r+"][kd_racik]'>"+opt+"</select></div></div>"+
            "<div class='col-md-2 col-sm-6'><div class='form-group'><label>Jumlah</label><input type='text' inputmode='numeric' class='form-control' name='rc["+r+"][jml_dr]' placeholder='10'></div></div>"+
            "<div class='col-md-4'><div class='form-group'><label>Aturan pakai</label><input type='text' list='dl_aturan' maxlength='150' class='form-control' name='rc["+r+"][aturan]'></div></div>"+
            "<div class='col-md-8'><div class='form-group'><label>Keterangan</label><input type='text' maxlength='50' class='form-control' name='rc["+r+"][ket]'></div></div>"+
            "<div class='col-md-4'><label>&nbsp;</label><br><button type='button' class='btn btn-xs btn-danger waves-effect' id='rc_hapus_"+r+"'>Hapus racikan</button></div>"+
            "</div><div id='rd_isi_"+r+"'></div>"+
            "<button type='button' class='btn btn-default btn-xs waves-effect' id='rd_tambah_"+r+"'>+ Tambah obat ke racikan</button>";
        document.getElementById("rc_wrap").appendChild(w);
        document.getElementById("rd_tambah_"+r).addEventListener("click", function(){ tambahDetail(r, w); });
        document.getElementById("rc_hapus_"+r).addEventListener("click", function(){ w.parentNode.removeChild(w); });
        tambahDetail(r, w);
    }

    document.getElementById("ob_tambah").addEventListener("click", tambahObat);
    document.getElementById("rc_tambah").addEventListener("click", tambahRacik);
    tambahObat();
});
</script>
<?php } ?>
