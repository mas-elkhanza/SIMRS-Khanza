-- Kolom ID SATUSEHAT untuk Penilaian Awal Keperawatan Rawat Jalan Psikiatri
ALTER TABLE `penilaian_awal_keperawatan_ralan_psikiatri`
  ADD COLUMN `id_observation_informasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_keluhan_utama` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rkd` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_fp` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rh_keluarga` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bunuh_diri` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpo` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_napza` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_alergi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_merokok` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_kopi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_td` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nadi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_gcs` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rr` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_suhu` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tb` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_bmi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_keluhan_fisik` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_nyeri` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_skrining_gizi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_resiko_jatuh` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_adl` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_aktivitas` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_sk_penampilan` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_sk_kognitif` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_sk_persepsi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_edukasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '',
  ADD COLUMN `id_composition` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_ralan_masalah_psikiatri`
  ADD COLUMN `id_condition_masalah` varchar(40) DEFAULT '';

ALTER TABLE `penilaian_awal_keperawatan_ralan_rencana_psikiatri`
  ADD COLUMN `id_careplan_rencana` varchar(40) DEFAULT '';
