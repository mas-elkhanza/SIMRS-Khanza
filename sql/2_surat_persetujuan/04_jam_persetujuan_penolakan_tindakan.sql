-- =====================================================================
--  Jam (waktu) persetujuan pada Surat Persetujuan/Penolakan Tindakan
--
--  Kolom persetujuan_penolakan_tindakan.tanggal bertipe DATE (tanpa jam),
--  sehingga surat yang tercetak tidak memuat jam. Skrip ini menambahkan
--  waktu foto persetujuan diambil di webapps/persetujuantindakan
--  (pembuat pernyataan/penerima informasi dan saksi keluarga).
--
--  Aman dijalankan ulang (MariaDB 10.0+ mendukung IF NOT EXISTS pada kolom).
--  Jalankan SEKALI, lalu ganti webapps/persetujuantindakan/pages/storeImage.php
--  dan storeImage2.php, SuratPersetujuanPenolakanTindakan.java dan
--  rptSuratPersetujuanPenolakanTindakan.jasper dengan file baru.
--  Data lama: jam tampil kosong (tidak ada catatan waktu sebelumnya).
-- =====================================================================
ALTER TABLE `bukti_persetujuan_penolakan_tindakan_penerimainformasi`
  ADD COLUMN IF NOT EXISTS `waktu_persetujuan` datetime NULL DEFAULT NULL AFTER `photo`;

ALTER TABLE `bukti_persetujuan_penolakan_tindakan_saksikeluarga`
  ADD COLUMN IF NOT EXISTS `waktu_persetujuan` datetime NULL DEFAULT NULL AFTER `photo`;
