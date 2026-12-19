SQL KHUSUS CABANG kpnm
======================
Belum ada skrip modifikasi database untuk cabang ini.

Pemeriksaan otomatis terhadap kode cabang (kpnm, sik.sql lebih lama: 1187 tabel) tidak menemukan tabel atau
kolom yang dipakai kode tetapi tidak ada di sik.sql cabang ini. sik.sql tidak
diubah.

Batas pemeriksaan: hanya mendeteksi nama tabel dan kolom (tabel.kolom) yang
tertulis di src/*.java dan webapps/*.php. Perubahan jenis lain (tipe kolom,
isi data, trigger, view, indeks) tidak bisa dideteksi dari kode.

Bila cabang ini nanti punya modifikasi database, letakkan skripnya di folder
ini dengan pola yang sama seperti cabang rsph/rsam:
    sql/<nomor>_<nama_fitur>/NN_nama_berkas.sql
dan tulis di sini urutan menjalankannya. Skrip sebaiknya aman dijalankan
berulang (CREATE TABLE IF NOT EXISTS, ADD COLUMN IF NOT EXISTS).
