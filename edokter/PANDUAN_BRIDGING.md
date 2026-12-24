# Trigger bridging versi PHP (pengganti service Java)

Folder `bridging/` memuat worker PHP (CLI) yang meniru service Java `KhanzaHMSService...` (siklus tiap menit).
Halaman **Status Bridging** di E-Dokter (menu samping) hanya menampilkan ringkasan; worker TIDAK dijalankan dari browser.

## Status porting
| Layanan Java | Status PHP |
|---|---|
| KhanzaHMSServiceMobileJKNFKTP (antrean non-BPJS: add, task 1, task 2 + batal) | **Sudah** (`jobs/mobilejkn_fktp.php`) |
| KhanzaHMSServiceMobileJKNERM (batal, task 1-7 pasien JKN, pasien onsite, farmasi) | **Sudah** (`jobs/mobilejkn_erm.php`, jadwal 5 menit) |
| KhanzaHMSServiceMobileJKN (service lain untuk Mobile JKN) | Belum |
| KhanzaHMSServicePCare, Aplicare, Mandiri, SPDGT, SIRSYankes | Belum |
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
