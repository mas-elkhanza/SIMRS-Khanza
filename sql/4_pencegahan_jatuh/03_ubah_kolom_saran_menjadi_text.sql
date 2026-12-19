-- =====================================================================
-- SIMRS Khanza - Pengkajian Lanjutan Risiko Jatuh : saran berupa ceklis
-- Isi saran sekarang berupa butir-butir yang dicentang (satu baris per butir) sehingga
-- bisa lebih dari 200 karakter. Kolom saran diubah dari varchar(200) menjadi text.
-- Data lama tidak berubah. Aman dijalankan berulang.
-- =====================================================================
ALTER TABLE `penilaian_lanjutan_resiko_jatuh_dewasa`    MODIFY COLUMN `saran` text CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
ALTER TABLE `penilaian_lanjutan_resiko_jatuh_anak`      MODIFY COLUMN `saran` text CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
ALTER TABLE `penilaian_lanjutan_resiko_jatuh_lansia`    MODIFY COLUMN `saran` text CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
ALTER TABLE `penilaian_lanjutan_resiko_jatuh_geriatri`  MODIFY COLUMN `saran` text CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
ALTER TABLE `penilaian_lanjutan_resiko_jatuh_psikiatri` MODIFY COLUMN `saran` text CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
