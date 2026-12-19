-- =====================================================================
-- SIMRS Khanza - RS Asri Medika
-- Tabel baru untuk form formulir bedah/anestesi (RM.29.1 & RM.34)
-- Sesuai skema sik141126.sql : ENGINE InnoDB, latin1 / latin1_swedish_ci
-- (kolom no_rawat/kd_dokter/nip harus latin1 agar foreign key bisa dibuat)
--
-- Tabel yang SUDAH ADA di database dan dipakai apa adanya (tidak diubah):
--   penandaan_lokasi_luka, catatan_durante_anestesi, catatan_observasi_ruang_pulih
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. Skor PADSS (Post Anesthesia Discharge Scoring System)
--    Strukturnya mengikuti skor_aldrette_pasca_anestesi. Kolom skala
--    memakai varchar (bukan enum) supaya teks pilihan bisa diubah
--    tanpa ALTER TABLE.
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `skor_padss_pasca_anestesi`  (
  `no_rawat` varchar(17) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `tanggal` datetime NOT NULL,
  `penilaian_skala1` varchar(100) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `penilaian_nilai1` tinyint(4) NULL DEFAULT NULL,
  `penilaian_skala2` varchar(100) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `penilaian_nilai2` tinyint(4) NULL DEFAULT NULL,
  `penilaian_skala3` varchar(100) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `penilaian_nilai3` tinyint(4) NULL DEFAULT NULL,
  `penilaian_skala4` varchar(100) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `penilaian_nilai4` tinyint(4) NULL DEFAULT NULL,
  `penilaian_skala5` varchar(100) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `penilaian_nilai5` tinyint(4) NULL DEFAULT NULL,
  `penilaian_totalnilai` tinyint(4) NULL DEFAULT NULL,
  `keluar` varchar(200) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `instruksi` varchar(250) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  `kd_dokter` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `nip` varchar(20) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  PRIMARY KEY (`no_rawat`, `tanggal`) USING BTREE,
  INDEX `kd_dokter`(`kd_dokter`) USING BTREE,
  INDEX `nip`(`nip`) USING BTREE,
  CONSTRAINT `skor_padss_pasca_anestesi_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `skor_padss_pasca_anestesi_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `skor_padss_pasca_anestesi_ibfk_3` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = latin1 COLLATE = latin1_swedish_ci ROW_FORMAT = Dynamic;

-- ---------------------------------------------------------------------
-- 2. Goresan spidol pada gambar tubuh (Penandaan Lokasi Luka)
--    penandaan_lokasi_luka.lokasi_gambar hanya varchar(500), tidak cukup
--    untuk menyimpan coretan, jadi coretan disimpan di tabel pendamping
--    ini (satu baris per gambar yang dicoret).
--    goresan : teks, tiap goresan dipisah '|' , format
--              WARNAHEX,TEBAL:x,y;x,y;...   (x,y = rasio 0..1 terhadap gambar)
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `penandaan_lokasi_luka_goresan`  (
  `no_rawat` varchar(17) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `tanggal` datetime NOT NULL,
  `gambar` varchar(30) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `goresan` mediumtext CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  PRIMARY KEY (`no_rawat`, `tanggal`, `gambar`) USING BTREE,
  CONSTRAINT `penandaan_lokasi_luka_goresan_ibfk_1` FOREIGN KEY (`no_rawat`, `tanggal`) REFERENCES `penandaan_lokasi_luka` (`no_rawat`, `tanggal`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = latin1 COLLATE = latin1_swedish_ci ROW_FORMAT = Dynamic;

-- ---------------------------------------------------------------------
-- 3. Hak akses (tabel user). Aman dijalankan berulang (ADD COLUMN IF NOT EXISTS). Setelah ini ubah juga
--    patch/DlgUser.diff (checkbox + INSERT/UPDATE user) -- lihat PETUNJUK_INTEGRASI.md
-- ---------------------------------------------------------------------
ALTER TABLE `user`
  ADD COLUMN IF NOT EXISTS `skor_padss_pasca_anestesi` enum('true','false') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `penandaan_lokasi_luka` enum('true','false') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `catatan_durante_anestesi` enum('true','false') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `catatan_observasi_ruang_pulih` enum('true','false') CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL;

-- Memberi hak akses langsung lewat SQL (alternatif bila belum memakai DlgUser baru);
-- id_user terenkripsi AES, ganti 'admin' dengan user yang dimaksud:
-- UPDATE `user` SET skor_padss_pasca_anestesi='true', penandaan_lokasi_luka='true',
--        catatan_durante_anestesi='true', catatan_observasi_ruang_pulih='true'
--  WHERE id_user=AES_ENCRYPT('admin','nur');
