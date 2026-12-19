SQL KHUSUS CABANG rsph
======================
Isi folder ini hanya modifikasi database yang dipakai kode cabang rsph.

URUTAN (jalankan berurutan menurut nomor folder, lalu nama berkas)
  1_bedah_anestesi/01_tabel_baru.sql
  1_bedah_anestesi/02_persetujuan_pasien_penandaan.sql
  1_bedah_anestesi/03_jam_persetujuan_penandaan.sql
      RM Bedah/Anestesi, penandaan lokasi luka (+ jam persetujuan), hak akses user
  2_surat_persetujuan/04_jam_persetujuan_penolakan_tindakan.sql
  2_surat_persetujuan/05_jam_persetujuan_umum_dan_penolakan_tindakan.sql
  2_surat_persetujuan/persetujuan_penolakan_tindakan.sql
      kolom waktu_persetujuan pada surat persetujuan umum/penolakan; Suami/Istri
  3_perencanaan_pulang/06_perencanaan_pulang_dewasa_kebidanan.sql
      7 kolom perencanaan pulang pada penilaian awal keperawatan ranap dewasa dan kebidanan
  4_pencegahan_jatuh/01_tabel_pelaksanaan_pencegahan_jatuh.sql
  4_pencegahan_jatuh/02_hak_akses_user.sql
  4_pencegahan_jatuh/03_ubah_kolom_saran_menjadi_text.sql
      6 tabel pelaksanaan_pencegahan_jatuh_*, hak akses user, kolom saran jadi TEXT
  5_handover/01_tabel_handover.sql
  5_handover/02_hak_akses_user.sql
      tabel handover dan validasi_handover, hak akses user
  6_pemberi_informasi/01_pemberi_informasi.sql
      pemberi_informasi dan jenis_pemberi_informasi (Dokter/Perawat)
  8_pelaksanaan_edukasi/01_metode_edukasi.sql
      Metode edukasi pada Pelaksanaan Informasi dan Edukasi diperluas menjadi 7 pilihan
      (Ceramah, Diskusi, Demonstrasi, Simulasi, Observasi, Praktik Langsung, Lain-lain)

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

SKRIP YANG BELUM ADA
  Filter kamar ranap (mapping_kelompok_ranap dan mapping_kelompok_ranap_nama)
  dipakai oleh DlgKamarInap.java dan DlgMappingKamarInap.java di cabang ini,
  tetapi skrip pembuatannya BELUM ada di repo. Tempatnya dicadangkan di folder
  7_mapping_kelompok_ranap/ (berkas 07_mapping_kelompok_ranap.sql milik
  cabang ini).
