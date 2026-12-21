-- 01_tabel_baru_upstream.sql
-- Tabel baru dari upstream mas-elkhanza/simrs-khanza (sik.sql terbaru) yang belum ada di sikrsph.sql.
-- Aman diulang (CREATE TABLE IF NOT EXISTS). Tidak membawa data contoh dari upstream.
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- alergi_pasien
CREATE TABLE IF NOT EXISTS `alergi_pasien` (
  `no_rkm_medis` varchar(15) NOT NULL,
  `alergi` varchar(80) DEFAULT NULL,
  PRIMARY KEY (`no_rkm_medis`),
  CONSTRAINT `alergi_pasien_ibfk_1` FOREIGN KEY (`no_rkm_medis`) REFERENCES `pasien` (`no_rkm_medis`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- antrikesediaanmenungguigd
CREATE TABLE IF NOT EXISTS `antrikesediaanmenungguigd` (
  `no_surat` varchar(20) DEFAULT NULL,
  `no_rawat` varchar(17) NOT NULL
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- antripernyataanbersediadirujuk
CREATE TABLE IF NOT EXISTS `antripernyataanbersediadirujuk` (
  `no_surat` varchar(20) DEFAULT NULL,
  `no_rawat` varchar(17) NOT NULL
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_spirometri
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_spirometri` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  `diagnosa_klinis` varchar(50) NOT NULL,
  `kiriman_dari` varchar(50) NOT NULL,
  `tinggi_badan` varchar(6) NOT NULL,
  `berat_badan` varchar(6) NOT NULL,
  `etnis` enum('Asia Tenggara','Asia Timur Laut','Kaukasia','Afrika-Amerika','Lainnya/Campuran') NOT NULL,
  `persamaan_referensi` varchar(50) NOT NULL,
  `suhu_ruangan` varchar(5) NOT NULL,
  `tekanan_barometrik` varchar(6) NOT NULL,
  `obat_dikonsumsi` varchar(200) NOT NULL,
  `bronkodilator` varchar(100) NOT NULL,
  `fvc_pre` varchar(10) NOT NULL,
  `fvc_pred` varchar(10) NOT NULL,
  `fvc_lln` varchar(10) NOT NULL,
  `fvc_persen` varchar(10) NOT NULL,
  `fvc_z` varchar(10) NOT NULL,
  `fvc_post` varchar(10) NOT NULL,
  `fvc_post_persen` varchar(10) NOT NULL,
  `fvc_perubahan` varchar(10) NOT NULL,
  `fev1_pre` varchar(10) NOT NULL,
  `fev1_pred` varchar(10) NOT NULL,
  `fev1_lln` varchar(10) NOT NULL,
  `fev1_persen` varchar(10) NOT NULL,
  `fev1_z` varchar(10) NOT NULL,
  `fev1_post` varchar(10) NOT NULL,
  `fev1_post_persen` varchar(10) NOT NULL,
  `fev1_perubahan` varchar(10) NOT NULL,
  `rasio_pre` varchar(10) NOT NULL,
  `rasio_pred` varchar(10) NOT NULL,
  `rasio_lln` varchar(10) NOT NULL,
  `rasio_persen` varchar(10) NOT NULL,
  `rasio_z` varchar(10) NOT NULL,
  `rasio_post` varchar(10) NOT NULL,
  `rasio_post_persen` varchar(10) NOT NULL,
  `rasio_perubahan` varchar(10) NOT NULL,
  `pef_pre` varchar(10) NOT NULL,
  `pef_pred` varchar(10) NOT NULL,
  `pef_lln` varchar(10) NOT NULL,
  `pef_persen` varchar(10) NOT NULL,
  `pef_z` varchar(10) NOT NULL,
  `pef_post` varchar(10) NOT NULL,
  `pef_post_persen` varchar(10) NOT NULL,
  `pef_perubahan` varchar(10) NOT NULL,
  `fef2575_pre` varchar(10) NOT NULL,
  `fef2575_pred` varchar(10) NOT NULL,
  `fef2575_lln` varchar(10) NOT NULL,
  `fef2575_persen` varchar(10) NOT NULL,
  `fef2575_z` varchar(10) NOT NULL,
  `fef2575_post` varchar(10) NOT NULL,
  `fef2575_post_persen` varchar(10) NOT NULL,
  `fef2575_perubahan` varchar(10) NOT NULL,
  `manuver_pre` varchar(2) NOT NULL,
  `grade_fvc_pre` enum('-','A','B','C','D','E','U','F') NOT NULL,
  `grade_fev1_pre` enum('-','A','B','C','D','E','U','F') NOT NULL,
  `manuver_post` varchar(2) NOT NULL,
  `grade_fvc_post` enum('-','A','B','C','D','E','U','F') NOT NULL,
  `grade_fev1_post` enum('-','A','B','C','D','E','U','F') NOT NULL,
  `operator` varchar(50) NOT NULL,
  `catatan_pelaksanaan` varchar(300) NOT NULL,
  `pola_gangguan` enum('Normal','Obstruksi','Restriksi (dugaan)','Campuran (dugaan)','Non-spesifik') NOT NULL,
  `derajat` enum('-','Ringan','Sedang','Berat') NOT NULL,
  `respons_bronkodilator` enum('Tidak Dilakukan','Tidak Signifikan','Signifikan') NOT NULL,
  `kesimpulan` varchar(300) NOT NULL,
  `rekomendasi` varchar(200) NOT NULL,
  `id_condition_diagnosa_klinis` varchar(40) DEFAULT '',
  `id_observation_kiriman` varchar(40) DEFAULT '',
  `id_observation_tinggi` varchar(40) DEFAULT '',
  `id_observation_berat` varchar(40) DEFAULT '',
  `id_observation_etnis` varchar(40) DEFAULT '',
  `id_observation_persamaan` varchar(40) DEFAULT '',
  `id_observation_suhu` varchar(40) DEFAULT '',
  `id_observation_barometrik` varchar(40) DEFAULT '',
  `id_observation_obat` varchar(40) DEFAULT '',
  `id_observation_bronkodilator` varchar(40) DEFAULT '',
  `id_observation_fvc` varchar(40) DEFAULT '',
  `id_observation_fev1` varchar(40) DEFAULT '',
  `id_observation_rasio` varchar(40) DEFAULT '',
  `id_observation_pef` varchar(40) DEFAULT '',
  `id_observation_fef2575` varchar(40) DEFAULT '',
  `id_observation_manuver_pre` varchar(40) DEFAULT '',
  `id_observation_manuver_post` varchar(40) DEFAULT '',
  `id_observation_operator` varchar(40) DEFAULT '',
  `id_observation_catatan` varchar(40) DEFAULT '',
  `id_observation_pola` varchar(40) DEFAULT '',
  `id_observation_derajat` varchar(40) DEFAULT '',
  `id_observation_respons` varchar(40) DEFAULT '',
  `id_observation_kesimpulan` varchar(40) DEFAULT '',
  `id_careplan_rekomendasi` varchar(40) DEFAULT '',
  `id_observation_dokter` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `hasil_pemeriksaan_spirometri_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `hasil_pemeriksaan_spirometri_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_spirometri_gambar
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_spirometri_gambar` (
  `no_rawat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_rawat`),
  CONSTRAINT `hasil_pemeriksaan_spirometri_gambar_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `hasil_pemeriksaan_spirometri` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_kepala
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_kepala` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  `diagnosa_klinis` varchar(50) NOT NULL,
  `kiriman_dari` varchar(50) NOT NULL,
  `sistem_ventrikel` varchar(200) NOT NULL,
  `perdarahan_ivh` varchar(200) NOT NULL,
  `parenkim_otak` varchar(200) NOT NULL,
  `garis_tengah` varchar(200) NOT NULL,
  `fossa_posterior` varchar(200) NOT NULL,
  `ruang_ekstra_aksial` varchar(200) NOT NULL,
  `doppler_ri` varchar(200) NOT NULL,
  `kesimpulan` varchar(300) NOT NULL,
  `id_condition_diagnosa_klinis` varchar(40) DEFAULT '',
  `id_observation_kiriman` varchar(40) DEFAULT '',
  `id_observation_ventrikel` varchar(40) DEFAULT '',
  `id_observation_ivh` varchar(40) DEFAULT '',
  `id_observation_parenkim` varchar(40) DEFAULT '',
  `id_observation_garis_tengah` varchar(40) DEFAULT '',
  `id_observation_fossa` varchar(40) DEFAULT '',
  `id_observation_ekstra_aksial` varchar(40) DEFAULT '',
  `id_observation_doppler_ri` varchar(40) DEFAULT '',
  `id_observation_kesimpulan` varchar(40) DEFAULT '',
  `id_observation_dokter` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `hasil_pemeriksaan_usg_kepala_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `hasil_pemeriksaan_usg_kepala_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_kepala_gambar
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_kepala_gambar` (
  `no_rawat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_rawat`),
  CONSTRAINT `hasil_pemeriksaan_usg_kepala_gambar_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `hasil_pemeriksaan_usg_kepala` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_mammae
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_mammae` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  `diagnosa_klinis` varchar(50) NOT NULL,
  `kiriman_dari` varchar(50) NOT NULL,
  `komposisi_jaringan` varchar(100) NOT NULL,
  `mammae_kanan` varchar(200) NOT NULL,
  `mammae_kiri` varchar(200) NOT NULL,
  `kulit_puting` varchar(200) NOT NULL,
  `aksila_kanan` varchar(200) NOT NULL,
  `aksila_kiri` varchar(200) NOT NULL,
  `kesimpulan` varchar(300) NOT NULL,
  `kategori_birads` enum('0','1','2','3','4A','4B','4C','5','6') NOT NULL,
  `rekomendasi` varchar(200) NOT NULL,
  `id_condition_diagnosa_klinis` varchar(40) DEFAULT '',
  `id_observation_kiriman` varchar(40) DEFAULT '',
  `id_observation_komposisi` varchar(40) DEFAULT '',
  `id_observation_mammae_kanan` varchar(40) DEFAULT '',
  `id_observation_mammae_kiri` varchar(40) DEFAULT '',
  `id_observation_kulit_puting` varchar(40) DEFAULT '',
  `id_observation_aksila_kanan` varchar(40) DEFAULT '',
  `id_observation_aksila_kiri` varchar(40) DEFAULT '',
  `id_observation_kesimpulan` varchar(40) DEFAULT '',
  `id_observation_birads` varchar(40) DEFAULT '',
  `id_careplan_rekomendasi` varchar(40) DEFAULT '',
  `id_observation_dokter` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `hasil_pemeriksaan_usg_mammae_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `hasil_pemeriksaan_usg_mammae_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_mammae_gambar
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_mammae_gambar` (
  `no_rawat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_rawat`),
  CONSTRAINT `hasil_pemeriksaan_usg_mammae_gambar_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `hasil_pemeriksaan_usg_mammae` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_testis
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_testis` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  `diagnosa_klinis` varchar(50) NOT NULL,
  `kiriman_dari` varchar(50) NOT NULL,
  `testis_kanan` varchar(200) NOT NULL,
  `testis_kiri` varchar(200) NOT NULL,
  `epididimis_kanan` varchar(200) NOT NULL,
  `epididimis_kiri` varchar(200) NOT NULL,
  `hidrokel` varchar(200) NOT NULL,
  `varikokel` varchar(200) NOT NULL,
  `dinding_skrotum` varchar(200) NOT NULL,
  `kesimpulan` varchar(300) NOT NULL,
  `id_condition_diagnosa_klinis` varchar(40) DEFAULT '',
  `id_observation_kiriman` varchar(40) DEFAULT '',
  `id_observation_testis_kanan` varchar(40) DEFAULT '',
  `id_observation_testis_kiri` varchar(40) DEFAULT '',
  `id_observation_epididimis_kanan` varchar(40) DEFAULT '',
  `id_observation_epididimis_kiri` varchar(40) DEFAULT '',
  `id_observation_hidrokel` varchar(40) DEFAULT '',
  `id_observation_varikokel` varchar(40) DEFAULT '',
  `id_observation_dinding_skrotum` varchar(40) DEFAULT '',
  `id_observation_kesimpulan` varchar(40) DEFAULT '',
  `id_observation_dokter` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `hasil_pemeriksaan_usg_testis_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `hasil_pemeriksaan_usg_testis_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- hasil_pemeriksaan_usg_testis_gambar
CREATE TABLE IF NOT EXISTS `hasil_pemeriksaan_usg_testis_gambar` (
  `no_rawat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_rawat`),
  CONSTRAINT `hasil_pemeriksaan_usg_testis_gambar_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `hasil_pemeriksaan_usg_testis` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- laporan_meso
CREATE TABLE IF NOT EXISTS `laporan_meso` (
  `no_laporan` varchar(20) NOT NULL,
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `nip` varchar(20) NOT NULL,
  `berat_badan` varchar(6) NOT NULL,
  `anamnesa` varchar(500) NOT NULL,
  `penyakit_utama` varchar(300) NOT NULL,
  `kesudahan_penyakit` enum('Sembuh','Sembuh Dengan Gejala Sisa','Belum Sembuh','Meninggal','Tidak Tahu') NOT NULL,
  `gangguan_ginjal` enum('Ya','Tidak') NOT NULL,
  `gangguan_hati` enum('Ya','Tidak') NOT NULL,
  `alergi` enum('Ya','Tidak') NOT NULL,
  `kondisi_medis_lain` enum('Ya','Tidak') NOT NULL,
  `faktor_industri` enum('Ya','Tidak') NOT NULL,
  `lain_lain` enum('Ya','Tidak') NOT NULL,
  `ket_lain_lain` varchar(100) NOT NULL,
  `manifestasi_eso` varchar(500) NOT NULL,
  `masalah_mutu` varchar(200) NOT NULL,
  `tgl_mula_eso` date NOT NULL,
  `kesudahan_eso` enum('Sembuh','Sembuh Dengan Gejala Sisa','Belum Sembuh','Meninggal','Tidak Tahu') NOT NULL,
  `tgl_kesudahan_eso` date NOT NULL,
  `riwayat_eso` varchar(300) NOT NULL,
  `keterangan_tambahan` varchar(500) NOT NULL,
  `data_laboratorium` varchar(300) NOT NULL,
  `tgl_pemeriksaan_lab` date NOT NULL,
  `naranjo_1` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_1` tinyint(4) NOT NULL,
  `naranjo_2` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_2` tinyint(4) NOT NULL,
  `naranjo_3` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_3` tinyint(4) NOT NULL,
  `naranjo_4` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_4` tinyint(4) NOT NULL,
  `naranjo_5` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_5` tinyint(4) NOT NULL,
  `naranjo_6` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_6` tinyint(4) NOT NULL,
  `naranjo_7` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_7` tinyint(4) NOT NULL,
  `naranjo_8` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_8` tinyint(4) NOT NULL,
  `naranjo_9` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_9` tinyint(4) NOT NULL,
  `naranjo_10` enum('-','Ya','Tidak','Tidak Diketahui') NOT NULL,
  `skor_naranjo_10` tinyint(4) NOT NULL,
  `skor_naranjo` tinyint(4) NOT NULL,
  `kategori_naranjo` enum('-','Highly Probable','Probable','Possible','Doubtful') NOT NULL,
  `id_observation_laporan` varchar(40) DEFAULT '',
  `id_observation_petugas` varchar(40) DEFAULT '',
  `id_observation_bb` varchar(40) DEFAULT '',
  `id_observation_anamnesa` varchar(40) DEFAULT '',
  `id_observation_kesudahan_penyakit` varchar(40) DEFAULT '',
  `id_observation_penyakit_lain` varchar(40) DEFAULT '',
  `id_observation_masalah_mutu` varchar(40) DEFAULT '',
  `id_observation_kesudahan_eso` varchar(40) DEFAULT '',
  `id_observation_riwayat_eso` varchar(40) DEFAULT '',
  `id_observation_keterangan_tambahan` varchar(40) DEFAULT '',
  `id_observation_laboratorium` varchar(40) DEFAULT '',
  `id_observation_naranjo1` varchar(40) DEFAULT '',
  `id_observation_naranjo2` varchar(40) DEFAULT '',
  `id_observation_naranjo3` varchar(40) DEFAULT '',
  `id_observation_naranjo4` varchar(40) DEFAULT '',
  `id_observation_naranjo5` varchar(40) DEFAULT '',
  `id_observation_naranjo6` varchar(40) DEFAULT '',
  `id_observation_naranjo7` varchar(40) DEFAULT '',
  `id_observation_naranjo8` varchar(40) DEFAULT '',
  `id_observation_naranjo9` varchar(40) DEFAULT '',
  `id_observation_naranjo10` varchar(40) DEFAULT '',
  `id_observation_total` varchar(40) DEFAULT '',
  `id_observation_kategori` varchar(40) DEFAULT '',
  `id_condition_penyakit_utama` varchar(40) DEFAULT '',
  `id_condition_manifestasi_eso` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_laporan`),
  KEY `no_rawat` (`no_rawat`),
  KEY `nip` (`nip`),
  CONSTRAINT `laporan_meso_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `laporan_meso_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- laporan_meso_obat
CREATE TABLE IF NOT EXISTS `laporan_meso_obat` (
  `no_laporan` varchar(20) NOT NULL,
  `nama_obat` varchar(100) NOT NULL,
  `bentuk_sediaan` varchar(30) NOT NULL,
  `obat_jkn` enum('Ya','Tidak') NOT NULL,
  `no_batch` varchar(30) NOT NULL,
  `obat_dicurigai` enum('Ya','Tidak') NOT NULL,
  `cara` varchar(30) NOT NULL,
  `dosis_waktu` varchar(50) NOT NULL,
  `tgl_mulai` date NOT NULL,
  `tgl_akhir` date NOT NULL,
  `indikasi` varchar(100) NOT NULL,
  `id_observation_obat` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_laporan`,`nama_obat`,`bentuk_sediaan`,`no_batch`,`tgl_mulai`),
  CONSTRAINT `laporan_meso_obat_ibfk_1` FOREIGN KEY (`no_laporan`) REFERENCES `laporan_meso` (`no_laporan`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_evaluasi_akhir
CREATE TABLE IF NOT EXISTS `pcra_icra_evaluasi_akhir` (
  `no_evaluasi` varchar(20) NOT NULL,
  `no_icra` varchar(20) NOT NULL,
  `tanggal_evaluasi` datetime NOT NULL,
  `jenis_sampel` varchar(50) DEFAULT NULL,
  `hasil_sampel` varchar(100) DEFAULT NULL,
  `temuan` varchar(250) DEFAULT NULL,
  `rekomendasi` varchar(250) DEFAULT NULL,
  `kesimpulan` enum('Layak Dibuka Kembali','Layak Dengan Catatan','Belum Layak') NOT NULL,
  `pengawas_pelaksana` varchar(50) DEFAULT NULL,
  `nik_ppi` varchar(20) NOT NULL,
  `nik_ipsrs` varchar(20) NOT NULL,
  `nik_k3rs` varchar(20) NOT NULL,
  PRIMARY KEY (`no_evaluasi`),
  KEY `no_icra` (`no_icra`),
  KEY `nik_ppi` (`nik_ppi`),
  KEY `nik_ipsrs` (`nik_ipsrs`),
  KEY `nik_k3rs` (`nik_k3rs`),
  CONSTRAINT `pcra_icra_evaluasi_akhir_ibfk_1` FOREIGN KEY (`no_icra`) REFERENCES `pcra_icra_pengkajian_risiko_infeksi` (`no_icra`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_akhir_ibfk_2` FOREIGN KEY (`nik_ppi`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_akhir_ibfk_3` FOREIGN KEY (`nik_ipsrs`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_akhir_ibfk_4` FOREIGN KEY (`nik_k3rs`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_evaluasi_akhir_item
CREATE TABLE IF NOT EXISTS `pcra_icra_evaluasi_akhir_item` (
  `no_evaluasi` varchar(20) NOT NULL,
  `kode_item` varchar(5) NOT NULL,
  `hasil` enum('Sesuai','Tidak Sesuai','Tidak Berlaku') NOT NULL,
  `keterangan` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`no_evaluasi`,`kode_item`),
  KEY `kode_item` (`kode_item`),
  CONSTRAINT `pcra_icra_evaluasi_akhir_item_ibfk_1` FOREIGN KEY (`no_evaluasi`) REFERENCES `pcra_icra_evaluasi_akhir` (`no_evaluasi`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_akhir_item_ibfk_2` FOREIGN KEY (`kode_item`) REFERENCES `pcra_icra_item_evaluasi` (`kode_item`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_evaluasi_konstruksi
CREATE TABLE IF NOT EXISTS `pcra_icra_evaluasi_konstruksi` (
  `no_evaluasi` varchar(20) NOT NULL,
  `no_pcra` varchar(20) NOT NULL,
  `tanggal_evaluasi` datetime NOT NULL,
  `keputusan` enum('Layak Digunakan','Layak Dengan Catatan','Belum Layak Digunakan') NOT NULL,
  `catatan` varchar(250) NOT NULL,
  `nik_petugas` varchar(20) NOT NULL,
  `nik_k3rs` varchar(20) NOT NULL,
  `nik_ppi` varchar(20) NOT NULL,
  `pengawas_kontraktor` varchar(50) NOT NULL,
  PRIMARY KEY (`no_evaluasi`),
  KEY `no_pcra` (`no_pcra`),
  KEY `nik_petugas` (`nik_petugas`),
  KEY `nik_k3rs` (`nik_k3rs`),
  KEY `nik_ppi` (`nik_ppi`),
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_ibfk_2` FOREIGN KEY (`nik_petugas`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_ibfk_3` FOREIGN KEY (`nik_k3rs`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_ibfk_4` FOREIGN KEY (`nik_ppi`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_evaluasi_konstruksi_item
CREATE TABLE IF NOT EXISTS `pcra_icra_evaluasi_konstruksi_item` (
  `no_evaluasi` varchar(20) NOT NULL,
  `kode_item` varchar(5) NOT NULL,
  `hasil` enum('Sesuai','Tidak Sesuai','Tidak Berlaku') NOT NULL,
  `keterangan` varchar(150) NOT NULL,
  `tindakan_koreksi` varchar(150) NOT NULL,
  `pic` varchar(50) NOT NULL,
  PRIMARY KEY (`no_evaluasi`,`kode_item`),
  KEY `kode_item` (`kode_item`),
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_item_ibfk_1` FOREIGN KEY (`no_evaluasi`) REFERENCES `pcra_icra_evaluasi_konstruksi` (`no_evaluasi`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_evaluasi_konstruksi_item_ibfk_2` FOREIGN KEY (`kode_item`) REFERENCES `pcra_icra_item_evaluasi_konstruksi` (`kode_item`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_item_evaluasi
CREATE TABLE IF NOT EXISTS `pcra_icra_item_evaluasi` (
  `kode_item` varchar(5) NOT NULL,
  `nama_item` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`kode_item`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_item_evaluasi_konstruksi
CREATE TABLE IF NOT EXISTS `pcra_icra_item_evaluasi_konstruksi` (
  `kode_item` varchar(5) NOT NULL,
  `nama_item` varchar(200) NOT NULL,
  PRIMARY KEY (`kode_item`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_item_monitoring_infeksi
CREATE TABLE IF NOT EXISTS `pcra_icra_item_monitoring_infeksi` (
  `kode_item` varchar(5) NOT NULL,
  `nama_item` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`kode_item`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_item_monitoring_konstruksi
CREATE TABLE IF NOT EXISTS `pcra_icra_item_monitoring_konstruksi` (
  `kode_item` varchar(5) NOT NULL,
  `nama_item` varchar(150) NOT NULL,
  PRIMARY KEY (`kode_item`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_jadwal_monitoring_infeksi
CREATE TABLE IF NOT EXISTS `pcra_icra_jadwal_monitoring_infeksi` (
  `kode_kewaspadaan` varchar(3) NOT NULL,
  `interval_hari` int(11) NOT NULL,
  PRIMARY KEY (`kode_kewaspadaan`),
  CONSTRAINT `pcra_icra_jadwal_monitoring_infeksi_ibfk_1` FOREIGN KEY (`kode_kewaspadaan`) REFERENCES `pcra_icra_kelas_kewaspadaan` (`kode_kewaspadaan`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_jadwal_monitoring_konstruksi
CREATE TABLE IF NOT EXISTS `pcra_icra_jadwal_monitoring_konstruksi` (
  `kode_kelas` varchar(3) NOT NULL,
  `interval_hari` int(11) NOT NULL,
  PRIMARY KEY (`kode_kelas`),
  CONSTRAINT `pcra_icra_jadwal_monitoring_konstruksi_ibfk_1` FOREIGN KEY (`kode_kelas`) REFERENCES `pcra_icra_kelas_risiko_pencegahan` (`kode_kelas`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_kelas_kewaspadaan
CREATE TABLE IF NOT EXISTS `pcra_icra_kelas_kewaspadaan` (
  `kode_kewaspadaan` varchar(3) NOT NULL,
  `nama_kewaspadaan` varchar(30) DEFAULT NULL,
  `perlu_izin` enum('Ya','Tidak') DEFAULT NULL,
  PRIMARY KEY (`kode_kewaspadaan`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_matriks_kelas_kewaspadaan
CREATE TABLE IF NOT EXISTS `pcra_icra_matriks_kelas_kewaspadaan` (
  `kode_aktivitas` varchar(5) NOT NULL,
  `kode_kelas` varchar(3) NOT NULL,
  `kode_kewaspadaan` varchar(3) DEFAULT NULL,
  PRIMARY KEY (`kode_aktivitas`,`kode_kelas`),
  KEY `kode_kelas` (`kode_kelas`),
  KEY `kode_kewaspadaan` (`kode_kewaspadaan`),
  CONSTRAINT `pcra_icra_matriks_kelas_kewaspadaan_ibfk_1` FOREIGN KEY (`kode_aktivitas`) REFERENCES `pcra_icra_jenis_aktivitas_proyek` (`kode_aktivitas`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_matriks_kelas_kewaspadaan_ibfk_2` FOREIGN KEY (`kode_kelas`) REFERENCES `pcra_icra_kelas_risiko_pencegahan` (`kode_kelas`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_matriks_kelas_kewaspadaan_ibfk_3` FOREIGN KEY (`kode_kewaspadaan`) REFERENCES `pcra_icra_kelas_kewaspadaan` (`kode_kewaspadaan`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_monitoring_infeksi
CREATE TABLE IF NOT EXISTS `pcra_icra_monitoring_infeksi` (
  `no_monitoring` varchar(20) NOT NULL,
  `no_icra` varchar(20) NOT NULL,
  `tanggal_monitoring` datetime NOT NULL,
  `lokasi_pengukuran` varchar(100) DEFAULT NULL,
  `partikel` varchar(10) DEFAULT NULL,
  `tekanan_diferensial` varchar(10) DEFAULT NULL,
  `suhu` varchar(10) DEFAULT NULL,
  `kelembapan` varchar(10) DEFAULT NULL,
  `temuan` varchar(250) DEFAULT NULL,
  `tindak_lanjut` varchar(250) DEFAULT NULL,
  `kesimpulan` enum('Patuh','Perlu Perbaikan','Pekerjaan Dihentikan') NOT NULL,
  `pengawas_pelaksana` varchar(50) DEFAULT NULL,
  `nik_ppi` varchar(20) NOT NULL,
  PRIMARY KEY (`no_monitoring`),
  KEY `no_icra` (`no_icra`),
  KEY `nik_ppi` (`nik_ppi`),
  KEY `tanggal_monitoring` (`tanggal_monitoring`),
  CONSTRAINT `pcra_icra_monitoring_infeksi_ibfk_1` FOREIGN KEY (`no_icra`) REFERENCES `pcra_icra_pengkajian_risiko_infeksi` (`no_icra`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_monitoring_infeksi_ibfk_2` FOREIGN KEY (`nik_ppi`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_monitoring_infeksi_item
CREATE TABLE IF NOT EXISTS `pcra_icra_monitoring_infeksi_item` (
  `no_monitoring` varchar(20) NOT NULL,
  `kode_item` varchar(5) NOT NULL,
  `hasil` enum('Sesuai','Tidak Sesuai','Tidak Berlaku') NOT NULL,
  `keterangan` varchar(100) DEFAULT NULL,
  `tindakan_koreksi` varchar(150) DEFAULT NULL,
  `pic` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`no_monitoring`,`kode_item`),
  KEY `kode_item` (`kode_item`),
  CONSTRAINT `pcra_icra_monitoring_infeksi_item_ibfk_1` FOREIGN KEY (`no_monitoring`) REFERENCES `pcra_icra_monitoring_infeksi` (`no_monitoring`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_monitoring_infeksi_item_ibfk_2` FOREIGN KEY (`kode_item`) REFERENCES `pcra_icra_item_monitoring_infeksi` (`kode_item`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_monitoring_konstruksi
CREATE TABLE IF NOT EXISTS `pcra_icra_monitoring_konstruksi` (
  `no_monitoring` varchar(20) NOT NULL,
  `no_pcra` varchar(20) NOT NULL,
  `tanggal_monitoring` datetime NOT NULL,
  `tahap_pekerjaan` enum('Persiapan / Mobilisasi','Pembongkaran / Bobok','Struktur / Pondasi','Instalasi MEP','Finishing','Pembersihan akhir','Lain-lain') NOT NULL,
  `keterangan_tahap` varchar(100) DEFAULT NULL,
  `kesimpulan` enum('Sesuai','Perlu Perbaikan','Tidak Aman') NOT NULL,
  `keputusan` enum('Lanjut','Lanjut Dengan Perbaikan','Hentikan Sementara') NOT NULL,
  `alasan` varchar(250) DEFAULT NULL,
  `nik_petugas` varchar(20) NOT NULL,
  `pengawas_kontraktor` varchar(50) NOT NULL,
  PRIMARY KEY (`no_monitoring`),
  KEY `no_pcra` (`no_pcra`),
  KEY `nik_petugas` (`nik_petugas`),
  KEY `tanggal_monitoring` (`tanggal_monitoring`),
  CONSTRAINT `pcra_icra_monitoring_konstruksi_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_monitoring_konstruksi_ibfk_2` FOREIGN KEY (`nik_petugas`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_monitoring_konstruksi_item
CREATE TABLE IF NOT EXISTS `pcra_icra_monitoring_konstruksi_item` (
  `no_monitoring` varchar(20) NOT NULL,
  `kode_item` varchar(5) NOT NULL,
  `hasil` enum('Sesuai','Tidak Sesuai','Tidak Berlaku') NOT NULL,
  `keterangan` varchar(150) DEFAULT NULL,
  `tindakan_koreksi` varchar(150) DEFAULT NULL,
  `pic` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`no_monitoring`,`kode_item`),
  KEY `kode_item` (`kode_item`),
  CONSTRAINT `pcra_icra_monitoring_konstruksi_item_ibfk_1` FOREIGN KEY (`no_monitoring`) REFERENCES `pcra_icra_monitoring_konstruksi` (`no_monitoring`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_monitoring_konstruksi_item_ibfk_2` FOREIGN KEY (`kode_item`) REFERENCES `pcra_icra_item_monitoring_konstruksi` (`kode_item`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_pengkajian_risiko_infeksi
CREATE TABLE IF NOT EXISTS `pcra_icra_pengkajian_risiko_infeksi` (
  `no_icra` varchar(20) NOT NULL,
  `no_pcra` varchar(20) NOT NULL,
  `tanggal_pengkajian` datetime NOT NULL,
  `lokasi_sekitar` varchar(100) DEFAULT NULL,
  `rute_pekerja` varchar(150) DEFAULT NULL,
  `jam_mulai` time DEFAULT NULL,
  `jam_selesai` time DEFAULT NULL,
  `waktu_kerja` enum('Siang','Malam','24 Jam') DEFAULT NULL,
  `area_tetap_beroperasi` enum('Ya','Tidak','Sebagian') DEFAULT NULL,
  `keterangan_operasi` varchar(100) DEFAULT NULL,
  `kode_kelas_risiko` varchar(3) DEFAULT NULL,
  `kode_aktivitas` varchar(5) DEFAULT NULL,
  `kode_kewaspadaan` varchar(3) DEFAULT NULL,
  `alasan_kelas` varchar(250) DEFAULT NULL,
  `keputusan` enum('Disetujui','Disetujui Dengan Persyaratan','Ditunda') DEFAULT NULL,
  `persyaratan` varchar(250) DEFAULT NULL,
  `nik_pemohon` varchar(20) DEFAULT NULL,
  `nik_ipsrs` varchar(20) DEFAULT NULL,
  `nik_k3rs` varchar(20) DEFAULT NULL,
  `nik_ppi` varchar(20) DEFAULT NULL,
  `nik_manajemen` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`no_icra`),
  KEY `no_pcra` (`no_pcra`),
  KEY `kode_kelas_risiko` (`kode_kelas_risiko`),
  KEY `kode_aktivitas` (`kode_aktivitas`),
  KEY `kode_kewaspadaan` (`kode_kewaspadaan`),
  KEY `nik_pemohon` (`nik_pemohon`),
  KEY `nik_ipsrs` (`nik_ipsrs`),
  KEY `nik_k3rs` (`nik_k3rs`),
  KEY `nik_ppi` (`nik_ppi`),
  KEY `nik_manajemen` (`nik_manajemen`),
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_2` FOREIGN KEY (`kode_kelas_risiko`) REFERENCES `pcra_icra_kelas_risiko_pencegahan` (`kode_kelas`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_3` FOREIGN KEY (`kode_aktivitas`) REFERENCES `pcra_icra_jenis_aktivitas_proyek` (`kode_aktivitas`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_4` FOREIGN KEY (`kode_kewaspadaan`) REFERENCES `pcra_icra_kelas_kewaspadaan` (`kode_kewaspadaan`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_5` FOREIGN KEY (`nik_pemohon`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_6` FOREIGN KEY (`nik_ipsrs`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_7` FOREIGN KEY (`nik_k3rs`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_8` FOREIGN KEY (`nik_ppi`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_ibfk_9` FOREIGN KEY (`nik_manajemen`) REFERENCES `pegawai` (`nik`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_pengkajian_risiko_infeksi_area
CREATE TABLE IF NOT EXISTS `pcra_icra_pengkajian_risiko_infeksi_area` (
  `no_icra` varchar(20) NOT NULL,
  `kode_area` varchar(4) NOT NULL,
  `keterangan` varchar(150) DEFAULT NULL,
  PRIMARY KEY (`no_icra`,`kode_area`),
  KEY `kode_area` (`kode_area`),
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_area_ibfk_1` FOREIGN KEY (`no_icra`) REFERENCES `pcra_icra_pengkajian_risiko_infeksi` (`no_icra`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_area_ibfk_2` FOREIGN KEY (`kode_area`) REFERENCES `pcra_icra_lokasi_kelompok_risiko_area` (`kode_area`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- pcra_icra_pengkajian_risiko_infeksi_pengendalian
CREATE TABLE IF NOT EXISTS `pcra_icra_pengkajian_risiko_infeksi_pengendalian` (
  `no_icra` varchar(20) NOT NULL,
  `kode_pengendalian` varchar(5) NOT NULL,
  `rencana` varchar(200) DEFAULT NULL,
  `pic` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`no_icra`,`kode_pengendalian`),
  KEY `kode_pengendalian` (`kode_pengendalian`),
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_pengendalian_ibfk_1` FOREIGN KEY (`no_icra`) REFERENCES `pcra_icra_pengkajian_risiko_infeksi` (`no_icra`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pcra_icra_pengkajian_risiko_infeksi_pengendalian_ibfk_2` FOREIGN KEY (`kode_pengendalian`) REFERENCES `pcra_icra_tindakan_pengendalian` (`kode_pengendalian`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- penilaian_awal_keperawatan_invasif_non_bedah
CREATE TABLE IF NOT EXISTS `penilaian_awal_keperawatan_invasif_non_bedah` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `informasi` enum('Autoanamnesis','Alloanamnesis') NOT NULL,
  `nip` varchar(20) NOT NULL,
  `diagnosis_medis` varchar(100) NOT NULL,
  `tujuan_angiografi` enum('Tidak','Ya') NOT NULL,
  `tujuan_phlebectomy` enum('Tidak','Ya') NOT NULL,
  `tujuan_dse_tee_endoskopi` enum('Tidak','Ya') NOT NULL,
  `tujuan_ptca_cath_standby_pci` enum('Tidak','Ya') NOT NULL,
  `tujuan_endovenous_laser` enum('Tidak','Ya') NOT NULL,
  `tujuan_lainnya` varchar(50) NOT NULL,
  `status_fungsional` enum('Mandiri','Jalan Dengan Bantuan','Menggunakan Kursi Roda','Menggunakan Brankar') NOT NULL,
  `keluhan_utama` varchar(500) NOT NULL,
  `status_psikologis` enum('Tenang','Takut','Gelisah','Marah','Lain-lain') NOT NULL,
  `keterangan_status_psikologis` varchar(50) NOT NULL,
  `riwayat_hipertensi` enum('Tidak','Ya') NOT NULL,
  `riwayat_asma` enum('Tidak','Ya') NOT NULL,
  `riwayat_diabetes_melitus` enum('Tidak','Ya') NOT NULL,
  `riwayat_penyakit_jantung_bawaan` enum('Tidak','Ya') NOT NULL,
  `riwayat_penyakit_ginjal` enum('Tidak','Ya') NOT NULL,
  `riwayat_kanker` enum('Tidak','Ya') NOT NULL,
  `riwayat_operasi` enum('Tidak','Ya') NOT NULL,
  `riwayat_tuberkulosis` enum('Tidak','Ya') NOT NULL,
  `warna_sputum` varchar(30) NOT NULL,
  `konsistensi_sputum` enum('-','Kental','Encer') NOT NULL,
  `jumlah_sputum` varchar(10) NOT NULL,
  `pernafasan_lainnya` varchar(50) NOT NULL,
  `muntah_darah` enum('Tidak','Ya') NOT NULL,
  `bab` enum('Normal','Hitam','Darah Segar') NOT NULL,
  `urin_24_jam` varchar(10) NOT NULL,
  `double_antiplatelet` enum('Tidak','Ya') NOT NULL,
  `lama_double_antiplatelet` varchar(30) NOT NULL,
  `beta_bloker` enum('Tidak','Ya') NOT NULL,
  `lama_beta_bloker` varchar(30) NOT NULL,
  `pengobatan_bab` enum('Tidak','Ya') NOT NULL,
  `lama_pengobatan_bab` varchar(30) NOT NULL,
  `alergi` varchar(80) NOT NULL,
  `td` varchar(8) NOT NULL,
  `nadi` varchar(5) NOT NULL,
  `saturasi` varchar(5) NOT NULL,
  `rr` varchar(5) NOT NULL,
  `suhu` varchar(5) NOT NULL,
  `allen_radialis_kanan` enum('-','Adekuat','Tidak Adekuat') NOT NULL,
  `allen_radialis_kiri` enum('-','Adekuat','Tidak Adekuat') NOT NULL,
  `dorsalis_pedis_kanan` enum('-','Adekuat','Tidak Adekuat') NOT NULL,
  `dorsalis_pedis_kiri` enum('-','Adekuat','Tidak Adekuat') NOT NULL,
  `bb` varchar(5) NOT NULL,
  `tb` varchar(5) NOT NULL,
  `nyeri` enum('Tidak','Ya') NOT NULL,
  `lokasi_nyeri` varchar(50) NOT NULL,
  `pencetus_nyeri` varchar(50) NOT NULL,
  `skala_nyeri` varchar(10) NOT NULL,
  `kualitas_nyeri` varchar(50) NOT NULL,
  `lama_nyeri` varchar(10) NOT NULL,
  `penjalaran_nyeri` enum('Tidak','Ya') NOT NULL,
  `penjalaran_nyeri_ke` varchar(50) NOT NULL,
  `edukasi_obat` enum('Tidak','Ya') NOT NULL,
  `edukasi_diet_nutrisi` enum('Tidak','Ya') NOT NULL,
  `edukasi_diagnosa_manajemen` enum('Tidak','Ya') NOT NULL,
  `edukasi_perawatan_luka` enum('Tidak','Ya') NOT NULL,
  `edukasi_rehabilitasi` enum('Tidak','Ya') NOT NULL,
  `edukasi_manajemen_nyeri` enum('Tidak','Ya') NOT NULL,
  `edukasi_diagnostik_non_invasif` enum('Tidak','Ya') NOT NULL,
  `edukasi_intervensi_non_bedah` enum('Tidak','Ya') NOT NULL,
  `edukasi_lainnya` varchar(50) NOT NULL,
  `lab_hb` varchar(15) NOT NULL,
  `lab_ht` varchar(15) NOT NULL,
  `lab_leukosit` varchar(15) NOT NULL,
  `lab_natrium` varchar(15) NOT NULL,
  `lab_ureum` varchar(15) NOT NULL,
  `lab_kreatinin` varchar(15) NOT NULL,
  `lab_hbsag` varchar(15) NOT NULL,
  `lab_kalium` varchar(15) NOT NULL,
  `lab_anti_hcv` varchar(15) NOT NULL,
  `lab_pt_inr` varchar(15) NOT NULL,
  `lab_pt_aptt` varchar(15) NOT NULL,
  `lab_gds` varchar(15) NOT NULL,
  `skor_risiko_jatuh` varchar(5) NOT NULL,
  `risiko_jatuh` enum('Risiko Rendah','Risiko Sedang','Risiko Tinggi') NOT NULL,
  `hasil_echo` enum('Tidak Ada','Ada') NOT NULL,
  `kesan_echo` varchar(200) NOT NULL,
  `masalah_penurunan_curah_jantung` enum('Tidak','Ya') NOT NULL,
  `masalah_penurunan_perfusi_jantung` enum('Tidak','Ya') NOT NULL,
  `masalah_nyeri` enum('Tidak','Ya') NOT NULL,
  `masalah_risiko_tinggi_infeksi` enum('Tidak','Ya') NOT NULL,
  `masalah_risiko_perdarahan` enum('Tidak','Ya') NOT NULL,
  `masalah_risiko_jatuh` enum('Tidak','Ya') NOT NULL,
  `rencana_manajemen_nyeri` enum('Tidak','Ya') NOT NULL,
  `rencana_monitoring_perdarahan` enum('Tidak','Ya') NOT NULL,
  `rencana_monitoring_ttv` enum('Tidak','Ya') NOT NULL,
  `rencana_monitoring_kesadaran` enum('Tidak','Ya') NOT NULL,
  `rencana_lainnya` varchar(100) NOT NULL,
  `id_observation_informasi` varchar(40) DEFAULT '',
  `id_condition_diagnosis_medis` varchar(40) DEFAULT '',
  `id_observation_tujuan` varchar(40) DEFAULT '',
  `id_observation_keluhan` varchar(40) DEFAULT '',
  `id_observation_riwayat` varchar(40) DEFAULT '',
  `id_observation_obat` varchar(40) DEFAULT '',
  `id_observation_alergi` varchar(40) DEFAULT '',
  `id_observation_status_fungsional` varchar(40) DEFAULT '',
  `id_observation_psikologis` varchar(40) DEFAULT '',
  `id_observation_td` varchar(40) DEFAULT '',
  `id_observation_nadi` varchar(40) DEFAULT '',
  `id_observation_spo2` varchar(40) DEFAULT '',
  `id_observation_rr` varchar(40) DEFAULT '',
  `id_observation_suhu` varchar(40) DEFAULT '',
  `id_observation_bb` varchar(40) DEFAULT '',
  `id_observation_tb` varchar(40) DEFAULT '',
  `id_observation_respirasi` varchar(40) DEFAULT '',
  `id_observation_gastro` varchar(40) DEFAULT '',
  `id_observation_urin` varchar(40) DEFAULT '',
  `id_observation_pulsasi` varchar(40) DEFAULT '',
  `id_observation_nyeri` varchar(40) DEFAULT '',
  `id_observation_edukasi` varchar(40) DEFAULT '',
  `id_observation_lab` varchar(40) DEFAULT '',
  `id_observation_echo` varchar(40) DEFAULT '',
  `id_observation_jatuh` varchar(40) DEFAULT '',
  `id_observation_masalah` varchar(40) DEFAULT '',
  `id_careplan_rencana` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `nip` (`nip`),
  CONSTRAINT `penilaian_awal_keperawatan_invasif_non_bedah_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `penilaian_awal_keperawatan_invasif_non_bedah_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- penilaian_awal_medis_gigi_mulut
CREATE TABLE IF NOT EXISTS `penilaian_awal_medis_gigi_mulut` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  `anamnesis` enum('Autoanamnesis','Alloanamnesis') NOT NULL,
  `hubungan` varchar(30) NOT NULL,
  `keluhan_utama` varchar(300) NOT NULL,
  `rps` varchar(500) NOT NULL,
  `rpd` varchar(500) NOT NULL,
  `rpo` varchar(500) NOT NULL,
  `alergi` varchar(100) NOT NULL,
  `riwayat_keluarga` varchar(300) NOT NULL,
  `occlusi` enum('Normal','Cross Bite','Deep Bite') NOT NULL,
  `torus_palatinus` enum('Tidak Ada','Kecil','Sedang','Besar','Multiple') NOT NULL,
  `torus_mandibularis` enum('Tidak Ada','Sisi Kanan','Sisi Kiri','Kedua Sisi') NOT NULL,
  `supernumerary` enum('Tidak Ada','Ada') NOT NULL,
  `ket_supernumerary` varchar(100) NOT NULL,
  `gigi_anomali` enum('Tidak Ada','Ada') NOT NULL,
  `ket_gigi_anomali` varchar(100) NOT NULL,
  `diastema` enum('Tidak Ada','Ada') NOT NULL,
  `ket_diastema` varchar(100) NOT NULL,
  `lain_lain` varchar(200) NOT NULL,
  `data_penunjang` varchar(500) NOT NULL,
  `diagnosa` varchar(500) NOT NULL,
  `masalah_keperawatan` varchar(300) NOT NULL,
  `terapi` varchar(500) NOT NULL,
  `id_observation_anamnesis` varchar(40) DEFAULT '',
  `id_observation_keluhan_utama` varchar(40) DEFAULT '',
  `id_observation_rps` varchar(40) DEFAULT '',
  `id_observation_rpd` varchar(40) DEFAULT '',
  `id_observation_rpo` varchar(40) DEFAULT '',
  `id_observation_alergi` varchar(40) DEFAULT '',
  `id_observation_rpk` varchar(40) DEFAULT '',
  `id_observation_gigi_mulut` varchar(40) DEFAULT '',
  `id_observation_lain_lain` varchar(40) DEFAULT '',
  `id_observation_penunjang` varchar(40) DEFAULT '',
  `id_condition_diagnosa` varchar(40) DEFAULT '',
  `id_observation_masalah` varchar(40) DEFAULT '',
  `id_careplan_terapi` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `penilaian_awal_medis_gigi_mulut_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `penilaian_awal_medis_gigi_mulut_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- penilaian_awal_medis_gigi_odontogram
CREATE TABLE IF NOT EXISTS `penilaian_awal_medis_gigi_odontogram` (
  `no_rawat` varchar(17) NOT NULL,
  `no_gigi` varchar(2) NOT NULL,
  `kondisi` varchar(100) NOT NULL,
  `keterangan` varchar(100) NOT NULL,
  `id_observation_odontogram` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`,`no_gigi`),
  CONSTRAINT `penilaian_awal_medis_gigi_odontogram_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `penilaian_awal_medis_gigi_mulut` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- profil_ringkas_rawat_jalan
CREATE TABLE IF NOT EXISTS `profil_ringkas_rawat_jalan` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `alergi` varchar(255) DEFAULT NULL,
  `diagnosis_utama` varchar(255) NOT NULL,
  `diagnosis_sekunder` varchar(255) DEFAULT NULL,
  `riwayat_penyakit` varchar(500) DEFAULT NULL,
  `anamnesis` varchar(500) NOT NULL,
  `pemeriksaan_fisik` varchar(500) NOT NULL,
  `pemeriksaan_penunjang` varchar(500) DEFAULT NULL,
  `terapi` varchar(500) NOT NULL,
  `tindakan` varchar(255) DEFAULT NULL,
  `tindak_lanjut` enum('Kontrol Ulang','Dirujuk','Rawat Inap','Selesai') NOT NULL,
  `keterangan` varchar(255) DEFAULT NULL,
  `kd_dokter` varchar(20) NOT NULL,
  PRIMARY KEY (`no_rawat`),
  KEY `kd_dokter` (`kd_dokter`),
  CONSTRAINT `profil_ringkas_rawat_jalan_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `profil_ringkas_rawat_jalan_ibfk_2` FOREIGN KEY (`kd_dokter`) REFERENCES `dokter` (`kd_dokter`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- satu_sehat_mapping_diet
CREATE TABLE IF NOT EXISTS `satu_sehat_mapping_diet` (
  `kd_diet` varchar(3) NOT NULL,
  `code` varchar(20) NOT NULL,
  `system` varchar(100) NOT NULL,
  `display` varchar(100) NOT NULL,
  PRIMARY KEY (`kd_diet`),
  CONSTRAINT `satu_sehat_mapping_diet_ibfk_1` FOREIGN KEY (`kd_diet`) REFERENCES `diet` (`kd_diet`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- skrining_instrumen_mental_emosional
CREATE TABLE IF NOT EXISTS `skrining_instrumen_mental_emosional` (
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` datetime NOT NULL,
  `nip` varchar(20) NOT NULL,
  `pernyataanmentalemosional1` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional1` tinyint(4) DEFAULT NULL,
  `pernyataanmentalemosional2` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional2` tinyint(4) DEFAULT NULL,
  `pernyataanmentalemosional3` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional3` tinyint(4) DEFAULT NULL,
  `pernyataanmentalemosional4` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional4` tinyint(4) DEFAULT NULL,
  `pernyataanmentalemosional5` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional5` tinyint(4) DEFAULT NULL,
  `pernyataanmentalemosional6` enum('Tidak','Ya') DEFAULT NULL,
  `nilai_mental_emosional6` tinyint(4) DEFAULT NULL,
  `nilai_total_mental_emosional` tinyint(4) DEFAULT NULL,
  `kesimpulan` varchar(100) DEFAULT NULL,
  `id_observation_mental1` varchar(40) DEFAULT '',
  `id_observation_mental2` varchar(40) DEFAULT '',
  `id_observation_mental3` varchar(40) DEFAULT '',
  `id_observation_mental4` varchar(40) DEFAULT '',
  `id_observation_mental5` varchar(40) DEFAULT '',
  `id_observation_mental6` varchar(40) DEFAULT '',
  `id_observation_total` varchar(40) DEFAULT '',
  `id_observation_kesimpulan` varchar(40) DEFAULT '',
  `id_observation_petugas` varchar(40) DEFAULT '',
  `id_composition` varchar(40) DEFAULT '',
  PRIMARY KEY (`no_rawat`),
  KEY `nip` (`nip`),
  CONSTRAINT `skrining_instrumen_mental_emosional_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `skrining_instrumen_mental_emosional_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- surat_kesediaan_menunggu_igd
CREATE TABLE IF NOT EXISTS `surat_kesediaan_menunggu_igd` (
  `no_surat` varchar(20) NOT NULL,
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` date NOT NULL,
  `nama_pj` varchar(50) NOT NULL,
  `no_ktppj` varchar(20) NOT NULL,
  `tempat_lahirpj` varchar(20) NOT NULL,
  `lahirpj` date NOT NULL,
  `jkpj` enum('L','P') NOT NULL,
  `alamatpj` varchar(100) NOT NULL,
  `hubungan` enum('Diri Sendiri','Suami','Istri','Anak','Ayah','Ibu','Saudara','Keponakan') NOT NULL,
  `no_telp` varchar(30) NOT NULL,
  `nip` varchar(20) NOT NULL,
  PRIMARY KEY (`no_surat`),
  KEY `nip` (`nip`),
  KEY `no_rawat` (`no_rawat`),
  CONSTRAINT `surat_kesediaan_menunggu_igd_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `surat_kesediaan_menunggu_igd_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- surat_kesediaan_menunggu_igd_pembuat_pernyataan
CREATE TABLE IF NOT EXISTS `surat_kesediaan_menunggu_igd_pembuat_pernyataan` (
  `no_surat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_surat`),
  CONSTRAINT `surat_kesediaan_menunggu_igd_pembuat_pernyataan_ibfk_1` FOREIGN KEY (`no_surat`) REFERENCES `surat_kesediaan_menunggu_igd` (`no_surat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- surat_pernyataan_bersedia_dirujuk
CREATE TABLE IF NOT EXISTS `surat_pernyataan_bersedia_dirujuk` (
  `no_surat` varchar(20) NOT NULL,
  `no_rawat` varchar(17) NOT NULL,
  `tanggal` date NOT NULL,
  `nama_pj` varchar(50) NOT NULL,
  `no_ktppj` varchar(20) NOT NULL,
  `tempat_lahirpj` varchar(20) NOT NULL,
  `lahirpj` date NOT NULL,
  `jkpj` enum('L','P') NOT NULL,
  `alamatpj` varchar(100) NOT NULL,
  `hubungan` enum('Diri Sendiri','Suami','Istri','Anak','Ayah','Ibu','Saudara','Keponakan') NOT NULL,
  `no_telp` varchar(30) NOT NULL,
  `nip` varchar(20) NOT NULL,
  PRIMARY KEY (`no_surat`),
  KEY `nip` (`nip`),
  KEY `no_rawat` (`no_rawat`),
  CONSTRAINT `surat_pernyataan_bersedia_dirujuk_ibfk_1` FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `surat_pernyataan_bersedia_dirujuk_ibfk_2` FOREIGN KEY (`nip`) REFERENCES `petugas` (`nip`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- surat_pernyataan_bersedia_dirujuk_pembuat_pernyataan
CREATE TABLE IF NOT EXISTS `surat_pernyataan_bersedia_dirujuk_pembuat_pernyataan` (
  `no_surat` varchar(20) NOT NULL,
  `photo` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`no_surat`),
  CONSTRAINT `surat_pernyataan_bersedia_dirujuk_pembuat_pernyataan_ibfk_1` FOREIGN KEY (`no_surat`) REFERENCES `surat_pernyataan_bersedia_dirujuk` (`no_surat`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

SET FOREIGN_KEY_CHECKS = 1;
