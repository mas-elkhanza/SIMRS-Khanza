<?php
    /*
     * Pengaturan dikte suara (Speech-to-Text) dengan Whisper LOKAL.
     * Salin berkas ini menjadi conf/stt_config.php, lalu ubah "aktif" menjadi true.
     * Berkas conf/stt_config.php tidak ikut di-commit (lihat .gitignore).
     *
     * Audio direkam di browser, dikirim ke server edokter ini, diubah ke WAV 16 kHz oleh ffmpeg,
     * lalu dikirim ke Whisper di komputer/server RS sendiri. Audio tidak disimpan dan tidak
     * dikirim ke layanan luar.
     *
     * Dua cara memanggil Whisper:
     *   mode "server" : Whisper berjalan sebagai layanan HTTP lokal
     *        server_tipe "whispercpp" : whisper.cpp "whisper-server"   -> http://127.0.0.1:8080/inference
     *        server_tipe "openai"     : faster-whisper-server/speaches -> http://127.0.0.1:8000/v1/audio/transcriptions
     *   mode "cli"    : memanggil program whisper.cpp (whisper-cli) langsung per rekaman
     *
     * Catatan HP: browser hanya mengizinkan mikrofon pada alamat HTTPS (atau localhost).
     * Bila edokter dibuka lewat http://IP-server dari HP, tombol mikrofon tidak bisa dipakai.
     */
    return array(
        "aktif"        => false,
        "mode"         => "server",
        "server_tipe"  => "whispercpp",
        "server_url"   => "http://127.0.0.1:8080/inference",
        "server_model" => "",                       // hanya untuk server_tipe "openai"
        "cli_bin"      => "/usr/local/bin/whisper-cli",
        "cli_model"    => "/opt/whisper/ggml-small.bin",
        "ffmpeg_bin"   => "ffmpeg",                 // Windows: "C:/ffmpeg/bin/ffmpeg.exe"
        "bahasa"       => "id",
        "prompt"       => "",                       // opsional: istilah medis agar lebih akurat
        "maks_detik"   => 90,                       // lama rekaman maksimum
        "maks_byte"    => 8388608,                  // ukuran unggahan maksimum (8 MB)
        "batas_waktu"  => 120,                      // detik, untuk ffmpeg dan Whisper
        "maks_per_jam" => 120                       // batas permintaan per sesi per jam
    );
?>
