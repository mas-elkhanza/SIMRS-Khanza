SQL KHUSUS CABANG rsph
======================
Isi folder ini adalah modifikasi database yang dipakai kode cabang rsph.
Struktur database lengkap cabang ini ada di berkas sikrsph.sql (di akar repo, menggantikan sik.sql):
dump DB real rsph (database rsph21022026, MariaDB 10.11.14, 1209 tabel), HANYA STRUKTUR, tanpa data.

!! CATATAN KEAMANAN !!
  sikrsph.sql sekarang hanya struktur (tanpa data). Versi sebelumnya (commit 9176ef0ad) berisi data nyata
  (pasien, pegawai, akun login, kunci bank) dan MASIH ADA di riwayat git repo publik ini. Anggap data itu
  sudah terbuka: ganti semua password/secret/token yang ada di database lama, dan pertimbangkan memindahkan
  proyek ke repo private baru.

!! sikrsph.sql berisi DROP TABLE IF EXISTS untuk semua 1209 tabel !!
  Mengimpornya ke database yang sedang dipakai akan MENGHAPUS seluruh data di database itu (tabel dibuat ulang kosong).
  Impor hanya ke database kosong/baru. JANGAN diimpor ke database yang berisi data.

JALUR A. DATABASE BARU/KOSONG (impor sikrsph.sql lalu migrasi)
  1. Buat database kosong, lalu impor (charset utf8mb4):
         mysql -u root -p --default-character-set=utf8mb4 --max_allowed_packet=256M nama_db < sikrsph.sql
  2. 9_update_upstream/01 sampai 05 (berurutan), lalu 06 jika perlu.
     Tanpa langkah 2 aplikasi versi terbaru TIDAK bisa login (kolom hak akses baru di tabel user)
     dan beberapa form gagal (tabel/kolom baru dari upstream).
  sikrsph.sql sudah memuat tabel handover dan hak aksesnya, jadi 5_handover tidak perlu dijalankan.

JALUR B. DATABASE YANG SUDAH BERJALAN DAN BERISI DATA (jangan impor sikrsph.sql)
  Cadangkan database, lalu jalankan 9_update_upstream/01 sampai 05 (06 jika perlu).
  Jika database itu belum punya tabel handover, jalankan juga 5_handover/01 dan 02 lebih dulu.

ISI sikrsph.sql (sudah termasuk modifikasi cabang ini, jadi folder 1,2,3,4,5,6,8 tidak perlu dijalankan
lagi di Jalur A): tabel bedah/anestesi, penandaan lokasi luka, jam persetujuan, perencanaan pulang
(7 kolom), pelaksanaan_pencegahan_jatuh_*, handover dan validasi_handover, pemberi_informasi, serta
mapping_kelompok_ranap dan mapping_kelompok_ranap_nama (filter kamar ranap). Folder 1,2,3,4,5,6,8 tetap disimpan sebagai
riwayat dan untuk database lain yang belum punya perubahan itu.

URUTAN SKRIP LAMA (jalankan berurutan menurut nomor folder, lalu nama berkas)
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

9_update_upstream/  (penyesuaian DB dengan upstream mas-elkhanza/simrs-khanza, tip 658e8e022)
  Dihasilkan dengan membandingkan struktur sikrsph.sql dengan sik.sql upstream terbaru.
  Diuji dua kali berturut-turut pada struktur sikrsph.sql: tanpa error, hasil akhir sama dengan upstream
  kecuali bagian milik rsph (daftar di bawah).
  01_tabel_baru_upstream.sql        42 tabel baru (tanpa data contoh upstream)
  02_kolom_baru_upstream.sql        3344 kolom baru pada 211 tabel lama (ditambah di ujung tabel)
  03_hak_akses_user_upstream.sql    38 kolom hak akses baru di tabel user (wajib untuk login)
  04_penyesuaian_struktur_upstream.sql
                                    25 varchar diperlebar, skrining_nutrisi_lansia.nilai4 jadi enum('0','1','2'),
                                    7 foreign key pcra_icra_pengkajian_risiko_prakonstruksi_* (ON DELETE CASCADE)
  05_perbaiki_enum_karakter.sql     perbaiki 9 kolom enum yang karakternya rusak di sikrsph.sql
                                    (mis. 'Lain-lain' tertulis 'Lain' + 3 karakter aneh) dan pindahkan data lamanya
  06_data_awal_master_opsional.sql  OPSIONAL: data master tabel baru (item PCRA/ICRA, kelas kewaspadaan, mapping diet)
  Sengaja TIDAK diubah (milik rsph): persetujuan_penolakan_tindakan.tanggal (datetime) dan
  hubungan_penerima_informasi (ada Suami/Istri), surat_persetujuan_umum.tanggal (datetime), detail_periksa_labpa.makroskopik/mikroskopik (longtext),
  penilaian_lanjutan_resiko_jatuh_*.saran (text), kolom tambahan rsph di tabel user dan di
  dua tabel penilaian_awal_keperawatan_* (7 kolom perencanaan pulang).
  Urutan kolom di penilaian_awal_keperawatan_ranap dan penilaian_awal_keperawatan_kebidanan_ranap:
  kolom asli, 7 kolom rsph, lalu kolom baru upstream (sesuai INSERT posisional di kode).

