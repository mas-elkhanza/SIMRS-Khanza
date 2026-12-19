-- =====================================================================
-- Perencanaan Pulang (Discharge Planning) pada Pengkajian Awal Keperawatan
-- Rawat Inap DEWASA dan KEBIDANAN (sama seperti Bayi/Anak dan Neonatus).
--
-- Menambah 7 kolom di AKHIR tabel (setelah kd_dokter), urutannya persis sama
-- dengan tabel penilaian_awal_keperawatan_ranap_bayi / _neonatus:
--   informasi_perencanaan_pulang, lama_ratarata, perencanaan_pulang,
--   kondisi_klinis_pulang, perawatan_lanjutan_dirumah,
--   cara_transportasi_pulang, transportasi_digunakan
--
-- Kolom dibuat NULL agar data lama tetap utuh (tampil kosong di form & cetak).
-- Aman dijalankan berulang kali (ADD COLUMN IF NOT EXISTS; butuh MariaDB 10.0.2+).
-- Jalankan di database SIMRS yang sama dengan koneksi Khanza, SEBELUM form baru dipakai.
-- Tabel Bayi/Anak dan Neonatus SUDAH punya kolom ini -> tidak disentuh.
-- =====================================================================

-- 1) Dewasa
ALTER TABLE `penilaian_awal_keperawatan_ranap`
    ADD COLUMN IF NOT EXISTS `informasi_perencanaan_pulang` enum('Ya','Tidak') NULL DEFAULT NULL AFTER `kd_dokter`,
    ADD COLUMN IF NOT EXISTS `lama_ratarata` varchar(3) NULL DEFAULT NULL AFTER `informasi_perencanaan_pulang`,
    ADD COLUMN IF NOT EXISTS `perencanaan_pulang` date NULL DEFAULT NULL AFTER `lama_ratarata`,
    ADD COLUMN IF NOT EXISTS `kondisi_klinis_pulang` varchar(100) NULL DEFAULT NULL AFTER `perencanaan_pulang`,
    ADD COLUMN IF NOT EXISTS `perawatan_lanjutan_dirumah` varchar(300) NULL DEFAULT NULL AFTER `kondisi_klinis_pulang`,
    ADD COLUMN IF NOT EXISTS `cara_transportasi_pulang` enum('Mandiri','Dibantu Sebagian','Dibantu Keseluruhan','Menggunakan Rostul','Menggunakan Brankar','Berjalan') NULL DEFAULT NULL AFTER `perawatan_lanjutan_dirumah`,
    ADD COLUMN IF NOT EXISTS `transportasi_digunakan` enum('Kendaraan Pribadi','Mobil Ambulance','Kendaraan Umum') NULL DEFAULT NULL AFTER `cara_transportasi_pulang`;

-- 2) Kebidanan
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap`
    ADD COLUMN IF NOT EXISTS `informasi_perencanaan_pulang` enum('Ya','Tidak') NULL DEFAULT NULL AFTER `kd_dokter`,
    ADD COLUMN IF NOT EXISTS `lama_ratarata` varchar(3) NULL DEFAULT NULL AFTER `informasi_perencanaan_pulang`,
    ADD COLUMN IF NOT EXISTS `perencanaan_pulang` date NULL DEFAULT NULL AFTER `lama_ratarata`,
    ADD COLUMN IF NOT EXISTS `kondisi_klinis_pulang` varchar(100) NULL DEFAULT NULL AFTER `perencanaan_pulang`,
    ADD COLUMN IF NOT EXISTS `perawatan_lanjutan_dirumah` varchar(300) NULL DEFAULT NULL AFTER `kondisi_klinis_pulang`,
    ADD COLUMN IF NOT EXISTS `cara_transportasi_pulang` enum('Mandiri','Dibantu Sebagian','Dibantu Keseluruhan','Menggunakan Rostul','Menggunakan Brankar','Berjalan') NULL DEFAULT NULL AFTER `perawatan_lanjutan_dirumah`,
    ADD COLUMN IF NOT EXISTS `transportasi_digunakan` enum('Kendaraan Pribadi','Mobil Ambulance','Kendaraan Umum') NULL DEFAULT NULL AFTER `cara_transportasi_pulang`;

-- 3) Pemeriksaan hasil: harus muncul 7 baris untuk tiap tabel (urutan kolom di akhir tabel)
SELECT TABLE_NAME, ORDINAL_POSITION, COLUMN_NAME, COLUMN_TYPE, IS_NULLABLE
FROM information_schema.COLUMNS
WHERE TABLE_SCHEMA=DATABASE()
  AND TABLE_NAME IN ('penilaian_awal_keperawatan_ranap','penilaian_awal_keperawatan_kebidanan_ranap')
  AND COLUMN_NAME IN ('informasi_perencanaan_pulang','lama_ratarata','perencanaan_pulang','kondisi_klinis_pulang',
                      'perawatan_lanjutan_dirumah','cara_transportasi_pulang','transportasi_digunakan')
ORDER BY TABLE_NAME, ORDINAL_POSITION;
