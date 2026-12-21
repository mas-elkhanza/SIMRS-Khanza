-- 05_perbaiki_enum_karakter.sql  (OPSIONAL, tetapi disarankan)
-- Di sikrsph.sql beberapa kolom ENUM berisi karakter rusak (mis. 'Lain-lain' tertulis sebagai 'Lainâ€“lain',
-- tanda derajat/plus-minus rusak) karena dulu diimpor dengan charset keliru. Aplikasi menulis karakter yang benar,
-- jadi nilai itu tidak cocok dengan daftar enum. Skrip ini mengganti daftar enum menjadi seperti upstream
-- DAN memindahkan data lama ke nilai yang benar (3 langkah per kolom: tambah anggota benar, UPDATE, buang anggota rusak).
-- Aman diulang. Cadangkan DB sebelum menjalankan.
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- admisi_skoring_tolac.pilihan_pendataran
ALTER TABLE `admisi_skoring_tolac` MODIFY COLUMN `pilihan_pendataran` enum('>75%','25â€“75%','<25%','25–75%') DEFAULT NULL;
UPDATE `admisi_skoring_tolac` SET `pilihan_pendataran`='25–75%' WHERE `pilihan_pendataran`='25â€“75%';
ALTER TABLE `admisi_skoring_tolac` MODIFY COLUMN `pilihan_pendataran` enum('>75%','25–75%','<25%') DEFAULT NULL;

-- penilaian_awal_keperawatan_kebidanan_ranap.riwayat_hamil_keluhan_hamil_muda
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap` MODIFY COLUMN `riwayat_hamil_keluhan_hamil_muda` enum('Tidak Ada','Mual','Muntah','Perdarahan','Lainâ€“lain','Lain–lain') NOT NULL;
UPDATE `penilaian_awal_keperawatan_kebidanan_ranap` SET `riwayat_hamil_keluhan_hamil_muda`='Lain–lain' WHERE `riwayat_hamil_keluhan_hamil_muda`='Lainâ€“lain';
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap` MODIFY COLUMN `riwayat_hamil_keluhan_hamil_muda` enum('Tidak Ada','Mual','Muntah','Perdarahan','Lain–lain') NOT NULL;

