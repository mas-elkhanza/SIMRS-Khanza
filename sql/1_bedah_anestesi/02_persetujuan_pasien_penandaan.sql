-- =====================================================================
--  Persetujuan Pasien / Yang Mewakili - Penandaan Lokasi Luka
--  (pola sama dengan antripelaksanaanedukasi & bukti_pelaksanaan_informasi_edukasi)
--
--  Jalankan SETELAH 01_tabel_baru.sql (tabel penandaan_lokasi_luka harus sudah ada).
--  Aman dijalankan ulang (IF NOT EXISTS).
-- =====================================================================

-- Antrian : data penandaan yang sedang dikirim ke layar pasien/wali (isi 1 baris saja)
CREATE TABLE IF NOT EXISTS `antripenandaanlokasiluka`  (
  `no_rawat` varchar(17) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `tanggal` datetime NULL DEFAULT NULL
) ENGINE = MyISAM CHARACTER SET = latin1 COLLATE = latin1_swedish_ci ROW_FORMAT = Dynamic;

-- Bukti : foto pasien/wali saat menyatakan persetujuan (path file di webapps/penandaanlokasiluka)
-- Ikut terhapus/berubah otomatis jika data penandaan dihapus/diubah tanggalnya.
CREATE TABLE IF NOT EXISTS `bukti_penandaan_lokasi_luka`  (
  `no_rawat` varchar(17) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `tanggal` datetime NOT NULL,
  `photo` varchar(500) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  PRIMARY KEY (`no_rawat`, `tanggal`) USING BTREE,
  CONSTRAINT `bukti_penandaan_lokasi_luka_ibfk_1` FOREIGN KEY (`no_rawat`, `tanggal`) REFERENCES `penandaan_lokasi_luka` (`no_rawat`, `tanggal`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = latin1 COLLATE = latin1_swedish_ci ROW_FORMAT = Dynamic;