10_perbaikan_rsph/  (perbaikan setelah update upstream; jalankan SETELAH 9_update_upstream 01-05)
  01_keseimbangan_cairan_kolom.sql  catatan_keseimbangan_cairan.keseimbangan varchar(4) -> varchar(10)
                                    (nilai seperti 400, -100, 3000 sebelumnya gagal disimpan: Data too long)
  02_labpa_narasi_longtext.sql      temporary_lab.temp3/temp4 varchar(1000) -> longtext
                                    (narasi makroskopik/mikroskopik cetak Lab PA tidak lagi terpotong 1000 karakter)
  03_hak_akses_daftar_bimbingan_rohani.sql
                                    kolom hak akses user.daftar_bimbingan_rohani (menu Daftar Bimbingan Rohani).
                                    WAJIB sebelum aplikasi versi ini dijalankan: akses.java membaca kolom ini saat login.
  Catatan: form MEOWS dan Keseimbangan Cairan versi upstream menyimpan semua kolom (INSERT posisional),
  jadi 9_update_upstream/02 (kolom baru) harus sudah dijalankan pada database yang dipakai.
  Deploy bersamaan: jar hasil build baru + folder report (rptLabelDiet, rptLabelDaftarObat, rptItemResepPulang*.jasper).

sql_satusehat/ (dari upstream): TIDAK perlu dijalankan. Kolom ID SatuSehat yang ditambahkannya
(penilaian_bayi_baru_lahir dan penilaian_medis_igd) sudah ada di 9_update_upstream/02_kolom_baru_upstream.sql.
Kedua skrip itu tanpa IF NOT EXISTS, jadi bila dijalankan setelah 02 hasilnya error "Duplicate column".

CARA MENJALANKAN SKRIP
  Pilih database SIMRS yang dipakai lalu jalankan skrip sesuai urutan, misalnya lewat
  HeidiSQL/Navicat atau:
      mysql -u root -p --default-character-set=utf8mb4 nama_database < sql/9_update_upstream/01_tabel_baru_upstream.sql
  Semua skrip aman dijalankan berulang (CREATE TABLE IF NOT EXISTS, ADD COLUMN IF NOT EXISTS,
  atau dicek lewat information_schema). Butuh MariaDB 10.0.2 ke atas (diuji di 10.11).
  Cadangkan database sebelum menjalankan. Skrip membutuhkan hak ALTER/CREATE/DROP FOREIGN KEY.

PEMERIKSAAN SETELAH 9_update_upstream/02 (INSERT form ini posisional, jumlah kolom harus tepat)
  Jalankan di database yang dipakai aplikasi; hasilnya harus persis seperti kolom "harus":
      SELECT table_name, COUNT(*) AS jumlah_kolom FROM information_schema.columns
      WHERE table_schema = DATABASE()
        AND table_name IN ('penilaian_awal_keperawatan_kebidanan_ranap','penilaian_awal_keperawatan_ranap','laporan_operasi')
      GROUP BY table_name;
  penilaian_awal_keperawatan_kebidanan_ranap harus 237, penilaian_awal_keperawatan_ranap harus 257, laporan_operasi harus 16.
  Kurang dari itu: jalankan 02_kolom_baru_upstream.sql. Lebih dari itu: ada kolom tambahan lain di DB itu,
  periksa dulu; aplikasi akan gagal simpan dengan pesan "Column count doesn't match value count".