-- penilaian_awal_keperawatan_kebidanan_ranap.riwayat_hamil_keluhan_hamil_tua
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap` MODIFY COLUMN `riwayat_hamil_keluhan_hamil_tua` enum('Tidak Ada','Mual','Muntah','Perdarahan','Lainâ€“lain','Lain–lain') NOT NULL;
UPDATE `penilaian_awal_keperawatan_kebidanan_ranap` SET `riwayat_hamil_keluhan_hamil_tua`='Lain–lain' WHERE `riwayat_hamil_keluhan_hamil_tua`='Lainâ€“lain';
ALTER TABLE `penilaian_awal_keperawatan_kebidanan_ranap` MODIFY COLUMN `riwayat_hamil_keluhan_hamil_tua` enum('Tidak Ada','Mual','Muntah','Perdarahan','Lain–lain') NOT NULL;

-- penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_mayor
ALTER TABLE `penilaian_awal_keperawatan_ranap_neonatus` MODIFY COLUMN `risiko_infeksi_mayor` enum('-','Ibu Demam >= 38Â° C','KPD > 24 Jam','Ketuban Hijau','Korioamniotis','Fetal Distress','Ibu Demam >= 38° C') NOT NULL;
UPDATE `penilaian_awal_keperawatan_ranap_neonatus` SET `risiko_infeksi_mayor`='Ibu Demam >= 38° C' WHERE `risiko_infeksi_mayor`='Ibu Demam >= 38Â° C';
ALTER TABLE `penilaian_awal_keperawatan_ranap_neonatus` MODIFY COLUMN `risiko_infeksi_mayor` enum('-','Ibu Demam >= 38° C','KPD > 24 Jam','Ketuban Hijau','Korioamniotis','Fetal Distress') NOT NULL;

-- penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_minor
ALTER TABLE `penilaian_awal_keperawatan_ranap_neonatus` MODIFY COLUMN `risiko_infeksi_minor` enum('-','KPD > 12 Jam','Asfiksia','BBLR','ISK','UK < 37 Minggu','Gemeli','Keputihan','Ibu Temperatur > 37Â° C','Ibu Temperatur > 37° C') NOT NULL;
UPDATE `penilaian_awal_keperawatan_ranap_neonatus` SET `risiko_infeksi_minor`='Ibu Temperatur > 37° C' WHERE `risiko_infeksi_minor`='Ibu Temperatur > 37Â° C';
ALTER TABLE `penilaian_awal_keperawatan_ranap_neonatus` MODIFY COLUMN `risiko_infeksi_minor` enum('-','KPD > 12 Jam','Asfiksia','BBLR','ISK','UK < 37 Minggu','Gemeli','Keputihan','Ibu Temperatur > 37° C') NOT NULL;

-- penilaian_medis_ranap_neonatus.riwayat_obstetri_ibu
ALTER TABLE `penilaian_medis_ranap_neonatus` MODIFY COLUMN `riwayat_obstetri_ibu` enum('Tidak Ada','Demam Pada Ibu > 38Â°C','Ketuban Pecah Dini','Ada Ketuban Berbau/Keruh','Nyeri Berkemih/ISK','Ibu DM','Ibu Hipertensi','Ibu Perdarahan','Ibu Eklamsia/Pre Eklamsia','Lainnya','Demam Pada Ibu > 38°C') DEFAULT NULL;
UPDATE `penilaian_medis_ranap_neonatus` SET `riwayat_obstetri_ibu`='Demam Pada Ibu > 38°C' WHERE `riwayat_obstetri_ibu`='Demam Pada Ibu > 38Â°C';
ALTER TABLE `penilaian_medis_ranap_neonatus` MODIFY COLUMN `riwayat_obstetri_ibu` enum('Tidak Ada','Demam Pada Ibu > 38°C','Ketuban Pecah Dini','Ada Ketuban Berbau/Keruh','Nyeri Berkemih/ISK','Ibu DM','Ibu Hipertensi','Ibu Perdarahan','Ibu Eklamsia/Pre Eklamsia','Lainnya') DEFAULT NULL;

-- skor_aldrette_pasca_anestesi.penilaian_skala3
ALTER TABLE `skor_aldrette_pasca_anestesi` MODIFY COLUMN `penilaian_skala3` enum('Â± 50% Tekanan Darah Pra Anestesi','Â± 20% - 50% Tekanan Darah Pra Anestesi','Â± 20% Tekanan Darah Pra Anestesi','± 50% Tekanan Darah Pra Anestesi','± 20% - 50% Tekanan Darah Pra Anestesi','± 20% Tekanan Darah Pra Anestesi') DEFAULT NULL;
UPDATE `skor_aldrette_pasca_anestesi` SET `penilaian_skala3`='± 50% Tekanan Darah Pra Anestesi' WHERE `penilaian_skala3`='Â± 50% Tekanan Darah Pra Anestesi';
UPDATE `skor_aldrette_pasca_anestesi` SET `penilaian_skala3`='± 20% - 50% Tekanan Darah Pra Anestesi' WHERE `penilaian_skala3`='Â± 20% - 50% Tekanan Darah Pra Anestesi';
UPDATE `skor_aldrette_pasca_anestesi` SET `penilaian_skala3`='± 20% Tekanan Darah Pra Anestesi' WHERE `penilaian_skala3`='Â± 20% Tekanan Darah Pra Anestesi';
ALTER TABLE `skor_aldrette_pasca_anestesi` MODIFY COLUMN `penilaian_skala3` enum('± 50% Tekanan Darah Pra Anestesi','± 20% - 50% Tekanan Darah Pra Anestesi','± 20% Tekanan Darah Pra Anestesi') DEFAULT NULL;

-- skrining_pneumonia_severity_index.skor_interpretasi
ALTER TABLE `skrining_pneumonia_severity_index` MODIFY COLUMN `skor_interpretasi` enum('Ditentukan Algoritma Awal','?70','71â€“90','91â€“130','>130','71–90','91–130') DEFAULT NULL;
UPDATE `skrining_pneumonia_severity_index` SET `skor_interpretasi`='71–90' WHERE `skor_interpretasi`='71â€“90';
UPDATE `skrining_pneumonia_severity_index` SET `skor_interpretasi`='91–130' WHERE `skor_interpretasi`='91â€“130';
ALTER TABLE `skrining_pneumonia_severity_index` MODIFY COLUMN `skor_interpretasi` enum('Ditentukan Algoritma Awal','?70','71–90','91–130','>130') DEFAULT NULL;

-- skrining_pneumonia_severity_index.mortalitas
ALTER TABLE `skrining_pneumonia_severity_index` MODIFY COLUMN `mortalitas` enum('<0.4%','~0.6%','~2.8%','~8â€“9%','~27â€“30%','~8–9%','~27–30%') DEFAULT NULL;
UPDATE `skrining_pneumonia_severity_index` SET `mortalitas`='~8–9%' WHERE `mortalitas`='~8â€“9%';
UPDATE `skrining_pneumonia_severity_index` SET `mortalitas`='~27–30%' WHERE `mortalitas`='~27â€“30%';
ALTER TABLE `skrining_pneumonia_severity_index` MODIFY COLUMN `mortalitas` enum('<0.4%','~0.6%','~2.8%','~8–9%','~27–30%') DEFAULT NULL;

SET FOREIGN_KEY_CHECKS = 1;
