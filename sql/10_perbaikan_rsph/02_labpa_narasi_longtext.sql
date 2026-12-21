-- 02_labpa_narasi_longtext.sql
-- Cetak hasil Lab PA (Patologi Anatomi): narasi Makroskopik dan Mikroskopik terpotong.
-- Penyebab: sumber detail_periksa_labpa.makroskopik/mikroskopik bertipe longtext, tetapi cetak menyalinnya
-- dulu ke tabel kerja temporary_lab.temp3 (Makroskopik) dan temp4 (Mikroskopik) yang hanya varchar(1000),
-- jadi teks lebih dari 1000 karakter terpotong (atau gagal disimpan bila SQL mode strict).
-- Kedua kolom dijadikan longtext. temporary_lab hanya tabel kerja cetak (dikosongkan setiap cetak), aman diulang.
-- Database: rsph21022026 (ganti sesuai nama database Anda).

ALTER TABLE `temporary_lab` MODIFY COLUMN `temp3` longtext NOT NULL, MODIFY COLUMN `temp4` longtext NOT NULL;
