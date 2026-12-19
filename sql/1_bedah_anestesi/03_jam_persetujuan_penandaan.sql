-- =====================================================================
--  Jam (waktu) persetujuan pasien/wali - Penandaan Lokasi Luka
--
--  Menambah kolom waktu_persetujuan (tanggal & jam foto persetujuan diambil)
--  pada bukti_penandaan_lokasi_luka. Dipakai oleh halaman webapp
--  penandaanlokasiluka dan tombol Surat di form Penandaan Lokasi Luka.
--
--  Jalankan SETELAH 02_persetujuan_pasien_penandaan.sql. Aman dijalankan ulang.
--  Sebelum dijalankan, webapp tetap berfungsi (bukti tersimpan tanpa jam).
-- =====================================================================
ALTER TABLE `bukti_penandaan_lokasi_luka`
  ADD COLUMN IF NOT EXISTS `waktu_persetujuan` datetime NULL DEFAULT NULL AFTER `photo`;
