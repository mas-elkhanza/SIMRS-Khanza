-- =====================================================================
-- SIMRS Khanza - Hak akses form Handover Pasien (SBAR)
-- Menambah 2 kolom hak akses pada tabel user :
--   handover          : input / ganti / hapus / cetak handover
--   validasi_handover : memvalidasi handover (juga boleh melihat status & riwayat)
-- Aman dijalankan berulang : kolom yang sudah ada dilewati.
-- Memakai information_schema + PREPARE (diuji di MariaDB).
-- Pilih dulu database SIMRS (USE nama_database;) sebelum menjalankan.
-- Jalankan SEBELUM aplikasi hasil patch akses.java / DlgUser.java dibuka.
-- =====================================================================
SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `handover` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom handover sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'handover');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `validasi_handover` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom validasi_handover sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'validasi_handover');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Opsional : memberi hak akses langsung lewat SQL (id_user terenkripsi AES,
-- ganti 'admin' dengan user yang dimaksud; Admin Utama tidak perlu karena otomatis penuh) :
-- UPDATE `user` SET handover='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET validasi_handover='true' WHERE id_user=AES_ENCRYPT('admin','nur');
