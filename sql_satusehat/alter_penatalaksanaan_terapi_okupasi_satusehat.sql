-- Kolom ID SATUSEHAT untuk Penatalaksanaan Terapi Okupasi
ALTER TABLE `penatalaksanaan_terapi_okupasi`
  ADD COLUMN `id_observation_keluhan_utama` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rps` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_rpd` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_anamnesa_general` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_tanda_vital` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_penunjang` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_spesialisasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_pemeriksaan_okupasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_observation_aset_limitasi` varchar(40) DEFAULT '',
  ADD COLUMN `id_condition_diagnosa` varchar(40) DEFAULT '',
  ADD COLUMN `id_careplan_rencana_intervensi` varchar(40) DEFAULT '',
  ADD COLUMN `id_composition` varchar(40) DEFAULT '';
