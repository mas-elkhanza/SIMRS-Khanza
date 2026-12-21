-- 01_keseimbangan_cairan_kolom.sql
-- Form Catatan Keseimbangan Cairan: kolom keseimbangan hanya varchar(4), padahal hasil hitung bisa
-- "-1250" atau "12345" (5 sampai 6 karakter), sehingga simpan gagal "Data too long for column 'keseimbangan'".
-- Kolom diperlebar menjadi varchar(10). Hanya diperbesar, data lama tidak berubah. Aman diulang.
-- Database: rsph21022026 (ganti sesuai nama database Anda).

ALTER TABLE `catatan_keseimbangan_cairan` MODIFY COLUMN `keseimbangan` varchar(10) NOT NULL;
