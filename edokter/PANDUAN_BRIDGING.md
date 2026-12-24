# Trigger bridging versi PHP (pengganti service Java)

Folder `bridging/` memuat worker PHP (CLI) yang meniru service Java `KhanzaHMSService...` (siklus tiap menit).
Halaman **Status Bridging** di E-Dokter (menu samping) hanya menampilkan ringkasan; worker TIDAK dijalankan dari browser.

## Status porting
| Layanan Java | Status PHP |
|---|---|
| KhanzaHMSServiceMobileJKNFKTP (antrean non-BPJS: add, task 1, task 2 + batal) | **Sudah** (`jobs/mobilejkn_fktp.php`) |
| KhanzaHMSServiceMobileJKNERM (batal, task 1-7 pasien JKN, pasien onsite, farmasi) | **Sudah** (`jobs/mobilejkn_erm.php`, jadwal 5 menit) |
| KhanzaHMSServiceMobileJKN (service lain untuk Mobile JKN) | Belum |
| KhanzaHMSServicePCare (pendaftaran, kunjungan, obat, tindakan) | **Sudah** (`jobs/pcare.php`, jadwal 10 menit; balasan terenkripsi dibuka oleh `bpjs_enc.php`) |
| Aplicare, Mandiri, SPDGT, SIRSYankes | Belum |
| KhanzaHMSServiceSatuSehat (sangat besar, ~8.800 baris) | Belum |

Semua yang sudah ada diuji hanya dengan **server BPJS palsu** (tanda tangan HMAC, alur task, penolakan, gangguan jaringan). Belum pernah dicoba ke server BPJS/Kemenkes asli. Mulai selalu dari mode `kering`.

Java dan PHP berdampingan: service Java tidak diubah. Untuk satu layanan, pilih salah satu yang aktif.

## Cara pakai
1. Salin `conf/bridging_config.contoh.php` menjadi `conf/bridging_config.php` (tidak ikut di-commit), isi URL, consid, secret, user_key, user, pass dari pengaturan Khanza.
2. Jalankan percobaan: `php bridging_worker.php --sekali --bawel` di folder `edokter/bridging`. Mode bawaan `kering` hanya mencatat "AKAN KIRIM ..." di `bridging/log/` dan tidak mengubah database.
3. Setelah log sesuai harapan: **matikan service Java layanan itu**, lalu di config ubah `"mode" => "kirim"` dan `"java_sudah_dimatikan" => true`. Worker menolak mode `kirim` tanpa pernyataan itu karena Java dan PHP bersamaan akan mengirim data ganda ke BPJS.
4. Jalankan terus-menerus: `php bridging_worker.php`, atau jadwalkan `php bridging_worker.php --sekali` tiap menit (cron / Task Scheduler). Hanya satu worker yang bisa berjalan (kunci berkas).
   Tiap layanan punya jadwal sendiri (FKTP tiap menit, ERM tiap 5 menit; bisa diubah dengan `"interval"` di pengaturan layanan). Untuk uji coba, `--paksa` menjalankan layanan aktif sekarang juga.

## Perbedaan dengan Java (disengaja)
- Query memakai prepared statement; log tidak memuat NIK, telepon, atau nama pasien.
- Sertifikat SSL diverifikasi (Java lama mematikannya; bisa dimatikan lewat `verifikasi_ssl` bila terpaksa).
- Header dan tanda tangan memakai satu cap waktu yang sama.
- Hari praktik diambil dari tanggal registrasi (Java memakai hari saat service dinyalakan).
- Gagal jaringan/balasan bukan JSON dianggap gagal dan dicoba lagi siklus berikutnya; `/antrean/add` yang sudah diterima BPJS diingat per hari agar tidak dikirim ulang tiap menit.
- MobileJKNERM: batal yang dibuat hari ini ikut terkirim pada siklus yang sama (Java hanya sampai pukul 00:00 sehingga tertunda sehari), `NOT EXISTS` menggantikan `NOT IN`, dan penghapusan task 99 saat batal ditolak memakai `no_rawat_batal` (Java memakai kolom yang tidak ada di tabel itu). Seperti Java, satu task maju per siklus, dan waktu task 1-2 adalah waktu rekaan (validasi / jam registrasi dikurangi beberapa menit).

### PCare
- Alur sama dengan Java: pendaftaran berstatus `Gagal` dikirim dulu (lalu dibuatkan `pemeriksaan_ralan` bila belum ada, suhu masih kosong sehingga dokter/perawat harus melengkapinya), kunjungan dikirim bila data fisik (tensi, nadi, respirasi, tinggi, berat, suhu, keluhan, kesadaran), diagnosa utama, mapping dokter dan mapping poli sudah ada, lalu obat dan tindakan yang sudah dimapping.
- Kunjungan yang tidak jadi terkirim karena jaringan putus, 5xx atau 408 disimpan `Gagal` di `pcare_kunjungan_umum` dan dikirim ulang di siklus berikut (di Java disimpan `Terkirim` dengan nomor kunjungan basi, sehingga tidak pernah dicoba lagi). Penolakan PCare (mis. 412) tidak menyimpan apa pun; dicoba lagi tiap siklus seperti Java.
- Data yang dikirim diambil dari pemeriksaan TERBARU (Java memakai urutan `tgl, jam desc` yang memilih tanggal terawal), kunjungan dilewati bila mapping poli PCare tidak ada (Java tetap mengirim kode poli RS), `kdTkp` pendaftaran dikirim `10`/`20`/`50` (Java mengirim teks lengkap), dan urutan kode prognosa diperbaiki (di Java "dubia ad malam" selalu terbaca "malam" sehingga kode 04 dan 05 tidak pernah dipakai).
- Bagian **tindakan**: di Java pengecekan "sudah terkirim" memakai kolom `jam` yang tidak ada pada query tindakan, sehingga tampaknya tindakan tidak pernah sampai terkirim. Di PHP sudah diperbaiki, jadi tindakan yang sudah dimapping akan benar-benar dikirim. Bila tidak diinginkan: `"kirim_tindakan" => false` pada pengaturan `pcare`. Periksa dulu baris "AKAN KIRIM /tindakan" di mode `kering`.
- Lingkar perut rawat inap tetap 40 (sama dengan Java). Kesadaran selain Compos Mentis/Somnolence/Sopor/Coma membuat kunjungan dilewati (alasan dicatat sekali per hari di log).
- Teks yang tidak bisa disimpan di kolom latin1 diganti agar data yang sudah diterima PCare tetap tercatat lokal. Bila penyimpanan gagal sesudah PCare menerima kunjungan, log memuat nomor kunjungannya untuk diisi manual.
