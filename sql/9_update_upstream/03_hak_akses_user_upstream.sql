-- 03_hak_akses_user_upstream.sql
-- 38 kolom hak akses baru dari upstream pada tabel `user` (dipakai akses.java dan DlgUser.java).
-- Aman diulang. Hak akses rsph (handover, validasi_handover) ada di sql/5_handover/02_hak_akses_user.sql.
-- Tanpa kolom ini login gagal (akses.java membaca kolom ini).
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

ALTER TABLE `user`
  ADD COLUMN IF NOT EXISTS `profil_ringkas_rawat_jalan` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `hasil_usg_testis` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `hasil_usg_kepala` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `hasil_usg_mammae` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `hasil_spirometri` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `surat_pernyataan_bersedia_dirujuk` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `surat_kesediaan_menunggu_igd` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `penilaian_awal_medis_gigi_mulut` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `laporan_meso` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_kelas_kewaspadaan` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_matriks_kelas_kewaspadaan` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_pengkajian_risiko_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_item_monitoring_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_monitoring_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_item_evaluasi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_evaluasi_akhir` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_item_monitoring_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_monitoring_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_item_evaluasi_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_evaluasi_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_rekap_status_proyek` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_jadwal_monitoring_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_jadwal_monitoring_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_pengingat_monitoring_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_pengingat_monitoring_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_analisis_temuan_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_analisis_temuan_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_rekap_kinerja_kontraktor` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_rekap_kepatuhan_konstruksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `pcra_icra_rekap_kepatuhan_infeksi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `rekap_kepatuhan_kebersihan_tangan` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `skp_rekap_kepatuhan_petugas` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `rekap_kepatuhan_bundle_hais` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `rekap_kepatuhan_audit_ppi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `rekap_pasien_isolasi` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `penilaian_awal_keperawatan_invasif_non_bedah` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `satu_sehat_kirim_nutritionorder` enum('true','false') DEFAULT NULL,
  ADD COLUMN IF NOT EXISTS `satu_sehat_mapping_diet` enum('true','false') DEFAULT NULL;

SET FOREIGN_KEY_CHECKS = 1;
