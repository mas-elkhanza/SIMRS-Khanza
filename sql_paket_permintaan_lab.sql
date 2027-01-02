-- Paket permintaan pemeriksaan laboratorium (Patologi Klinis)
CREATE TABLE IF NOT EXISTS `paket_permintaan_lab` (
  `id_paket` int(11) NOT NULL AUTO_INCREMENT,
  `nm_paket` varchar(80) NOT NULL,
  PRIMARY KEY (`id_paket`),
  UNIQUE KEY `nm_paket` (`nm_paket`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

CREATE TABLE IF NOT EXISTS `paket_permintaan_lab_detail` (
  `id_paket` int(11) NOT NULL,
  `kd_jenis_prw` varchar(15) NOT NULL,
  `id_template` int(11) NOT NULL,
  PRIMARY KEY (`id_paket`,`kd_jenis_prw`,`id_template`),
  KEY `kd_jenis_prw` (`kd_jenis_prw`),
  KEY `id_template` (`id_template`),
  CONSTRAINT `paket_permintaan_lab_detail_ibfk_1` FOREIGN KEY (`id_paket`) REFERENCES `paket_permintaan_lab` (`id_paket`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `paket_permintaan_lab_detail_ibfk_2` FOREIGN KEY (`kd_jenis_prw`) REFERENCES `jns_perawatan_lab` (`kd_jenis_prw`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `paket_permintaan_lab_detail_ibfk_3` FOREIGN KEY (`id_template`) REFERENCES `template_laboratorium` (`id_template`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
