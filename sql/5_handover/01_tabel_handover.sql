-- =====================================================================
-- SIMRS Khanza - Form Handover Pasien (SBAR) : tabel handover + validasi_handover
-- Sesuai skema sik161126.sql : ENGINE InnoDB, latin1 (kolom no_rawat / nip harus latin1
-- agar foreign key ke reg_periksa dan petugas bisa dibuat).
-- Aman dijalankan berulang (CREATE TABLE IF NOT EXISTS). Pilih dulu database SIMRS
-- (USE nama_database;) sebelum menjalankan.
-- =====================================================================

-- ---------------------------------------------------------------------
-- handover : isi sama persis dengan handover.sql contoh Anda
--   shift / nip   = petugas SHIFT KELUAR (yang menyerahkan)
--   shift2 / nip2 = petugas SHIFT MASUK  (yang menerima)
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `handover` (
  `no_rawat` varchar(17) NOT NULL,
  `tgl_perawatan` date NOT NULL,
  `jam_rawat` time NOT NULL,
  `situation` varchar(2000) DEFAULT NULL,
  `background` varchar(2000) DEFAULT NULL,
  `assesment` varchar(2000) NOT NULL,
  `recommendation` varchar(2000) NOT NULL,
  `tindakan` text NOT NULL,
  `shift` enum('Pagi','Siang','Malam') NOT NULL,
  `nip` varchar(20) NOT NULL,
  `shift2` enum('Pagi','Siang','Malam') NOT NULL,
  `nip2` varchar(20) NOT NULL,
  PRIMARY KEY (`no_rawat`,`tgl_perawatan`,`jam_rawat`) USING BTREE,
  KEY `no_rawat` (`no_rawat`) USING BTREE,
  KEY `nip` (`nip`) USING BTREE,
  KEY `handover_ibfk_3` (`nip2`),
  CONSTRAINT `handover_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON UPDATE CASCADE,
  CONSTRAINT `handover_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `handover_ibfk_3` FOREIGN KEY (`nip2`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 ROW_FORMAT=DYNAMIC;

-- ---------------------------------------------------------------------
-- validasi_handover : catatan validasi (serah terima sudah diterima/diverifikasi).
-- Kolomnya disusun mengikuti INSERT 14 kolom pada contoh ValidasiHandOver Anda
-- (menyimpan salinan isi handover saat divalidasi + siapa, kapan memvalidasi):
--   no_rawat, tgl_perawatan, jam_rawat, shift, situation, background, assesment,
--   recommendation, tindakan, nip, nik_validator, tgl_validasi, jam_validasi, status_validasi
-- Jika tabel ini SUDAH ada di database Anda, perintah ini tidak mengubahnya.
-- ---------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `validasi_handover` (
  `no_rawat` varchar(17) NOT NULL,
  `tgl_perawatan` date NOT NULL,
  `jam_rawat` time NOT NULL,
  `shift` enum('Pagi','Siang','Malam') DEFAULT NULL,
  `situation` varchar(2000) DEFAULT NULL,
  `background` varchar(2000) DEFAULT NULL,
  `assesment` varchar(2000) DEFAULT NULL,
  `recommendation` varchar(2000) DEFAULT NULL,
  `tindakan` text DEFAULT NULL,
  `nip` varchar(20) NOT NULL,
  `nik_validator` varchar(20) NOT NULL,
  `tgl_validasi` date NOT NULL,
  `jam_validasi` time NOT NULL,
  `status_validasi` varchar(20) NOT NULL DEFAULT 'Validasi',
  PRIMARY KEY (`no_rawat`,`tgl_perawatan`,`jam_rawat`) USING BTREE,
  KEY `nik_validator` (`nik_validator`) USING BTREE,
  KEY `nip` (`nip`) USING BTREE,
  CONSTRAINT `validasi_handover_ibfk_1` FOREIGN KEY (`no_rawat`,`tgl_perawatan`,`jam_rawat`) REFERENCES `handover` (`no_rawat`,`tgl_perawatan`,`jam_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `validasi_handover_ibfk_2` FOREIGN KEY (`nik_validator`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 ROW_FORMAT=DYNAMIC;
