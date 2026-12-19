-- Kolom "Pemberi Informasi" (Dokter / Perawat) pada tabel persetujuan_penolakan_tindakan
-- AMAN DIULANG. Jalankan SEBELUM memasang SuratPersetujuanPenolakanTindakan.java yang baru.
-- Perlu MariaDB 10.0.2 ke atas (ADD COLUMN IF NOT EXISTS).

ALTER TABLE `persetujuan_penolakan_tindakan`
  ADD COLUMN IF NOT EXISTS `pemberi_informasi` varchar(50) NOT NULL DEFAULT '' AFTER `saksi_keluarga`;

ALTER TABLE `persetujuan_penolakan_tindakan`
  ADD COLUMN IF NOT EXISTS `jenis_pemberi_informasi` enum('Dokter','Perawat') NOT NULL DEFAULT 'Dokter' AFTER `pemberi_informasi`;

-- Data lama: pemberi informasi diisi nama dokter pelaksana (hanya baris yang masih kosong)
UPDATE `persetujuan_penolakan_tindakan` p
  INNER JOIN `dokter` d ON d.`kd_dokter` = p.`kd_dokter`
  SET p.`pemberi_informasi` = d.`nm_dokter`, p.`jenis_pemberi_informasi` = 'Dokter'
  WHERE p.`pemberi_informasi` = '';
