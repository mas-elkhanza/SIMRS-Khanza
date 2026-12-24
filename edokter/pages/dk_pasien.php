<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $rw = dk_pasien_halaman(true);
    if($rw===null){
        return;
    }
    require_once(__DIR__."/../conf/gambar.php");
    dk_banner($rw, "PasienDetail", "RINGKASAN PASIEN");
    $nr = $rw["no_rawat"];

    // ---- data
    $soap = array();
    foreach(array("ralan"=>"pemeriksaan_ralan", "ranap"=>"pemeriksaan_ranap") as $jenis => $tbl){
        foreach(dk_rows("select tgl_perawatan,jam_rawat,suhu_tubuh,tensi,nadi,respirasi,spo2,gcs,keluhan,pemeriksaan,penilaian,rtl,instruksi,evaluasi,alergi,nip from ".$tbl." where no_rawat=? order by tgl_perawatan desc,jam_rawat desc limit 50", "s", array($nr)) as $r){
            $r["jenis"] = $jenis;
            $soap[]     = $r;
        }
    }
    usort($soap, function($a, $b){
        return strcmp($b["tgl_perawatan"]." ".$b["jam_rawat"], $a["tgl_perawatan"]." ".$a["jam_rawat"]);
    });
    $diagnosa = dk_rows("select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit,diagnosa_pasien.status,diagnosa_pasien.prioritas,diagnosa_pasien.status_penyakit from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? order by diagnosa_pasien.status,diagnosa_pasien.prioritas", "s", array($nr));
    $prosedur = dk_rows("select prosedur_pasien.kode,icd9.deskripsi_panjang,prosedur_pasien.status,prosedur_pasien.prioritas from prosedur_pasien inner join icd9 on prosedur_pasien.kode=icd9.kode where prosedur_pasien.no_rawat=? order by prosedur_pasien.status,prosedur_pasien.prioritas", "s", array($nr));
    $lab      = dk_rows("select periksa_lab.kd_jenis_prw,jns_perawatan_lab.nm_perawatan,periksa_lab.tgl_periksa,periksa_lab.jam from periksa_lab inner join jns_perawatan_lab on periksa_lab.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw where periksa_lab.no_rawat=? order by periksa_lab.tgl_periksa,periksa_lab.jam", "s", array($nr));
    $rad      = dk_rows("select periksa_radiologi.kd_jenis_prw,jns_perawatan_radiologi.nm_perawatan,periksa_radiologi.tgl_periksa,periksa_radiologi.jam,ifnull(hasil_radiologi.hasil,'') as hasil from periksa_radiologi inner join jns_perawatan_radiologi on periksa_radiologi.kd_jenis_prw=jns_perawatan_radiologi.kd_jenis_prw left join hasil_radiologi on hasil_radiologi.no_rawat=periksa_radiologi.no_rawat and hasil_radiologi.tgl_periksa=periksa_radiologi.tgl_periksa and hasil_radiologi.jam=periksa_radiologi.jam where periksa_radiologi.no_rawat=? order by periksa_radiologi.tgl_periksa,periksa_radiologi.jam", "s", array($nr));
    $obat     = dk_rows("select detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,databarang.nama_brng,detail_pemberian_obat.jml,aturan_pakai.aturan from detail_pemberian_obat inner join databarang on detail_pemberian_obat.kode_brng=databarang.kode_brng left join aturan_pakai on aturan_pakai.tgl_perawatan=detail_pemberian_obat.tgl_perawatan and aturan_pakai.jam=detail_pemberian_obat.jam and aturan_pakai.no_rawat=detail_pemberian_obat.no_rawat and aturan_pakai.kode_brng=detail_pemberian_obat.kode_brng where detail_pemberian_obat.no_rawat=? order by detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam", "s", array($nr));
    $riwayat  = dk_rows("select reg_periksa.no_rawat,reg_periksa.tgl_registrasi,reg_periksa.status_lanjut,poliklinik.nm_poli,dokter.nm_dokter,".
                        "(select group_concat(concat(diagnosa_pasien.kd_penyakit) order by diagnosa_pasien.prioritas separator ', ') from diagnosa_pasien where diagnosa_pasien.no_rawat=reg_periksa.no_rawat) as dx ".
                        "from reg_periksa left join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli left join dokter on reg_periksa.kd_dokter=dokter.kd_dokter ".
                        "where reg_periksa.no_rkm_medis=? ".(DK_RIWAYAT_SEMUA_KUNJUNGAN ? "" : "and (reg_periksa.kd_dokter=? or exists(select 1 from dpjp_ranap where dpjp_ranap.no_rawat=reg_periksa.no_rawat and dpjp_ranap.kd_dokter=?)) ").
                        "order by reg_periksa.tgl_registrasi desc,reg_periksa.jam_reg desc limit 100", DK_RIWAYAT_SEMUA_KUNJUNGAN ? "s" : "sss", DK_RIWAYAT_SEMUA_KUNJUNGAN ? array($rw["no_rkm_medis"]) : array($rw["no_rkm_medis"], dk_kd(), dk_kd()));
    $daftarRawat = array();
    foreach($riwayat as $h){
        $daftarRawat[] = $h["no_rawat"];
    }
    if(!in_array($nr, $daftarRawat, true)){
        $daftarRawat[] = $nr;
    }
    $gambar = dk_gambar_daftar($daftarRawat);
    $alergi   = "";
    foreach($soap as $s){
        if(trim((string)$s["alergi"])!==""){
            $alergi = $s["alergi"];
            break;
        }
    }
