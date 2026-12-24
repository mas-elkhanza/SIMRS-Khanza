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
     *   php bridging_worker.php            : berjalan terus, siklus tiap "interval" detik
     *   php bridging_worker.php --sekali   : satu siklus lalu selesai (untuk cron / Task Scheduler tiap menit)
     *   php bridging_worker.php --layanan=mobilejkn_fktp
     */
    return array(
        "mode"                => "kering",
        "java_sudah_dimatikan" => false,
        "interval"            => 60,            // detik antar siklus (Java: tiap menit)
        "zona_waktu"          => "Asia/Jakarta",
        "verifikasi_ssl"      => true,          // Java lama mematikan verifikasi sertifikat; sebaiknya tetap true
        "timeout"             => 30,
        "tanggal_mundur_hari" => 0,             // 0 = hanya registrasi hari ini (sama seperti service Java)
        "layanan" => array(
            // Mobile JKN FKTP (antrean pasien non-BPJS / batal). Nilai disamakan dengan pengaturan
            // URLMOBILEJKNFKTP, CONSIDMOBILEJKNFKTP, SECRETKEYMOBILEJKNFKTP, USERKEYMOBILEJKNFKTP,
            // USERMOBILEJKNFKTP dan PASSMOBILEJKNFKTP di Khanza.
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
