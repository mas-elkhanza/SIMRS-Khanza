-- 04_penyesuaian_struktur_upstream.sql
-- Penyesuaian kecil mengikuti upstream. Aman diulang.
--  a) kolom varchar diperlebar (hanya diperbesar, data tidak terpotong)
--  b) skrining_nutrisi_lansia.nilai4: enum('0','1') menjadi enum('0','1','2') (gabungan versi lama dan upstream)
--  c) foreign key pcra_icra_pengkajian_risiko_prakonstruksi_*: ON DELETE CASCADE seperti upstream
-- TIDAK diubah (sengaja, mengikuti perubahan rsph atau karena sudah lebih longgar):
--  persetujuan_penolakan_tindakan.tanggal/hubungan_penerima_informasi, surat_persetujuan_umum.tanggal (rsph),
--  penilaian_lanjutan_resiko_jatuh_*.saran (text, rsph), pemantauan_pews_dewasa.parameter_* (varchar, menerima semua nilai enum upstream)
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- a) pelebaran varchar
ALTER TABLE `penilaian_awal_keperawatan_gigi` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap` MODIFY COLUMN `alergi` varchar(80) NOT NULL;
ALTER TABLE `penilaian_awal_keperawatan_mata` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_awal_keperawatan_ralan` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_awal_keperawatan_ralan_bayi` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_awal_keperawatan_ralan_geriatri` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_awal_keperawatan_ranap` MODIFY COLUMN `riwayat_alergi` varchar(80) NOT NULL;
ALTER TABLE `penilaian_awal_keperawatan_ranap_bayi` MODIFY COLUMN `alergi` varchar(80) NOT NULL;
ALTER TABLE `penilaian_medis_ralan` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_bedah` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_bedah_mulut` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_gawat_darurat_psikiatri` MODIFY COLUMN `riwayat_alergi` varchar(80) DEFAULT NULL;
ALTER TABLE `penilaian_medis_ralan_geriatri` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_jantung` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_mata` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_neurologi` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_orthopedi` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_paru` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_penyakit_dalam` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_psikiatrik` MODIFY COLUMN `alergi` varchar(80) NOT NULL;
ALTER TABLE `penilaian_medis_ralan_rehab_medik` MODIFY COLUMN `alergi` varchar(80) DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_tht` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ralan_urologi` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ranap_jantung` MODIFY COLUMN `alergi` varchar(80) NOT NULL DEFAULT '';
ALTER TABLE `penilaian_medis_ranap_psikiatrik` MODIFY COLUMN `alergi` varchar(80) NOT NULL;

-- b) skrining_nutrisi_lansia.nilai4
ALTER TABLE `skrining_nutrisi_lansia` MODIFY COLUMN `nilai4` enum('0','1','2') NOT NULL;

-- c) foreign key
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_infeksi` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_infeksi_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_infeksi`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_infeksi_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_utilitas` DROP FOREIGN KEY IF EXISTS `pcra_icra_pengkajian_risiko_prakonstruksi_utilitas_ibfk_1`;
ALTER TABLE `pcra_icra_pengkajian_risiko_prakonstruksi_utilitas`
  ADD CONSTRAINT `pcra_icra_pengkajian_risiko_prakonstruksi_utilitas_ibfk_1` FOREIGN KEY (`no_pcra`) REFERENCES `pcra_icra_pengkajian_risiko_prakonstruksi` (`no_pcra`) ON DELETE CASCADE ON UPDATE CASCADE;

SET FOREIGN_KEY_CHECKS = 1;
