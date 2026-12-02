-- Kolom ID SATUSEHAT untuk Penilaian Awal Keperawatan Rawat Jalan Bayi/Anak
ALTER TABLE `penilaian_awal_keperawatan_ralan_bayi`
  ADD COLUMN `id_observation_informasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_td` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nadi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rr` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_suhu` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_gcs` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_lp` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_lk` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_ld` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_keluhan_utama` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpd` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpk` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpo` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_alergi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_urutan_anak` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_riwayat_kelahiran` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tumbuh_kembang` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_alat_bantu` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_prothesa` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_adl` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_psikologis` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_hubungan` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_pengasuh` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_ekonomi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_budaya` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_edukasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_resiko_jatuh` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_skrining_gizi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nyeri` varchar(40) DEFAULT '',
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '',
  ADD COLUMN `id_composition` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_ralan_bayi_masalah`
  ADD COLUMN `id_condition_masalah` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_ralan_rencana_anak`
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '';
