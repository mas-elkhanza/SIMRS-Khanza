-- =====================================================================
-- Pelaksanaan Informasi dan Edukasi : pilihan Metode edukasi (cabang rsph)
-- Form RMPelaksanaanInformasiEdukasi di cabang rsph menawarkan 7 pilihan Metode
-- (Ceramah, Diskusi, Demonstrasi, Simulasi, Observasi, Praktik Langsung, Lain-lain),
-- sedangkan kolom pelaksanaan_informasi_edukasi.metode_edukasi di sik.sql hanya
-- memuat 3 nilai pertama. Skrip ini memperluas kolom itu.
-- Aman dijalankan berulang : tidak berbuat apa-apa bila kolom sudah memuat "Lain-lain".
-- Data lama tidak berubah. Tabel latin1, jadi tanpa CHARACTER SET.
-- Pilih dulu database SIMRS (USE nama_database;) sebelum menjalankan.
-- =====================================================================
SET @sql := (SELECT IF(COUNT(*) = 1,
  'ALTER TABLE `pelaksanaan_informasi_edukasi` MODIFY COLUMN `metode_edukasi` enum(''Ceramah'',''Diskusi'',''Demonstrasi'',''Simulasi'',''Observasi'',''Praktik Langsung'',''Lain-lain'') NULL DEFAULT NULL',
  'SELECT ''kolom metode_edukasi sudah memuat Lain-lain'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'pelaksanaan_informasi_edukasi'
    AND COLUMN_NAME = 'metode_edukasi' AND COLUMN_TYPE NOT LIKE '%Lain-lain%');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
