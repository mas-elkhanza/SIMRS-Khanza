<?php
    if(!function_exists("dk_kd")){
        exit;
    }
    $rw = dk_pasien_halaman();
    if($rw===null){
        return;
    }
    $kd       = dk_kd();
    $nr       = $rw["no_rawat"];
    $kesadaran= array("Compos Mentis","Somnolence","Sopor","Coma","Alert","Confusion","Voice","Pain","Unresponsive","Apatis","Delirium","Meninggal");
    $tabelOf  = array("ralan"=>"pemeriksaan_ralan", "ranap"=>"pemeriksaan_ranap");
    $kembali  = dk_url("DkSOAP", array("no_rawat"=>$nr));

    // ---------------------------------------------------------------- simpan / hapus
    if(dk_is_post()){
        $aksi  = dk_post("dk_aksi", 20);
        $jenis = dk_post_enum("jenis", array("ralan","ranap"), "ralan");
        $tbl   = $tabelOf[$jenis];
        if(!dk_token_ok()){
            dk_flash("danger", "Sesi formulir tidak valid, silahkan ulangi.");
        }elseif($aksi==="hapus"){
            $tgl = dk_post_tgl("tgl", "");
            $jam = dk_post_jam("jam", "");
            $n   = ($tgl!=="" && $jam!=="") ? dk_exec("delete from ".$tbl." where no_rawat=? and tgl_perawatan=? and jam_rawat=? and nip=?", "ssss", array($nr, $tgl, $jam, $kd)) : 0;
            dk_flash($n ? "success" : "warning", $n ? "Catatan dihapus." : "Catatan tidak ditemukan atau bukan catatan Anda.");
        }elseif($aksi==="simpan" || $aksi==="ubah"){
            $nilai = array(
                dk_post("suhu_tubuh", 5), dk_post("tensi", 8), dk_post("nadi", 3), dk_post("respirasi", 3), dk_post("tinggi", 5), dk_post("berat", 5),
                dk_post("spo2", 3), dk_post("gcs", 10), dk_post_enum("kesadaran", $kesadaran, "Compos Mentis"),
                dk_post("keluhan", 2000), dk_post("pemeriksaan", 2000), dk_post("alergi", 80)
            );
            $akhir = array(dk_post("rtl", 2000), dk_post("penilaian", 2000), dk_post("instruksi", 2000), dk_post("evaluasi", 2000));
            if($aksi==="ubah"){
                $tgl = dk_post_tgl("tgl", "");
                $jam = dk_post_jam("jam", "");
                $set = "suhu_tubuh=?,tensi=?,nadi=?,respirasi=?,tinggi=?,berat=?,spo2=?,gcs=?,kesadaran=?,keluhan=?,pemeriksaan=?,alergi=?,";
                $tp  = "ssssssssssss";
                $pr  = $nilai;
                if($jenis==="ralan"){
                    $set .= "lingkar_perut=?,";
                    $tp  .= "s";
                    $pr[] = dk_post("lingkar_perut", 5);
                }
                $set .= "rtl=?,penilaian=?,instruksi=?,evaluasi=? ";
                $tp  .= "ssss";
                $pr   = array_merge($pr, $akhir);
                $tp  .= "ssss";
                array_push($pr, $nr, $tgl, $jam, $kd);
                $n = ($tgl!=="" && $jam!=="") ? dk_exec("update ".$tbl." set ".$set."where no_rawat=? and tgl_perawatan=? and jam_rawat=? and nip=?", $tp, $pr) : 0;
                dk_flash($n!==false ? "success" : "danger", $n!==false ? "Catatan diperbarui." : "Gagal memperbarui catatan.");
            }else{
                $tgl = dk_post_tgl("tgl_perawatan", date("Y-m-d"));
                $jam = dk_post_jam("jam_rawat", date("H:i:s"));
                $kol = "no_rawat,tgl_perawatan,jam_rawat,suhu_tubuh,tensi,nadi,respirasi,tinggi,berat,spo2,gcs,kesadaran,keluhan,pemeriksaan,alergi,";
                $pr  = array_merge(array($nr, $tgl, $jam), $nilai);
                $tp  = "sssssssssssssss";
                if($jenis==="ralan"){
                    $kol .= "lingkar_perut,";
                    $tp  .= "s";
                    $pr[] = dk_post("lingkar_perut", 5);
                }
                $kol .= "rtl,penilaian,instruksi,evaluasi,nip";
                $tp  .= "sssss";
                $pr   = array_merge($pr, $akhir, array($kd));
                $ph   = rtrim(str_repeat("?,", count($pr)), ",");
                $n    = dk_exec("insert into ".$tbl."(".$kol.") values(".$ph.")", $tp, $pr);
                if($n!==false){
                    dk_flash("success", "Catatan tersimpan.");
                }elseif(dk_errno()===1062){
                    dk_flash("warning", "Sudah ada catatan pada tanggal dan jam yang sama. Ubah jam lalu simpan lagi.");
                }else{
                    dk_flash("danger", "Gagal menyimpan catatan.");
                }
            }
        }
        dk_go($kembali);
        return;
    }

    // ---------------------------------------------------------------- mode ubah
    $prm   = dk_param();
    $ubah  = null;
    if(isset($prm["ubah"]) && is_array($prm["ubah"])){
        $jn = (isset($prm["ubah"]["jenis"]) && $prm["ubah"]["jenis"]==="ranap") ? "ranap" : "ralan";
        $tg = isset($prm["ubah"]["tgl"]) ? (string)$prm["ubah"]["tgl"] : "";
        $jm = isset($prm["ubah"]["jam"]) ? (string)$prm["ubah"]["jam"] : "";
        if(dk_tgl_ok($tg) && dk_jam_ok($jm)){
            $ubah = dk_row("select * from ".$tabelOf[$jn]." where no_rawat=? and tgl_perawatan=? and jam_rawat=? and nip=?", "ssss", array($nr, $tg, dk_jam_norm($jm), $kd));
            if($ubah!==null){
                $ubah["jenis"] = $jn;
            }
        }
    }
    $jenisDefault = ($ubah!==null) ? $ubah["jenis"] : ($rw["status_lanjut"]==="Ranap" ? "ranap" : "ralan");
    $v = function($k, $d = "") use ($ubah){
        return ($ubah!==null && isset($ubah[$k])) ? $ubah[$k] : $d;
    };

    dk_banner($rw, "DkSOAP", "SOAP / CPPT");