?>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <ul class="nav nav-tabs" role="tablist" style="overflow-x:auto;white-space:nowrap;">
                    <li class="active"><a href="#tab_identitas" data-toggle="tab">Identitas</a></li>
                    <li><a href="#tab_soap" data-toggle="tab">SOAP/CPPT (<?=count($soap)?>)</a></li>
                    <li><a href="#tab_dx" data-toggle="tab">Diagnosa (<?=count($diagnosa)+count($prosedur)?>)</a></li>
                    <li><a href="#tab_lab" data-toggle="tab">Lab (<?=count($lab)?>)</a></li>
                    <li><a href="#tab_rad" data-toggle="tab">Radiologi (<?=count($rad)?>)</a></li>
                    <li><a href="#tab_gambar" data-toggle="tab">Gambar (<?=count($gambar)?>)</a></li>
                    <li><a href="#tab_obat" data-toggle="tab">Obat (<?=count($obat)?>)</a></li>
                    <li><a href="#tab_riwayat" data-toggle="tab">Riwayat Kunjungan (<?=count($riwayat)?>)</a></li>
                </ul>
                <div class="tab-content" style="margin-top:15px;">
                    <div role="tabpanel" class="tab-pane fade in active" id="tab_identitas">
                        <div class="table-responsive">
                        <table class="table table-condensed">
                            <tr><td width="35%">Nama</td><td>: <?=dk_h($rw["nm_pasien"])?></td></tr>
                            <tr><td>No.RM / No.KTP</td><td>: <?=dk_h($rw["no_rkm_medis"])?> / <?=dk_h($rw["no_ktp"])?></td></tr>
                            <tr><td>Jenis kelamin / Tgl.lahir</td><td>: <?=dk_h($rw["jk"])?> / <?=dk_h(dk_tgl_indo($rw["tgl_lahir"]))?> (<?=dk_h(dk_umur($rw))?>)</td></tr>
                            <tr><td>Gol.darah / Pekerjaan</td><td>: <?=dk_h($rw["gol_darah"])?> / <?=dk_h($rw["pekerjaan"])?></td></tr>
                            <tr><td>Alamat / Telepon</td><td>: <?=dk_h($rw["alamat"])?> / <?=dk_h($rw["no_tlp"])?></td></tr>
                            <tr><td>Alergi (catatan terakhir)</td><td>: <?=dk_h($alergi!=="" ? $alergi : "-")?></td></tr>
                            <tr><td>Registrasi</td><td>: <?=dk_h(dk_tgl_indo($rw["tgl_registrasi"])." ".dk_jam_tampil($rw["jam_reg"]))?> | No.Reg <?=dk_h($rw["no_reg"])?> | <?=dk_h($rw["status_lanjut"])?></td></tr>
                            <tr><td>Poli / Penjamin</td><td>: <?=dk_h($rw["nm_poli"])?> / <?=dk_h($rw["png_jawab"])?></td></tr>
                            <tr><td>Dokter</td><td>: <?=dk_h($rw["nm_dokter"])?></td></tr>
                        </table>
                        </div>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_soap">
                        <?=dk_tabel_buka(array("Tanggal", "Jenis", "TTV", "S (Subjek)", "O (Objektif)", "A (Asesmen)", "P (Rencana)", "Instruksi / Evaluasi"))?>
                        <?php
                            foreach($soap as $s){
                                $ttv = "TD ".$s["tensi"]." | N ".$s["nadi"]." | RR ".$s["respirasi"]." | S ".$s["suhu_tubuh"]." | SpO2 ".$s["spo2"]." | GCS ".$s["gcs"];
                                echo "<tr><td align='center'>".dk_h(dk_tgl_indo($s["tgl_perawatan"])." ".dk_jam_tampil($s["jam_rawat"]))."</td>".
                                     "<td align='center'>".dk_h($s["jenis"]==="ranap" ? "Ranap" : "Ralan")."</td>".
                                     "<td>".dk_h($ttv)."</td><td>".nl2br(dk_h($s["keluhan"]))."</td><td>".nl2br(dk_h($s["pemeriksaan"]))."</td>".
                                     "<td>".nl2br(dk_h($s["penilaian"]))."</td><td>".nl2br(dk_h($s["rtl"]))."</td>".
                                     "<td>".nl2br(dk_h(trim($s["instruksi"]."\n".$s["evaluasi"])))."</td></tr>";
                            }
                            if(count($soap)===0){ echo dk_kosong(8, "Belum ada catatan SOAP"); }
                        ?>
                        <?=dk_tabel_tutup()?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_dx">
                        <h6>Diagnosa (ICD-10)</h6>
                        <?=dk_tabel_buka(array("Kode", "Diagnosa", "Status", "Prioritas", "Kasus"))?>
                        <?php
                            foreach($diagnosa as $d){
                                echo "<tr><td align='center'>".dk_h($d["kd_penyakit"])."</td><td>".dk_h($d["nm_penyakit"])."</td><td align='center'>".dk_h($d["status"])."</td><td align='center'>".dk_h($d["prioritas"])."</td><td align='center'>".dk_h($d["status_penyakit"])."</td></tr>";
                            }
                            if(count($diagnosa)===0){ echo dk_kosong(5, "Belum ada diagnosa"); }
                        ?>
                        <?=dk_tabel_tutup()?>
                        <h6>Prosedur (ICD-9)</h6>
                        <?=dk_tabel_buka(array("Kode", "Prosedur", "Status", "Prioritas"))?>
                        <?php
                            foreach($prosedur as $d){
                                echo "<tr><td align='center'>".dk_h($d["kode"])."</td><td>".dk_h($d["deskripsi_panjang"])."</td><td align='center'>".dk_h($d["status"])."</td><td align='center'>".dk_h($d["prioritas"])."</td></tr>";
                            }
                            if(count($prosedur)===0){ echo dk_kosong(4, "Belum ada prosedur"); }
                        ?>
                        <?=dk_tabel_tutup()?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_lab">
                        <?php
                            foreach($lab as $l){
                                echo "<h6>".dk_h($l["nm_perawatan"])." <small>".dk_h(dk_tgl_indo($l["tgl_periksa"])." ".dk_jam_tampil($l["jam"]))."</small></h6>";
                                $detail = dk_rows("select template_laboratorium.Pemeriksaan,detail_periksa_lab.nilai,template_laboratorium.satuan,detail_periksa_lab.nilai_rujukan,detail_periksa_lab.keterangan from detail_periksa_lab inner join template_laboratorium on detail_periksa_lab.id_template=template_laboratorium.id_template where detail_periksa_lab.no_rawat=? and detail_periksa_lab.kd_jenis_prw=? and detail_periksa_lab.tgl_periksa=? and detail_periksa_lab.jam=? order by template_laboratorium.urut", "ssss", array($nr, $l["kd_jenis_prw"], $l["tgl_periksa"], $l["jam"]));
                                echo dk_tabel_buka(array("Pemeriksaan", "Hasil", "Satuan", "Nilai Rujukan", "Ket"));
                                foreach($detail as $d){
                                    $ket   = strtoupper(trim($d["keterangan"]));
                                    $gaya  = ($ket==="H" || $ket==="L" || $ket==="T") ? " style='color:#d32f2f;font-weight:bold;'" : "";
                                    echo "<tr><td>".dk_h($d["Pemeriksaan"])."</td><td align='center'".$gaya.">".dk_h($d["nilai"])."</td><td align='center'>".dk_h($d["satuan"])."</td><td align='center'>".dk_h($d["nilai_rujukan"])."</td><td align='center'".$gaya.">".dk_h($d["keterangan"])."</td></tr>";
                                }
                                if(count($detail)===0){ echo dk_kosong(5, "Belum ada hasil"); }
                                echo dk_tabel_tutup();
                            }
                            if(count($lab)===0){ echo "<center>Belum ada hasil laboratorium</center>"; }
                        ?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_rad">
                        <?php
                            foreach($rad as $x){
                                echo "<h6>".dk_h($x["nm_perawatan"])." <small>".dk_h(dk_tgl_indo($x["tgl_periksa"])." ".dk_jam_tampil($x["jam"]))."</small></h6>".
                                     "<div class='dk-hasil-box'>".($x["hasil"]!=="" ? nl2br(dk_h($x["hasil"])) : "<i>Belum ada bacaan radiologi</i>")."</div><hr>";
                            }
                            if(count($rad)===0){ echo "<center>Belum ada pemeriksaan radiologi</center>"; }
                        ?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_gambar">
                        <?php
                            if(count($gambar)>0 && dk_gambar_dasar()===""){
                                echo "<div class='alert alert-warning'>Folder gambar Khanza (radiologi, berkasrawat, dst) tidak ditemukan di server ini, sehingga gambar belum dapat ditampilkan. Atur lokasinya di conf/gambar_config.php (lihat conf/gambar_config.contoh.php).</div>";
                            }
                            if(count($gambar)===0){
                                echo "<center>Belum ada gambar hasil pemeriksaan (radiologi, USG, EKG, dan sejenisnya) untuk pasien ini</center>";
                            }
                            $kelompok = array();
                            foreach($gambar as $g){
                                $kelompok[$g["label"]][] = $g;
                            }
                            foreach($kelompok as $label => $isi){
                                echo "<h6>".dk_h($label)." <small>(".count($isi).")</small></h6><div class='dk-galeri'>";
                                foreach($isi as $g){
                                    $u = dk_gambar_url($g["jenis"], $g["no_rawat"], $g["berkas"]);
                                    $cap = "<div class='dk-foto-ket'>".dk_h($g["no_rawat"]===$nr ? "Kunjungan ini" : $g["no_rawat"]).($g["ket"]!=="" ? "<br>".dk_h($g["ket"]) : "")."</div>";
                                    if(!$g["ada"]){
                                        echo "<div class='dk-foto'><div class='dk-foto-hilang'>Berkas tidak ditemukan di server</div>".$cap."</div>";
                                    }elseif($g["ext"]==="pdf"){
                                        echo "<div class='dk-foto'><a class='btn btn-default btn-sm waves-effect' target='_blank' rel='noopener' href='".dk_h($u)."'><i class='material-icons' style='vertical-align:middle'>picture_as_pdf</i> Buka PDF</a>".$cap."</div>";
                                    }else{
                                        echo "<div class='dk-foto'><a href='".dk_h($u)."' target='_blank' rel='noopener'><img loading='lazy' alt='".dk_h($label)."' src='".dk_h($u)."'></a>".$cap."</div>";
                                    }
                                }
                                echo "</div><hr>";
                            }
                        ?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_obat">
                        <?=dk_tabel_buka(array("Tanggal", "Obat", "Jumlah", "Aturan Pakai"))?>
                        <?php
                            foreach($obat as $o){
                                echo "<tr><td align='center'>".dk_h(dk_tgl_indo($o["tgl_perawatan"])." ".dk_jam_tampil($o["jam"]))."</td><td>".dk_h($o["nama_brng"])."</td><td align='center'>".dk_h($o["jml"])."</td><td>".dk_h($o["aturan"])."</td></tr>";
                            }
                            if(count($obat)===0){ echo dk_kosong(4, "Belum ada pemberian obat"); }
                        ?>
                        <?=dk_tabel_tutup()?>
                    </div>
                    <div role="tabpanel" class="tab-pane fade" id="tab_riwayat">
                        <?=dk_tabel_buka(array("Tanggal", "No.Rawat", "Jenis", "Poli", "Dokter", "Diagnosa", "Lihat"))?>
                        <?php
                            foreach($riwayat as $h){
                                echo "<tr><td align='center'>".dk_h(dk_tgl_indo($h["tgl_registrasi"]))."</td><td align='center'>".dk_h($h["no_rawat"])."</td><td align='center'>".dk_h($h["status_lanjut"])."</td>".
                                     "<td>".dk_h($h["nm_poli"])."</td><td>".dk_h($h["nm_dokter"])."</td><td>".dk_h($h["dx"])."</td>".
                                     "<td align='center'>".($h["no_rawat"]===$nr ? "<span class='dk-badge hijau'>Dibuka</span>" : "<a class='btn btn-default btn-xs waves-effect' href='".dk_h(dk_url("PasienDetail", array("no_rawat"=>$h["no_rawat"])))."'>Lihat</a>")."</td></tr>";
                            }
                        ?>
                        <?=dk_tabel_tutup()?>
                        <small>Kunjungan milik dokter lain hanya dapat dilihat (tidak dapat diubah).</small>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
