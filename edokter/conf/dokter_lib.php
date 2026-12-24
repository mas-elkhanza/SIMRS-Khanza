<?php
    /*
     * Pustaka bersama modul dokter E-Dokter.
     * - Semua query memakai prepared statement (tidak menyusun SQL dari input).
     * - Setiap form memakai token CSRF.
     * - Dokter hanya boleh membuka pasien miliknya (DPJP/pemeriksa pada reg_periksa atau dpjp_ranap).
     */

    // true  : dokter boleh MELIHAT (hanya baca) riwayat semua kunjungan pasien yang pernah ia tangani
    // false : dokter hanya melihat kunjungan miliknya sendiri
    if(!defined('DK_RIWAYAT_SEMUA_KUNJUNGAN')){
        define('DK_RIWAYAT_SEMUA_KUNJUNGAN', true);
    }

    function dk_kd(){
        if(!isset($_SESSION["ses_dokter"])){
            return "";
        }
        $kd = encrypt_decrypt($_SESSION["ses_dokter"], "d");
        return $kd===false ? "" : (string)$kd;
    }

    function dk_h($teks){
        return htmlspecialchars((string)$teks, ENT_QUOTES | ENT_SUBSTITUTE, "UTF-8");
    }

    /* ---------------------------------------------------------------- koneksi & query */

    function dk_db(){
        static $konek = null;
        if($konek===null){
            mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);
            $konek = bukakoneksi();
        }
        return $konek;
    }

    function dk_catat_error($e, $sql){
        $GLOBALS["dk_err_no"]  = (int)$e->getCode();
        $GLOBALS["dk_err_msg"] = $e->getMessage();
        error_log("[edokter] ".$e->getMessage()." | ".substr(preg_replace('/\s+/', ' ', $sql), 0, 200));
    }

    function dk_errno(){
        return isset($GLOBALS["dk_err_no"]) ? $GLOBALS["dk_err_no"] : 0;
    }

    // Menjalankan SELECT, mengembalikan array baris (array asosiatif). Gagal => array kosong.
    function dk_rows($sql, $tipe = "", $param = array()){
        $GLOBALS["dk_err_no"] = 0;
        try{
            $st = mysqli_prepare(dk_db(), $sql);
            if($tipe!==""){
                mysqli_stmt_bind_param($st, $tipe, ...$param);
            }
            mysqli_stmt_execute($st);
            $hasil = mysqli_stmt_get_result($st);
            $baris = array();
            if($hasil){
                while($r = mysqli_fetch_assoc($hasil)){
                    $baris[] = $r;
                }
            }
            mysqli_stmt_close($st);
            return $baris;
        }catch(Exception $e){
            dk_catat_error($e, $sql);
            return array();
        }
    }

    function dk_row($sql, $tipe = "", $param = array()){
        $baris = dk_rows($sql, $tipe, $param);
        return count($baris)>0 ? $baris[0] : null;
    }

    function dk_one($sql, $tipe = "", $param = array(), $default = null){
        $r = dk_row($sql, $tipe, $param);
        if($r===null){
            return $default;
        }
        $nilai = reset($r);
        return $nilai===null ? $default : $nilai;
    }

    // INSERT/UPDATE/DELETE. Mengembalikan jumlah baris terpengaruh, atau false jika gagal.
    function dk_exec($sql, $tipe = "", $param = array()){
        $GLOBALS["dk_err_no"] = 0;
        try{
            $st = mysqli_prepare(dk_db(), $sql);
            if($tipe!==""){
                mysqli_stmt_bind_param($st, $tipe, ...$param);
            }
            mysqli_stmt_execute($st);
            $n = mysqli_stmt_affected_rows($st);
            mysqli_stmt_close($st);
            return $n;
        }catch(Exception $e){
            dk_catat_error($e, $sql);
            return false;
        }
    }

    function dk_begin(){
        mysqli_begin_transaction(dk_db());
    }

    function dk_commit(){
        mysqli_commit(dk_db());
    }

    function dk_rollback(){
        try{
            mysqli_rollback(dk_db());
        }catch(Exception $e){
        }
    }

    // Nomor urut harian: prefix + nomor (mis. PK202612240001). $kolom/$tabel/$digit hanya konstanta internal.
    function dk_nomor($tabel, $kolom, $prefix, $digit, $syarat, $tipe, $param){
        $maks = (int)dk_one("select ifnull(max(convert(right($tabel.$kolom,$digit),signed)),0) from $tabel where $syarat", $tipe, $param, 0);
        return $prefix.str_pad((string)($maks+1), $digit, "0", STR_PAD_LEFT);
    }

    /* ---------------------------------------------------------------- CSRF, flash, redirect */

    function dk_token(){
        if(empty($_SESSION["dk_csrf"])){
            $_SESSION["dk_csrf"] = bin2hex(random_bytes(24));
        }
        return $_SESSION["dk_csrf"];
    }

    function dk_field_token(){
        return "<input type='hidden' name='dk_token' value='".dk_h(dk_token())."'>";
    }

    function dk_is_post(){
        return isset($_SERVER["REQUEST_METHOD"]) && $_SERVER["REQUEST_METHOD"]==="POST" && isset($_POST["dk_aksi"]);
    }

    function dk_token_ok(){
        return isset($_POST["dk_token"], $_SESSION["dk_csrf"]) && hash_equals((string)$_SESSION["dk_csrf"], (string)$_POST["dk_token"]);
    }

    function dk_flash($tipe, $pesan){
        $_SESSION["dk_flash"] = array($tipe, $pesan);
    }

    function dk_flash_tampil(){
        if(!empty($_SESSION["dk_flash"])){
            $tipe  = $_SESSION["dk_flash"][0];
            $pesan = $_SESSION["dk_flash"][1];
            unset($_SESSION["dk_flash"]);
            if(!in_array($tipe, array("success","danger","warning","info"), true)){
                $tipe = "info";
            }
            echo "<div class='alert alert-".$tipe."' style='margin-bottom:15px;'>".dk_h($pesan)."</div>";
        }
    }

    function dk_go($url){
        echo "<script>window.location.replace(".json_encode($url, JSON_HEX_TAG | JSON_HEX_AMP | JSON_HEX_APOS | JSON_HEX_QUOT).");</script>";
    }

    /* ---------------------------------------------------------------- parameter terenkripsi (iyem) */

    function dk_url($act, $param = array()){
        $url = "index.php?act=".rawurlencode($act);
        if(count($param)>0){
            $url .= "&iyem=".rawurlencode(encrypt_decrypt(json_encode($param), "e"));
        }
        return $url;
    }

    function dk_param(){
        if(!isset($_GET["iyem"])){
            return array();
        }
        $plain = encrypt_decrypt((string)$_GET["iyem"], "d");
        $data  = $plain===false ? null : json_decode($plain, true);
        return is_array($data) ? $data : array();
    }

    /* ---------------------------------------------------------------- bersihkan input */

    function dk_post($nama, $maks = 255, $default = ""){
        if(!isset($_POST[$nama]) || is_array($_POST[$nama])){
            return $default;
        }
        $teks = (string)$_POST[$nama];
        $teks = preg_replace('/[\x00-\x08\x0B\x0C\x0E-\x1F\x7F]/', '', $teks);
        $teks = str_replace("\r\n", "\n", $teks);
        $teks = trim($teks);
        if($maks>0 && mb_strlen($teks, "UTF-8")>$maks){
            $teks = mb_substr($teks, 0, $maks, "UTF-8");
        }
        return $teks;
    }

    function dk_post_enum($nama, $boleh, $default){
        $nilai = dk_post($nama, 100, $default);
        return in_array($nilai, $boleh, true) ? $nilai : $default;
    }

    function dk_tgl_ok($teks){
        if(!preg_match('/^\d{4}-\d{2}-\d{2}$/', (string)$teks)){
            return false;
        }
        $p = explode("-", $teks);
        return checkdate((int)$p[1], (int)$p[2], (int)$p[0]);
    }

    function dk_jam_ok($teks){
        return (bool)preg_match('/^([01]\d|2[0-3]):[0-5]\d(:[0-5]\d)?$/', (string)$teks);
    }

    function dk_jam_norm($teks){
        return strlen($teks)===5 ? $teks.":00" : $teks;
    }

    function dk_post_tgl($nama, $default){
        $t = dk_post($nama, 10, "");
        return dk_tgl_ok($t) ? $t : $default;
    }

    function dk_post_jam($nama, $default){
        $t = dk_post($nama, 8, "");
        return dk_jam_ok($t) ? dk_jam_norm($t) : $default;
    }

    function dk_tgl_get($nama, $default){
        $t = isset($_GET[$nama]) && !is_array($_GET[$nama]) ? (string)$_GET[$nama] : "";
        return dk_tgl_ok($t) ? $t : $default;
    }

    function dk_tgl_indo($tgl){
        if(!$tgl || $tgl==="0000-00-00"){
            return "-";
        }
        $p = explode("-", substr($tgl, 0, 10));
        return count($p)===3 ? $p[2]."-".$p[1]."-".$p[0] : $tgl;
    }

    function dk_jam_tampil($jam){
        return ($jam && $jam!=="00:00:00") ? substr($jam, 0, 5) : "";
    }

    /* ---------------------------------------------------------------- hak lihat pasien */

    // Mengembalikan data kunjungan + pasien, atau null bila bukan pasien milik dokter yang login.
    // $riwayat=true : boleh membuka kunjungan lain milik pasien yang pernah ditangani dokter (hanya lihat).
    function dk_pasien($no_rawat, $riwayat = false){
        $kd = dk_kd();
        if($no_rawat==="" || $kd===""){
            return null;
        }
        $kolom = "select reg_periksa.no_rawat,reg_periksa.no_reg,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.kd_dokter,".
                 "reg_periksa.no_rkm_medis,reg_periksa.kd_poli,reg_periksa.stts,reg_periksa.status_lanjut,reg_periksa.kd_pj,reg_periksa.umurdaftar,reg_periksa.sttsumur,".
                 "pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.alamat,pasien.no_tlp,pasien.no_ktp,pasien.pekerjaan,pasien.gol_darah,pasien.nm_ibu,".
                 "poliklinik.nm_poli,penjab.png_jawab,dokter.nm_dokter,".
                 "(reg_periksa.kd_dokter=? or exists(select 1 from dpjp_ranap where dpjp_ranap.no_rawat=reg_periksa.no_rawat and dpjp_ranap.kd_dokter=?)) as milik ".
                 "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis ".
                 "left join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli left join penjab on reg_periksa.kd_pj=penjab.kd_pj ".
                 "left join dokter on reg_periksa.kd_dokter=dokter.kd_dokter ";
        $milik = "(reg_periksa.kd_dokter=? or exists(select 1 from dpjp_ranap where dpjp_ranap.no_rawat=reg_periksa.no_rawat and dpjp_ranap.kd_dokter=?))";
        if($riwayat && DK_RIWAYAT_SEMUA_KUNJUNGAN){
            $r = dk_row($kolom."where reg_periksa.no_rawat=? and exists(select 1 from reg_periksa as rp2 where rp2.no_rkm_medis=reg_periksa.no_rkm_medis and ".
                        "(rp2.kd_dokter=? or exists(select 1 from dpjp_ranap as dp2 where dp2.no_rawat=rp2.no_rawat and dp2.kd_dokter=?)))",
                        "sssss", array($kd, $kd, $no_rawat, $kd, $kd));
        }else{
            $r = dk_row($kolom."where reg_periksa.no_rawat=? and ".$milik, "sssss", array($kd, $kd, $no_rawat, $kd, $kd));
        }
        if($r!==null){
            $r["milik"] = ((int)$r["milik"]===1);
        }
        return $r;
    }

    // Pasien yang dibuka halaman modul (wajib milik dokter). Menampilkan pesan dan mengembalikan null bila tidak berhak.
    function dk_pasien_halaman($riwayat = false){
        $prm      = dk_param();
        $no_rawat = isset($prm["no_rawat"]) ? (string)$prm["no_rawat"] : "";
        if($no_rawat==="" && isset($_POST["no_rawat"]) && !is_array($_POST["no_rawat"])){
            $no_rawat = (string)$_POST["no_rawat"];
        }
        $rw = dk_pasien($no_rawat, $riwayat);
        if($rw===null){
            echo "<div class='block-header'><h2><center>PASIEN TIDAK DITEMUKAN</center></h2></div>".
                 "<div class='card'><div class='body'><center>Pasien tidak ditemukan atau bukan pasien Anda.<br><br>".
                 "<a class='btn btn-primary waves-effect' href='index.php?act=Kunjungan'>Kembali ke Kunjungan Pasien</a></center></div></div>";
        }
        return $rw;
    }

    function dk_umur($rw){
        if($rw["umurdaftar"]===null || $rw["umurdaftar"]===""){
            return "-";
        }
        return $rw["umurdaftar"]." ".$rw["sttsumur"];
    }

    function dk_menu_modul(){
        return array(
            "PasienDetail" => array("assignment_ind", "Ringkasan"),
            "DkSOAP"       => array("edit", "SOAP / CPPT"),
            "DkCatatan"    => array("note", "Catatan Dokter"),
            "DkDiagnosa"   => array("local_hospital", "Diagnosa & Prosedur"),
            "DkTindakan"   => array("healing", "Tindakan"),
            "DkResep"      => array("local_pharmacy", "Resep"),
            "DkLab"        => array("science", "Permintaan Lab"),
            "DkRad"        => array("photo_camera", "Permintaan Radiologi"),
            "DkResume"     => array("description", "Resume Medis"),
            "DkSurat"      => array("mail", "Surat"),
            "DkOperasi"    => array("airline_seat_flat", "Operasi"),
            "DkEdukasi"    => array("school", "Edukasi")
        );
    }

    // Kartu identitas pasien + tombol pindah antar modul.
    function dk_banner($rw, $aktif, $judul){
        echo "<div class='block-header'><h2><center>".dk_h($judul)."</center></h2></div>";
        dk_flash_tampil();
        echo "<div class='card'><div class='body'>".
             "<div class='row clearfix'>".
             "<div class='col-md-4'><b>".dk_h($rw["nm_pasien"])."</b><br><small>No.RM : ".dk_h($rw["no_rkm_medis"])."</small></div>".
             "<div class='col-md-3'><small>No.Rawat</small><br>".dk_h($rw["no_rawat"])."</div>".
             "<div class='col-md-2'><small>JK / Umur</small><br>".dk_h($rw["jk"])." / ".dk_h(dk_umur($rw))."</div>".
             "<div class='col-md-3'><small>".dk_h($rw["status_lanjut"])." - ".dk_h($rw["nm_poli"])."</small><br>".dk_h($rw["png_jawab"])."</div>".
             "</div>";
        if($rw["milik"]){
            echo "<div class='dk-nav'>";
            foreach(dk_menu_modul() as $act => $m){
                $kelas = ($act===$aktif) ? "btn-primary" : "btn-default";
                echo "<a href='".dk_h(dk_url($act, array("no_rawat"=>$rw["no_rawat"])))."' class='btn ".$kelas." btn-sm waves-effect'>".
                     "<i class='material-icons' style='font-size:16px;vertical-align:middle;'>".$m[0]."</i> ".dk_h($m[1])."</a>";
            }
            echo "</div>";
        }else{
            echo "<div class='alert alert-warning' style='margin:10px 0 0 0;'>Kunjungan ini milik dokter lain: hanya dapat dilihat (riwayat).</div>";
        }
        echo "</div></div>";
    }

    /* ---------------------------------------------------------------- komponen form */

    // $o: req, max, opts (nilai=>label), rows, col, ph, step, min, maks_nilai, attr
    function dk_f($tipe, $nama, $label, $nilai = "", $o = array()){
        $col  = isset($o["col"]) ? $o["col"] : "col-md-6";
        $req  = !empty($o["req"]) ? " required" : "";
        $attr = isset($o["attr"]) ? " ".$o["attr"] : "";
        $maks = isset($o["max"]) ? " maxlength='".(int)$o["max"]."'" : "";
        $ph   = isset($o["ph"]) ? " placeholder='".dk_h($o["ph"])."'" : "";
        $id   = isset($o["id"]) ? $o["id"] : "f_".$nama;
        $h    = "<div class='".$col."'><div class='form-group'><label for='".dk_h($id)."'>".dk_h($label).(!empty($o["req"]) ? " <span style='color:#e91e63'>*</span>" : "")."</label>";
        if($tipe==="textarea"){
            $rows = isset($o["rows"]) ? (int)$o["rows"] : 3;
            $h .= "<div class='form-line'><textarea class='form-control' rows='".$rows."' name='".dk_h($nama)."' id='".dk_h($id)."'".$maks.$ph.$req.$attr.">".dk_h($nilai)."</textarea></div>";
        }elseif($tipe==="select"){
            $h .= "<select class='form-control ms' name='".dk_h($nama)."' id='".dk_h($id)."'".$req.$attr.">";
            foreach($o["opts"] as $v => $t){
                $h .= "<option value='".dk_h($v)."'".(((string)$v===(string)$nilai) ? " selected" : "").">".dk_h($t)."</option>";
            }
            $h .= "</select>";
        }else{
            $ekstra = "";
            if(isset($o["step"])){ $ekstra .= " step='".dk_h($o["step"])."'"; }
            if(isset($o["min"])){ $ekstra .= " min='".dk_h($o["min"])."'"; }
            if(isset($o["maks_nilai"])){ $ekstra .= " max='".dk_h($o["maks_nilai"])."'"; }
            $h .= "<div class='form-line'><input class='form-control' type='".dk_h($tipe)."' name='".dk_h($nama)."' id='".dk_h($id)."' value='".dk_h($nilai)."'".$maks.$ph.$ekstra.$req.$attr."></div>";
        }
        return $h."</div></div>";
    }

    function dk_tombol_simpan($label = "Simpan", $nama_aksi = "simpan"){
        return "<input type='hidden' name='dk_aksi' value='".dk_h($nama_aksi)."'>".dk_field_token().
               "<div class='col-md-12'><button type='submit' class='btn btn-success waves-effect'>".dk_h($label)."</button></div>";
    }

    function dk_tabel_buka($kolom, $kelas = ""){
        $h = "<div class='table-responsive'><table class='table table-bordered table-striped table-hover ".$kelas."'><thead><tr>";
        foreach($kolom as $k){
            $h .= "<th><center>".dk_h($k)."</center></th>";
        }
        return $h."</tr></thead><tbody>";
    }

    function dk_tabel_tutup(){
        return "</tbody></table></div>";
    }

    function dk_kosong($jumlah_kolom, $pesan = "Belum ada data"){
        return "<tr><td colspan='".(int)$jumlah_kolom."'><center>".dk_h($pesan)."</center></td></tr>";
    }

    // Form kecil untuk tombol aksi per baris (hapus dsb.) dengan token CSRF.
    function dk_form_aksi($aksi, $no_rawat, $isi_hidden, $label, $kelas = "btn-danger", $konfirmasi = "Yakin?"){
        $h = "<form method='POST' style='display:inline' onsubmit=\"return confirm('".dk_h($konfirmasi)."');\">".dk_field_token().
             "<input type='hidden' name='dk_aksi' value='".dk_h($aksi)."'><input type='hidden' name='no_rawat' value='".dk_h($no_rawat)."'>";
        foreach($isi_hidden as $k => $v){
            $h .= "<input type='hidden' name='".dk_h($k)."' value='".dk_h($v)."'>";
        }
        return $h."<button type='submit' class='btn btn-xs ".$kelas." waves-effect'>".dk_h($label)."</button></form>";
    }

    /* ---------------------------------------------------------------- bantuan halaman modul */

    // True bila halaman dibuka untuk satu kunjungan (no_rawat ada di tautan atau di POST).
    function dk_ada_no_rawat(){
        $prm = dk_param();
        if(isset($prm["no_rawat"]) && $prm["no_rawat"]!==""){
            return true;
        }
        return isset($_POST["no_rawat"]) && !is_array($_POST["no_rawat"]) && $_POST["no_rawat"]!=="";
    }

    function dk_bersih_arr($a, $dalam){
        $o = array();
        $n = 0;
        foreach($a as $k => $v){
            if(++$n>200){
                break;
            }
            $k = (string)$k;
            if(!preg_match('/^[A-Za-z0-9_.\-]{1,20}$/', $k)){
                continue;
            }
            if(is_array($v)){
                if($dalam<3){
                    $o[$k] = dk_bersih_arr($v, $dalam+1);
                }
            }else{
                $t = preg_replace('/[\x00-\x08\x0B\x0C\x0E-\x1F\x7F]/', '', (string)$v);
                $o[$k] = trim(mb_substr(str_replace("\r\n", "\n", $t), 0, 500, "UTF-8"));
            }
        }
        return $o;
    }

    // Ambil larik bersarang dari POST (mis. ob[0][kode]); hanya kunci alfanumerik, kedalaman maks 3.
    function dk_post_arr($nama){
        if(!isset($_POST[$nama]) || !is_array($_POST[$nama])){
            return array();
        }
        return dk_bersih_arr($_POST[$nama], 0);
    }

    // Angka desimal dari input (titik atau koma); null bila bukan angka.
    function dk_angka($teks){
        $teks = str_replace(",", ".", trim((string)$teks));
        if($teks==="" || !preg_match('/^[0-9]{1,9}(\.[0-9]{1,6})?$/', $teks)){
            return null;
        }
        return (float)$teks;
    }

    // Tanggal 'yyyy-mm-dd' di kolom nol (belum diisi) pada tabel Khanza.
    function dk_nol_tgl($t){
        return $t===null || $t==="" || $t==="0000-00-00";
    }

    // Nilai enum sebuah kolom, dibaca dari skema database yang sedang dipakai (urut sesuai definisi).
    function dk_enum_nilai($tabel, $kolom){
        $r = dk_row("select column_type as t from information_schema.columns where table_schema=database() and table_name=? and column_name=?", "ss", array($tabel, $kolom));
        $hasil = array();
        if($r!==null && preg_match_all("/'((?:[^']|'')*)'/", $r["t"], $m)){
            foreach($m[1] as $v){
                $hasil[] = str_replace("''", "'", $v);
            }
        }
        return $hasil;
    }

    // Status ralan/ranap sesuai status_lanjut kunjungan (huruf kecil untuk kolom enum 'ralan','ranap')
    function dk_status_kecil($rw){
        return $rw["status_lanjut"]==="Ranap" ? "ranap" : "ralan";
    }
?>
