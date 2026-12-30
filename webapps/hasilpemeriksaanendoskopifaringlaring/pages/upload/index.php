<?php
// F-05 (#194): berkas di folder upload hanya disajikan untuk sesi modul yang sah.
// .htaccess menuliskan ulang setiap permintaan berkas ke index.php?f=<nama>.
if (session_status() === PHP_SESSION_NONE) { session_start(); }
$kunci_sesi = array('ses_admin_gambarpemeriksaanendoskopifaringlaring');
$sesi_sah = false;
foreach ($kunci_sesi as $k) { if (!empty($_SESSION[$k])) { $sesi_sah = true; break; } }
$berkas = isset($_GET["f"]) ? (string) $_GET["f"] : "";
if ($berkas === "") { header("Location: ../index.php"); exit; }
if (!$sesi_sah) { http_response_code(403); header("Content-Type: text/plain; charset=UTF-8"); echo "Akses ditolak"; exit; }
if (strpos($berkas, "\0") !== false || strpos($berkas, "..") !== false || strpos($berkas, "/") !== false || strpos($berkas, "\\") !== false) {
    http_response_code(400); exit("Nama berkas tidak valid");
}
$folder = realpath(__DIR__);
$real = realpath(__DIR__ . DIRECTORY_SEPARATOR . $berkas);
if ($folder === false || $real === false || strpos($real, $folder . DIRECTORY_SEPARATOR) !== 0 || !is_file($real)) {
    http_response_code(404); exit("Berkas tidak ditemukan");
}
$ext = strtolower(pathinfo($real, PATHINFO_EXTENSION));
$mime = array("jpg" => "image/jpeg", "jpeg" => "image/jpeg", "png" => "image/png", "gif" => "image/gif", "bmp" => "image/bmp", "webp" => "image/webp", "pdf" => "application/pdf");
if (!isset($mime[$ext])) { http_response_code(403); exit("Tipe berkas tidak diizinkan"); }
session_write_close();
header("Content-Type: " . $mime[$ext]);
header("Content-Length: " . filesize($real));
header("X-Content-Type-Options: nosniff");
header("Content-Security-Policy: default-src 'none'");
header("Cache-Control: private, no-store");
readfile($real);
exit;