?>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2><?=$ubah!==null ? "Ubah Catatan" : "Tambah Catatan"?> (SOAP / CPPT)</h2></div>
            <div class="body">
                <form method="POST" action="<?=dk_h($kembali)?>" id="formSoap">
                    <input type="hidden" name="no_rawat" value="<?=dk_h($nr)?>">
                    <?php if($ubah!==null){ ?>
                        <input type="hidden" name="tgl" value="<?=dk_h($ubah["tgl_perawatan"])?>">
                        <input type="hidden" name="jam" value="<?=dk_h($ubah["jam_rawat"])?>">
                    <?php } ?>
                    <div class="row clearfix">
                        <?=dk_f("select", "jenis", "Jenis catatan", $jenisDefault, array("col"=>"col-md-3 col-sm-6", "opts"=>array("ralan"=>"Rawat Jalan (SOAP)", "ranap"=>"Rawat Inap (CPPT)"), "attr"=>($ubah!==null ? "disabled" : "")))?>
                        <?php if($ubah!==null){ echo "<input type='hidden' name='jenis' value='".dk_h($ubah["jenis"])."'>"; } ?>
                        <?php if($ubah===null){ ?>
                            <?=dk_f("date", "tgl_perawatan", "Tanggal", date("Y-m-d"), array("col"=>"col-md-3 col-sm-6", "req"=>true))?>
                            <?=dk_f("time", "jam_rawat", "Jam", date("H:i:s"), array("col"=>"col-md-3 col-sm-6", "req"=>true, "step"=>1))?>
                        <?php } ?>
                    </div>
                    <div class="row clearfix">
                        <?=dk_f("text", "tensi", "Tensi (mmHg)", $v("tensi"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>8, "ph"=>"120/80"))?>
                        <?=dk_f("text", "nadi", "Nadi (/mnt)", $v("nadi"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>3))?>
                        <?=dk_f("text", "respirasi", "Respirasi (/mnt)", $v("respirasi"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>3))?>
                        <?=dk_f("text", "suhu_tubuh", "Suhu (°C)", $v("suhu_tubuh"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>5))?>
                        <?=dk_f("text", "spo2", "SpO2 (%)", $v("spo2"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>3))?>
                        <?=dk_f("text", "gcs", "GCS (E,V,M)", $v("gcs"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>10))?>
                    </div>
                    <div class="row clearfix">
                        <?=dk_f("text", "tinggi", "Tinggi (cm)", $v("tinggi"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>5))?>
                        <?=dk_f("text", "berat", "Berat (Kg)", $v("berat"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>5))?>
                        <?=dk_f("text", "lingkar_perut", "Lingkar perut (cm) (ralan)", $v("lingkar_perut"), array("col"=>"col-md-2 col-sm-4 col-xs-6", "max"=>5))?>
                        <?=dk_f("select", "kesadaran", "Kesadaran", $v("kesadaran", "Compos Mentis"), array("col"=>"col-md-3 col-sm-6", "opts"=>array_combine($kesadaran, $kesadaran)))?>
                        <?=dk_f("text", "alergi", "Alergi", $v("alergi"), array("col"=>"col-md-3 col-sm-6", "max"=>80))?>
                    </div>
                    <div class="row clearfix">
                        <?=dk_f("textarea", "keluhan", "S - Subjektif (keluhan)", $v("keluhan"), array("col"=>"col-md-6", "max"=>2000, "rows"=>4))?>
                        <?=dk_f("textarea", "pemeriksaan", "O - Objektif (pemeriksaan)", $v("pemeriksaan"), array("col"=>"col-md-6", "max"=>2000, "rows"=>4))?>
                        <?=dk_f("textarea", "penilaian", "A - Asesmen (penilaian)", $v("penilaian"), array("col"=>"col-md-6", "max"=>2000, "rows"=>4))?>
                        <?=dk_f("textarea", "rtl", "P - Plan (rencana tindak lanjut)", $v("rtl"), array("col"=>"col-md-6", "max"=>2000, "rows"=>4))?>
                        <?=dk_f("textarea", "instruksi", "Instruksi", $v("instruksi"), array("col"=>"col-md-6", "max"=>2000, "rows"=>3))?>
                        <?=dk_f("textarea", "evaluasi", "Evaluasi", $v("evaluasi"), array("col"=>"col-md-6", "max"=>2000, "rows"=>3))?>
                    </div>
                    <div class="row clearfix">
                        <?=dk_tombol_simpan($ubah!==null ? "Simpan Perubahan" : "Simpan", $ubah!==null ? "ubah" : "simpan")?>
                    </div>
                    <?php if($ubah!==null){ echo "<div style='margin-top:8px'><a class='btn btn-default waves-effect' href='".dk_h($kembali)."'>Batal</a></div>"; } ?>
                </form>
            </div>
        </div>
        <?php
            foreach(array("ralan"=>"Rawat Jalan (SOAP)", "ranap"=>"Rawat Inap (CPPT)") as $jn => $judul){
                $kolLing = ($jn==="ralan") ? "pem.lingkar_perut," : "'' as lingkar_perut,";
                $data    = dk_rows("select pem.tgl_perawatan,pem.jam_rawat,pem.suhu_tubuh,pem.tensi,pem.nadi,pem.respirasi,pem.spo2,pem.gcs,pem.kesadaran,pem.keluhan,pem.pemeriksaan,pem.penilaian,pem.rtl,pem.instruksi,pem.evaluasi,pem.tinggi,pem.berat,".$kolLing."pem.nip,".
                                   "ifnull(pegawai.nama,pem.nip) as nama_petugas from ".$tabelOf[$jn]." as pem left join pegawai on pegawai.nik=pem.nip where pem.no_rawat=? order by pem.tgl_perawatan desc,pem.jam_rawat desc", "s", array($nr));
        ?>
        <div class="card">
            <div class="header"><h2><?=dk_h($judul)?> <small>(<?=count($data)?> catatan)</small></h2></div>
            <div class="body">
                <?=dk_tabel_buka(array("Tanggal", "Petugas", "TTV", "S", "O", "A", "P", "Instruksi / Evaluasi", "Aksi"))?>
                <?php
                    foreach($data as $r){
                        $ttv  = "TD ".$r["tensi"]." | N ".$r["nadi"]." | RR ".$r["respirasi"]." | S ".$r["suhu_tubuh"]." | SpO2 ".$r["spo2"]." | GCS ".$r["gcs"]." | ".$r["kesadaran"];
                        $aksi = "";
                        if($r["nip"]===$kd){
                            $aksi = "<a class='btn btn-warning btn-xs waves-effect' href='".dk_h(dk_url("DkSOAP", array("no_rawat"=>$nr, "ubah"=>array("jenis"=>$jn, "tgl"=>$r["tgl_perawatan"], "jam"=>$r["jam_rawat"]))))."'>Ubah</a> ".
                                    dk_form_aksi("hapus", $nr, array("jenis"=>$jn, "tgl"=>$r["tgl_perawatan"], "jam"=>$r["jam_rawat"]), "Hapus", "btn-danger", "Hapus catatan ini?");
                        }
                        echo "<tr><td align='center'>".dk_h(dk_tgl_indo($r["tgl_perawatan"])." ".dk_jam_tampil($r["jam_rawat"]))."</td><td>".dk_h($r["nama_petugas"])."</td><td>".dk_h($ttv)."</td>".
                             "<td>".nl2br(dk_h($r["keluhan"]))."</td><td>".nl2br(dk_h($r["pemeriksaan"]))."</td><td>".nl2br(dk_h($r["penilaian"]))."</td><td>".nl2br(dk_h($r["rtl"]))."</td>".
                             "<td>".nl2br(dk_h(trim($r["instruksi"]."\n".$r["evaluasi"])))."</td><td align='center'>".$aksi."</td></tr>";
                    }
                    if(count($data)===0){ echo dk_kosong(9, "Belum ada catatan"); }
                ?>
                <?=dk_tabel_tutup()?>
            </div>
        </div>
        <?php } ?>
    </div>
</div>
