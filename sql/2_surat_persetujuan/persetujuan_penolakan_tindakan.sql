-- Hubungan penerima informasi : tambah pilihan "Suami" dan "Istri"
-- Urutan sama dengan ComboBox HubunganDenganPasien di form SuratPersetujuanPenolakanTindakan
-- (indeks 0 = "Diri Sendiri" tetap, karena form memakai indeks 0 untuk mengisi data pasien otomatis).
-- Data lama tidak berubah (nilai ENUM dikonversi berdasarkan teks). Tabel latin1, jadi tanpa CHARACTER SET.
ALTER TABLE persetujuan_penolakan_tindakan
  MODIFY COLUMN hubungan_penerima_informasi
  ENUM('Diri Sendiri','Suami','Istri','Orang Tua','Anak','Saudara Kandung','Teman','Lain-lain') NOT NULL;

-- Cek hasil (opsional) :
-- SHOW COLUMNS FROM persetujuan_penolakan_tindakan LIKE 'hubungan_penerima_informasi';
