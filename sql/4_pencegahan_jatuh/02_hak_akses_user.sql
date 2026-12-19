-- =====================================================================
-- SIMRS Khanza - Hak akses 6 form Pelaksanaan Pencegahan Jatuh
-- Menambah 6 kolom hak akses pada tabel user (kolom ke-1232 s/d 1237 di DlgUser).
-- Aman dijalankan berulang : kolom yang sudah ada dilewati (termasuk kolom
-- Dewasa dari paket sebelumnya). Memakai information_schema + PREPARE (diuji di MariaDB).
-- Pilih dulu database SIMRS (USE nama_database;) sebelum menjalankan.
-- Jalankan SEBELUM aplikasi hasil patch akses.java / DlgUser.java dibuka.
-- =====================================================================
SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_dewasa` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_dewasa sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_dewasa');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_anak` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_anak sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_anak');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_lansia` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_lansia sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_lansia');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_neonatus` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_neonatus sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_neonatus');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_geriatri` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_geriatri sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_geriatri');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @sql := (SELECT IF(COUNT(*) = 0,
  'ALTER TABLE `user` ADD COLUMN `pelaksanaan_pencegahan_jatuh_psikiatri` enum(''true'',''false'') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL',
  'SELECT ''kolom pelaksanaan_pencegahan_jatuh_psikiatri sudah ada'' AS info')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user' AND COLUMN_NAME = 'pelaksanaan_pencegahan_jatuh_psikiatri');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Opsional : memberi hak akses langsung lewat SQL (id_user terenkripsi AES,
-- ganti 'admin' dengan user yang dimaksud; Admin Utama tidak perlu karena otomatis penuh) :
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_dewasa='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_anak='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_lansia='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_neonatus='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_geriatri='true' WHERE id_user=AES_ENCRYPT('admin','nur');
-- UPDATE `user` SET pelaksanaan_pencegahan_jatuh_psikiatri='true' WHERE id_user=AES_ENCRYPT('admin','nur');
