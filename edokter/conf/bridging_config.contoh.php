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
     *   php bridging_worker.php --layanan=mobilejkn_fktp   (juga: mobilejkn_erm, pcare, satusehat)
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
            // PCare (pendaftaran, kunjungan, obat, tindakan; jadwal bawaan 600 detik). Nilai disamakan dengan URLAPIPCARE,
            // CONSIDAPIPCARE, SECRETKEYAPIPCARE, USERKEYAPIPCARE, USERPCARE dan PASSPCARE di Khanza.
            // "kirim_tindakan" => false bila tindakan tidak ingin ikut dikirim (di Java bagian tindakan tidak pernah terkirim karena galat kolom).
            "pcare" => array(
                "aktif"          => false,
                "url"            => "",
                "consid"         => "",
                "secret"         => "",
                "user_key"       => "",
                "user"           => "",
                "pass"           => "",
                "kirim_tindakan" => true
            ),
            // Satu Sehat (Kemenkes, FHIR) - TAHAP 1: Encounter, Condition dan Observation tanda vital. Jenis data lain
            // (obat, lab, radiologi, vaksin, prosedur, dst.) masih dikirim service Java. Jadwal bawaan 240 detik:
            // tiap siklus mengirim Encounter untuk permintaan radiologi; tiap "selang_jam" jam (jam 00, 04, 08, ...) mengirim
            // Encounter, tanda vital dan diagnosa. Nilai disamakan dengan URLAUTHSATUSEHAT, URLFHIRSATUSEHAT,
            // CLIENTIDSATUSEHAT, SECRETKEYSATUSEHAT dan IDSATUSEHAT (id organisasi) di Khanza. Alamat wajib https.
            "satusehat" => array(
                "aktif"         => false,
                "url_auth"      => "",     // mis. https://api-satusehat.kemkes.go.id/oauth2/v1
                "url_fhir"      => "",     // mis. https://api-satusehat.kemkes.go.id/fhir-r4/v1
                "client_id"     => "",
                "secret"        => "",
                "id_organisasi" => "",
                "selang_jam"    => 4,      // kelompok Encounter/tanda vital/diagnosa dijalankan pada jam kelipatan ini
                "batas_detik"   => 600     // satu siklus berhenti setelah selama ini; sisanya dilanjutkan di siklus berikutnya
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
