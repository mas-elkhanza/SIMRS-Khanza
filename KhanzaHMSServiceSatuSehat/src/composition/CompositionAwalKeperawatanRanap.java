package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanRanap extends Composition {
    public CompositionAwalKeperawatanRanap() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Informasi","Ket Informasi","ID Observation Informasi","Tiba Diruang Rawat","Kasus Trauma","Cara Masuk","ID Observation Cara Masuk","RPS",
                "ID Observation RPS","RPD","ID Observation RPD","RPK","ID Observation RPK","RPO","ID Observation RPO","Riwayat Pembedahan","Riwayat Dirawat Dirs","Riwayat Tranfusi","ID Observation Riwayat Tindakan","Alat Bantu Dipakai","ID Observation Alat Bantu",
                "Riwayat Kehamilan","Riwayat Kehamilan Perkiraan","ID Observation Kehamilan","Riwayat Alergi","ID Observation Alergi","Riwayat Merokok","Riwayat Merokok Jumlah","ID Observation Merokok","Riwayat Alkohol","Riwayat Alkohol Jumlah","ID Observation Alkohol",
                "Riwayat Narkoba","ID Observation Narkoba","Riwayat Olahraga","ID Observation Olahraga","Mental","ID Observation Mental","Keadaan Umum","ID Observation Keadaan Umum","GCS","ID Observation Gcs","TD","ID Observation Td","Nadi","ID Observation Nadi","RR",
                "ID Observation Rr","Suhu","ID Observation Suhu","SpO2","ID Observation Spo2","BB","ID Observation Bb","TB","ID Observation Tb","Susunan Kepala","Susunan Kepala Keterangan","Susunan Wajah","Susunan Wajah Keterangan","ID Observation Kepala Wajah",
                "Susunan Leher","ID Observation Leher","Susunan Kejang","Susunan Kejang Keterangan","Susunan Sensorik","ID Observation Saraf Pusat","Kardiovaskuler Denyut Nadi","Kardiovaskuler Sirkulasi","Kardiovaskuler Sirkulasi Keterangan","Kardiovaskuler Pulsasi",
                "ID Observation Kardiovaskuler","Respirasi Pola Nafas","Respirasi Retraksi","Respirasi Suara Nafas","Respirasi Volume Pernafasan","Respirasi Jenis Pernafasan","Respirasi Jenis Pernafasan Keterangan","Respirasi Irama Nafas","Respirasi Batuk",
                "ID Observation Respirasi","Gastrointestinal Mulut","Gastrointestinal Mulut Keterangan","Gastrointestinal Gigi","Gastrointestinal Gigi Keterangan","Gastrointestinal Lidah","Gastrointestinal Lidah Keterangan","Gastrointestinal Tenggorokan",
                "Gastrointestinal Tenggorokan Keterangan","ID Observation Mulut Tenggorokan","Gastrointestinal Abdomen","Gastrointestinal Abdomen Keterangan","Gastrointestinal Peistatik Usus","Gastrointestinal Anus","ID Observation Abdomen","Neurologi Pengelihatan",
                "Neurologi Pengelihatan Keterangan","Neurologi Alat Bantu Penglihatan","ID Observation Penglihatan","Neurologi Pendengaran","ID Observation Pendengaran","Neurologi Bicara","Neurologi Bicara Keterangan","Neurologi Sensorik","Neurologi Motorik",
                "Neurologi Kekuatan Otot","ID Observation Neurologi","Integument Warnakulit","Integument Turgor","Integument Kulit","Integument Dekubitas","ID Observation Integumen","Muskuloskletal Pergerakan Sendi","Muskuloskletal Kekauatan Otot",
                "Muskuloskletal Nyeri Sendi","Muskuloskletal Nyeri Sendi Keterangan","Muskuloskletal Oedema","Muskuloskletal Oedema Keterangan","Muskuloskletal Fraktur","Muskuloskletal Fraktur Keterangan","ID Observation Muskuloskeletal","Eliminasi Bab Frekuensi Jumlah",
                "Eliminasi Bab Frekuensi Durasi","Eliminasi Bab Konsistensi","Eliminasi Bab Warna","Eliminasi Bak Frekuensi Jumlah","Eliminasi Bak Frekuensi Durasi","Eliminasi Bak Warna","Eliminasi Bak Lainlain","ID Observation Eliminasi","Pola Aktifitas Makanminum",
                "Pola Aktifitas Mandi","Pola Aktifitas Eliminasi","Pola Aktifitas Berpakaian","Pola Aktifitas Berpindah","ID Observation Adl","Pola Nutrisi Frekuesi Makan","Pola Nutrisi Jenis Makanan","Pola Nutrisi Porsi Makan","ID Observation Pola Nutrisi",
                "Pola Tidur Lama Tidur","Pola Tidur Gangguan","ID Observation Pola Tidur","Pengkajian Fungsi Kemampuan Sehari","Pengkajian Fungsi Aktifitas","Pengkajian Fungsi Berjalan","Pengkajian Fungsi Berjalan Keterangan","Pengkajian Fungsi Ambulasi",
                "Pengkajian Fungsi Kesimpulan","ID Observation Fungsi","Pengkajian Fungsi Ekstrimitas Atas","Pengkajian Fungsi Ekstrimitas Atas Keterangan","Pengkajian Fungsi Ekstrimitas Bawah","Pengkajian Fungsi Ekstrimitas Bawah Keterangan","ID Observation Ekstrimitas",
                "Pengkajian Fungsi Menggenggam","Pengkajian Fungsi Menggenggam Keterangan","Pengkajian Fungsi Koordinasi","Pengkajian Fungsi Koordinasi Keterangan","ID Observation Koordinasi","Riwayat Psiko Kondisi Psiko","ID Observation Kondisi Psiko",
                "Riwayat Psiko Gangguan Jiwa","ID Observation Gangguan Jiwa","Riwayat Psiko Perilaku","Riwayat Psiko Perilaku Keterangan","ID Observation Perilaku","Riwayat Psiko Hubungan Keluarga","ID Observation Hubungan","Riwayat Psiko Tinggal",
                "Riwayat Psiko Tinggal Keterangan","ID Observation Tinggal Dengan","Riwayat Psiko Nilai Kepercayaan","Riwayat Psiko Nilai Kepercayaan Keterangan","ID Observation Kepercayaan","Riwayat Psiko Pendidikan Pj","ID Observation Pendidikan Pj",
                "Riwayat Psiko Edukasi Diberikan","Riwayat Psiko Edukasi Diberikan Keterangan","ID Observation Edukasi","Penilaian Nyeri","Penilaian Nyeri Penyebab","Penilaian Nyeri Ket Penyebab","Penilaian Nyeri Kualitas","Penilaian Nyeri Ket Kualitas",
                "Penilaian Nyeri Lokasi","Penilaian Nyeri Menyebar","Penilaian Nyeri Skala","Penilaian Nyeri Waktu","Penilaian Nyeri Hilang","Penilaian Nyeri Ket Hilang","Penilaian Nyeri Diberitahukan Dokter","Penilaian Nyeri Jam Diberitahukan Dokter","ID Observation Nyeri",
                "Penilaian Jatuhmorse Skala1","Penilaian Jatuhmorse Nilai1","Penilaian Jatuhmorse Skala2","Penilaian Jatuhmorse Nilai2","Penilaian Jatuhmorse Skala3","Penilaian Jatuhmorse Nilai3","Penilaian Jatuhmorse Skala4","Penilaian Jatuhmorse Nilai4",
                "Penilaian Jatuhmorse Skala5","Penilaian Jatuhmorse Nilai5","Penilaian Jatuhmorse Skala6","Penilaian Jatuhmorse Nilai6","Penilaian Jatuhmorse Totalnilai","ID Observation Jatuh Morse","Penilaian Jatuhsydney Skala1","Penilaian Jatuhsydney Nilai1",
                "Penilaian Jatuhsydney Skala2","Penilaian Jatuhsydney Nilai2","Penilaian Jatuhsydney Skala3","Penilaian Jatuhsydney Nilai3","Penilaian Jatuhsydney Skala4","Penilaian Jatuhsydney Nilai4","Penilaian Jatuhsydney Skala5","Penilaian Jatuhsydney Nilai5",
                "Penilaian Jatuhsydney Skala6","Penilaian Jatuhsydney Nilai6","Penilaian Jatuhsydney Skala7","Penilaian Jatuhsydney Nilai7","Penilaian Jatuhsydney Skala8","Penilaian Jatuhsydney Nilai8","Penilaian Jatuhsydney Skala9","Penilaian Jatuhsydney Nilai9",
                "Penilaian Jatuhsydney Skala10","Penilaian Jatuhsydney Nilai10","Penilaian Jatuhsydney Skala11","Penilaian Jatuhsydney Nilai11","Penilaian Jatuhsydney Totalnilai","ID Observation Jatuh Sydney","Skrining Gizi1","Nilai Gizi1","Skrining Gizi2","Nilai Gizi2",
                "Nilai Total Gizi","Skrining Gizi Diagnosa Khusus","Skrining Gizi Ket Diagnosa Khusus","Skrining Gizi Diketahui Dietisen","Skrining Gizi Jam Diketahui Dietisen","ID Observation Skrining Gizi","Rencana Keperawatan Lainnya","ID Careplan Rencana Kep Lainnya",
                "ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_ranap.tanggal,"+
               "penilaian_awal_keperawatan_ranap.informasi,penilaian_awal_keperawatan_ranap.ket_informasi,penilaian_awal_keperawatan_ranap.id_observation_informasi,"+
               "penilaian_awal_keperawatan_ranap.tiba_diruang_rawat,penilaian_awal_keperawatan_ranap.kasus_trauma,penilaian_awal_keperawatan_ranap.cara_masuk,"+
               "penilaian_awal_keperawatan_ranap.id_observation_cara_masuk,penilaian_awal_keperawatan_ranap.rps,penilaian_awal_keperawatan_ranap.id_observation_rps,penilaian_awal_keperawatan_ranap.rpd,"+
               "penilaian_awal_keperawatan_ranap.id_observation_rpd,penilaian_awal_keperawatan_ranap.rpk,penilaian_awal_keperawatan_ranap.id_observation_rpk,penilaian_awal_keperawatan_ranap.rpo,"+
               "penilaian_awal_keperawatan_ranap.id_observation_rpo,penilaian_awal_keperawatan_ranap.riwayat_pembedahan,penilaian_awal_keperawatan_ranap.riwayat_dirawat_dirs,"+
               "penilaian_awal_keperawatan_ranap.riwayat_tranfusi,penilaian_awal_keperawatan_ranap.id_observation_riwayat_tindakan,penilaian_awal_keperawatan_ranap.alat_bantu_dipakai,"+
               "penilaian_awal_keperawatan_ranap.id_observation_alat_bantu,penilaian_awal_keperawatan_ranap.riwayat_kehamilan,penilaian_awal_keperawatan_ranap.riwayat_kehamilan_perkiraan,"+
               "penilaian_awal_keperawatan_ranap.id_observation_kehamilan,penilaian_awal_keperawatan_ranap.riwayat_alergi,penilaian_awal_keperawatan_ranap.id_observation_alergi,"+
               "penilaian_awal_keperawatan_ranap.riwayat_merokok,penilaian_awal_keperawatan_ranap.riwayat_merokok_jumlah,penilaian_awal_keperawatan_ranap.id_observation_merokok,"+
               "penilaian_awal_keperawatan_ranap.riwayat_alkohol,penilaian_awal_keperawatan_ranap.riwayat_alkohol_jumlah,penilaian_awal_keperawatan_ranap.id_observation_alkohol,"+
               "penilaian_awal_keperawatan_ranap.riwayat_narkoba,penilaian_awal_keperawatan_ranap.id_observation_narkoba,penilaian_awal_keperawatan_ranap.riwayat_olahraga,"+
               "penilaian_awal_keperawatan_ranap.id_observation_olahraga,penilaian_awal_keperawatan_ranap.pemeriksaan_mental,penilaian_awal_keperawatan_ranap.id_observation_mental,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_keadaan_umum,penilaian_awal_keperawatan_ranap.id_observation_keadaan_umum,penilaian_awal_keperawatan_ranap.pemeriksaan_gcs,"+
               "penilaian_awal_keperawatan_ranap.id_observation_gcs,penilaian_awal_keperawatan_ranap.pemeriksaan_td,penilaian_awal_keperawatan_ranap.id_observation_td,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_nadi,penilaian_awal_keperawatan_ranap.id_observation_nadi,penilaian_awal_keperawatan_ranap.pemeriksaan_rr,"+
               "penilaian_awal_keperawatan_ranap.id_observation_rr,penilaian_awal_keperawatan_ranap.pemeriksaan_suhu,penilaian_awal_keperawatan_ranap.id_observation_suhu,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_spo2,penilaian_awal_keperawatan_ranap.id_observation_spo2,penilaian_awal_keperawatan_ranap.pemeriksaan_bb,"+
               "penilaian_awal_keperawatan_ranap.id_observation_bb,penilaian_awal_keperawatan_ranap.pemeriksaan_tb,penilaian_awal_keperawatan_ranap.id_observation_tb,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_kepala,penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_kepala_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_wajah,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_wajah_keterangan,penilaian_awal_keperawatan_ranap.id_observation_kepala_wajah,penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_leher,"+
               "penilaian_awal_keperawatan_ranap.id_observation_leher,penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_kejang,penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_kejang_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_susunan_sensorik,penilaian_awal_keperawatan_ranap.id_observation_saraf_pusat,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_kardiovaskuler_denyut_nadi,penilaian_awal_keperawatan_ranap.pemeriksaan_kardiovaskuler_sirkulasi,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_kardiovaskuler_sirkulasi_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_kardiovaskuler_pulsasi,"+
               "penilaian_awal_keperawatan_ranap.id_observation_kardiovaskuler,penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_pola_nafas,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_retraksi,penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_suara_nafas,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_volume_pernafasan,penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_jenis_pernafasan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_jenis_pernafasan_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_irama_nafas,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_respirasi_batuk,penilaian_awal_keperawatan_ranap.id_observation_respirasi,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_mulut,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_mulut_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_gigi,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_gigi_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_lidah,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_lidah_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_tenggorokan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_tenggorokan_keterangan,penilaian_awal_keperawatan_ranap.id_observation_mulut_tenggorokan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_abdomen,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_abdomen_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_peistatik_usus,penilaian_awal_keperawatan_ranap.pemeriksaan_gastrointestinal_anus,"+
               "penilaian_awal_keperawatan_ranap.id_observation_abdomen,penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_pengelihatan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_pengelihatan_keterangan,penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_alat_bantu_penglihatan,"+
               "penilaian_awal_keperawatan_ranap.id_observation_penglihatan,penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_pendengaran,penilaian_awal_keperawatan_ranap.id_observation_pendengaran,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_bicara,penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_bicara_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_sensorik,penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_motorik,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_neurologi_kekuatan_otot,penilaian_awal_keperawatan_ranap.id_observation_neurologi,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_integument_warnakulit,penilaian_awal_keperawatan_ranap.pemeriksaan_integument_turgor,penilaian_awal_keperawatan_ranap.pemeriksaan_integument_kulit,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_integument_dekubitas,penilaian_awal_keperawatan_ranap.id_observation_integumen,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_pergerakan_sendi,penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_kekauatan_otot,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_nyeri_sendi,penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_nyeri_sendi_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_oedema,penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_oedema_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_fraktur,penilaian_awal_keperawatan_ranap.pemeriksaan_muskuloskletal_fraktur_keterangan,"+
               "penilaian_awal_keperawatan_ranap.id_observation_muskuloskeletal,penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bab_frekuensi_jumlah,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bab_frekuensi_durasi,penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bab_konsistensi,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bab_warna,penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bak_frekuensi_jumlah,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bak_frekuensi_durasi,penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bak_warna,"+
               "penilaian_awal_keperawatan_ranap.pemeriksaan_eliminasi_bak_lainlain,penilaian_awal_keperawatan_ranap.id_observation_eliminasi,penilaian_awal_keperawatan_ranap.pola_aktifitas_makanminum,"+
               "penilaian_awal_keperawatan_ranap.pola_aktifitas_mandi,penilaian_awal_keperawatan_ranap.pola_aktifitas_eliminasi,penilaian_awal_keperawatan_ranap.pola_aktifitas_berpakaian,"+
               "penilaian_awal_keperawatan_ranap.pola_aktifitas_berpindah,penilaian_awal_keperawatan_ranap.id_observation_adl,penilaian_awal_keperawatan_ranap.pola_nutrisi_frekuesi_makan,"+
               "penilaian_awal_keperawatan_ranap.pola_nutrisi_jenis_makanan,penilaian_awal_keperawatan_ranap.pola_nutrisi_porsi_makan,penilaian_awal_keperawatan_ranap.id_observation_pola_nutrisi,"+
               "penilaian_awal_keperawatan_ranap.pola_tidur_lama_tidur,penilaian_awal_keperawatan_ranap.pola_tidur_gangguan,penilaian_awal_keperawatan_ranap.id_observation_pola_tidur,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_kemampuan_sehari,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_aktifitas,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_berjalan,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_berjalan_keterangan,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_ambulasi,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_kesimpulan,penilaian_awal_keperawatan_ranap.id_observation_fungsi,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_ekstrimitas_atas,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_ekstrimitas_atas_keterangan,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_ekstrimitas_bawah,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_ekstrimitas_bawah_keterangan,penilaian_awal_keperawatan_ranap.id_observation_ekstrimitas,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_menggenggam,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_menggenggam_keterangan,"+
               "penilaian_awal_keperawatan_ranap.pengkajian_fungsi_koordinasi,penilaian_awal_keperawatan_ranap.pengkajian_fungsi_koordinasi_keterangan,"+
               "penilaian_awal_keperawatan_ranap.id_observation_koordinasi,penilaian_awal_keperawatan_ranap.riwayat_psiko_kondisi_psiko,penilaian_awal_keperawatan_ranap.id_observation_kondisi_psiko,"+
               "penilaian_awal_keperawatan_ranap.riwayat_psiko_gangguan_jiwa,penilaian_awal_keperawatan_ranap.id_observation_gangguan_jiwa,penilaian_awal_keperawatan_ranap.riwayat_psiko_perilaku,"+
               "penilaian_awal_keperawatan_ranap.riwayat_psiko_perilaku_keterangan,penilaian_awal_keperawatan_ranap.id_observation_perilaku,penilaian_awal_keperawatan_ranap.riwayat_psiko_hubungan_keluarga,"+
               "penilaian_awal_keperawatan_ranap.id_observation_hubungan,penilaian_awal_keperawatan_ranap.riwayat_psiko_tinggal,penilaian_awal_keperawatan_ranap.riwayat_psiko_tinggal_keterangan,"+
               "penilaian_awal_keperawatan_ranap.id_observation_tinggal_dengan,penilaian_awal_keperawatan_ranap.riwayat_psiko_nilai_kepercayaan,"+
               "penilaian_awal_keperawatan_ranap.riwayat_psiko_nilai_kepercayaan_keterangan,penilaian_awal_keperawatan_ranap.id_observation_kepercayaan,"+
               "penilaian_awal_keperawatan_ranap.riwayat_psiko_pendidikan_pj,penilaian_awal_keperawatan_ranap.id_observation_pendidikan_pj,penilaian_awal_keperawatan_ranap.riwayat_psiko_edukasi_diberikan,"+
               "penilaian_awal_keperawatan_ranap.riwayat_psiko_edukasi_diberikan_keterangan,penilaian_awal_keperawatan_ranap.id_observation_edukasi,penilaian_awal_keperawatan_ranap.penilaian_nyeri,"+
               "penilaian_awal_keperawatan_ranap.penilaian_nyeri_penyebab,penilaian_awal_keperawatan_ranap.penilaian_nyeri_ket_penyebab,penilaian_awal_keperawatan_ranap.penilaian_nyeri_kualitas,"+
               "penilaian_awal_keperawatan_ranap.penilaian_nyeri_ket_kualitas,penilaian_awal_keperawatan_ranap.penilaian_nyeri_lokasi,penilaian_awal_keperawatan_ranap.penilaian_nyeri_menyebar,"+
               "penilaian_awal_keperawatan_ranap.penilaian_nyeri_skala,penilaian_awal_keperawatan_ranap.penilaian_nyeri_waktu,penilaian_awal_keperawatan_ranap.penilaian_nyeri_hilang,"+
               "penilaian_awal_keperawatan_ranap.penilaian_nyeri_ket_hilang,penilaian_awal_keperawatan_ranap.penilaian_nyeri_diberitahukan_dokter,"+
               "penilaian_awal_keperawatan_ranap.penilaian_nyeri_jam_diberitahukan_dokter,penilaian_awal_keperawatan_ranap.id_observation_nyeri,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala1,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai1,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala2,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai2,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala3,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai3,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala4,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai4,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala5,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai5,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_skala6,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_nilai6,penilaian_awal_keperawatan_ranap.penilaian_jatuhmorse_totalnilai,"+
               "penilaian_awal_keperawatan_ranap.id_observation_jatuh_morse,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala1,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai1,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala2,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai2,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala3,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai3,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala4,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai4,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala5,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai5,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala6,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai6,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala7,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai7,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala8,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai8,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala9,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai9,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala10,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai10,"+
               "penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_skala11,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_nilai11,penilaian_awal_keperawatan_ranap.penilaian_jatuhsydney_totalnilai,"+
               "penilaian_awal_keperawatan_ranap.id_observation_jatuh_sydney,penilaian_awal_keperawatan_ranap.skrining_gizi1,penilaian_awal_keperawatan_ranap.nilai_gizi1,"+
               "penilaian_awal_keperawatan_ranap.skrining_gizi2,penilaian_awal_keperawatan_ranap.nilai_gizi2,penilaian_awal_keperawatan_ranap.nilai_total_gizi,"+
               "penilaian_awal_keperawatan_ranap.skrining_gizi_diagnosa_khusus,penilaian_awal_keperawatan_ranap.skrining_gizi_ket_diagnosa_khusus,"+
               "penilaian_awal_keperawatan_ranap.skrining_gizi_diketahui_dietisen,penilaian_awal_keperawatan_ranap.skrining_gizi_jam_diketahui_dietisen,"+
               "penilaian_awal_keperawatan_ranap.id_observation_skrining_gizi,penilaian_awal_keperawatan_ranap.rencana,penilaian_awal_keperawatan_ranap.id_careplan_rencana,"+
               "penilaian_awal_keperawatan_ranap.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_ranap on reg_periksa.no_rawat=penilaian_awal_keperawatan_ranap.no_rawat inner join pegawai on penilaian_awal_keperawatan_ranap.nip1=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_ranap.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_ranap.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("id_observation_informasi"),
                        rs.getString("tiba_diruang_rawat"),rs.getString("kasus_trauma"),rs.getString("cara_masuk"),rs.getString("id_observation_cara_masuk"),rs.getString("rps"),
                        rs.getString("id_observation_rps"),rs.getString("rpd"),rs.getString("id_observation_rpd"),rs.getString("rpk"),rs.getString("id_observation_rpk"),rs.getString("rpo"),
                        rs.getString("id_observation_rpo"),rs.getString("riwayat_pembedahan"),rs.getString("riwayat_dirawat_dirs"),rs.getString("riwayat_tranfusi"),
                        rs.getString("id_observation_riwayat_tindakan"),rs.getString("alat_bantu_dipakai"),rs.getString("id_observation_alat_bantu"),rs.getString("riwayat_kehamilan"),
                        rs.getString("riwayat_kehamilan_perkiraan"),rs.getString("id_observation_kehamilan"),rs.getString("riwayat_alergi"),rs.getString("id_observation_alergi"),
                        rs.getString("riwayat_merokok"),rs.getString("riwayat_merokok_jumlah"),rs.getString("id_observation_merokok"),rs.getString("riwayat_alkohol"),
                        rs.getString("riwayat_alkohol_jumlah"),rs.getString("id_observation_alkohol"),rs.getString("riwayat_narkoba"),rs.getString("id_observation_narkoba"),
                        rs.getString("riwayat_olahraga"),rs.getString("id_observation_olahraga"),rs.getString("pemeriksaan_mental"),rs.getString("id_observation_mental"),
                        rs.getString("pemeriksaan_keadaan_umum"),rs.getString("id_observation_keadaan_umum"),rs.getString("pemeriksaan_gcs"),rs.getString("id_observation_gcs"),
                        rs.getString("pemeriksaan_td"),rs.getString("id_observation_td"),rs.getString("pemeriksaan_nadi"),rs.getString("id_observation_nadi"),rs.getString("pemeriksaan_rr"),
                        rs.getString("id_observation_rr"),rs.getString("pemeriksaan_suhu"),rs.getString("id_observation_suhu"),rs.getString("pemeriksaan_spo2"),rs.getString("id_observation_spo2"),
                        rs.getString("pemeriksaan_bb"),rs.getString("id_observation_bb"),rs.getString("pemeriksaan_tb"),rs.getString("id_observation_tb"),rs.getString("pemeriksaan_susunan_kepala"),
                        rs.getString("pemeriksaan_susunan_kepala_keterangan"),rs.getString("pemeriksaan_susunan_wajah"),rs.getString("pemeriksaan_susunan_wajah_keterangan"),
                        rs.getString("id_observation_kepala_wajah"),rs.getString("pemeriksaan_susunan_leher"),rs.getString("id_observation_leher"),rs.getString("pemeriksaan_susunan_kejang"),
                        rs.getString("pemeriksaan_susunan_kejang_keterangan"),rs.getString("pemeriksaan_susunan_sensorik"),rs.getString("id_observation_saraf_pusat"),
                        rs.getString("pemeriksaan_kardiovaskuler_denyut_nadi"),rs.getString("pemeriksaan_kardiovaskuler_sirkulasi"),rs.getString("pemeriksaan_kardiovaskuler_sirkulasi_keterangan"),
                        rs.getString("pemeriksaan_kardiovaskuler_pulsasi"),rs.getString("id_observation_kardiovaskuler"),rs.getString("pemeriksaan_respirasi_pola_nafas"),
                        rs.getString("pemeriksaan_respirasi_retraksi"),rs.getString("pemeriksaan_respirasi_suara_nafas"),rs.getString("pemeriksaan_respirasi_volume_pernafasan"),
                        rs.getString("pemeriksaan_respirasi_jenis_pernafasan"),rs.getString("pemeriksaan_respirasi_jenis_pernafasan_keterangan"),rs.getString("pemeriksaan_respirasi_irama_nafas"),
                        rs.getString("pemeriksaan_respirasi_batuk"),rs.getString("id_observation_respirasi"),rs.getString("pemeriksaan_gastrointestinal_mulut"),
                        rs.getString("pemeriksaan_gastrointestinal_mulut_keterangan"),rs.getString("pemeriksaan_gastrointestinal_gigi"),rs.getString("pemeriksaan_gastrointestinal_gigi_keterangan"),
                        rs.getString("pemeriksaan_gastrointestinal_lidah"),rs.getString("pemeriksaan_gastrointestinal_lidah_keterangan"),rs.getString("pemeriksaan_gastrointestinal_tenggorokan"),
                        rs.getString("pemeriksaan_gastrointestinal_tenggorokan_keterangan"),rs.getString("id_observation_mulut_tenggorokan"),rs.getString("pemeriksaan_gastrointestinal_abdomen"),
                        rs.getString("pemeriksaan_gastrointestinal_abdomen_keterangan"),rs.getString("pemeriksaan_gastrointestinal_peistatik_usus"),rs.getString("pemeriksaan_gastrointestinal_anus"),
                        rs.getString("id_observation_abdomen"),rs.getString("pemeriksaan_neurologi_pengelihatan"),rs.getString("pemeriksaan_neurologi_pengelihatan_keterangan"),
                        rs.getString("pemeriksaan_neurologi_alat_bantu_penglihatan"),rs.getString("id_observation_penglihatan"),rs.getString("pemeriksaan_neurologi_pendengaran"),
                        rs.getString("id_observation_pendengaran"),rs.getString("pemeriksaan_neurologi_bicara"),rs.getString("pemeriksaan_neurologi_bicara_keterangan"),
                        rs.getString("pemeriksaan_neurologi_sensorik"),rs.getString("pemeriksaan_neurologi_motorik"),rs.getString("pemeriksaan_neurologi_kekuatan_otot"),
                        rs.getString("id_observation_neurologi"),rs.getString("pemeriksaan_integument_warnakulit"),rs.getString("pemeriksaan_integument_turgor"),
                        rs.getString("pemeriksaan_integument_kulit"),rs.getString("pemeriksaan_integument_dekubitas"),rs.getString("id_observation_integumen"),
                        rs.getString("pemeriksaan_muskuloskletal_pergerakan_sendi"),rs.getString("pemeriksaan_muskuloskletal_kekauatan_otot"),rs.getString("pemeriksaan_muskuloskletal_nyeri_sendi"),
                        rs.getString("pemeriksaan_muskuloskletal_nyeri_sendi_keterangan"),rs.getString("pemeriksaan_muskuloskletal_oedema"),
                        rs.getString("pemeriksaan_muskuloskletal_oedema_keterangan"),rs.getString("pemeriksaan_muskuloskletal_fraktur"),rs.getString("pemeriksaan_muskuloskletal_fraktur_keterangan"),
                        rs.getString("id_observation_muskuloskeletal"),rs.getString("pemeriksaan_eliminasi_bab_frekuensi_jumlah"),rs.getString("pemeriksaan_eliminasi_bab_frekuensi_durasi"),
                        rs.getString("pemeriksaan_eliminasi_bab_konsistensi"),rs.getString("pemeriksaan_eliminasi_bab_warna"),rs.getString("pemeriksaan_eliminasi_bak_frekuensi_jumlah"),
                        rs.getString("pemeriksaan_eliminasi_bak_frekuensi_durasi"),rs.getString("pemeriksaan_eliminasi_bak_warna"),rs.getString("pemeriksaan_eliminasi_bak_lainlain"),
                        rs.getString("id_observation_eliminasi"),rs.getString("pola_aktifitas_makanminum"),rs.getString("pola_aktifitas_mandi"),rs.getString("pola_aktifitas_eliminasi"),
                        rs.getString("pola_aktifitas_berpakaian"),rs.getString("pola_aktifitas_berpindah"),rs.getString("id_observation_adl"),rs.getString("pola_nutrisi_frekuesi_makan"),
                        rs.getString("pola_nutrisi_jenis_makanan"),rs.getString("pola_nutrisi_porsi_makan"),rs.getString("id_observation_pola_nutrisi"),rs.getString("pola_tidur_lama_tidur"),
                        rs.getString("pola_tidur_gangguan"),rs.getString("id_observation_pola_tidur"),rs.getString("pengkajian_fungsi_kemampuan_sehari"),rs.getString("pengkajian_fungsi_aktifitas"),
                        rs.getString("pengkajian_fungsi_berjalan"),rs.getString("pengkajian_fungsi_berjalan_keterangan"),rs.getString("pengkajian_fungsi_ambulasi"),
                        rs.getString("pengkajian_fungsi_kesimpulan"),rs.getString("id_observation_fungsi"),rs.getString("pengkajian_fungsi_ekstrimitas_atas"),
                        rs.getString("pengkajian_fungsi_ekstrimitas_atas_keterangan"),rs.getString("pengkajian_fungsi_ekstrimitas_bawah"),
                        rs.getString("pengkajian_fungsi_ekstrimitas_bawah_keterangan"),rs.getString("id_observation_ekstrimitas"),rs.getString("pengkajian_fungsi_menggenggam"),
                        rs.getString("pengkajian_fungsi_menggenggam_keterangan"),rs.getString("pengkajian_fungsi_koordinasi"),rs.getString("pengkajian_fungsi_koordinasi_keterangan"),
                        rs.getString("id_observation_koordinasi"),rs.getString("riwayat_psiko_kondisi_psiko"),rs.getString("id_observation_kondisi_psiko"),rs.getString("riwayat_psiko_gangguan_jiwa"),
                        rs.getString("id_observation_gangguan_jiwa"),rs.getString("riwayat_psiko_perilaku"),rs.getString("riwayat_psiko_perilaku_keterangan"),rs.getString("id_observation_perilaku"),
                        rs.getString("riwayat_psiko_hubungan_keluarga"),rs.getString("id_observation_hubungan"),rs.getString("riwayat_psiko_tinggal"),rs.getString("riwayat_psiko_tinggal_keterangan"),
                        rs.getString("id_observation_tinggal_dengan"),rs.getString("riwayat_psiko_nilai_kepercayaan"),rs.getString("riwayat_psiko_nilai_kepercayaan_keterangan"),
                        rs.getString("id_observation_kepercayaan"),rs.getString("riwayat_psiko_pendidikan_pj"),rs.getString("id_observation_pendidikan_pj"),
                        rs.getString("riwayat_psiko_edukasi_diberikan"),rs.getString("riwayat_psiko_edukasi_diberikan_keterangan"),rs.getString("id_observation_edukasi"),
                        rs.getString("penilaian_nyeri"),rs.getString("penilaian_nyeri_penyebab"),rs.getString("penilaian_nyeri_ket_penyebab"),rs.getString("penilaian_nyeri_kualitas"),
                        rs.getString("penilaian_nyeri_ket_kualitas"),rs.getString("penilaian_nyeri_lokasi"),rs.getString("penilaian_nyeri_menyebar"),rs.getString("penilaian_nyeri_skala"),
                        rs.getString("penilaian_nyeri_waktu"),rs.getString("penilaian_nyeri_hilang"),rs.getString("penilaian_nyeri_ket_hilang"),rs.getString("penilaian_nyeri_diberitahukan_dokter"),
                        rs.getString("penilaian_nyeri_jam_diberitahukan_dokter"),rs.getString("id_observation_nyeri"),rs.getString("penilaian_jatuhmorse_skala1"),
                        rs.getString("penilaian_jatuhmorse_nilai1"),rs.getString("penilaian_jatuhmorse_skala2"),rs.getString("penilaian_jatuhmorse_nilai2"),rs.getString("penilaian_jatuhmorse_skala3"),
                        rs.getString("penilaian_jatuhmorse_nilai3"),rs.getString("penilaian_jatuhmorse_skala4"),rs.getString("penilaian_jatuhmorse_nilai4"),rs.getString("penilaian_jatuhmorse_skala5"),
                        rs.getString("penilaian_jatuhmorse_nilai5"),rs.getString("penilaian_jatuhmorse_skala6"),rs.getString("penilaian_jatuhmorse_nilai6"),
                        rs.getString("penilaian_jatuhmorse_totalnilai"),rs.getString("id_observation_jatuh_morse"),rs.getString("penilaian_jatuhsydney_skala1"),
                        rs.getString("penilaian_jatuhsydney_nilai1"),rs.getString("penilaian_jatuhsydney_skala2"),rs.getString("penilaian_jatuhsydney_nilai2"),
                        rs.getString("penilaian_jatuhsydney_skala3"),rs.getString("penilaian_jatuhsydney_nilai3"),rs.getString("penilaian_jatuhsydney_skala4"),
                        rs.getString("penilaian_jatuhsydney_nilai4"),rs.getString("penilaian_jatuhsydney_skala5"),rs.getString("penilaian_jatuhsydney_nilai5"),
                        rs.getString("penilaian_jatuhsydney_skala6"),rs.getString("penilaian_jatuhsydney_nilai6"),rs.getString("penilaian_jatuhsydney_skala7"),
                        rs.getString("penilaian_jatuhsydney_nilai7"),rs.getString("penilaian_jatuhsydney_skala8"),rs.getString("penilaian_jatuhsydney_nilai8"),
                        rs.getString("penilaian_jatuhsydney_skala9"),rs.getString("penilaian_jatuhsydney_nilai9"),rs.getString("penilaian_jatuhsydney_skala10"),
                        rs.getString("penilaian_jatuhsydney_nilai10"),rs.getString("penilaian_jatuhsydney_skala11"),rs.getString("penilaian_jatuhsydney_nilai11"),
                        rs.getString("penilaian_jatuhsydney_totalnilai"),rs.getString("id_observation_jatuh_sydney"),rs.getString("skrining_gizi1"),rs.getString("nilai_gizi1"),
                        rs.getString("skrining_gizi2"),rs.getString("nilai_gizi2"),rs.getString("nilai_total_gizi"),rs.getString("skrining_gizi_diagnosa_khusus"),
                        rs.getString("skrining_gizi_ket_diagnosa_khusus"),rs.getString("skrining_gizi_diketahui_dietisen"),rs.getString("skrining_gizi_jam_diketahui_dietisen"),
                        rs.getString("id_observation_skrining_gizi"),rs.getString("rencana"),rs.getString("id_careplan_rencana"),rs.getString("id_composition")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Rawat Inap Umum : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,4).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder masalahbuilder = new StringBuilder();
                    StringBuilder rencanabuilder = new StringBuilder();

                    //Informasi
                    if(tabMode.getValueAt(i,11).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8674-4\"," +
                                                    "\"display\": \"History source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Informasi : "+tabMode.getValueAt(i,9).toString()+(tabMode.getValueAt(i,10).toString().equals("")?"":", "+tabMode.getValueAt(i,10).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,11);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Cara Masuk
                    if(tabMode.getValueAt(i,15).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11459-5\"," +
                                                    "\"display\": \"Transport mode EMS system\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tiba Di Ruang Rawat : "+tabMode.getValueAt(i,12).toString()+", "+"Kasus Trauma : "+tabMode.getValueAt(i,13).toString()+", "+"Cara Masuk : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,15);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk : "+e);
                        }
                    }

                    //Riwayat Penyakit Sekarang
                    if(tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10164-2\"," +
                                                    "\"display\": \"History of Present illness Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Sekarang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,16).toString().equals("")?"-":tabMode.getValueAt(i,16).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_rps=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
                    if(tabMode.getValueAt(i,19).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11348-0\"," +
                                                    "\"display\": \"History of Past illness note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Dahulu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,18).toString().equals("")?"-":tabMode.getValueAt(i,18).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(tabMode.getValueAt(i,21).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,20).toString().equals("")?"-":tabMode.getValueAt(i,20).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,21);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Riwayat Penggunaan Obat
                    if(tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penggunaan Obat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,22).toString().equals("")?"-":tabMode.getValueAt(i,22).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_rpo=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,23);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                        }
                    }

                    //Riwayat Pembedahan/Dirawat/Transfusi
                    if(tabMode.getValueAt(i,27).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"47519-4\"," +
                                                    "\"display\": \"History of Procedures Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Pembedahan/Dirawat/Transfusi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Pembedahan : "+tabMode.getValueAt(i,24).toString()+", "+"Riwayat Dirawat Di RS : "+tabMode.getValueAt(i,25).toString()+", "+"Riwayat Transfusi : "+tabMode.getValueAt(i,26).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_riwayat_tindakan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,27);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pembedahan/Dirawat/Transfusi : "+e);
                        }
                    }

                    //Alat Bantu
                    if(tabMode.getValueAt(i,29).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"100180-9\"," +
                                                    "\"display\": \"Assistive mobility devices used\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Alat Bantu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,28).toString().equals("")?"-":tabMode.getValueAt(i,28).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_alat_bantu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,29);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alat Bantu : "+e);
                        }
                    }

                    //Riwayat Kehamilan
                    if(tabMode.getValueAt(i,32).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"82810-3\"," +
                                                    "\"display\": \"Pregnancy status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Kehamilan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Kehamilan : "+tabMode.getValueAt(i,30).toString()+(tabMode.getValueAt(i,31).toString().equals("")?"":", "+tabMode.getValueAt(i,31).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_kehamilan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,32);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                        }
                    }

                    //Riwayat Alergi
                    if(tabMode.getValueAt(i,34).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,33).toString().equals("")?"-":tabMode.getValueAt(i,33).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,34);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alergi : "+e);
                        }
                    }

                    //Riwayat Merokok
                    if(tabMode.getValueAt(i,37).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"72166-2\"," +
                                                    "\"display\": \"Tobacco smoking status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Merokok\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,35).toString()+(tabMode.getValueAt(i,36).toString().equals("")?"":", "+tabMode.getValueAt(i,36).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_merokok=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,37);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Merokok : "+e);
                        }
                    }

                    //Riwayat Alkohol
                    if(tabMode.getValueAt(i,40).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11331-6\"," +
                                                    "\"display\": \"History of Alcohol use\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Alkohol\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alkohol : "+tabMode.getValueAt(i,38).toString()+(tabMode.getValueAt(i,39).toString().equals("")?"":", "+tabMode.getValueAt(i,39).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_alkohol=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,40);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alkohol : "+e);
                        }
                    }

                    //Riwayat Narkoba
                    if(tabMode.getValueAt(i,42).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"28353-1\"," +
                                                    "\"display\": \"Substance Use Behavior [OMAHA]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Narkoba\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,41).toString().equals("")?"-":tabMode.getValueAt(i,41).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_narkoba=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,42);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Narkoba : "+e);
                        }
                    }

                    //Riwayat Olahraga
                    if(tabMode.getValueAt(i,44).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Olahraga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,43).toString().equals("")?"-":tabMode.getValueAt(i,43).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_olahraga=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Olahraga : "+e);
                        }
                    }

                    //Pemeriksaan Mental
                    if(tabMode.getValueAt(i,46).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10190-7\"," +
                                                    "\"display\": \"Mental status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Mental\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,45).toString().equals("")?"-":tabMode.getValueAt(i,45).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_mental=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,46);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Mental : "+e);
                        }
                    }

                    //Keadaan Umum
                    if(tabMode.getValueAt(i,48).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10210-3\"," +
                                                    "\"display\": \"Physical findings of General status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,47).toString().equals("")?"-":tabMode.getValueAt(i,47).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_keadaan_umum=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,48);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Umum : "+e);
                        }
                    }

                    //GCS
                    if(tabMode.getValueAt(i,50).toString().equals("")&&!SatuSehatNilai.gcs(tabMode.getValueAt(i,49).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"9269-2\"," +
                                                    "\"display\": \"Glasgow coma score total\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"GCS\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.gcs(tabMode.getValueAt(i,49).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_gcs=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,50);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi GCS : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,52).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,51).toString())){
                        arrSplit = tabMode.getValueAt(i,51).toString().split("/");
                        sistole="0";
                        try {
                            if(!arrSplit[0].equals("")){
                                sistole=SatuSehatNilai.bulat(arrSplit[0]);
                            }
                        } catch (Exception e) {
                            sistole="0";
                        }
                        diastole="0";
                        try {
                            if(!arrSplit[1].equals("")){
                                diastole=SatuSehatNilai.bulat(arrSplit[1]);
                            }
                        } catch (Exception e) {
                            diastole="0";
                        }
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"35094-2\"," +
                                                    "\"display\": \"Blood pressure panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tekanan Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"component\" : ["+
                                            "{" +
                                                "\"code\" : {" +
                                                    "\"coding\" : ["+
                                                        "{" +
                                                            "\"system\" : \"http://loinc.org\"," +
                                                            "\"code\" : \"8480-6\"," +
                                                            "\"display\" : \"Systolic blood pressure\"" +
                                                        "}"+
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+sistole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}"+","+
                                            "{" +
                                                "\"code\" : {" +
                                                    "\"coding\" : ["+
                                                        "{" +
                                                            "\"system\" : \"http://loinc.org\"," +
                                                            "\"code\" : \"8462-4\"," +
                                                            "\"display\" : \"Diastolic blood pressure\"" +
                                                        "}"+
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+diastole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}"+
                                        "]" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,52);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(tabMode.getValueAt(i,54).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8867-4\"," +
                                                    "\"display\": \"Heart rate\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Nadi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,54);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,56).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"9279-1\"," +
                                                    "\"display\": \"Respiratory rate\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,56);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
                    if(tabMode.getValueAt(i,58).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8310-5\"," +
                                                    "\"display\": \"Body temperature\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Suhu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,58);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,60).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,59).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"59408-5\"," +
                                                    "\"display\": \"Oxygen saturation in Arterial blood by Pulse oximetry\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Saturasi Oksigen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,59).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,60);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(tabMode.getValueAt(i,62).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,61).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29463-7\"," +
                                                    "\"display\": \"Body weight\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,61).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,62);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(tabMode.getValueAt(i,64).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,63).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8302-2\"," +
                                                    "\"display\": \"Body height\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggi Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,63).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,64);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Kepala dan Wajah
                    if(tabMode.getValueAt(i,69).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10199-8\"," +
                                                    "\"display\": \"Physical findings of Head Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kepala dan Wajah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Susunan Kepala : "+tabMode.getValueAt(i,65).toString()+(tabMode.getValueAt(i,66).toString().equals("")?"":", "+tabMode.getValueAt(i,66).toString())+", "+"Susunan Wajah : "+tabMode.getValueAt(i,67).toString()+(tabMode.getValueAt(i,68).toString().equals("")?"":", "+tabMode.getValueAt(i,68).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_kepala_wajah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,69);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kepala dan Wajah : "+e);
                        }
                    }

                    //Leher
                    if(tabMode.getValueAt(i,71).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11411-6\"," +
                                                    "\"display\": \"Physical findings of Neck Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Leher\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,70).toString().equals("")?"-":tabMode.getValueAt(i,70).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_leher=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,71);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Leher : "+e);
                        }
                    }

                    //Susunan Saraf Pusat
                    if(tabMode.getValueAt(i,75).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Susunan Saraf Pusat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Susunan Kejang : "+tabMode.getValueAt(i,72).toString()+(tabMode.getValueAt(i,73).toString().equals("")?"":", "+tabMode.getValueAt(i,73).toString())+", "+"Susunan Sensorik : "+tabMode.getValueAt(i,74).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_saraf_pusat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,75);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Susunan Saraf Pusat : "+e);
                        }
                    }

                    //Kardiovaskuler
                    if(tabMode.getValueAt(i,80).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kardiovaskuler Denyut Nadi : "+tabMode.getValueAt(i,76).toString()+", "+"Kardiovaskuler Sirkulasi : "+tabMode.getValueAt(i,77).toString()+(tabMode.getValueAt(i,78).toString().equals("")?"":", "+tabMode.getValueAt(i,78).toString())+", "+"Kardiovaskuler Pulsasi : "+tabMode.getValueAt(i,79).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,80);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kardiovaskuler : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,89).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Respirasi Pola Nafas : "+tabMode.getValueAt(i,81).toString()+", "+"Respirasi Retraksi : "+tabMode.getValueAt(i,82).toString()+", "+"Respirasi Suara Nafas : "+tabMode.getValueAt(i,83).toString()+", "+"Respirasi Volume Pernafasan : "+tabMode.getValueAt(i,84).toString()+", "+"Respirasi Jenis Pernafasan : "+tabMode.getValueAt(i,85).toString()+(tabMode.getValueAt(i,86).toString().equals("")?"":", "+tabMode.getValueAt(i,86).toString())+", "+"Respirasi Irama Nafas : "+tabMode.getValueAt(i,87).toString()+", "+"Respirasi Batuk : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_respirasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,89);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Mulut, Gigi, Lidah dan Tenggorokan
                    if(tabMode.getValueAt(i,98).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10201-2\"," +
                                                    "\"display\": \"Physical findings of Mouth and Throat and Teeth Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Mulut, Gigi, Lidah dan Tenggorokan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gastrointestinal Mulut : "+tabMode.getValueAt(i,90).toString()+(tabMode.getValueAt(i,91).toString().equals("")?"":", "+tabMode.getValueAt(i,91).toString())+", "+"Gastrointestinal Gigi : "+tabMode.getValueAt(i,92).toString()+(tabMode.getValueAt(i,93).toString().equals("")?"":", "+tabMode.getValueAt(i,93).toString())+", "+"Gastrointestinal Lidah : "+tabMode.getValueAt(i,94).toString()+(tabMode.getValueAt(i,95).toString().equals("")?"":", "+tabMode.getValueAt(i,95).toString())+", "+"Gastrointestinal Tenggorokan : "+tabMode.getValueAt(i,96).toString()+(tabMode.getValueAt(i,97).toString().equals("")?"":", "+tabMode.getValueAt(i,97).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_mulut_tenggorokan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,98);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Mulut, Gigi, Lidah dan Tenggorokan : "+e);
                        }
                    }

                    //Abdomen dan Anus
                    if(tabMode.getValueAt(i,103).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Abdomen dan Anus\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gastrointestinal Abdomen : "+tabMode.getValueAt(i,99).toString()+(tabMode.getValueAt(i,100).toString().equals("")?"":", "+tabMode.getValueAt(i,100).toString())+", "+"Gastrointestinal Peistatik Usus : "+tabMode.getValueAt(i,101).toString()+", "+"Gastrointestinal Anus : "+tabMode.getValueAt(i,102).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_abdomen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,103);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Abdomen dan Anus : "+e);
                        }
                    }

                    //Penglihatan
                    if(tabMode.getValueAt(i,107).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10197-2\"," +
                                                    "\"display\": \"Physical findings of Eye Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penglihatan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Neurologi Pengelihatan : "+tabMode.getValueAt(i,104).toString()+(tabMode.getValueAt(i,105).toString().equals("")?"":", "+tabMode.getValueAt(i,105).toString())+", "+"Neurologi Alat Bantu Penglihatan : "+tabMode.getValueAt(i,106).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_penglihatan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,107);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Penglihatan : "+e);
                        }
                    }

                    //Pendengaran
                    if(tabMode.getValueAt(i,109).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10195-6\"," +
                                                    "\"display\": \"Physical findings of Ear Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pendengaran\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,108).toString().equals("")?"-":tabMode.getValueAt(i,108).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_pendengaran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,109);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendengaran : "+e);
                        }
                    }

                    //Neurologi
                    if(tabMode.getValueAt(i,115).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Neurologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Neurologi Bicara : "+tabMode.getValueAt(i,110).toString()+(tabMode.getValueAt(i,111).toString().equals("")?"":", "+tabMode.getValueAt(i,111).toString())+", "+"Neurologi Sensorik : "+tabMode.getValueAt(i,112).toString()+", "+"Neurologi Motorik : "+tabMode.getValueAt(i,113).toString()+", "+"Neurologi Kekuatan Otot : "+tabMode.getValueAt(i,114).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_neurologi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,115);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Neurologi : "+e);
                        }
                    }

                    //Integumen
                    if(tabMode.getValueAt(i,120).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29302-7\"," +
                                                    "\"display\": \"Physical findings of Integumentary system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Integumen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Integument Warnakulit : "+tabMode.getValueAt(i,116).toString()+", "+"Integument Turgor : "+tabMode.getValueAt(i,117).toString()+", "+"Integument Kulit : "+tabMode.getValueAt(i,118).toString()+", "+"Integument Dekubitas : "+tabMode.getValueAt(i,119).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,120);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Integumen : "+e);
                        }
                    }

                    //Muskuloskeletal
                    if(tabMode.getValueAt(i,129).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Muskuloskletal Pergerakan Sendi : "+tabMode.getValueAt(i,121).toString()+", "+"Muskuloskletal Kekauatan Otot : "+tabMode.getValueAt(i,122).toString()+", "+"Muskuloskletal Nyeri Sendi : "+tabMode.getValueAt(i,123).toString()+(tabMode.getValueAt(i,124).toString().equals("")?"":", "+tabMode.getValueAt(i,124).toString())+", "+"Muskuloskletal Oedema : "+tabMode.getValueAt(i,125).toString()+(tabMode.getValueAt(i,126).toString().equals("")?"":", "+tabMode.getValueAt(i,126).toString())+", "+"Muskuloskletal Fraktur : "+tabMode.getValueAt(i,127).toString()+(tabMode.getValueAt(i,128).toString().equals("")?"":", "+tabMode.getValueAt(i,128).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,129);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Muskuloskeletal : "+e);
                        }
                    }

                    //Eliminasi
                    if(tabMode.getValueAt(i,138).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81677-7\"," +
                                                    "\"display\": \"Output assessment panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Eliminasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Eliminasi Bab Frekuensi Jumlah : "+tabMode.getValueAt(i,130).toString()+", "+"Eliminasi Bab Frekuensi Durasi : "+tabMode.getValueAt(i,131).toString()+", "+"Eliminasi Bab Konsistensi : "+tabMode.getValueAt(i,132).toString()+", "+"Eliminasi Bab Warna : "+tabMode.getValueAt(i,133).toString()+", "+"Eliminasi Bak Frekuensi Jumlah : "+tabMode.getValueAt(i,134).toString()+", "+"Eliminasi Bak Frekuensi Durasi : "+tabMode.getValueAt(i,135).toString()+", "+"Eliminasi Bak Warna : "+tabMode.getValueAt(i,136).toString()+", "+"Eliminasi Bak Lainlain : "+tabMode.getValueAt(i,137).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_eliminasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,138);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Eliminasi : "+e);
                        }
                    }

                    //Pola Aktifitas (ADL)
                    if(tabMode.getValueAt(i,144).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Aktifitas (ADL)\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Aktifitas Makanminum : "+tabMode.getValueAt(i,139).toString()+", "+"Aktifitas Mandi : "+tabMode.getValueAt(i,140).toString()+", "+"Aktifitas Eliminasi : "+tabMode.getValueAt(i,141).toString()+", "+"Aktifitas Berpakaian : "+tabMode.getValueAt(i,142).toString()+", "+"Aktifitas Berpindah : "+tabMode.getValueAt(i,143).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_adl=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,144);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Aktifitas (ADL) : "+e);
                        }
                    }

                    //Pola Nutrisi
                    if(tabMode.getValueAt(i,148).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nutrisi Frekuesi Makan : "+tabMode.getValueAt(i,145).toString()+", "+"Nutrisi Jenis Makanan : "+tabMode.getValueAt(i,146).toString()+", "+"Nutrisi Porsi Makan : "+tabMode.getValueAt(i,147).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_pola_nutrisi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,148);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Nutrisi : "+e);
                        }
                    }

                    //Pola Tidur
                    if(tabMode.getValueAt(i,151).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Tidur\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tidur Lama Tidur : "+tabMode.getValueAt(i,149).toString()+", "+"Tidur Gangguan : "+tabMode.getValueAt(i,150).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_pola_tidur=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,151);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Tidur : "+e);
                        }
                    }

                    //Pengkajian Fungsi
                    if(tabMode.getValueAt(i,158).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Fungsi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kemampuan Sehari : "+tabMode.getValueAt(i,152).toString()+", "+"Aktifitas : "+tabMode.getValueAt(i,153).toString()+", "+"Berjalan : "+tabMode.getValueAt(i,154).toString()+(tabMode.getValueAt(i,155).toString().equals("")?"":", "+tabMode.getValueAt(i,155).toString())+", "+"Ambulasi : "+tabMode.getValueAt(i,156).toString()+", "+"Kesimpulan : "+tabMode.getValueAt(i,157).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_fungsi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,158);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Fungsi : "+e);
                        }
                    }

                    //Ekstrimitas
                    if(tabMode.getValueAt(i,163).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10196-4\"," +
                                                    "\"display\": \"Physical findings of Extremities Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Ekstrimitas\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ekstrimitas Atas : "+tabMode.getValueAt(i,159).toString()+(tabMode.getValueAt(i,160).toString().equals("")?"":", "+tabMode.getValueAt(i,160).toString())+", "+"Ekstrimitas Bawah : "+tabMode.getValueAt(i,161).toString()+(tabMode.getValueAt(i,162).toString().equals("")?"":", "+tabMode.getValueAt(i,162).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_ekstrimitas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,163);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Ekstrimitas : "+e);
                        }
                    }

                    //Menggenggam dan Koordinasi
                    if(tabMode.getValueAt(i,168).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10209-5\"," +
                                                    "\"display\": \"Physical findings of Neurologic balance and Coordination Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Menggenggam dan Koordinasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Menggenggam : "+tabMode.getValueAt(i,164).toString()+(tabMode.getValueAt(i,165).toString().equals("")?"":", "+tabMode.getValueAt(i,165).toString())+", "+"Koordinasi : "+tabMode.getValueAt(i,166).toString()+(tabMode.getValueAt(i,167).toString().equals("")?"":", "+tabMode.getValueAt(i,167).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_koordinasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,168);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Menggenggam dan Koordinasi : "+e);
                        }
                    }

                    //Kondisi Psikologis
                    if(tabMode.getValueAt(i,170).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kondisi Psikologis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,169).toString().equals("")?"-":tabMode.getValueAt(i,169).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_kondisi_psiko=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,170);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis : "+e);
                        }
                    }

                    //Gangguan Jiwa Di Masa Lalu
                    if(tabMode.getValueAt(i,172).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11365-4\"," +
                                                    "\"display\": \"History of Psychiatric disorders\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Gangguan Jiwa Di Masa Lalu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,171).toString().equals("")?"-":tabMode.getValueAt(i,171).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_gangguan_jiwa=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,172);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Gangguan Jiwa Di Masa Lalu : "+e);
                        }
                    }

                    //Perilaku
                    if(tabMode.getValueAt(i,175).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11452-0\"," +
                                                    "\"display\": \"Psychiatric findings\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Perilaku\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Perilaku : "+tabMode.getValueAt(i,173).toString()+(tabMode.getValueAt(i,174).toString().equals("")?"":", "+tabMode.getValueAt(i,174).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_perilaku=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,175);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Perilaku : "+e);
                        }
                    }

                    //Hubungan Keluarga
                    if(tabMode.getValueAt(i,177).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"22032002\"," +
                                                    "\"display\": \"Family-related social factor\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Hubungan Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,176).toString().equals("")?"-":tabMode.getValueAt(i,176).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_hubungan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,177);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga : "+e);
                        }
                    }

                    //Tinggal Dengan
                    if(tabMode.getValueAt(i,180).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"46468-5\"," +
                                                    "\"display\": \"Current living arrangement\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggal Dengan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tinggal : "+tabMode.getValueAt(i,178).toString()+(tabMode.getValueAt(i,179).toString().equals("")?"":", "+tabMode.getValueAt(i,179).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_tinggal_dengan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,180);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Dengan : "+e);
                        }
                    }

                    //Nilai Kepercayaan
                    if(tabMode.getValueAt(i,183).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81364-2\"," +
                                                    "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nilai Kepercayaan : "+tabMode.getValueAt(i,181).toString()+(tabMode.getValueAt(i,182).toString().equals("")?"":", "+tabMode.getValueAt(i,182).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_kepercayaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,183);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nilai Kepercayaan : "+e);
                        }
                    }

                    //Pendidikan Penanggung Jawab
                    if(tabMode.getValueAt(i,185).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"82589-3\"," +
                                                    "\"display\": \"Highest level of education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pendidikan Penanggung Jawab\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,184).toString().equals("")?"-":tabMode.getValueAt(i,184).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_pendidikan_pj=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,185);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                        }
                    }

                    //Edukasi Diberikan Kepada
                    if(tabMode.getValueAt(i,188).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"311401005\"," +
                                                    "\"display\": \"Patient education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Edukasi Diberikan Kepada\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Edukasi Diberikan : "+tabMode.getValueAt(i,186).toString()+(tabMode.getValueAt(i,187).toString().equals("")?"":", "+tabMode.getValueAt(i,187).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,188);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi Diberikan Kepada : "+e);
                        }
                    }

                    //Pengkajian Nyeri
                    if(tabMode.getValueAt(i,202).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"98137-3\"," +
                                                    "\"display\": \"Pain Assessment Report\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nyeri : "+tabMode.getValueAt(i,189).toString()+", "+"Nyeri Penyebab : "+tabMode.getValueAt(i,190).toString()+(tabMode.getValueAt(i,191).toString().equals("")?"":", "+tabMode.getValueAt(i,191).toString())+", "+"Nyeri Kualitas : "+tabMode.getValueAt(i,192).toString()+(tabMode.getValueAt(i,193).toString().equals("")?"":", "+tabMode.getValueAt(i,193).toString())+", "+"Nyeri Lokasi : "+tabMode.getValueAt(i,194).toString()+", "+"Nyeri Menyebar : "+tabMode.getValueAt(i,195).toString()+", "+"Nyeri Skala : "+tabMode.getValueAt(i,196).toString()+", "+"Nyeri Waktu : "+tabMode.getValueAt(i,197).toString()+", "+"Nyeri Hilang : "+tabMode.getValueAt(i,198).toString()+(tabMode.getValueAt(i,199).toString().equals("")?"":", "+tabMode.getValueAt(i,199).toString())+", "+"Nyeri Diberitahukan Dokter : "+tabMode.getValueAt(i,200).toString()+(tabMode.getValueAt(i,201).toString().equals("")?"":", "+tabMode.getValueAt(i,201).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,202);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                        }
                    }

                    //Skala Jatuh Morse
                    if(tabMode.getValueAt(i,216).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"73830-2\"," +
                                                    "\"display\": \"Fall risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skala Jatuh Morse\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jatuhmorse Skala1 : "+tabMode.getValueAt(i,203).toString()+", "+"Jatuhmorse Nilai1 : "+tabMode.getValueAt(i,204).toString()+", "+"Jatuhmorse Skala2 : "+tabMode.getValueAt(i,205).toString()+", "+"Jatuhmorse Nilai2 : "+tabMode.getValueAt(i,206).toString()+", "+"Jatuhmorse Skala3 : "+tabMode.getValueAt(i,207).toString()+", "+"Jatuhmorse Nilai3 : "+tabMode.getValueAt(i,208).toString()+", "+"Jatuhmorse Skala4 : "+tabMode.getValueAt(i,209).toString()+", "+"Jatuhmorse Nilai4 : "+tabMode.getValueAt(i,210).toString()+", "+"Jatuhmorse Skala5 : "+tabMode.getValueAt(i,211).toString()+", "+"Jatuhmorse Nilai5 : "+tabMode.getValueAt(i,212).toString()+", "+"Jatuhmorse Skala6 : "+tabMode.getValueAt(i,213).toString()+", "+"Jatuhmorse Nilai6 : "+tabMode.getValueAt(i,214).toString()+", "+"Jatuhmorse Totalnilai : "+tabMode.getValueAt(i,215).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_jatuh_morse=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,216);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skala Jatuh Morse : "+e);
                        }
                    }

                    //Skala Jatuh Sydney
                    if(tabMode.getValueAt(i,240).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"73830-2\"," +
                                                    "\"display\": \"Fall risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skala Jatuh Sydney\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jatuhsydney Skala1 : "+tabMode.getValueAt(i,217).toString()+", "+"Jatuhsydney Nilai1 : "+tabMode.getValueAt(i,218).toString()+", "+"Jatuhsydney Skala2 : "+tabMode.getValueAt(i,219).toString()+", "+"Jatuhsydney Nilai2 : "+tabMode.getValueAt(i,220).toString()+", "+"Jatuhsydney Skala3 : "+tabMode.getValueAt(i,221).toString()+", "+"Jatuhsydney Nilai3 : "+tabMode.getValueAt(i,222).toString()+", "+"Jatuhsydney Skala4 : "+tabMode.getValueAt(i,223).toString()+", "+"Jatuhsydney Nilai4 : "+tabMode.getValueAt(i,224).toString()+", "+"Jatuhsydney Skala5 : "+tabMode.getValueAt(i,225).toString()+", "+"Jatuhsydney Nilai5 : "+tabMode.getValueAt(i,226).toString()+", "+"Jatuhsydney Skala6 : "+tabMode.getValueAt(i,227).toString()+", "+"Jatuhsydney Nilai6 : "+tabMode.getValueAt(i,228).toString()+", "+"Jatuhsydney Skala7 : "+tabMode.getValueAt(i,229).toString()+", "+"Jatuhsydney Nilai7 : "+tabMode.getValueAt(i,230).toString()+", "+"Jatuhsydney Skala8 : "+tabMode.getValueAt(i,231).toString()+", "+"Jatuhsydney Nilai8 : "+tabMode.getValueAt(i,232).toString()+", "+"Jatuhsydney Skala9 : "+tabMode.getValueAt(i,233).toString()+", "+"Jatuhsydney Nilai9 : "+tabMode.getValueAt(i,234).toString()+", "+"Jatuhsydney Skala10 : "+tabMode.getValueAt(i,235).toString()+", "+"Jatuhsydney Nilai10 : "+tabMode.getValueAt(i,236).toString()+", "+"Jatuhsydney Skala11 : "+tabMode.getValueAt(i,237).toString()+", "+"Jatuhsydney Nilai11 : "+tabMode.getValueAt(i,238).toString()+", "+"Jatuhsydney Totalnilai : "+tabMode.getValueAt(i,239).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_jatuh_sydney=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,240);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skala Jatuh Sydney : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(tabMode.getValueAt(i,250).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"762447008\"," +
                                                    "\"display\": \"Screening for nutritional disorder\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Gizi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Skrining Gizi1 : "+tabMode.getValueAt(i,241).toString()+", "+"Nilai Gizi1 : "+tabMode.getValueAt(i,242).toString()+", "+"Skrining Gizi2 : "+tabMode.getValueAt(i,243).toString()+", "+"Nilai Gizi2 : "+tabMode.getValueAt(i,244).toString()+", "+"Nilai Total Gizi : "+tabMode.getValueAt(i,245).toString()+", "+"Skrining Gizi Diagnosa Khusus : "+tabMode.getValueAt(i,246).toString()+(tabMode.getValueAt(i,247).toString().equals("")?"":", "+tabMode.getValueAt(i,247).toString())+", "+"Skrining Gizi Diketahui Dietisen : "+tabMode.getValueAt(i,248).toString()+(tabMode.getValueAt(i,249).toString().equals("")?"":", "+tabMode.getValueAt(i,249).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,250);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if((tabMode.getValueAt(i,252).toString().equals("")||tabMode.getValueAt(i,252).toString().equals("-"))&&(!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,251).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                        "\"code\": \"736353004\"," +
                                                        "\"display\": \"Inpatient care plan\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                        "}," +
                                        "\"author\": {"+
                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                        "}," +
                                        "\"period\": {"+
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                        "}" +
                                   "}";
                            json=kirimBaru("CarePlan");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,252);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan.kode_masalah,master_masalah_keperawatan.nama_masalah,penilaian_awal_keperawatan_ranap_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_ranap_masalah inner join master_masalah_keperawatan on penilaian_awal_keperawatan_ranap_masalah.kode_masalah=master_masalah_keperawatan.kode_masalah "+
                        "where penilaian_awal_keperawatan_ranap_masalah.no_rawat=? order by penilaian_awal_keperawatan_ranap_masalah.kode_masalah"
                    );
                    try {
                        ps.setString(1,tabMode.getValueAt(i,1).toString());
                        rs=ps.executeQuery();
                        while(rs.next()){
                            if(rs.getString("id_condition_masalah").equals("")||rs.getString("id_condition_masalah").equals("-")){
                                try{
                                    headers = new HttpHeaders();
                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                    json = "{" +
                                                "\"resourceType\": \"Condition\"," +
                                                "\"clinicalStatus\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-clinical\"," +
                                                            "\"code\": \"active\"," +
                                                            "\"display\": \"Active\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"category\": [" +
                                                    "{" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-category\"," +
                                                                "\"code\": \"problem-list-item\"," +
                                                                "\"display\": \"Problem List Item\"" +
                                                            "}" +
                                                        "]" +
                                                    "}" +
                                                "]," +
                                                "\"code\": {" +
                                                    "\"text\": \""+rs.getString("nama_masalah").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                "}," +
                                                "\"subject\": {" +
                                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                                "}," +
                                                "\"encounter\": {" +
                                                    "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                                "}," +
                                                "\"recordedDate\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                "\"recorder\": {" +
                                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                                "}" +
                                           "}";
                                    json=kirimBaru("Condition");
                                    root = mapper.readTree(json);
                                    response = root.path("id");
                                    if(!response.asText().equals("")){
                                        simpanID("penilaian_awal_keperawatan_ranap_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
                                            response.asText(),tabMode.getValueAt(i,1).toString(),rs.getString("kode_masalah")
                                        });
                                        masalahbuilder.append("{\"reference\": \"Condition/").append(response.asText()).append("\"},");
                                    }
                                }catch(Exception e){
                                    System.out.println("Notifikasi Masalah Keperawatan : "+e);
                                }
                            }else{
                                masalahbuilder.append("{\"reference\": \"Condition/").append(rs.getString("id_condition_masalah")).append("\"},");
                            }

                            //Rencana Keperawatan per Masalah
                            ps2=koneksi.prepareStatement(
                                "select penilaian_awal_keperawatan_ranap_rencana.kode_rencana,master_rencana_keperawatan.rencana_keperawatan,penilaian_awal_keperawatan_ranap_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_ranap_rencana inner join master_rencana_keperawatan on penilaian_awal_keperawatan_ranap_rencana.kode_rencana=master_rencana_keperawatan.kode_rencana "+
                                "where master_rencana_keperawatan.kode_masalah=? and penilaian_awal_keperawatan_ranap_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_rencana.kode_rencana"
                            );
                            try {
                                ps2.setString(1,rs.getString("kode_masalah"));
                                ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    if(rs2.getString("id_careplan_rencana").equals("")||rs2.getString("id_careplan_rencana").equals("-")){
                                        try{
                                            headers = new HttpHeaders();
                                            headers.setContentType(MediaType.APPLICATION_JSON);
                                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                            json = "{" +
                                                        "\"resourceType\": \"CarePlan\"," +
                                                        "\"status\": \"active\"," +
                                                        "\"intent\": \"plan\"," +
                                                        "\"title\": \"Rencana Keperawatan\"," +
                                                        "\"description\": \""+rs2.getString("rencana_keperawatan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"subject\": {"+
                                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                                        "}," +
                                                        "\"category\": [" +
                                                            "{" +
                                                                "\"coding\": [" +
                                                                    "{" +
                                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                                        "\"code\": \"736353004\"," +
                                                                        "\"display\": \"Inpatient care plan\"" +
                                                                    "}" +
                                                                "]" +
                                                            "}" +
                                                        "]," +
                                                        "\"encounter\": {"+
                                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                                        "}," +
                                                        "\"author\": {"+
                                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                        "}," +
                                                        "\"period\": {"+
                                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                                        "}" +
                                                   "}";
                                            json=kirimBaru("CarePlan");
                                            root = mapper.readTree(json);
                                            response = root.path("id");
                                            if(!response.asText().equals("")){
                                                simpanID("penilaian_awal_keperawatan_ranap_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
                                                    response.asText(),tabMode.getValueAt(i,1).toString(),rs2.getString("kode_rencana")
                                                });
                                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(response.asText()).append("\"},");
                                            }
                                        }catch(Exception e){
                                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                                        }
                                    }else{
                                        rencanabuilder.append("{\"reference\": \"CarePlan/").append(rs2.getString("id_careplan_rencana")).append("\"},");
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs!=null){
                            rs.close();
                        }
                        if(ps!=null){
                            ps.close();
                        }
                    }

                    //Composition Pengkajian Awal Keperawatan Rawat Inap Umum
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,23).toString().equals("")&&!tabMode.getValueAt(i,27).toString().equals("")&&!tabMode.getValueAt(i,29).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,34).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,40).toString().equals("")&&!tabMode.getValueAt(i,42).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,46).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,69).toString().equals("")&&!tabMode.getValueAt(i,71).toString().equals("")&&!tabMode.getValueAt(i,75).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,103).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,109).toString().equals("")&&!tabMode.getValueAt(i,115).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,129).toString().equals("")&&!tabMode.getValueAt(i,138).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,148).toString().equals("")&&!tabMode.getValueAt(i,151).toString().equals("")&&!tabMode.getValueAt(i,158).toString().equals("")&&!tabMode.getValueAt(i,163).toString().equals("")&&!tabMode.getValueAt(i,168).toString().equals("")&&!tabMode.getValueAt(i,170).toString().equals("")&&!tabMode.getValueAt(i,172).toString().equals("")&&!tabMode.getValueAt(i,175).toString().equals("")&&!tabMode.getValueAt(i,177).toString().equals("")&&!tabMode.getValueAt(i,180).toString().equals("")&&!tabMode.getValueAt(i,183).toString().equals("")&&!tabMode.getValueAt(i,185).toString().equals("")&&!tabMode.getValueAt(i,188).toString().equals("")&&!tabMode.getValueAt(i,202).toString().equals("")&&!tabMode.getValueAt(i,216).toString().equals("")&&!tabMode.getValueAt(i,240).toString().equals("")&&!tabMode.getValueAt(i,250).toString().equals("")&&(!(!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))||(!tabMode.getValueAt(i,252).toString().equals("")&&!tabMode.getValueAt(i,252).toString().equals("-")))&&tabMode.getValueAt(i,253).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,50).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,50).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,52).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,52).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,54).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,54).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,56).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,56).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,58).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,58).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,60).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,60).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,62).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,62).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,64).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,64).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))&&!tabMode.getValueAt(i,252).toString().equals("")&&!tabMode.getValueAt(i,252).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,252).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"34746-8\"," +
                                                    "\"display\": \"Nurse Note\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Umum\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,34).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,40).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,42).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,46).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,69).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,71).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,75).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,103).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,109).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,115).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,129).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,138).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Status Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,158).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,163).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,168).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,148).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,151).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,170).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,172).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,175).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,177).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,180).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,183).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,185).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,188).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,216).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,240).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,250).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,202).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,253);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Rawat Inap Umum : "+e);
                        }
                    }
                    masalahbuilder=null;
                    rencanabuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }

    @Override
    protected void ubah() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,4).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder masalahbuilder = new StringBuilder();
                    StringBuilder rencanabuilder = new StringBuilder();

                    //Informasi
                    if(!tabMode.getValueAt(i,11).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,11).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8674-4\"," +
                                                    "\"display\": \"History source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Informasi : "+tabMode.getValueAt(i,9).toString()+(tabMode.getValueAt(i,10).toString().equals("")?"":", "+tabMode.getValueAt(i,10).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,11).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Cara Masuk
                    if(!tabMode.getValueAt(i,15).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,15).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11459-5\"," +
                                                    "\"display\": \"Transport mode EMS system\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tiba Di Ruang Rawat : "+tabMode.getValueAt(i,12).toString()+", "+"Kasus Trauma : "+tabMode.getValueAt(i,13).toString()+", "+"Cara Masuk : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,15).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk : "+e);
                        }
                    }

                    //Riwayat Penyakit Sekarang
                    if(!tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,17).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10164-2\"," +
                                                    "\"display\": \"History of Present illness Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Sekarang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,16).toString().equals("")?"-":tabMode.getValueAt(i,16).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
                    if(!tabMode.getValueAt(i,19).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,19).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11348-0\"," +
                                                    "\"display\": \"History of Past illness note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Dahulu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,18).toString().equals("")?"-":tabMode.getValueAt(i,18).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(!tabMode.getValueAt(i,21).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,21).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penyakit Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,20).toString().equals("")?"-":tabMode.getValueAt(i,20).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,21).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Riwayat Penggunaan Obat
                    if(!tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,23).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Penggunaan Obat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,22).toString().equals("")?"-":tabMode.getValueAt(i,22).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,23).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                        }
                    }

                    //Riwayat Pembedahan/Dirawat/Transfusi
                    if(!tabMode.getValueAt(i,27).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,27).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"47519-4\"," +
                                                    "\"display\": \"History of Procedures Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Pembedahan/Dirawat/Transfusi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Pembedahan : "+tabMode.getValueAt(i,24).toString()+", "+"Riwayat Dirawat Di RS : "+tabMode.getValueAt(i,25).toString()+", "+"Riwayat Transfusi : "+tabMode.getValueAt(i,26).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,27).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pembedahan/Dirawat/Transfusi : "+e);
                        }
                    }

                    //Alat Bantu
                    if(!tabMode.getValueAt(i,29).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,29).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"100180-9\"," +
                                                    "\"display\": \"Assistive mobility devices used\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Alat Bantu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,28).toString().equals("")?"-":tabMode.getValueAt(i,28).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,29).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alat Bantu : "+e);
                        }
                    }

                    //Riwayat Kehamilan
                    if(!tabMode.getValueAt(i,32).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,32).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"82810-3\"," +
                                                    "\"display\": \"Pregnancy status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Kehamilan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Kehamilan : "+tabMode.getValueAt(i,30).toString()+(tabMode.getValueAt(i,31).toString().equals("")?"":", "+tabMode.getValueAt(i,31).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,32).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                        }
                    }

                    //Riwayat Alergi
                    if(!tabMode.getValueAt(i,34).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,34).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,33).toString().equals("")?"-":tabMode.getValueAt(i,33).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,34).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alergi : "+e);
                        }
                    }

                    //Riwayat Merokok
                    if(!tabMode.getValueAt(i,37).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,37).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"72166-2\"," +
                                                    "\"display\": \"Tobacco smoking status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Merokok\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,35).toString()+(tabMode.getValueAt(i,36).toString().equals("")?"":", "+tabMode.getValueAt(i,36).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,37).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Merokok : "+e);
                        }
                    }

                    //Riwayat Alkohol
                    if(!tabMode.getValueAt(i,40).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,40).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11331-6\"," +
                                                    "\"display\": \"History of Alcohol use\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Alkohol\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alkohol : "+tabMode.getValueAt(i,38).toString()+(tabMode.getValueAt(i,39).toString().equals("")?"":", "+tabMode.getValueAt(i,39).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,40).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alkohol : "+e);
                        }
                    }

                    //Riwayat Narkoba
                    if(!tabMode.getValueAt(i,42).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,42).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"28353-1\"," +
                                                    "\"display\": \"Substance Use Behavior [OMAHA]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Narkoba\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,41).toString().equals("")?"-":tabMode.getValueAt(i,41).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,42).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Narkoba : "+e);
                        }
                    }

                    //Riwayat Olahraga
                    if(!tabMode.getValueAt(i,44).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,44).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Olahraga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,43).toString().equals("")?"-":tabMode.getValueAt(i,43).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,44).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Olahraga : "+e);
                        }
                    }

                    //Pemeriksaan Mental
                    if(!tabMode.getValueAt(i,46).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,46).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10190-7\"," +
                                                    "\"display\": \"Mental status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Mental\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,45).toString().equals("")?"-":tabMode.getValueAt(i,45).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,46).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Mental : "+e);
                        }
                    }

                    //Keadaan Umum
                    if(!tabMode.getValueAt(i,48).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,48).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10210-3\"," +
                                                    "\"display\": \"Physical findings of General status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,47).toString().equals("")?"-":tabMode.getValueAt(i,47).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,48).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Umum : "+e);
                        }
                    }

                    //GCS
                    if(!tabMode.getValueAt(i,50).toString().equals("")&&!SatuSehatNilai.gcs(tabMode.getValueAt(i,49).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,50).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"9269-2\"," +
                                                    "\"display\": \"Glasgow coma score total\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"GCS\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.gcs(tabMode.getValueAt(i,49).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,50).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi GCS : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,52).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,51).toString())){
                        arrSplit = tabMode.getValueAt(i,51).toString().split("/");
                        sistole="0";
                        try {
                            if(!arrSplit[0].equals("")){
                                sistole=SatuSehatNilai.bulat(arrSplit[0]);
                            }
                        } catch (Exception e) {
                            sistole="0";
                        }
                        diastole="0";
                        try {
                            if(!arrSplit[1].equals("")){
                                diastole=SatuSehatNilai.bulat(arrSplit[1]);
                            }
                        } catch (Exception e) {
                            diastole="0";
                        }
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,52).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"35094-2\"," +
                                                    "\"display\": \"Blood pressure panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tekanan Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"component\" : ["+
                                            "{" +
                                                "\"code\" : {" +
                                                    "\"coding\" : ["+
                                                        "{" +
                                                            "\"system\" : \"http://loinc.org\"," +
                                                            "\"code\" : \"8480-6\"," +
                                                            "\"display\" : \"Systolic blood pressure\"" +
                                                        "}"+
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+sistole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}"+","+
                                            "{" +
                                                "\"code\" : {" +
                                                    "\"coding\" : ["+
                                                        "{" +
                                                            "\"system\" : \"http://loinc.org\"," +
                                                            "\"code\" : \"8462-4\"," +
                                                            "\"display\" : \"Diastolic blood pressure\"" +
                                                        "}"+
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+diastole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}"+
                                        "]" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,52).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(!tabMode.getValueAt(i,54).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,54).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8867-4\"," +
                                                    "\"display\": \"Heart rate\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Nadi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,54).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,56).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,56).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"9279-1\"," +
                                                    "\"display\": \"Respiratory rate\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,56).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
                    if(!tabMode.getValueAt(i,58).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,58).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8310-5\"," +
                                                    "\"display\": \"Body temperature\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Suhu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,58).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,60).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,59).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,60).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"59408-5\"," +
                                                    "\"display\": \"Oxygen saturation in Arterial blood by Pulse oximetry\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Saturasi Oksigen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,59).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,60).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(!tabMode.getValueAt(i,62).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,61).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,62).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29463-7\"," +
                                                    "\"display\": \"Body weight\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,61).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,62).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(!tabMode.getValueAt(i,64).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,63).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,64).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"vital-signs\"," +
                                                        "\"display\": \"Vital Signs\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"8302-2\"," +
                                                    "\"display\": \"Body height\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggi Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,63).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,64).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Kepala dan Wajah
                    if(!tabMode.getValueAt(i,69).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,69).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10199-8\"," +
                                                    "\"display\": \"Physical findings of Head Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kepala dan Wajah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Susunan Kepala : "+tabMode.getValueAt(i,65).toString()+(tabMode.getValueAt(i,66).toString().equals("")?"":", "+tabMode.getValueAt(i,66).toString())+", "+"Susunan Wajah : "+tabMode.getValueAt(i,67).toString()+(tabMode.getValueAt(i,68).toString().equals("")?"":", "+tabMode.getValueAt(i,68).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,69).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kepala dan Wajah : "+e);
                        }
                    }

                    //Leher
                    if(!tabMode.getValueAt(i,71).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,71).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11411-6\"," +
                                                    "\"display\": \"Physical findings of Neck Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Leher\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,70).toString().equals("")?"-":tabMode.getValueAt(i,70).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,71).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Leher : "+e);
                        }
                    }

                    //Susunan Saraf Pusat
                    if(!tabMode.getValueAt(i,75).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,75).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Susunan Saraf Pusat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Susunan Kejang : "+tabMode.getValueAt(i,72).toString()+(tabMode.getValueAt(i,73).toString().equals("")?"":", "+tabMode.getValueAt(i,73).toString())+", "+"Susunan Sensorik : "+tabMode.getValueAt(i,74).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,75).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Susunan Saraf Pusat : "+e);
                        }
                    }

                    //Kardiovaskuler
                    if(!tabMode.getValueAt(i,80).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,80).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kardiovaskuler Denyut Nadi : "+tabMode.getValueAt(i,76).toString()+", "+"Kardiovaskuler Sirkulasi : "+tabMode.getValueAt(i,77).toString()+(tabMode.getValueAt(i,78).toString().equals("")?"":", "+tabMode.getValueAt(i,78).toString())+", "+"Kardiovaskuler Pulsasi : "+tabMode.getValueAt(i,79).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,80).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kardiovaskuler : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,89).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,89).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Respirasi Pola Nafas : "+tabMode.getValueAt(i,81).toString()+", "+"Respirasi Retraksi : "+tabMode.getValueAt(i,82).toString()+", "+"Respirasi Suara Nafas : "+tabMode.getValueAt(i,83).toString()+", "+"Respirasi Volume Pernafasan : "+tabMode.getValueAt(i,84).toString()+", "+"Respirasi Jenis Pernafasan : "+tabMode.getValueAt(i,85).toString()+(tabMode.getValueAt(i,86).toString().equals("")?"":", "+tabMode.getValueAt(i,86).toString())+", "+"Respirasi Irama Nafas : "+tabMode.getValueAt(i,87).toString()+", "+"Respirasi Batuk : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,89).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Mulut, Gigi, Lidah dan Tenggorokan
                    if(!tabMode.getValueAt(i,98).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,98).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10201-2\"," +
                                                    "\"display\": \"Physical findings of Mouth and Throat and Teeth Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Mulut, Gigi, Lidah dan Tenggorokan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gastrointestinal Mulut : "+tabMode.getValueAt(i,90).toString()+(tabMode.getValueAt(i,91).toString().equals("")?"":", "+tabMode.getValueAt(i,91).toString())+", "+"Gastrointestinal Gigi : "+tabMode.getValueAt(i,92).toString()+(tabMode.getValueAt(i,93).toString().equals("")?"":", "+tabMode.getValueAt(i,93).toString())+", "+"Gastrointestinal Lidah : "+tabMode.getValueAt(i,94).toString()+(tabMode.getValueAt(i,95).toString().equals("")?"":", "+tabMode.getValueAt(i,95).toString())+", "+"Gastrointestinal Tenggorokan : "+tabMode.getValueAt(i,96).toString()+(tabMode.getValueAt(i,97).toString().equals("")?"":", "+tabMode.getValueAt(i,97).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,98).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Mulut, Gigi, Lidah dan Tenggorokan : "+e);
                        }
                    }

                    //Abdomen dan Anus
                    if(!tabMode.getValueAt(i,103).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,103).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Abdomen dan Anus\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gastrointestinal Abdomen : "+tabMode.getValueAt(i,99).toString()+(tabMode.getValueAt(i,100).toString().equals("")?"":", "+tabMode.getValueAt(i,100).toString())+", "+"Gastrointestinal Peistatik Usus : "+tabMode.getValueAt(i,101).toString()+", "+"Gastrointestinal Anus : "+tabMode.getValueAt(i,102).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,103).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Abdomen dan Anus : "+e);
                        }
                    }

                    //Penglihatan
                    if(!tabMode.getValueAt(i,107).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,107).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10197-2\"," +
                                                    "\"display\": \"Physical findings of Eye Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penglihatan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Neurologi Pengelihatan : "+tabMode.getValueAt(i,104).toString()+(tabMode.getValueAt(i,105).toString().equals("")?"":", "+tabMode.getValueAt(i,105).toString())+", "+"Neurologi Alat Bantu Penglihatan : "+tabMode.getValueAt(i,106).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,107).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Penglihatan : "+e);
                        }
                    }

                    //Pendengaran
                    if(!tabMode.getValueAt(i,109).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,109).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10195-6\"," +
                                                    "\"display\": \"Physical findings of Ear Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pendengaran\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,108).toString().equals("")?"-":tabMode.getValueAt(i,108).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,109).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendengaran : "+e);
                        }
                    }

                    //Neurologi
                    if(!tabMode.getValueAt(i,115).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,115).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Neurologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Neurologi Bicara : "+tabMode.getValueAt(i,110).toString()+(tabMode.getValueAt(i,111).toString().equals("")?"":", "+tabMode.getValueAt(i,111).toString())+", "+"Neurologi Sensorik : "+tabMode.getValueAt(i,112).toString()+", "+"Neurologi Motorik : "+tabMode.getValueAt(i,113).toString()+", "+"Neurologi Kekuatan Otot : "+tabMode.getValueAt(i,114).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,115).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Neurologi : "+e);
                        }
                    }

                    //Integumen
                    if(!tabMode.getValueAt(i,120).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,120).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29302-7\"," +
                                                    "\"display\": \"Physical findings of Integumentary system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Integumen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Integument Warnakulit : "+tabMode.getValueAt(i,116).toString()+", "+"Integument Turgor : "+tabMode.getValueAt(i,117).toString()+", "+"Integument Kulit : "+tabMode.getValueAt(i,118).toString()+", "+"Integument Dekubitas : "+tabMode.getValueAt(i,119).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,120).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Integumen : "+e);
                        }
                    }

                    //Muskuloskeletal
                    if(!tabMode.getValueAt(i,129).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,129).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Muskuloskletal Pergerakan Sendi : "+tabMode.getValueAt(i,121).toString()+", "+"Muskuloskletal Kekauatan Otot : "+tabMode.getValueAt(i,122).toString()+", "+"Muskuloskletal Nyeri Sendi : "+tabMode.getValueAt(i,123).toString()+(tabMode.getValueAt(i,124).toString().equals("")?"":", "+tabMode.getValueAt(i,124).toString())+", "+"Muskuloskletal Oedema : "+tabMode.getValueAt(i,125).toString()+(tabMode.getValueAt(i,126).toString().equals("")?"":", "+tabMode.getValueAt(i,126).toString())+", "+"Muskuloskletal Fraktur : "+tabMode.getValueAt(i,127).toString()+(tabMode.getValueAt(i,128).toString().equals("")?"":", "+tabMode.getValueAt(i,128).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,129).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Muskuloskeletal : "+e);
                        }
                    }

                    //Eliminasi
                    if(!tabMode.getValueAt(i,138).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,138).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81677-7\"," +
                                                    "\"display\": \"Output assessment panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Eliminasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Eliminasi Bab Frekuensi Jumlah : "+tabMode.getValueAt(i,130).toString()+", "+"Eliminasi Bab Frekuensi Durasi : "+tabMode.getValueAt(i,131).toString()+", "+"Eliminasi Bab Konsistensi : "+tabMode.getValueAt(i,132).toString()+", "+"Eliminasi Bab Warna : "+tabMode.getValueAt(i,133).toString()+", "+"Eliminasi Bak Frekuensi Jumlah : "+tabMode.getValueAt(i,134).toString()+", "+"Eliminasi Bak Frekuensi Durasi : "+tabMode.getValueAt(i,135).toString()+", "+"Eliminasi Bak Warna : "+tabMode.getValueAt(i,136).toString()+", "+"Eliminasi Bak Lainlain : "+tabMode.getValueAt(i,137).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,138).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Eliminasi : "+e);
                        }
                    }

                    //Pola Aktifitas (ADL)
                    if(!tabMode.getValueAt(i,144).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,144).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Aktifitas (ADL)\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Aktifitas Makanminum : "+tabMode.getValueAt(i,139).toString()+", "+"Aktifitas Mandi : "+tabMode.getValueAt(i,140).toString()+", "+"Aktifitas Eliminasi : "+tabMode.getValueAt(i,141).toString()+", "+"Aktifitas Berpakaian : "+tabMode.getValueAt(i,142).toString()+", "+"Aktifitas Berpindah : "+tabMode.getValueAt(i,143).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,144).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Aktifitas (ADL) : "+e);
                        }
                    }

                    //Pola Nutrisi
                    if(!tabMode.getValueAt(i,148).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,148).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nutrisi Frekuesi Makan : "+tabMode.getValueAt(i,145).toString()+", "+"Nutrisi Jenis Makanan : "+tabMode.getValueAt(i,146).toString()+", "+"Nutrisi Porsi Makan : "+tabMode.getValueAt(i,147).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,148).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Nutrisi : "+e);
                        }
                    }

                    //Pola Tidur
                    if(!tabMode.getValueAt(i,151).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,151).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pola Tidur\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tidur Lama Tidur : "+tabMode.getValueAt(i,149).toString()+", "+"Tidur Gangguan : "+tabMode.getValueAt(i,150).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,151).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pola Tidur : "+e);
                        }
                    }

                    //Pengkajian Fungsi
                    if(!tabMode.getValueAt(i,158).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,158).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"activity\"," +
                                                        "\"display\": \"Activity\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Fungsi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kemampuan Sehari : "+tabMode.getValueAt(i,152).toString()+", "+"Aktifitas : "+tabMode.getValueAt(i,153).toString()+", "+"Berjalan : "+tabMode.getValueAt(i,154).toString()+(tabMode.getValueAt(i,155).toString().equals("")?"":", "+tabMode.getValueAt(i,155).toString())+", "+"Ambulasi : "+tabMode.getValueAt(i,156).toString()+", "+"Kesimpulan : "+tabMode.getValueAt(i,157).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,158).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Fungsi : "+e);
                        }
                    }

                    //Ekstrimitas
                    if(!tabMode.getValueAt(i,163).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,163).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10196-4\"," +
                                                    "\"display\": \"Physical findings of Extremities Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Ekstrimitas\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ekstrimitas Atas : "+tabMode.getValueAt(i,159).toString()+(tabMode.getValueAt(i,160).toString().equals("")?"":", "+tabMode.getValueAt(i,160).toString())+", "+"Ekstrimitas Bawah : "+tabMode.getValueAt(i,161).toString()+(tabMode.getValueAt(i,162).toString().equals("")?"":", "+tabMode.getValueAt(i,162).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,163).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Ekstrimitas : "+e);
                        }
                    }

                    //Menggenggam dan Koordinasi
                    if(!tabMode.getValueAt(i,168).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,168).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10209-5\"," +
                                                    "\"display\": \"Physical findings of Neurologic balance and Coordination Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Menggenggam dan Koordinasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Menggenggam : "+tabMode.getValueAt(i,164).toString()+(tabMode.getValueAt(i,165).toString().equals("")?"":", "+tabMode.getValueAt(i,165).toString())+", "+"Koordinasi : "+tabMode.getValueAt(i,166).toString()+(tabMode.getValueAt(i,167).toString().equals("")?"":", "+tabMode.getValueAt(i,167).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,168).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Menggenggam dan Koordinasi : "+e);
                        }
                    }

                    //Kondisi Psikologis
                    if(!tabMode.getValueAt(i,170).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,170).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kondisi Psikologis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,169).toString().equals("")?"-":tabMode.getValueAt(i,169).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,170).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis : "+e);
                        }
                    }

                    //Gangguan Jiwa Di Masa Lalu
                    if(!tabMode.getValueAt(i,172).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,172).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11365-4\"," +
                                                    "\"display\": \"History of Psychiatric disorders\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Gangguan Jiwa Di Masa Lalu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,171).toString().equals("")?"-":tabMode.getValueAt(i,171).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,172).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Gangguan Jiwa Di Masa Lalu : "+e);
                        }
                    }

                    //Perilaku
                    if(!tabMode.getValueAt(i,175).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,175).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11452-0\"," +
                                                    "\"display\": \"Psychiatric findings\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Perilaku\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Perilaku : "+tabMode.getValueAt(i,173).toString()+(tabMode.getValueAt(i,174).toString().equals("")?"":", "+tabMode.getValueAt(i,174).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,175).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Perilaku : "+e);
                        }
                    }

                    //Hubungan Keluarga
                    if(!tabMode.getValueAt(i,177).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,177).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"22032002\"," +
                                                    "\"display\": \"Family-related social factor\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Hubungan Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,176).toString().equals("")?"-":tabMode.getValueAt(i,176).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,177).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga : "+e);
                        }
                    }

                    //Tinggal Dengan
                    if(!tabMode.getValueAt(i,180).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,180).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"46468-5\"," +
                                                    "\"display\": \"Current living arrangement\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggal Dengan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tinggal : "+tabMode.getValueAt(i,178).toString()+(tabMode.getValueAt(i,179).toString().equals("")?"":", "+tabMode.getValueAt(i,179).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,180).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Dengan : "+e);
                        }
                    }

                    //Nilai Kepercayaan
                    if(!tabMode.getValueAt(i,183).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,183).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81364-2\"," +
                                                    "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nilai Kepercayaan : "+tabMode.getValueAt(i,181).toString()+(tabMode.getValueAt(i,182).toString().equals("")?"":", "+tabMode.getValueAt(i,182).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,183).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nilai Kepercayaan : "+e);
                        }
                    }

                    //Pendidikan Penanggung Jawab
                    if(!tabMode.getValueAt(i,185).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,185).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"82589-3\"," +
                                                    "\"display\": \"Highest level of education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pendidikan Penanggung Jawab\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,184).toString().equals("")?"-":tabMode.getValueAt(i,184).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,185).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                        }
                    }

                    //Edukasi Diberikan Kepada
                    if(!tabMode.getValueAt(i,188).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,188).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"social-history\"," +
                                                        "\"display\": \"Social History\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"311401005\"," +
                                                    "\"display\": \"Patient education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Edukasi Diberikan Kepada\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Edukasi Diberikan : "+tabMode.getValueAt(i,186).toString()+(tabMode.getValueAt(i,187).toString().equals("")?"":", "+tabMode.getValueAt(i,187).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,188).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi Diberikan Kepada : "+e);
                        }
                    }

                    //Pengkajian Nyeri
                    if(!tabMode.getValueAt(i,202).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,202).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"98137-3\"," +
                                                    "\"display\": \"Pain Assessment Report\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nyeri : "+tabMode.getValueAt(i,189).toString()+", "+"Nyeri Penyebab : "+tabMode.getValueAt(i,190).toString()+(tabMode.getValueAt(i,191).toString().equals("")?"":", "+tabMode.getValueAt(i,191).toString())+", "+"Nyeri Kualitas : "+tabMode.getValueAt(i,192).toString()+(tabMode.getValueAt(i,193).toString().equals("")?"":", "+tabMode.getValueAt(i,193).toString())+", "+"Nyeri Lokasi : "+tabMode.getValueAt(i,194).toString()+", "+"Nyeri Menyebar : "+tabMode.getValueAt(i,195).toString()+", "+"Nyeri Skala : "+tabMode.getValueAt(i,196).toString()+", "+"Nyeri Waktu : "+tabMode.getValueAt(i,197).toString()+", "+"Nyeri Hilang : "+tabMode.getValueAt(i,198).toString()+(tabMode.getValueAt(i,199).toString().equals("")?"":", "+tabMode.getValueAt(i,199).toString())+", "+"Nyeri Diberitahukan Dokter : "+tabMode.getValueAt(i,200).toString()+(tabMode.getValueAt(i,201).toString().equals("")?"":", "+tabMode.getValueAt(i,201).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,202).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                        }
                    }

                    //Skala Jatuh Morse
                    if(!tabMode.getValueAt(i,216).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,216).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"73830-2\"," +
                                                    "\"display\": \"Fall risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skala Jatuh Morse\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jatuhmorse Skala1 : "+tabMode.getValueAt(i,203).toString()+", "+"Jatuhmorse Nilai1 : "+tabMode.getValueAt(i,204).toString()+", "+"Jatuhmorse Skala2 : "+tabMode.getValueAt(i,205).toString()+", "+"Jatuhmorse Nilai2 : "+tabMode.getValueAt(i,206).toString()+", "+"Jatuhmorse Skala3 : "+tabMode.getValueAt(i,207).toString()+", "+"Jatuhmorse Nilai3 : "+tabMode.getValueAt(i,208).toString()+", "+"Jatuhmorse Skala4 : "+tabMode.getValueAt(i,209).toString()+", "+"Jatuhmorse Nilai4 : "+tabMode.getValueAt(i,210).toString()+", "+"Jatuhmorse Skala5 : "+tabMode.getValueAt(i,211).toString()+", "+"Jatuhmorse Nilai5 : "+tabMode.getValueAt(i,212).toString()+", "+"Jatuhmorse Skala6 : "+tabMode.getValueAt(i,213).toString()+", "+"Jatuhmorse Nilai6 : "+tabMode.getValueAt(i,214).toString()+", "+"Jatuhmorse Totalnilai : "+tabMode.getValueAt(i,215).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,216).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skala Jatuh Morse : "+e);
                        }
                    }

                    //Skala Jatuh Sydney
                    if(!tabMode.getValueAt(i,240).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,240).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"73830-2\"," +
                                                    "\"display\": \"Fall risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skala Jatuh Sydney\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jatuhsydney Skala1 : "+tabMode.getValueAt(i,217).toString()+", "+"Jatuhsydney Nilai1 : "+tabMode.getValueAt(i,218).toString()+", "+"Jatuhsydney Skala2 : "+tabMode.getValueAt(i,219).toString()+", "+"Jatuhsydney Nilai2 : "+tabMode.getValueAt(i,220).toString()+", "+"Jatuhsydney Skala3 : "+tabMode.getValueAt(i,221).toString()+", "+"Jatuhsydney Nilai3 : "+tabMode.getValueAt(i,222).toString()+", "+"Jatuhsydney Skala4 : "+tabMode.getValueAt(i,223).toString()+", "+"Jatuhsydney Nilai4 : "+tabMode.getValueAt(i,224).toString()+", "+"Jatuhsydney Skala5 : "+tabMode.getValueAt(i,225).toString()+", "+"Jatuhsydney Nilai5 : "+tabMode.getValueAt(i,226).toString()+", "+"Jatuhsydney Skala6 : "+tabMode.getValueAt(i,227).toString()+", "+"Jatuhsydney Nilai6 : "+tabMode.getValueAt(i,228).toString()+", "+"Jatuhsydney Skala7 : "+tabMode.getValueAt(i,229).toString()+", "+"Jatuhsydney Nilai7 : "+tabMode.getValueAt(i,230).toString()+", "+"Jatuhsydney Skala8 : "+tabMode.getValueAt(i,231).toString()+", "+"Jatuhsydney Nilai8 : "+tabMode.getValueAt(i,232).toString()+", "+"Jatuhsydney Skala9 : "+tabMode.getValueAt(i,233).toString()+", "+"Jatuhsydney Nilai9 : "+tabMode.getValueAt(i,234).toString()+", "+"Jatuhsydney Skala10 : "+tabMode.getValueAt(i,235).toString()+", "+"Jatuhsydney Nilai10 : "+tabMode.getValueAt(i,236).toString()+", "+"Jatuhsydney Skala11 : "+tabMode.getValueAt(i,237).toString()+", "+"Jatuhsydney Nilai11 : "+tabMode.getValueAt(i,238).toString()+", "+"Jatuhsydney Totalnilai : "+tabMode.getValueAt(i,239).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,240).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skala Jatuh Sydney : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(!tabMode.getValueAt(i,250).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,250).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"762447008\"," +
                                                    "\"display\": \"Screening for nutritional disorder\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Gizi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Skrining Gizi1 : "+tabMode.getValueAt(i,241).toString()+", "+"Nilai Gizi1 : "+tabMode.getValueAt(i,242).toString()+", "+"Skrining Gizi2 : "+tabMode.getValueAt(i,243).toString()+", "+"Nilai Gizi2 : "+tabMode.getValueAt(i,244).toString()+", "+"Nilai Total Gizi : "+tabMode.getValueAt(i,245).toString()+", "+"Skrining Gizi Diagnosa Khusus : "+tabMode.getValueAt(i,246).toString()+(tabMode.getValueAt(i,247).toString().equals("")?"":", "+tabMode.getValueAt(i,247).toString())+", "+"Skrining Gizi Diketahui Dietisen : "+tabMode.getValueAt(i,248).toString()+(tabMode.getValueAt(i,249).toString().equals("")?"":", "+tabMode.getValueAt(i,249).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,250).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if(!tabMode.getValueAt(i,252).toString().equals("")&&!tabMode.getValueAt(i,252).toString().equals("-")&&(!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,252).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,251).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                        "\"code\": \"736353004\"," +
                                                        "\"display\": \"Inpatient care plan\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                        "}," +
                                        "\"author\": {"+
                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                        "}," +
                                        "\"period\": {"+
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                        "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,252).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan.kode_masalah,master_masalah_keperawatan.nama_masalah,penilaian_awal_keperawatan_ranap_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_ranap_masalah inner join master_masalah_keperawatan on penilaian_awal_keperawatan_ranap_masalah.kode_masalah=master_masalah_keperawatan.kode_masalah "+
                        "where penilaian_awal_keperawatan_ranap_masalah.no_rawat=? order by penilaian_awal_keperawatan_ranap_masalah.kode_masalah"
                    );
                    try {
                        ps.setString(1,tabMode.getValueAt(i,1).toString());
                        rs=ps.executeQuery();
                        while(rs.next()){
                            if(!rs.getString("id_condition_masalah").equals("")&&!rs.getString("id_condition_masalah").equals("-")){
                                try{
                                    headers = new HttpHeaders();
                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                    json = "{" +
                                                "\"resourceType\": \"Condition\"," +
                                                "\"id\": \""+rs.getString("id_condition_masalah")+"\"," +
                                                "\"clinicalStatus\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-clinical\"," +
                                                            "\"code\": \"active\"," +
                                                            "\"display\": \"Active\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"category\": [" +
                                                    "{" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-category\"," +
                                                                "\"code\": \"problem-list-item\"," +
                                                                "\"display\": \"Problem List Item\"" +
                                                            "}" +
                                                        "]" +
                                                    "}" +
                                                "]," +
                                                "\"code\": {" +
                                                    "\"text\": \""+rs.getString("nama_masalah").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                "}," +
                                                "\"subject\": {" +
                                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                                "}," +
                                                "\"encounter\": {" +
                                                    "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                                "}," +
                                                "\"recordedDate\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                "\"recorder\": {" +
                                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                                "}" +
                                           "}";
                                    json=kirimUbah("Condition",rs.getString("id_condition_masalah"));
                                    masalahbuilder.append("{\"reference\": \"Condition/").append(rs.getString("id_condition_masalah")).append("\"},");
                                }catch(Exception e){
                                    System.out.println("Notifikasi Masalah Keperawatan : "+e);
                                }
                            }

                            //Rencana Keperawatan per Masalah
                            ps2=koneksi.prepareStatement(
                                "select penilaian_awal_keperawatan_ranap_rencana.kode_rencana,master_rencana_keperawatan.rencana_keperawatan,penilaian_awal_keperawatan_ranap_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_ranap_rencana inner join master_rencana_keperawatan on penilaian_awal_keperawatan_ranap_rencana.kode_rencana=master_rencana_keperawatan.kode_rencana "+
                                "where master_rencana_keperawatan.kode_masalah=? and penilaian_awal_keperawatan_ranap_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_rencana.kode_rencana"
                            );
                            try {
                                ps2.setString(1,rs.getString("kode_masalah"));
                                ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    if(!rs2.getString("id_careplan_rencana").equals("")&&!rs2.getString("id_careplan_rencana").equals("-")){
                                        try{
                                            headers = new HttpHeaders();
                                            headers.setContentType(MediaType.APPLICATION_JSON);
                                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                            json = "{" +
                                                        "\"resourceType\": \"CarePlan\"," +
                                                        "\"id\": \""+rs2.getString("id_careplan_rencana")+"\"," +
                                                        "\"status\": \"active\"," +
                                                        "\"intent\": \"plan\"," +
                                                        "\"title\": \"Rencana Keperawatan\"," +
                                                        "\"description\": \""+rs2.getString("rencana_keperawatan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"subject\": {"+
                                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                                        "}," +
                                                        "\"category\": [" +
                                                            "{" +
                                                                "\"coding\": [" +
                                                                    "{" +
                                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                                        "\"code\": \"736353004\"," +
                                                                        "\"display\": \"Inpatient care plan\"" +
                                                                    "}" +
                                                                "]" +
                                                            "}" +
                                                        "]," +
                                                        "\"encounter\": {"+
                                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                                        "}," +
                                                        "\"author\": {"+
                                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                        "}," +
                                                        "\"period\": {"+
                                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                                        "}" +
                                                   "}";
                                            json=kirimUbah("CarePlan",rs2.getString("id_careplan_rencana"));
                                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(rs2.getString("id_careplan_rencana")).append("\"},");
                                        }catch(Exception e){
                                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs!=null){
                            rs.close();
                        }
                        if(ps!=null){
                            ps.close();
                        }
                    }

                    //Composition Pengkajian Awal Keperawatan Rawat Inap Umum
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,23).toString().equals("")&&!tabMode.getValueAt(i,27).toString().equals("")&&!tabMode.getValueAt(i,29).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,34).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,40).toString().equals("")&&!tabMode.getValueAt(i,42).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,46).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,69).toString().equals("")&&!tabMode.getValueAt(i,71).toString().equals("")&&!tabMode.getValueAt(i,75).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,103).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,109).toString().equals("")&&!tabMode.getValueAt(i,115).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,129).toString().equals("")&&!tabMode.getValueAt(i,138).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,148).toString().equals("")&&!tabMode.getValueAt(i,151).toString().equals("")&&!tabMode.getValueAt(i,158).toString().equals("")&&!tabMode.getValueAt(i,163).toString().equals("")&&!tabMode.getValueAt(i,168).toString().equals("")&&!tabMode.getValueAt(i,170).toString().equals("")&&!tabMode.getValueAt(i,172).toString().equals("")&&!tabMode.getValueAt(i,175).toString().equals("")&&!tabMode.getValueAt(i,177).toString().equals("")&&!tabMode.getValueAt(i,180).toString().equals("")&&!tabMode.getValueAt(i,183).toString().equals("")&&!tabMode.getValueAt(i,185).toString().equals("")&&!tabMode.getValueAt(i,188).toString().equals("")&&!tabMode.getValueAt(i,202).toString().equals("")&&!tabMode.getValueAt(i,216).toString().equals("")&&!tabMode.getValueAt(i,240).toString().equals("")&&!tabMode.getValueAt(i,250).toString().equals("")&&(!(!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))||(!tabMode.getValueAt(i,252).toString().equals("")&&!tabMode.getValueAt(i,252).toString().equals("-")))&&!tabMode.getValueAt(i,253).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,50).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,50).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,52).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,52).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,54).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,54).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,56).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,56).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,58).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,58).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,60).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,60).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,62).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,62).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,64).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,64).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,251).toString().equals("")&&!tabMode.getValueAt(i,251).toString().equals("-"))&&!tabMode.getValueAt(i,252).toString().equals("")&&!tabMode.getValueAt(i,252).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,252).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,253).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"34746-8\"," +
                                                    "\"display\": \"Nurse Note\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Umum\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,34).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,40).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,42).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,46).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,69).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,71).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,75).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,103).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,109).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,115).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,129).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,138).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Status Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,158).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,163).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,168).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,148).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,151).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,170).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,172).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,175).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,177).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,180).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,183).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,185).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,188).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,216).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,240).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,250).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,202).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,253).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Rawat Inap Umum : "+e);
                        }
                    }
                    masalahbuilder=null;
                    rencanabuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
