<?php
    /*
     * Pengaturan trigger bridging versi PHP (pengganti service Java KhanzaHMSService...).
     * Salin berkas ini menjadi conf/bridging_config.php (tidak ikut di-commit, lihat .gitignore),
     * lalu isi sesuai pengaturan Khanza RS. Berkas hasil salinan berisi kunci rahasia: jangan dibagikan.
     *
     * PENTING - jangan jalankan Java dan PHP untuk layanan yang sama secara bersamaan.
     *   Keduanya akan mengirim data ganda ke BPJS / Kemenkes. Matikan dulu service Java layanan tersebut.
     *
     * Mode:
     *   "kering" : hanya mencatat apa yang AKAN dikirim. Tidak mengirim apa pun dan tidak mengubah database.
     *   "kirim"  : mengirim sungguhan. Wajib juga mengisi "java_sudah_dimatikan" => true.
     *
     * Menjalankan worker (dari terminal/CMD di folder edokter/bridging):
     *   php bridging_worker.php            : berjalan terus; tiap layanan mengikuti jadwalnya sendiri
     *   php bridging_worker.php --sekali   : cek jadwal satu kali lalu selesai (untuk cron / Task Scheduler tiap menit)
     *   php bridging_worker.php --sekali --paksa : jalankan layanan aktif sekarang juga (untuk uji coba)
     *   php bridging_worker.php --layanan=mobilejkn_fktp
     */
    return array(
        "mode"                => "kering",
        "java_sudah_dimatikan" => false,
        "interval"            => 60,            // jadwal bawaan layanan yang tidak punya jadwal sendiri (FKTP). ERM bawaan 300 detik
                                                // (Java: detik ke-1 tiap menit kelipatan 5). Dapat diubah per layanan dengan "interval".
        "zona_waktu"          => "Asia/Jakarta",
        "verifikasi_ssl"      => true,          // Java lama mematikan verifikasi sertifikat; sebaiknya tetap true
        "timeout"             => 30,
        "tanggal_mundur_hari" => 0,             // 0 = hanya registrasi hari ini (sama seperti service Java)
        "layanan" => array(
            // Mobile JKN FKTP (antrean pasien non-BPJS / batal). Nilai disamakan dengan pengaturan
            // URLMOBILEJKNFKTP, CONSIDMOBILEJKNFKTP, SECRETKEYMOBILEJKNFKTP, USERKEYMOBILEJKNFKTP,
            // USERMOBILEJKNFKTP dan PASSMOBILEJKNFKTP di Khanza.
            // Mobile JKN ERM (antrean pasien JKN: batal, task 1-7, farmasi; dan pasien onsite). Nilai disamakan dengan
            // URLAPIMOBILEJKN, CONSIDAPIMOBILEJKN, SECRETKEYAPIMOBILEJKN dan USERKEYAPIMOBILEJKN di Khanza.
            "mobilejkn_erm" => array(
                "aktif"    => false,
                "url"      => "",
                "consid"   => "",
                "secret"   => "",
                "user_key" => ""
            ),
            "mobilejkn_fktp" => array(
                "aktif"    => false,
                "url"      => "",
                "consid"   => "",
                "secret"   => "",
                "user_key" => "",
                "user"     => "",
                "pass"     => ""
            )
        )
    );
?>
