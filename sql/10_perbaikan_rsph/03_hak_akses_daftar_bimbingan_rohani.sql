-- 03_hak_akses_daftar_bimbingan_rohani.sql
-- Hak akses baru untuk menu "Daftar Bimbingan Rohani" (akses.java: daftar_bimbingan_rohani, dipakai DlgUser.java).
-- WAJIB dijalankan SEBELUM aplikasi versi ini dipakai: akses.java membaca kolom ini saat login.
-- Aman diulang. Database: rsph21022026 (ganti sesuai nama database Anda).

ALTER TABLE `user` ADD COLUMN IF NOT EXISTS `daftar_bimbingan_rohani` enum('true','false') DEFAULT NULL;

-- Opsional: beri hak menu ini kepada semua user yang sudah punya hak "Persetujuan Bimbingan Rohani & Mental".
-- Hapus tanda komentar (--) di bawah bila diperlukan. Admin Utama tidak perlu (selalu punya semua hak).
-- UPDATE `user` SET `daftar_bimbingan_rohani`='true' WHERE `permintaan_binrohtal`='true' AND `daftar_bimbingan_rohani` IS NULL;
