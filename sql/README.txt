SQL KHUSUS CABANG rsam
======================
Isi folder ini hanya modifikasi database yang dipakai kode cabang rsam
(RM Bedah/Anestesi, penandaan lokasi luka, surat persetujuan/penolakan tindakan,
Pemberi Informasi).

URUTAN
  1_bedah_anestesi/01_tabel_baru.sql
      skor_padss_pasca_anestesi, penandaan_lokasi_luka_goresan + 4 kolom hak akses di tabel user
  1_bedah_anestesi/02_persetujuan_pasien_penandaan.sql
      antripenandaanlokasiluka, bukti_penandaan_lokasi_luka
  2_surat_persetujuan/04_jam_persetujuan_penolakan_tindakan.sql
      kolom waktu_persetujuan pada tabel bukti persetujuan/penolakan tindakan
  2_surat_persetujuan/persetujuan_penolakan_tindakan.sql
      hubungan_penerima_informasi ditambah Suami/Istri
  6_pemberi_informasi/01_pemberi_informasi.sql
      pemberi_informasi dan jenis_pemberi_informasi (Dokter/Perawat)

CARA MENJALANKAN
  Pilih database SIMRS yang dipakai (USE nama_database;) lalu jalankan skrip
  sesuai urutan di bawah, misalnya lewat HeidiSQL/Navicat atau:
      mysql -u root -p nama_database < sql/1_bedah_anestesi/01_tabel_baru.sql
  Semua skrip aman dijalankan berulang (CREATE TABLE IF NOT EXISTS,
  ADD COLUMN IF NOT EXISTS, atau dicek lewat information_schema).
  Butuh MariaDB 10.0.2 ke atas. Cadangkan database sebelum menjalankan.
  File sik.sql TIDAK diubah; folder ini hanya berisi modifikasi cabang ini.

CATATAN PENTING
  Tabel penandaan_lokasi_luka, catatan_durante_anestesi dan
  catatan_observasi_ruang_pulih sudah ada di database RS dan dipakai apa
  adanya. Tabel itu TIDAK ada di sik.sql repo ini dan tidak dibuat oleh skrip
  mana pun di sini. 02_persetujuan_pasien_penandaan.sql memerlukan
  penandaan_lokasi_luka sudah ada (foreign key). Pada database kosong yang
  hanya berisi sik.sql dari repo, skrip itu akan gagal sampai tabel tersebut
  dibuat (misalnya dari sik.sql resmi yang lebih baru).

BELUM DIJALANKAN DI CABANG INI (tidak dipakai kode rsam)
  Perencanaan pulang, pencegahan jatuh, handover, filter kamar ranap,
  pilihan Metode edukasi tambahan. Ada di cabang rsph.
