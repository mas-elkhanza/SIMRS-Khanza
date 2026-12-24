# Dikte suara (Speech-to-Text) di E-Dokter

Kolom catatan, laporan, resume, diagnosa klinis, dan materi edukasi punya tombol mikrofon bila fitur ini diaktifkan.
Suara direkam di browser, diproses di server RS sendiri (ffmpeg lalu Whisper lokal), dan tidak disimpan maupun dikirim ke layanan luar.

## Yang perlu dipasang di server
1. **ffmpeg** (harus bisa dipanggil dari PHP). Windows: unduh build ffmpeg, isi `ffmpeg_bin` dengan jalur lengkap `ffmpeg.exe`.
2. **Whisper lokal**, pilih salah satu:
   - **whisper.cpp** dengan model multibahasa (mis. `ggml-small.bin` atau `ggml-medium.bin`; model berakhiran `.en` hanya Inggris).
     - Mode `server`: jalankan `whisper-server` (contoh: `whisper-server -m ggml-small.bin --port 8080 -l id`), alamat `http://127.0.0.1:8080/inference`.
     - Mode `cli`: arahkan `cli_bin` ke `whisper-cli` dan `cli_model` ke berkas model.
   - **faster-whisper-server / speaches** (tipe `openai`): alamat `http://127.0.0.1:8000/v1/audio/transcriptions`.
3. Ekstensi PHP **curl** aktif (untuk mode `server`).

## Mengaktifkan
1. Salin `conf/stt_config.contoh.php` menjadi `conf/stt_config.php` (berkas ini tidak ikut di-commit).
2. Ubah `"aktif"` menjadi `true` dan sesuaikan alamat/jalur Whisper.
3. Muat ulang halaman E-Dokter. Tombol mikrofon muncul di kolom bertanda dikte.

## Catatan penting
- **HTTPS wajib untuk HP.** Browser hanya mengizinkan mikrofon pada HTTPS (atau `localhost`). Bila E-Dokter dibuka lewat `http://IP-server`, tombol akan menampilkan pesan bahwa mikrofon butuh HTTPS.
- Model `small` cukup untuk bahasa Indonesia sehari-hari di CPU; `medium` lebih akurat tetapi lebih lambat. Untuk istilah medis, isi `"prompt"` dengan daftar istilah yang sering dipakai.
- Hasil dikte selalu perlu dibaca ulang dokter sebelum disimpan.
- Batas: rekaman maksimum 90 detik, 8 MB, 120 permintaan per sesi per jam (bisa diubah di config).
