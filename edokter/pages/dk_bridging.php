<?php
    /* Status trigger bridging (hanya baca). Data dari bridging/log/status.json.php yang ditulis worker CLI. */
    if(!function_exists("dk_kd")){
        exit;
    }
    $berkas = __DIR__."/../bridging/log/status.json.php";
    $st     = null;
    if(is_file($berkas)){
        $teks = (string)@file_get_contents($berkas);
        $kepala = "<?php exit; ?>\n";
        if(strpos($teks, $kepala)===0){ $teks = substr($teks, strlen($kepala)); }
        $st = json_decode($teks, true);
    }
    $usia   = is_file($berkas) ? (time()-(int)filemtime($berkas)) : null;
    $hidup  = ($st!==null && $usia!==null && $usia<=300);
?>
<div class="block-header">
    <h2><center>STATUS BRIDGING</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="header"><h2>Worker trigger PHP</h2></div>
            <div class="body">
                <?php if(!is_array($st)){ ?>
                    <p>Worker belum pernah berjalan. Jalankan <code>php bridging_worker.php</code> di folder <code>edokter/bridging</code> (lihat <code>PANDUAN_BRIDGING.md</code>).</p>
                <?php }else{ ?>
                    <p>
                        Status: <strong style="color:<?=$hidup?"#2e7d32":"#c62828"?>"><?=$hidup ? "BERJALAN" : "TIDAK AKTIF"?></strong>
                        &nbsp;|&nbsp; Mode: <strong><?=dk_h(isset($st["mode"]) ? $st["mode"] : "-")?></strong>
                        <?php if(isset($st["mode"]) && $st["mode"]==="kering"){ ?>
                            <span class="label label-warning">hanya mencatat, tidak mengirim apa pun</span>
                        <?php } ?>
                        <br>Siklus terakhir: <?=dk_h(isset($st["siklus_terakhir"]) ? $st["siklus_terakhir"] : "-")?>
                        (<?=$usia!==null ? (int)$usia." detik lalu" : "-"?>)
                    </p>
                    <?=dk_tabel_buka(array("Layanan", "Terakhir jalan", "Diperiksa", "Terkirim", "Gagal", "Dilewati", "Galat"))?>
                    <?php
                        $ada = false;
                        if(isset($st["layanan"]) && is_array($st["layanan"])){
                            foreach($st["layanan"] as $kode => $l){
                                $ada = true;
                                $h = (isset($l["hasil"]) && is_array($l["hasil"])) ? $l["hasil"] : array();
                                $kirim = 0;
                                foreach($h as $k => $v){ if($k!=="diperiksa" && $k!=="gagal" && $k!=="dilewati"){ $kirim += (int)$v; } }
                                echo "<tr><td>".dk_h(isset($l["nama"]) ? $l["nama"] : $kode)."</td><td>".dk_h(isset($l["terakhir"]) ? $l["terakhir"] : "-")."</td><td>".(int)(isset($h["diperiksa"]) ? $h["diperiksa"] : 0)."</td><td>".$kirim."</td><td>".(int)(isset($h["gagal"]) ? $h["gagal"] : 0)."</td><td>".(int)(isset($h["dilewati"]) ? $h["dilewati"] : 0)."</td><td>".dk_h(isset($l["galat"]) ? $l["galat"] : "")."</td></tr>";
                            }
                        }
                        if(!$ada){ echo dk_kosong(7, "Belum ada layanan yang aktif di conf/bridging_config.php"); }
                    ?>
                    <?=dk_tabel_tutup()?>
                <?php } ?>
                <p class="text-muted" style="margin-top:10px;">Halaman ini hanya menampilkan ringkasan. Rincian (tanpa data pribadi pasien) ada di berkas log pada folder <code>edokter/bridging/log</code> di server.</p>
            </div>
        </div>
    </div>
</div>
