-- Kolom ID SATUSEHAT untuk Penilaian Awal Keperawatan Rawat Jalan Gigi dan Mulut
ALTER TABLE `penilaian_awal_keperawatan_gigi`
  ADD COLUMN `id_observation_informasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_td` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nadi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rr` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_suhu` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bmi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_keluhan_utama` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpd` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_alergi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_riwayat_perawatan_gigi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_kebiasaan_sikat_gigi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_kebiasaan_lain` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpo` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_alat_bantu` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_prothesa` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_psikologis` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_hubungan` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tinggal_dengan` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_ekonomi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_budaya` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_edukasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_resiko_jatuh` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nyeri` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_pemeriksaan_mulut` varchar(40) DEFAULT '',
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '',
  ADD COLUMN `id_composition` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_gigi_masalah`
  ADD COLUMN `id_condition_masalah` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_ralan_rencana_gigi`
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '';
