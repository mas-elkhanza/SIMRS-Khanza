-- =====================================================================
-- Jam pada Persetujuan Umum & Persetujuan/Penolakan Tindakan
-- Aman dijalankan berulang kali (hanya mengubah yang belum diubah).
-- Jalankan di database SIMRS (database yang sama dengan koneksi Khanza).
-- =====================================================================

-- 1) persetujuan_penolakan_tindakan.tanggal : DATE -> DATETIME
--    (data lama otomatis menjadi tanggal yang sama, jam 00:00:00)
SET @tipe := (SELECT DATA_TYPE FROM information_schema.COLUMNS
              WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='persetujuan_penolakan_tindakan' AND COLUMN_NAME='tanggal');
SET @q := IF(@tipe='date',
             'ALTER TABLE persetujuan_penolakan_tindakan MODIFY COLUMN tanggal datetime NULL DEFAULT NULL',
             'SELECT ''persetujuan_penolakan_tindakan.tanggal sudah bukan DATE - dilewati'' AS info');
PREPARE stmt FROM @q; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2) surat_persetujuan_umum.tanggal : DATE -> DATETIME
--    (bila sudah Anda ubah sendiri menjadi datetime, langkah ini dilewati)
SET @tipe := (SELECT DATA_TYPE FROM information_schema.COLUMNS
              WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='surat_persetujuan_umum' AND COLUMN_NAME='tanggal');
SET @q := IF(@tipe='date',
             'ALTER TABLE surat_persetujuan_umum MODIFY COLUMN tanggal datetime NOT NULL',
             'SELECT ''surat_persetujuan_umum.tanggal sudah bukan DATE - dilewati'' AS info');
PREPARE stmt FROM @q; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 3) waktu foto verifikasi diambil di webapp (jam di bawah foto pada surat cetak)
ALTER TABLE surat_persetujuan_umum_pembuat_pernyataan
    ADD COLUMN IF NOT EXISTS waktu_persetujuan datetime NULL DEFAULT NULL AFTER photo;

ALTER TABLE bukti_persetujuan_penolakan_tindakan_penerimainformasi
    ADD COLUMN IF NOT EXISTS waktu_persetujuan datetime NULL DEFAULT NULL AFTER photo;

ALTER TABLE bukti_persetujuan_penolakan_tindakan_saksikeluarga
    ADD COLUMN IF NOT EXISTS waktu_persetujuan datetime NULL DEFAULT NULL AFTER photo;
