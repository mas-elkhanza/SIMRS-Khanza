package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanIntensifDewasa extends Composition {
    public CompositionAwalKeperawatanIntensifDewasa() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Cara Masuk","Keterangan Cara Masuk","Kondisi Tiba","Keterangan Kondisi Tiba","Kasus Trauma","Keterangan Kasus Trauma","ID Observation Cara Masuk",
                "Anamnesis","Keterangan Anamnesis","ID Observation Informasi","Diagnosis Medis","ID Condition Diagnosis Medis","Riwayat Diabetes","Riwayat Hepatitis","Riwayat Stroke","Riwayat Ginjal","Riwayat Hipertensi","Riwayat TBC","Riwayat Jantung",
                "Riwayat Keganasan","Riwayat Lainnya","ID Observation Riwayat","Pernah Dirawat","Dirawat Kapan","Dirawat Dimana","Dirawat Sakit Apa","Riwayat Operasi","ID Observation Riwayat Dirawat","Obat Saat Ini","Komplementer Jamu Herbal","Komplementer Akupunktur",
                "Komplementer Pijat Massage","Komplementer Lainnya","ID Observation Obat","Alergi","ID Observation Alergi","Merokok","Jumlah Rokok","Alkohol","Jumlah Alkohol","Obat Tidur Narkoba","Olahraga","ID Observation Kebiasaan","Riwayat Keluarga Asma",
                "Riwayat Keluarga Hipertensi","Riwayat Keluarga Jantung","Riwayat Keluarga Diabetes","Riwayat Keluarga Lainnya","ID Observation Riwayat Keluarga","Keluhan Utama","ID Observation Keluhan Utama","Lama Keluhan","Mulai Timbul Keluhan","Sifat Keluhan",
                "Penyerta Nyeri","Penyerta Deformitas","Penyerta Hilang Fungsi","Penyerta Kekakuan Sendi","Penyerta Bengkak Hematoma","Penyerta Keterbatasan Gerak","Faktor Pencetus","Keterangan Faktor Pencetus","Perjalanan Penyakit","Pengobatan Dilakukan",
                "ID Observation Rps","Kesadaran","GCS E","GCS M","GCS V","ID Observation Kesadaran","TD","ID Observation TD","Nadi","ID Observation Nadi","Suhu","ID Observation Suhu","RR","ID Observation RR","SpO2","ID Observation SpO2","BB","ID Observation BB","TB",
                "ID Observation TB","Lingkar Kepala","ID Observation Lingkar Kepala","Penglihatan","Penciuman","Pendengaran","ID Observation Sensorik","Kognitif","ID Observation Kognitif","Aktivitas Sehari Hari","Berjalan","Personal Hygiene","Kebutuhan Tidur",
                "ID Observation Status Fungsional","Bentuk Dada","Suara Napas","Obstruksi Jalan Napas","Jenis Napas","Irama Napas","Batuk","Sekret","Retraksi Dada","Keterangan Retraksi Dada","Pernapasan Cuping Hidung","Alat Bantu Napas","Keterangan Alat Bantu Napas",
                "Penggunaan Ventilator","WSD","ID Observation Pernapasan","Nadi Karotis","Nadi Perifer","Nyeri Dada","Irama Jantung","Bunyi Jantung","CRT","Akral","JVP","CVP","ID Observation Kardiovaskuler","Interpretasi EKG","ID Observation EKG","Refleks Fisiologis",
                "Refleks Patologis","Keluhan Pusing","Pupil","Tanda PTIK","Curiga Fraktur Cervikal","Tekanan Intrakranial","ID Observation Persyarafan","Kebersihan Genital","Keluhan Kencing","Produksi Urin","Intake Oral","Intake Parenteral","Alat Bantu Kateter",
                "ID Observation Perkemihan","Mukosa Mulut","Tenggorokan","Abdomen","Nyeri Tekan","Luka Operasi","Jejas Abdomen","Peristaltik","BAB","Konsistensi BAB","ID Observation Pencernaan","Diet","Porsi Makan","ID Observation Diet","Pergerakan Sendi","Kekuatan Otot",
                "Kelainan Ekstremitas","Kelainan Tulang Belakang","Fraktur","Traksi Spalk Gips","Sindrom Kompartemen","ID Observation Muskuloskeletal","Kulit","Dekubitus","Luka","ID Observation Integumen","Hipoglikemia","Hiperglikemia","ID Observation Endokrin",
                "Status Psikologis","Keterangan Psikologis","ID Observation Psikologis","Hubungan Keluarga","Tinggal Dengan","Keterangan Tinggal Dengan","ID Observation Hubungan","Kebutuhan Spiritual","Keterangan Kebutuhan Spiritual","Nilai Kepercayaan",
                "Keterangan Nilai Kepercayaan","ID Observation Spiritual","Kendala Biaya","Keterangan Kendala Biaya","ID Observation Biaya","Laboratorium","ID Observation Laboratorium","Radiologi","ID Observation Radiologi","Bicara","Keterangan Bicara","Bahasa Aktif Pasif",
                "Perlu Penerjemah","Bahasa Penerjemah","Bahasa Isyarat","ID Observation Komunikasi","Hambatan Bahasa","Hambatan Cemas","Hambatan Kognitif","Hambatan Pendengaran","Hambatan Penglihatan","Hambatan Emosi","Hambatan Hilang Memori","Hambatan Motivasi Buruk",
                "Hambatan Kesulitan Bicara","Hambatan Keterbatasan Fisik","Hambatan Buta Huruf","Hambatan Budaya Spiritual Agama","Hambatan Lainnya","Belajar Menulis","Belajar Diskusi","Belajar Mendengar","Belajar Demonstrasi","Belajar Membaca","Belajar Audio Visual",
                "ID Observation Hambatan Belajar","Pendidikan PJ","Keterangan Pendidikan PJ","ID Observation Pendidikan PJ","Info Proses Penyakit","Info Terapi Obat","Info Lainnya","ID Observation Edukasi","Morse Skala1","Morse Nilai1","Morse Skala2","Morse Nilai2",
                "Morse Skala3","Morse Nilai3","Morse Skala4","Morse Nilai4","Morse Skala5","Morse Nilai5","Morse Skala6","Morse Nilai6","Morse Total","ID Observation Risiko Jatuh","Kategori Pasien","MST Skala1","MST Nilai1","MST Skala2","MST Nilai2","MST Total",
                "Diagnosis Khusus Gizi","Keterangan Diagnosis Khusus Gizi","MNA Skala1","MNA Nilai1","MNA Skala2","MNA Nilai2","MNA Skala3","MNA Nilai3","MNA Skala4","MNA Nilai4","MNA Skala5","MNA Nilai5","MNA Skala6","MNA Nilai6","MNA Total","Diberitahukan Ke Gizi",
                "Jam Diberitahukan Ke Gizi","Dibaca Ahli Gizi","Jam Dibaca Ahli Gizi","ID Observation Skrining Gizi","Keluhan Nyeri","Alat Ukur Nyeri","Skala Nyeri","Kategori Nyeri","Lokasi Nyeri","Nyeri Berpindah","Lama Nyeri","Frekuensi Nyeri","Durasi Nyeri",
                "Rasa Nyeri Tajam","Rasa Nyeri Tumpul","Rasa Nyeri Ditarik","Rasa Nyeri Ditusuk","Rasa Nyeri Dipukul","Rasa Nyeri Dibakar","Rasa Nyeri Berdenyut","Rasa Nyeri Ditikam","Rasa Nyeri Kram","Peringan Nyeri Kompres","Peringan Nyeri Aktivitas",
                "Peringan Nyeri Minum Obat","Peringan Nyeri Berubah Posisi","Peringan Nyeri Lainnya","ID Observation Nyeri","Rencana","ID Careplan Rencana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_intensif_dewasa.tanggal,"+
               "penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.id_observation_cara_masuk,"+
               "penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,penilaian_awal_keperawatan_intensif_dewasa.id_observation_informasi,penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_condition_diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,"+
               "penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,"+
               "penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,penilaian_awal_keperawatan_intensif_dewasa.id_observation_rpd,penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,"+
               "penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_riwayat_dirawat,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,"+
               "penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_obat,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.id_observation_alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,"+
               "penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,"+
               "penilaian_awal_keperawatan_intensif_dewasa.olahraga,penilaian_awal_keperawatan_intensif_dewasa.id_observation_kebiasaan,penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.id_observation_rpk,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.id_observation_keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,"+
               "penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,"+
               "penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.id_observation_rps,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,"+
               "penilaian_awal_keperawatan_intensif_dewasa.gcs_m,penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.id_observation_kesadaran,penilaian_awal_keperawatan_intensif_dewasa.td,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_td,penilaian_awal_keperawatan_intensif_dewasa.nadi,penilaian_awal_keperawatan_intensif_dewasa.id_observation_nadi,penilaian_awal_keperawatan_intensif_dewasa.suhu,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,penilaian_awal_keperawatan_intensif_dewasa.id_observation_rr,penilaian_awal_keperawatan_intensif_dewasa.spo2,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.id_observation_bb,penilaian_awal_keperawatan_intensif_dewasa.tb,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_tb,penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,penilaian_awal_keperawatan_intensif_dewasa.id_observation_lingkar_kepala,penilaian_awal_keperawatan_intensif_dewasa.penglihatan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,penilaian_awal_keperawatan_intensif_dewasa.id_observation_sensorik,penilaian_awal_keperawatan_intensif_dewasa.kognitif,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_kognitif,penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.id_observation_status_fungsional,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,penilaian_awal_keperawatan_intensif_dewasa.suara_napas,"+
               "penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,penilaian_awal_keperawatan_intensif_dewasa.batuk,"+
               "penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,"+
               "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,"+
               "penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.id_observation_pernapasan,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,"+
               "penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,"+
               "penilaian_awal_keperawatan_intensif_dewasa.akral,penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.id_observation_kardiovaskuler,"+
               "penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,penilaian_awal_keperawatan_intensif_dewasa.id_observation_ekg,penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,"+
               "penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.id_observation_persyarafan,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
               "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.id_observation_perkemihan,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.abdomen,penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,"+
               "penilaian_awal_keperawatan_intensif_dewasa.peristaltik,penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.id_observation_pencernaan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,penilaian_awal_keperawatan_intensif_dewasa.id_observation_diet,penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,penilaian_awal_keperawatan_intensif_dewasa.fraktur,"+
               "penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.id_observation_muskuloskeletal,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kulit,penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.id_observation_integumen,"+
               "penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,penilaian_awal_keperawatan_intensif_dewasa.id_observation_endokrin,penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.id_observation_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,"+
               "penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.id_observation_hubungan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.id_observation_spiritual,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.id_observation_biaya,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_laboratorium,penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.id_observation_radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,"+
               "penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.id_observation_komunikasi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,"+
               "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,"+
               "penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,"+
               "penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,"+
               "penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_hambatan_belajar,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,"+
               "penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.id_observation_edukasi,penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,"+
               "penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,"+
               "penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,"+
               "penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,penilaian_awal_keperawatan_intensif_dewasa.morse_total,penilaian_awal_keperawatan_intensif_dewasa.id_observation_risiko_jatuh,"+
               "penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
               "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
               "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
               "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.id_observation_skrining_gizi,"+
               "penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,"+
               "penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,"+
               "penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,"+
               "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,"+
               "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,"+
               "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,"+
               "penilaian_awal_keperawatan_intensif_dewasa.id_observation_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rencana,penilaian_awal_keperawatan_intensif_dewasa.id_careplan_rencana,penilaian_awal_keperawatan_intensif_dewasa.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat inner join pegawai on penilaian_awal_keperawatan_intensif_dewasa.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_intensif_dewasa.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_intensif_dewasa.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("cara_masuk"),rs.getString("keterangan_cara_masuk"),
                        rs.getString("kondisi_tiba"),rs.getString("keterangan_kondisi_tiba"),rs.getString("kasus_trauma"),rs.getString("keterangan_kasus_trauma"),rs.getString("id_observation_cara_masuk"),rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("id_observation_informasi"),
                        rs.getString("diagnosis_medis"),rs.getString("id_condition_diagnosis_medis"),rs.getString("rpd_diabetes"),rs.getString("rpd_hepatitis"),rs.getString("rpd_stroke"),rs.getString("rpd_ginjal"),rs.getString("rpd_hipertensi"),rs.getString("rpd_tbc"),rs.getString("rpd_jantung"),
                        rs.getString("rpd_keganasan"),rs.getString("rpd_lainnya"),rs.getString("id_observation_rpd"),rs.getString("pernah_dirawat"),rs.getString("dirawat_kapan"),rs.getString("dirawat_dimana"),rs.getString("dirawat_sakit_apa"),rs.getString("riwayat_operasi"),
                        rs.getString("id_observation_riwayat_dirawat"),rs.getString("obat_saat_ini"),rs.getString("komplementer_jamu_herbal"),rs.getString("komplementer_akupunktur"),rs.getString("komplementer_pijat_massage"),rs.getString("komplementer_lainnya"),rs.getString("id_observation_obat"),
                        rs.getString("alergi"),rs.getString("id_observation_alergi"),rs.getString("merokok"),rs.getString("jumlah_rokok"),rs.getString("alkohol"),rs.getString("jumlah_alkohol"),rs.getString("obat_tidur_narkoba"),rs.getString("olahraga"),rs.getString("id_observation_kebiasaan"),
                        rs.getString("rpk_asma"),rs.getString("rpk_hipertensi"),rs.getString("rpk_jantung"),rs.getString("rpk_diabetes"),rs.getString("rpk_lainnya"),rs.getString("id_observation_rpk"),rs.getString("keluhan_utama"),rs.getString("id_observation_keluhan_utama"),rs.getString("lama_keluhan"),
                        rs.getString("mulai_timbul_keluhan"),rs.getString("sifat_keluhan"),rs.getString("penyerta_nyeri"),rs.getString("penyerta_deformitas"),rs.getString("penyerta_hilang_fungsi"),rs.getString("penyerta_kekakuan_sendi"),rs.getString("penyerta_bengkak_hematoma"),
                        rs.getString("penyerta_keterbatasan_gerak"),rs.getString("faktor_pencetus"),rs.getString("keterangan_faktor_pencetus"),rs.getString("perjalanan_penyakit"),rs.getString("pengobatan_dilakukan"),rs.getString("id_observation_rps"),rs.getString("kesadaran"),rs.getString("gcs_e"),
                        rs.getString("gcs_m"),rs.getString("gcs_v"),rs.getString("id_observation_kesadaran"),rs.getString("td"),rs.getString("id_observation_td"),rs.getString("nadi"),rs.getString("id_observation_nadi"),rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("rr"),
                        rs.getString("id_observation_rr"),rs.getString("spo2"),rs.getString("id_observation_spo2"),rs.getString("bb"),rs.getString("id_observation_bb"),rs.getString("tb"),rs.getString("id_observation_tb"),rs.getString("lingkar_kepala"),rs.getString("id_observation_lingkar_kepala"),
                        rs.getString("penglihatan"),rs.getString("penciuman"),rs.getString("pendengaran"),rs.getString("id_observation_sensorik"),rs.getString("kognitif"),rs.getString("id_observation_kognitif"),rs.getString("aktivitas_sehari_hari"),rs.getString("berjalan"),
                        rs.getString("personal_hygiene"),rs.getString("kebutuhan_tidur"),rs.getString("id_observation_status_fungsional"),rs.getString("bentuk_dada"),rs.getString("suara_napas"),rs.getString("obstruksi_jalan_napas"),rs.getString("jenis_napas"),rs.getString("irama_napas"),
                        rs.getString("batuk"),rs.getString("sekret"),rs.getString("retraksi_dada"),rs.getString("keterangan_retraksi_dada"),rs.getString("pernapasan_cuping_hidung"),rs.getString("alat_bantu_napas"),rs.getString("keterangan_alat_bantu_napas"),rs.getString("penggunaan_ventilator"),
                        rs.getString("wsd"),rs.getString("id_observation_pernapasan"),rs.getString("nadi_karotis"),rs.getString("nadi_perifer"),rs.getString("nyeri_dada"),rs.getString("irama_jantung"),rs.getString("bunyi_jantung"),rs.getString("crt"),rs.getString("akral"),rs.getString("jvp"),
                        rs.getString("cvp"),rs.getString("id_observation_kardiovaskuler"),rs.getString("interpretasi_ekg"),rs.getString("id_observation_ekg"),rs.getString("refleks_fisiologis"),rs.getString("refleks_patologis"),rs.getString("keluhan_pusing"),rs.getString("pupil"),
                        rs.getString("tanda_ptik"),rs.getString("curiga_fraktur_cervikal"),rs.getString("tekanan_intrakranial"),rs.getString("id_observation_persyarafan"),rs.getString("kebersihan_genital"),rs.getString("keluhan_kencing"),rs.getString("produksi_urin"),rs.getString("intake_oral"),
                        rs.getString("intake_parenteral"),rs.getString("alat_bantu_kateter"),rs.getString("id_observation_perkemihan"),rs.getString("mukosa_mulut"),rs.getString("tenggorokan"),rs.getString("abdomen"),rs.getString("nyeri_tekan"),rs.getString("luka_operasi"),rs.getString("jejas_abdomen"),
                        rs.getString("peristaltik"),rs.getString("bab"),rs.getString("konsistensi_bab"),rs.getString("id_observation_pencernaan"),rs.getString("diet"),rs.getString("porsi_makan"),rs.getString("id_observation_diet"),rs.getString("pergerakan_sendi"),rs.getString("kekuatan_otot"),
                        rs.getString("kelainan_ekstremitas"),rs.getString("kelainan_tulang_belakang"),rs.getString("fraktur"),rs.getString("traksi_spalk_gips"),rs.getString("sindrom_kompartemen"),rs.getString("id_observation_muskuloskeletal"),rs.getString("kulit"),rs.getString("dekubitus"),
                        rs.getString("luka"),rs.getString("id_observation_integumen"),rs.getString("hipoglikemia"),rs.getString("hiperglikemia"),rs.getString("id_observation_endokrin"),rs.getString("status_psikologis"),rs.getString("keterangan_psikologis"),rs.getString("id_observation_psikologis"),
                        rs.getString("hubungan_keluarga"),rs.getString("tinggal_dengan"),rs.getString("keterangan_tinggal_dengan"),rs.getString("id_observation_hubungan"),rs.getString("kebutuhan_spiritual"),rs.getString("keterangan_kebutuhan_spiritual"),rs.getString("nilai_kepercayaan"),
                        rs.getString("keterangan_nilai_kepercayaan"),rs.getString("id_observation_spiritual"),rs.getString("kendala_biaya"),rs.getString("keterangan_kendala_biaya"),rs.getString("id_observation_biaya"),rs.getString("laboratorium"),rs.getString("id_observation_laboratorium"),
                        rs.getString("radiologi"),rs.getString("id_observation_radiologi"),rs.getString("bicara"),rs.getString("keterangan_bicara"),rs.getString("bahasa_aktif_pasif"),rs.getString("perlu_penerjemah"),rs.getString("bahasa_penerjemah"),rs.getString("bahasa_isyarat"),
                        rs.getString("id_observation_komunikasi"),rs.getString("hambatan_bahasa"),rs.getString("hambatan_cemas"),rs.getString("hambatan_kognitif"),rs.getString("hambatan_pendengaran"),rs.getString("hambatan_penglihatan"),rs.getString("hambatan_emosi"),rs.getString("hambatan_hilang_memori"),
                        rs.getString("hambatan_motivasi_buruk"),rs.getString("hambatan_kesulitan_bicara"),rs.getString("hambatan_keterbatasan_fisik"),rs.getString("hambatan_buta_huruf"),rs.getString("hambatan_budaya_spiritual_agama"),rs.getString("hambatan_lainnya"),rs.getString("belajar_menulis"),
                        rs.getString("belajar_diskusi"),rs.getString("belajar_mendengar"),rs.getString("belajar_demonstrasi"),rs.getString("belajar_membaca"),rs.getString("belajar_audio_visual"),rs.getString("id_observation_hambatan_belajar"),rs.getString("pendidikan_pj"),
                        rs.getString("keterangan_pendidikan_pj"),rs.getString("id_observation_pendidikan_pj"),rs.getString("info_proses_penyakit"),rs.getString("info_terapi_obat"),rs.getString("info_lainnya"),rs.getString("id_observation_edukasi"),rs.getString("morse_skala1"),
                        rs.getString("morse_nilai1"),rs.getString("morse_skala2"),rs.getString("morse_nilai2"),rs.getString("morse_skala3"),rs.getString("morse_nilai3"),rs.getString("morse_skala4"),rs.getString("morse_nilai4"),rs.getString("morse_skala5"),rs.getString("morse_nilai5"),
                        rs.getString("morse_skala6"),rs.getString("morse_nilai6"),rs.getString("morse_total"),rs.getString("id_observation_risiko_jatuh"),rs.getString("kategori_pasien"),rs.getString("mst_skala1"),rs.getString("mst_nilai1"),rs.getString("mst_skala2"),rs.getString("mst_nilai2"),
                        rs.getString("mst_total"),rs.getString("diagnosis_khusus_gizi"),rs.getString("keterangan_diagnosis_khusus_gizi"),rs.getString("mna_skala1"),rs.getString("mna_nilai1"),rs.getString("mna_skala2"),rs.getString("mna_nilai2"),rs.getString("mna_skala3"),rs.getString("mna_nilai3"),
                        rs.getString("mna_skala4"),rs.getString("mna_nilai4"),rs.getString("mna_skala5"),rs.getString("mna_nilai5"),rs.getString("mna_skala6"),rs.getString("mna_nilai6"),rs.getString("mna_total"),rs.getString("diberitahukan_ke_gizi"),rs.getString("jam_diberitahukan_ke_gizi"),
                        rs.getString("dibaca_ahli_gizi"),rs.getString("jam_dibaca_ahli_gizi"),rs.getString("id_observation_skrining_gizi"),rs.getString("keluhan_nyeri"),rs.getString("alat_ukur_nyeri"),rs.getString("skala_nyeri"),rs.getString("kategori_nyeri"),rs.getString("lokasi_nyeri"),
                        rs.getString("nyeri_berpindah"),rs.getString("lama_nyeri"),rs.getString("frekuensi_nyeri"),rs.getString("durasi_nyeri"),rs.getString("rasa_nyeri_tajam"),rs.getString("rasa_nyeri_tumpul"),rs.getString("rasa_nyeri_ditarik"),rs.getString("rasa_nyeri_ditusuk"),
                        rs.getString("rasa_nyeri_dipukul"),rs.getString("rasa_nyeri_dibakar"),rs.getString("rasa_nyeri_berdenyut"),rs.getString("rasa_nyeri_ditikam"),rs.getString("rasa_nyeri_kram"),rs.getString("peringan_nyeri_kompres"),rs.getString("peringan_nyeri_aktivitas"),
                        rs.getString("peringan_nyeri_minum_obat"),rs.getString("peringan_nyeri_berubah_posisi"),rs.getString("peringan_nyeri_lainnya"),rs.getString("id_observation_nyeri"),rs.getString("rencana"),rs.getString("id_careplan_rencana"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Intensif Dewasa : "+e);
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

                    //Cara Masuk dan Kondisi Tiba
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Cara Masuk dan Kondisi Tiba\"" +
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
                                        "\"valueString\": \""+("Cara Masuk : "+tabMode.getValueAt(i,9).toString()+"; Keterangan Cara Masuk : "+tabMode.getValueAt(i,10).toString()+"; Kondisi Saat Tiba : "+tabMode.getValueAt(i,11).toString()+"; Keterangan Kondisi Tiba : "+tabMode.getValueAt(i,12).toString()+"; Kasus Trauma : "+tabMode.getValueAt(i,13).toString()+"; Keterangan Kasus Trauma : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,15);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk dan Kondisi Tiba : "+e);
                        }
                    }

                    //Informasi
                    if(tabMode.getValueAt(i,18).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Informasi\"" +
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
                                        "\"valueString\": \""+("Anamnesis : "+tabMode.getValueAt(i,16).toString()+"; Keterangan : "+tabMode.getValueAt(i,17).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,18);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
                    if(tabMode.getValueAt(i,30).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Penyakit Dahulu\"" +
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
                                        "\"valueString\": \""+("Diabetes Melitus : "+tabMode.getValueAt(i,21).toString()+"; Hepatitis : "+tabMode.getValueAt(i,22).toString()+"; Stroke : "+tabMode.getValueAt(i,23).toString()+"; Ginjal : "+tabMode.getValueAt(i,24).toString()+"; Hipertensi : "+tabMode.getValueAt(i,25).toString()+"; TBC : "+tabMode.getValueAt(i,26).toString()+"; Jantung : "+tabMode.getValueAt(i,27).toString()+"; Keganasan : "+tabMode.getValueAt(i,28).toString()+"; Lainnya : "+tabMode.getValueAt(i,29).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,30);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Dirawat dan Operasi
                    if(tabMode.getValueAt(i,36).toString().equals("")){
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
                                                    "\"code\": \"11329-0\"," +
                                                    "\"display\": \"History general Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Dirawat dan Operasi\"" +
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
                                        "\"valueString\": \""+("Pernah Dirawat : "+tabMode.getValueAt(i,31).toString()+"; Kapan : "+tabMode.getValueAt(i,32).toString()+"; Dimana : "+tabMode.getValueAt(i,33).toString()+"; Sakit Apa : "+tabMode.getValueAt(i,34).toString()+"; Riwayat Operasi : "+tabMode.getValueAt(i,35).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_riwayat_dirawat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,36);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Dirawat dan Operasi : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Pengobatan\"" +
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
                                        "\"valueString\": \""+("Obat Saat Ini : "+tabMode.getValueAt(i,37).toString()+"; Jamu/Herbal : "+tabMode.getValueAt(i,38).toString()+"; Akupunktur : "+tabMode.getValueAt(i,39).toString()+"; Pijat/Massage : "+tabMode.getValueAt(i,40).toString()+"; Terapi Komplementer Lainnya : "+tabMode.getValueAt(i,41).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_obat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,42);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Alergi\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Kebiasaan
                    if(tabMode.getValueAt(i,51).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kebiasaan\"" +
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
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,45).toString()+"; Batang/Hari : "+tabMode.getValueAt(i,46).toString()+"; Alkohol : "+tabMode.getValueAt(i,47).toString()+"; Gelas/Hari : "+tabMode.getValueAt(i,48).toString()+"; Obat Tidur/Narkoba : "+tabMode.getValueAt(i,49).toString()+"; Olahraga : "+tabMode.getValueAt(i,50).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kebiasaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,51);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(tabMode.getValueAt(i,57).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Penyakit Keluarga\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,52).toString()+"; Hipertensi : "+tabMode.getValueAt(i,53).toString()+"; Jantung : "+tabMode.getValueAt(i,54).toString()+"; Diabetes Melitus : "+tabMode.getValueAt(i,55).toString()+"; Lainnya : "+tabMode.getValueAt(i,56).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,57);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Keluhan Utama
                    if(tabMode.getValueAt(i,59).toString().equals("")){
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
                                                    "\"code\": \"10154-3\"," +
                                                    "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Keluhan Utama\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,58).toString().equals("")?"-":tabMode.getValueAt(i,58).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,59);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Kesehatan Sekarang
                    if(tabMode.getValueAt(i,73).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Kesehatan Sekarang\"" +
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
                                        "\"valueString\": \""+("Lama Keluhan : "+tabMode.getValueAt(i,60).toString()+"; Mulai Timbul Keluhan : "+tabMode.getValueAt(i,61).toString()+"; Sifat Keluhan : "+tabMode.getValueAt(i,62).toString()+"; Nyeri : "+tabMode.getValueAt(i,63).toString()+"; Deformitas : "+tabMode.getValueAt(i,64).toString()+"; Hilang Fungsi : "+tabMode.getValueAt(i,65).toString()+"; Kekakuan Sendi : "+tabMode.getValueAt(i,66).toString()+"; Bengkak/Hematoma : "+tabMode.getValueAt(i,67).toString()+"; Keterbatasan Gerak : "+tabMode.getValueAt(i,68).toString()+"; Faktor Pencetus : "+tabMode.getValueAt(i,69).toString()+"; Keterangan Faktor Pencetus : "+tabMode.getValueAt(i,70).toString()+"; Perjalanan Penyakit : "+tabMode.getValueAt(i,71).toString()+"; Pengobatan Yang Dilakukan : "+tabMode.getValueAt(i,72).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rps=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,73);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kesehatan Sekarang : "+e);
                        }
                    }

                    //Kesadaran
                    if(tabMode.getValueAt(i,78).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kesadaran\"" +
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
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,74).toString()+"; GCS E : "+tabMode.getValueAt(i,75).toString()+"; GCS M : "+tabMode.getValueAt(i,76).toString()+"; GCS V : "+tabMode.getValueAt(i,77).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kesadaran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,78);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,80).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,79).toString())){
                        arrSplit = tabMode.getValueAt(i,79).toString().split("/");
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,80);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(tabMode.getValueAt(i,82).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,81).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,81).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,82);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Suhu
                    if(tabMode.getValueAt(i,84).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,83).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,83).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,84);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,86).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,85).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,85).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,86);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,88).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,87).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,87).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,88);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(tabMode.getValueAt(i,90).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,89).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,89).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,90);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(tabMode.getValueAt(i,92).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,91).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,91).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,92);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(tabMode.getValueAt(i,94).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,93).toString()).equals("")){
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
                                                    "\"code\": \"9843-4\"," +
                                                    "\"display\": \"Head Occipital-frontal circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Kepala\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,93).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_lingkar_kepala=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,94);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Fungsi Sensorik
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Fungsi Sensorik\"" +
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
                                        "\"valueString\": \""+("Penglihatan : "+tabMode.getValueAt(i,95).toString()+"; Penciuman : "+tabMode.getValueAt(i,96).toString()+"; Pendengaran : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_sensorik=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,98);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Fungsi Sensorik : "+e);
                        }
                    }

                    //Fungsi Kognitif
                    if(tabMode.getValueAt(i,100).toString().equals("")){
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
                                                    "\"code\": \"75275-8\"," +
                                                    "\"display\": \"Cognitive function [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Fungsi Kognitif\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,99).toString().equals("")?"-":tabMode.getValueAt(i,99).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kognitif=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,100);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Fungsi Kognitif : "+e);
                        }
                    }

                    //Status Fungsional
                    if(tabMode.getValueAt(i,105).toString().equals("")){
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
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Status Fungsional\"" +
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
                                        "\"valueString\": \""+("Aktivitas Sehari-hari : "+tabMode.getValueAt(i,101).toString()+"; Berjalan : "+tabMode.getValueAt(i,102).toString()+"; Personal Hygiene : "+tabMode.getValueAt(i,103).toString()+"; Kebutuhan Tidur : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_status_fungsional=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,105);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Sistem Pernapasan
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
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Pernapasan\"" +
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
                                        "\"valueString\": \""+("Bentuk Dada : "+tabMode.getValueAt(i,106).toString()+"; Suara Napas : "+tabMode.getValueAt(i,107).toString()+"; Obstruksi Jalan Napas : "+tabMode.getValueAt(i,108).toString()+"; Jenis Napas : "+tabMode.getValueAt(i,109).toString()+"; Irama Napas : "+tabMode.getValueAt(i,110).toString()+"; Batuk : "+tabMode.getValueAt(i,111).toString()+"; Sekret : "+tabMode.getValueAt(i,112).toString()+"; Retraksi Dada : "+tabMode.getValueAt(i,113).toString()+"; Keterangan Retraksi Dada : "+tabMode.getValueAt(i,114).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,115).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,116).toString()+"; Keterangan Alat Bantu Napas : "+tabMode.getValueAt(i,117).toString()+"; Penggunaan Ventilator : "+tabMode.getValueAt(i,118).toString()+"; WSD : "+tabMode.getValueAt(i,119).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,120);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
                    if(tabMode.getValueAt(i,130).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Kardiovaskuler\"" +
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
                                        "\"valueString\": \""+("Nadi Karotis : "+tabMode.getValueAt(i,121).toString()+"; Nadi Perifer : "+tabMode.getValueAt(i,122).toString()+"; Nyeri Dada : "+tabMode.getValueAt(i,123).toString()+"; Irama Jantung : "+tabMode.getValueAt(i,124).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,125).toString()+"; CRT (Detik) : "+tabMode.getValueAt(i,126).toString()+"; Akral : "+tabMode.getValueAt(i,127).toString()+"; JVP : "+tabMode.getValueAt(i,128).toString()+"; CVP : "+tabMode.getValueAt(i,129).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,130);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Interpretasi EKG
                    if(tabMode.getValueAt(i,132).toString().equals("")){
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
                                                    "\"code\": \"8601-7\"," +
                                                    "\"display\": \"EKG impression\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Interpretasi EKG\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,131).toString().equals("")?"-":tabMode.getValueAt(i,131).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_ekg=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,132);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Interpretasi EKG : "+e);
                        }
                    }

                    //Sistem Persyarafan
                    if(tabMode.getValueAt(i,140).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Persyarafan\"" +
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
                                        "\"valueString\": \""+("Refleks Fisiologis : "+tabMode.getValueAt(i,133).toString()+"; Refleks Patologis : "+tabMode.getValueAt(i,134).toString()+"; Keluhan Pusing : "+tabMode.getValueAt(i,135).toString()+"; Pupil : "+tabMode.getValueAt(i,136).toString()+"; Tanda PTIK : "+tabMode.getValueAt(i,137).toString()+"; Curiga Fraktur Cervikal : "+tabMode.getValueAt(i,138).toString()+"; Tekanan Intrakranial : "+tabMode.getValueAt(i,139).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_persyarafan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,140);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Perkemihan
                    if(tabMode.getValueAt(i,147).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Perkemihan\"" +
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
                                        "\"valueString\": \""+("Kebersihan : "+tabMode.getValueAt(i,141).toString()+"; Keluhan Kencing : "+tabMode.getValueAt(i,142).toString()+"; Produksi Urin : "+tabMode.getValueAt(i,143).toString()+"; Intake Oral (cc/hari) : "+tabMode.getValueAt(i,144).toString()+"; Intake Parenteral (cc/hari) : "+tabMode.getValueAt(i,145).toString()+"; Kateter : "+tabMode.getValueAt(i,146).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_perkemihan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,147);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Sistem Pencernaan
                    if(tabMode.getValueAt(i,157).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Pencernaan\"" +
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
                                        "\"valueString\": \""+("Mukosa Mulut : "+tabMode.getValueAt(i,148).toString()+"; Tenggorokan : "+tabMode.getValueAt(i,149).toString()+"; Abdomen : "+tabMode.getValueAt(i,150).toString()+"; Nyeri Tekan : "+tabMode.getValueAt(i,151).toString()+"; Luka Operasi : "+tabMode.getValueAt(i,152).toString()+"; Jejas Abdomen : "+tabMode.getValueAt(i,153).toString()+"; Peristaltik : "+tabMode.getValueAt(i,154).toString()+"; BAB : "+tabMode.getValueAt(i,155).toString()+"; Konsistensi BAB : "+tabMode.getValueAt(i,156).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pencernaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,157);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Diet
                    if(tabMode.getValueAt(i,160).toString().equals("")){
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
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Diet\"" +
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
                                        "\"valueString\": \""+("Diet : "+tabMode.getValueAt(i,158).toString()+"; Porsi Makan : "+tabMode.getValueAt(i,159).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_diet=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,160);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diet : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Muskuloskeletal\"" +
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
                                        "\"valueString\": \""+("Pergerakan Sendi : "+tabMode.getValueAt(i,161).toString()+"; Kekuatan Otot : "+tabMode.getValueAt(i,162).toString()+"; Kelainan Ekstremitas : "+tabMode.getValueAt(i,163).toString()+"; Kelainan Tulang Belakang : "+tabMode.getValueAt(i,164).toString()+"; Fraktur : "+tabMode.getValueAt(i,165).toString()+"; Traksi/Spalk/Gips : "+tabMode.getValueAt(i,166).toString()+"; Sindrom Kompartemen : "+tabMode.getValueAt(i,167).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,168);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Sistem Integumen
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Integumen\"" +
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
                                        "\"valueString\": \""+("Kulit : "+tabMode.getValueAt(i,169).toString()+"; Dekubitus : "+tabMode.getValueAt(i,170).toString()+"; Luka : "+tabMode.getValueAt(i,171).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,172);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Sistem Endokrin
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
                                                    "\"code\": \"29307-6\"," +
                                                    "\"display\": \"Physical findings of Endocrine system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Endokrin\"" +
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
                                        "\"valueString\": \""+("Hipoglikemia : "+tabMode.getValueAt(i,173).toString()+"; Hiperglikemia : "+tabMode.getValueAt(i,174).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_endokrin=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,175);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Endokrin : "+e);
                        }
                    }

                    //Status Psikologis
                    if(tabMode.getValueAt(i,178).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Status Psikologis\"" +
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
                                        "\"valueString\": \""+("Status Psikologis : "+tabMode.getValueAt(i,176).toString()+"; Keterangan : "+tabMode.getValueAt(i,177).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,178);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Hubungan Keluarga dan Tempat Tinggal
                    if(tabMode.getValueAt(i,182).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Hubungan Keluarga dan Tempat Tinggal\"" +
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
                                        "\"valueString\": \""+("Hubungan Keluarga : "+tabMode.getValueAt(i,179).toString()+"; Tinggal Dengan : "+tabMode.getValueAt(i,180).toString()+"; Keterangan Tinggal Dengan : "+tabMode.getValueAt(i,181).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_hubungan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,182);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga dan Tempat Tinggal : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(tabMode.getValueAt(i,187).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Spiritual dan Nilai Kepercayaan\"" +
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
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,183).toString()+"; Keterangan Kebutuhan Spiritual : "+tabMode.getValueAt(i,184).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,185).toString()+"; Keterangan Nilai Kepercayaan : "+tabMode.getValueAt(i,186).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_spiritual=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,187);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
                    if(tabMode.getValueAt(i,190).toString().equals("")){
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
                                                    "\"code\": \"365550006\"," +
                                                    "\"display\": \"Financial circumstances - finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kendala Biaya\"" +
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
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,188).toString()+"; Keterangan : "+tabMode.getValueAt(i,189).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_biaya=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,190);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(tabMode.getValueAt(i,192).toString().equals("")){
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
                                                    "\"code\": \"26436-6\"," +
                                                    "\"display\": \"Laboratory studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Laboratorium\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,191).toString().equals("")?"-":tabMode.getValueAt(i,191).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_laboratorium=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,192);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(tabMode.getValueAt(i,194).toString().equals("")){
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
                                                    "\"code\": \"18726-0\"," +
                                                    "\"display\": \"Radiology studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Radiologi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,193).toString().equals("")?"-":tabMode.getValueAt(i,193).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_radiologi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,194);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Komunikasi
                    if(tabMode.getValueAt(i,201).toString().equals("")){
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
                                                    "\"code\": \"106132005\"," +
                                                    "\"display\": \"Speech finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Komunikasi\"" +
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
                                        "\"valueString\": \""+("Bicara : "+tabMode.getValueAt(i,195).toString()+"; Keterangan Bicara : "+tabMode.getValueAt(i,196).toString()+"; Bahasa Aktif/Pasif : "+tabMode.getValueAt(i,197).toString()+"; Perlu Penerjemah : "+tabMode.getValueAt(i,198).toString()+"; Bahasa Penerjemah : "+tabMode.getValueAt(i,199).toString()+"; Bahasa Isyarat : "+tabMode.getValueAt(i,200).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_komunikasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,201);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Komunikasi : "+e);
                        }
                    }

                    //Hambatan dan Cara Belajar
                    if(tabMode.getValueAt(i,221).toString().equals("")){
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
                                                    "\"code\": \"106138009\"," +
                                                    "\"display\": \"Learning finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Hambatan dan Cara Belajar\"" +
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
                                        "\"valueString\": \""+("Hambatan Bahasa : "+tabMode.getValueAt(i,202).toString()+"; Cemas : "+tabMode.getValueAt(i,203).toString()+"; Kognitif : "+tabMode.getValueAt(i,204).toString()+"; Pendengaran : "+tabMode.getValueAt(i,205).toString()+"; Penglihatan : "+tabMode.getValueAt(i,206).toString()+"; Emosi : "+tabMode.getValueAt(i,207).toString()+"; Hilang Memori : "+tabMode.getValueAt(i,208).toString()+"; Motivasi Buruk : "+tabMode.getValueAt(i,209).toString()+"; Kesulitan Bicara : "+tabMode.getValueAt(i,210).toString()+"; Keterbatasan Fisik : "+tabMode.getValueAt(i,211).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,212).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,213).toString()+"; Hambatan Lainnya : "+tabMode.getValueAt(i,214).toString()+"; Cara Belajar Menulis : "+tabMode.getValueAt(i,215).toString()+"; Diskusi : "+tabMode.getValueAt(i,216).toString()+"; Mendengar : "+tabMode.getValueAt(i,217).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,218).toString()+"; Membaca : "+tabMode.getValueAt(i,219).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,220).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,221);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan dan Cara Belajar : "+e);
                        }
                    }

                    //Pendidikan Penanggung Jawab
                    if(tabMode.getValueAt(i,224).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Pendidikan Penanggung Jawab\"" +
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
                                        "\"valueString\": \""+("Pendidikan : "+tabMode.getValueAt(i,222).toString()+"; Keterangan : "+tabMode.getValueAt(i,223).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pendidikan_pj=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,224);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                        }
                    }

                    //Informasi Yang Diinginkan
                    if(tabMode.getValueAt(i,228).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Informasi Yang Diinginkan\"" +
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
                                        "\"valueString\": \""+("Proses Penyakit : "+tabMode.getValueAt(i,225).toString()+"; Terapi/Obat : "+tabMode.getValueAt(i,226).toString()+"; Lainnya : "+tabMode.getValueAt(i,227).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,228);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                        }
                    }

                    //Risiko Jatuh Morse
                    if(tabMode.getValueAt(i,242).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Risiko Jatuh Morse\"" +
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
                                        "\"valueString\": \""+("Riwayat Jatuh : "+tabMode.getValueAt(i,229).toString()+"; Nilai Riwayat Jatuh : "+tabMode.getValueAt(i,230).toString()+"; Diagnosis Sekunder : "+tabMode.getValueAt(i,231).toString()+"; Nilai Diagnosis Sekunder : "+tabMode.getValueAt(i,232).toString()+"; Alat Bantu : "+tabMode.getValueAt(i,233).toString()+"; Nilai Alat Bantu : "+tabMode.getValueAt(i,234).toString()+"; Terpasang Infus : "+tabMode.getValueAt(i,235).toString()+"; Nilai Terpasang Infus : "+tabMode.getValueAt(i,236).toString()+"; Gaya Berjalan : "+tabMode.getValueAt(i,237).toString()+"; Nilai Gaya Berjalan : "+tabMode.getValueAt(i,238).toString()+"; Status Mental : "+tabMode.getValueAt(i,239).toString()+"; Nilai Status Mental : "+tabMode.getValueAt(i,240).toString()+"; Total Skor Morse : "+tabMode.getValueAt(i,241).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,242);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Morse : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(tabMode.getValueAt(i,268).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Skrining Gizi\"" +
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
                                        "\"valueString\": \""+("Kategori Pasien : "+tabMode.getValueAt(i,243).toString()+(tabMode.getValueAt(i,243).toString().equals("Geriatri")?"; MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir : "+tabMode.getValueAt(i,251).toString()+"; Nilai Penurunan Asupan : "+tabMode.getValueAt(i,252).toString()+"; Penurunan Berat Badan 3 Bulan Terakhir : "+tabMode.getValueAt(i,253).toString()+"; Nilai Penurunan Berat Badan : "+tabMode.getValueAt(i,254).toString()+"; Mobilitas : "+tabMode.getValueAt(i,255).toString()+"; Nilai Mobilitas : "+tabMode.getValueAt(i,256).toString()+"; Stres Psikologis/Penyakit Akut 3 Bulan Terakhir : "+tabMode.getValueAt(i,257).toString()+"; Nilai Stres Psikologis/Penyakit Akut : "+tabMode.getValueAt(i,258).toString()+"; Gangguan Neuropsikologis : "+tabMode.getValueAt(i,259).toString()+"; Nilai Gangguan Neuropsikologis : "+tabMode.getValueAt(i,260).toString()+"; IMT/Lingkar Betis : "+tabMode.getValueAt(i,261).toString()+"; Nilai IMT/Lingkar Betis : "+tabMode.getValueAt(i,262).toString()+"; Total Skor MNA-SF : "+tabMode.getValueAt(i,263).toString():"; MST Penurunan BB 6 Bulan Terakhir : "+tabMode.getValueAt(i,244).toString()+"; Nilai Penurunan BB : "+tabMode.getValueAt(i,245).toString()+"; MST Asupan Makan Berkurang : "+tabMode.getValueAt(i,246).toString()+"; Nilai Asupan Makan : "+tabMode.getValueAt(i,247).toString()+"; Total Skor MST : "+tabMode.getValueAt(i,248).toString())+"; Diagnosis Khusus : "+tabMode.getValueAt(i,249).toString()+"; Keterangan Diagnosis Khusus : "+tabMode.getValueAt(i,250).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,264).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,265).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,266).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,267).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,268);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(tabMode.getValueAt(i,292).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Skrining Nyeri\"" +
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
                                        "\"valueString\": \""+("Keluhan Nyeri : "+tabMode.getValueAt(i,269).toString()+"; Alat Ukur : "+tabMode.getValueAt(i,270).toString()+"; Skala : "+tabMode.getValueAt(i,271).toString()+"; Kategori : "+tabMode.getValueAt(i,272).toString()+(tabMode.getValueAt(i,269).toString().equals("Ya")?"; Lokasi : "+tabMode.getValueAt(i,273).toString()+"; Berpindah : "+tabMode.getValueAt(i,274).toString()+"; Lama : "+tabMode.getValueAt(i,275).toString()+"; Frekuensi Setiap : "+tabMode.getValueAt(i,276).toString()+"; Durasi : "+tabMode.getValueAt(i,277).toString()+"; Rasa Tajam : "+tabMode.getValueAt(i,278).toString()+"; Rasa Tumpul : "+tabMode.getValueAt(i,279).toString()+"; Rasa Seperti Ditarik : "+tabMode.getValueAt(i,280).toString()+"; Rasa Seperti Ditusuk : "+tabMode.getValueAt(i,281).toString()+"; Rasa Seperti Dipukul : "+tabMode.getValueAt(i,282).toString()+"; Rasa Seperti Dibakar : "+tabMode.getValueAt(i,283).toString()+"; Rasa Berdenyut : "+tabMode.getValueAt(i,284).toString()+"; Rasa Seperti Ditikam : "+tabMode.getValueAt(i,285).toString()+"; Rasa Seperti Kram : "+tabMode.getValueAt(i,286).toString()+"; Memperingan/Memperberat Dengan Kompres : "+tabMode.getValueAt(i,287).toString()+"; Aktivitas : "+tabMode.getValueAt(i,288).toString()+"; Minum Obat : "+tabMode.getValueAt(i,289).toString()+"; Berubah Posisi/Tidur : "+tabMode.getValueAt(i,290).toString()+"; Lainnya : "+tabMode.getValueAt(i,291).toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,292);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if((tabMode.getValueAt(i,294).toString().equals("")||tabMode.getValueAt(i,294).toString().equals("-"))&&(!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,293).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,294);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Diagnosis Medis
                    if((tabMode.getValueAt(i,20).toString().equals("")||tabMode.getValueAt(i,20).toString().equals("-"))&&(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))){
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
                                            "\"text\": \""+tabMode.getValueAt(i,19).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,20);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosis Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))&&!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah,penilaian_awal_keperawatan_intensif_dewasa_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_dewasa_masalah inner join master_masalah_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah"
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
                                        simpanID("penilaian_awal_keperawatan_intensif_dewasa_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                                "select penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana,master_rencana_keperawatan_intensif.rencana_keperawatan,penilaian_awal_keperawatan_intensif_dewasa_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_dewasa_rencana inner join master_rencana_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                                "where master_rencana_keperawatan_intensif.kode_masalah=? and penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana"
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
                                                simpanID("penilaian_awal_keperawatan_intensif_dewasa_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                    //Composition Pengkajian Awal Keperawatan Intensif Dewasa
                    if((!(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))||(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")))&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,36).toString().equals("")&&!tabMode.getValueAt(i,42).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,51).toString().equals("")&&!tabMode.getValueAt(i,57).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,73).toString().equals("")&&!tabMode.getValueAt(i,78).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,100).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,130).toString().equals("")&&!tabMode.getValueAt(i,132).toString().equals("")&&!tabMode.getValueAt(i,140).toString().equals("")&&!tabMode.getValueAt(i,147).toString().equals("")&&!tabMode.getValueAt(i,157).toString().equals("")&&!tabMode.getValueAt(i,160).toString().equals("")&&!tabMode.getValueAt(i,168).toString().equals("")&&!tabMode.getValueAt(i,172).toString().equals("")&&!tabMode.getValueAt(i,175).toString().equals("")&&!tabMode.getValueAt(i,178).toString().equals("")&&!tabMode.getValueAt(i,182).toString().equals("")&&!tabMode.getValueAt(i,187).toString().equals("")&&!tabMode.getValueAt(i,190).toString().equals("")&&!tabMode.getValueAt(i,192).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,201).toString().equals("")&&!tabMode.getValueAt(i,221).toString().equals("")&&!tabMode.getValueAt(i,224).toString().equals("")&&!tabMode.getValueAt(i,228).toString().equals("")&&!tabMode.getValueAt(i,242).toString().equals("")&&!tabMode.getValueAt(i,268).toString().equals("")&&!tabMode.getValueAt(i,292).toString().equals("")&&(!(!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))||(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-")))&&tabMode.getValueAt(i,295).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,80).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,80).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,82).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,82).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,84).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,84).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,86).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,86).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,88).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,88).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,90).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,90).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,92).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,92).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,94).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,94).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))&&!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,294).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosis Medis & Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Dewasa\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,18).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,73).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,42).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,51).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,57).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Asesmen Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,100).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,78).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,130).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,132).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,140).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,147).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,157).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,160).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,168).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,172).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,175).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,178).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,182).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,187).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,190).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,192).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi & Komunikasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,201).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,221).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,224).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,228).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,242).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,268).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,292).toString()+"\"}" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,295);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Dewasa : "+e);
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

                    //Cara Masuk dan Kondisi Tiba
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Cara Masuk dan Kondisi Tiba\"" +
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
                                        "\"valueString\": \""+("Cara Masuk : "+tabMode.getValueAt(i,9).toString()+"; Keterangan Cara Masuk : "+tabMode.getValueAt(i,10).toString()+"; Kondisi Saat Tiba : "+tabMode.getValueAt(i,11).toString()+"; Keterangan Kondisi Tiba : "+tabMode.getValueAt(i,12).toString()+"; Kasus Trauma : "+tabMode.getValueAt(i,13).toString()+"; Keterangan Kasus Trauma : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,15).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk dan Kondisi Tiba : "+e);
                        }
                    }

                    //Informasi
                    if(!tabMode.getValueAt(i,18).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,18).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Informasi\"" +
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
                                        "\"valueString\": \""+("Anamnesis : "+tabMode.getValueAt(i,16).toString()+"; Keterangan : "+tabMode.getValueAt(i,17).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,18).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
                    if(!tabMode.getValueAt(i,30).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,30).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Penyakit Dahulu\"" +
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
                                        "\"valueString\": \""+("Diabetes Melitus : "+tabMode.getValueAt(i,21).toString()+"; Hepatitis : "+tabMode.getValueAt(i,22).toString()+"; Stroke : "+tabMode.getValueAt(i,23).toString()+"; Ginjal : "+tabMode.getValueAt(i,24).toString()+"; Hipertensi : "+tabMode.getValueAt(i,25).toString()+"; TBC : "+tabMode.getValueAt(i,26).toString()+"; Jantung : "+tabMode.getValueAt(i,27).toString()+"; Keganasan : "+tabMode.getValueAt(i,28).toString()+"; Lainnya : "+tabMode.getValueAt(i,29).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,30).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Dirawat dan Operasi
                    if(!tabMode.getValueAt(i,36).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,36).toString()+"\"," +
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
                                                    "\"code\": \"11329-0\"," +
                                                    "\"display\": \"History general Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Dirawat dan Operasi\"" +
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
                                        "\"valueString\": \""+("Pernah Dirawat : "+tabMode.getValueAt(i,31).toString()+"; Kapan : "+tabMode.getValueAt(i,32).toString()+"; Dimana : "+tabMode.getValueAt(i,33).toString()+"; Sakit Apa : "+tabMode.getValueAt(i,34).toString()+"; Riwayat Operasi : "+tabMode.getValueAt(i,35).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Dirawat dan Operasi : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Pengobatan\"" +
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
                                        "\"valueString\": \""+("Obat Saat Ini : "+tabMode.getValueAt(i,37).toString()+"; Jamu/Herbal : "+tabMode.getValueAt(i,38).toString()+"; Akupunktur : "+tabMode.getValueAt(i,39).toString()+"; Pijat/Massage : "+tabMode.getValueAt(i,40).toString()+"; Terapi Komplementer Lainnya : "+tabMode.getValueAt(i,41).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,42).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Alergi\"" +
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
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Kebiasaan
                    if(!tabMode.getValueAt(i,51).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,51).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kebiasaan\"" +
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
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,45).toString()+"; Batang/Hari : "+tabMode.getValueAt(i,46).toString()+"; Alkohol : "+tabMode.getValueAt(i,47).toString()+"; Gelas/Hari : "+tabMode.getValueAt(i,48).toString()+"; Obat Tidur/Narkoba : "+tabMode.getValueAt(i,49).toString()+"; Olahraga : "+tabMode.getValueAt(i,50).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,51).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(!tabMode.getValueAt(i,57).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,57).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Penyakit Keluarga\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,52).toString()+"; Hipertensi : "+tabMode.getValueAt(i,53).toString()+"; Jantung : "+tabMode.getValueAt(i,54).toString()+"; Diabetes Melitus : "+tabMode.getValueAt(i,55).toString()+"; Lainnya : "+tabMode.getValueAt(i,56).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,57).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Keluhan Utama
                    if(!tabMode.getValueAt(i,59).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,59).toString()+"\"," +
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
                                                    "\"code\": \"10154-3\"," +
                                                    "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Keluhan Utama\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,58).toString().equals("")?"-":tabMode.getValueAt(i,58).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,59).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Kesehatan Sekarang
                    if(!tabMode.getValueAt(i,73).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,73).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Riwayat Kesehatan Sekarang\"" +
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
                                        "\"valueString\": \""+("Lama Keluhan : "+tabMode.getValueAt(i,60).toString()+"; Mulai Timbul Keluhan : "+tabMode.getValueAt(i,61).toString()+"; Sifat Keluhan : "+tabMode.getValueAt(i,62).toString()+"; Nyeri : "+tabMode.getValueAt(i,63).toString()+"; Deformitas : "+tabMode.getValueAt(i,64).toString()+"; Hilang Fungsi : "+tabMode.getValueAt(i,65).toString()+"; Kekakuan Sendi : "+tabMode.getValueAt(i,66).toString()+"; Bengkak/Hematoma : "+tabMode.getValueAt(i,67).toString()+"; Keterbatasan Gerak : "+tabMode.getValueAt(i,68).toString()+"; Faktor Pencetus : "+tabMode.getValueAt(i,69).toString()+"; Keterangan Faktor Pencetus : "+tabMode.getValueAt(i,70).toString()+"; Perjalanan Penyakit : "+tabMode.getValueAt(i,71).toString()+"; Pengobatan Yang Dilakukan : "+tabMode.getValueAt(i,72).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,73).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kesehatan Sekarang : "+e);
                        }
                    }

                    //Kesadaran
                    if(!tabMode.getValueAt(i,78).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,78).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kesadaran\"" +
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
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,74).toString()+"; GCS E : "+tabMode.getValueAt(i,75).toString()+"; GCS M : "+tabMode.getValueAt(i,76).toString()+"; GCS V : "+tabMode.getValueAt(i,77).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,78).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,80).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,79).toString())){
                        arrSplit = tabMode.getValueAt(i,79).toString().split("/");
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
                                        "\"id\": \""+tabMode.getValueAt(i,80).toString()+"\"," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,80).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(!tabMode.getValueAt(i,82).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,81).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,82).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,81).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,82).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Suhu
                    if(!tabMode.getValueAt(i,84).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,83).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,84).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,83).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,84).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,86).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,85).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,86).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,85).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,86).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,88).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,87).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,88).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,87).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,88).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(!tabMode.getValueAt(i,90).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,89).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,90).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,89).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,90).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(!tabMode.getValueAt(i,92).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,91).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,92).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,91).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,92).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(!tabMode.getValueAt(i,94).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,93).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,94).toString()+"\"," +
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
                                                    "\"code\": \"9843-4\"," +
                                                    "\"display\": \"Head Occipital-frontal circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Kepala\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,93).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,94).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Fungsi Sensorik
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Fungsi Sensorik\"" +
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
                                        "\"valueString\": \""+("Penglihatan : "+tabMode.getValueAt(i,95).toString()+"; Penciuman : "+tabMode.getValueAt(i,96).toString()+"; Pendengaran : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,98).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Fungsi Sensorik : "+e);
                        }
                    }

                    //Fungsi Kognitif
                    if(!tabMode.getValueAt(i,100).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,100).toString()+"\"," +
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
                                                    "\"code\": \"75275-8\"," +
                                                    "\"display\": \"Cognitive function [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Fungsi Kognitif\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,99).toString().equals("")?"-":tabMode.getValueAt(i,99).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,100).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Fungsi Kognitif : "+e);
                        }
                    }

                    //Status Fungsional
                    if(!tabMode.getValueAt(i,105).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,105).toString()+"\"," +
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
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Status Fungsional\"" +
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
                                        "\"valueString\": \""+("Aktivitas Sehari-hari : "+tabMode.getValueAt(i,101).toString()+"; Berjalan : "+tabMode.getValueAt(i,102).toString()+"; Personal Hygiene : "+tabMode.getValueAt(i,103).toString()+"; Kebutuhan Tidur : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,105).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Sistem Pernapasan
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
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Pernapasan\"" +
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
                                        "\"valueString\": \""+("Bentuk Dada : "+tabMode.getValueAt(i,106).toString()+"; Suara Napas : "+tabMode.getValueAt(i,107).toString()+"; Obstruksi Jalan Napas : "+tabMode.getValueAt(i,108).toString()+"; Jenis Napas : "+tabMode.getValueAt(i,109).toString()+"; Irama Napas : "+tabMode.getValueAt(i,110).toString()+"; Batuk : "+tabMode.getValueAt(i,111).toString()+"; Sekret : "+tabMode.getValueAt(i,112).toString()+"; Retraksi Dada : "+tabMode.getValueAt(i,113).toString()+"; Keterangan Retraksi Dada : "+tabMode.getValueAt(i,114).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,115).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,116).toString()+"; Keterangan Alat Bantu Napas : "+tabMode.getValueAt(i,117).toString()+"; Penggunaan Ventilator : "+tabMode.getValueAt(i,118).toString()+"; WSD : "+tabMode.getValueAt(i,119).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,120).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
                    if(!tabMode.getValueAt(i,130).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,130).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Kardiovaskuler\"" +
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
                                        "\"valueString\": \""+("Nadi Karotis : "+tabMode.getValueAt(i,121).toString()+"; Nadi Perifer : "+tabMode.getValueAt(i,122).toString()+"; Nyeri Dada : "+tabMode.getValueAt(i,123).toString()+"; Irama Jantung : "+tabMode.getValueAt(i,124).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,125).toString()+"; CRT (Detik) : "+tabMode.getValueAt(i,126).toString()+"; Akral : "+tabMode.getValueAt(i,127).toString()+"; JVP : "+tabMode.getValueAt(i,128).toString()+"; CVP : "+tabMode.getValueAt(i,129).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,130).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Interpretasi EKG
                    if(!tabMode.getValueAt(i,132).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,132).toString()+"\"," +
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
                                                    "\"code\": \"8601-7\"," +
                                                    "\"display\": \"EKG impression\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Interpretasi EKG\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,131).toString().equals("")?"-":tabMode.getValueAt(i,131).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,132).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Interpretasi EKG : "+e);
                        }
                    }

                    //Sistem Persyarafan
                    if(!tabMode.getValueAt(i,140).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,140).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Persyarafan\"" +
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
                                        "\"valueString\": \""+("Refleks Fisiologis : "+tabMode.getValueAt(i,133).toString()+"; Refleks Patologis : "+tabMode.getValueAt(i,134).toString()+"; Keluhan Pusing : "+tabMode.getValueAt(i,135).toString()+"; Pupil : "+tabMode.getValueAt(i,136).toString()+"; Tanda PTIK : "+tabMode.getValueAt(i,137).toString()+"; Curiga Fraktur Cervikal : "+tabMode.getValueAt(i,138).toString()+"; Tekanan Intrakranial : "+tabMode.getValueAt(i,139).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,140).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Perkemihan
                    if(!tabMode.getValueAt(i,147).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,147).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Perkemihan\"" +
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
                                        "\"valueString\": \""+("Kebersihan : "+tabMode.getValueAt(i,141).toString()+"; Keluhan Kencing : "+tabMode.getValueAt(i,142).toString()+"; Produksi Urin : "+tabMode.getValueAt(i,143).toString()+"; Intake Oral (cc/hari) : "+tabMode.getValueAt(i,144).toString()+"; Intake Parenteral (cc/hari) : "+tabMode.getValueAt(i,145).toString()+"; Kateter : "+tabMode.getValueAt(i,146).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,147).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Sistem Pencernaan
                    if(!tabMode.getValueAt(i,157).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,157).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Pencernaan\"" +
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
                                        "\"valueString\": \""+("Mukosa Mulut : "+tabMode.getValueAt(i,148).toString()+"; Tenggorokan : "+tabMode.getValueAt(i,149).toString()+"; Abdomen : "+tabMode.getValueAt(i,150).toString()+"; Nyeri Tekan : "+tabMode.getValueAt(i,151).toString()+"; Luka Operasi : "+tabMode.getValueAt(i,152).toString()+"; Jejas Abdomen : "+tabMode.getValueAt(i,153).toString()+"; Peristaltik : "+tabMode.getValueAt(i,154).toString()+"; BAB : "+tabMode.getValueAt(i,155).toString()+"; Konsistensi BAB : "+tabMode.getValueAt(i,156).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,157).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Diet
                    if(!tabMode.getValueAt(i,160).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,160).toString()+"\"," +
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
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Diet\"" +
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
                                        "\"valueString\": \""+("Diet : "+tabMode.getValueAt(i,158).toString()+"; Porsi Makan : "+tabMode.getValueAt(i,159).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,160).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diet : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Muskuloskeletal\"" +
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
                                        "\"valueString\": \""+("Pergerakan Sendi : "+tabMode.getValueAt(i,161).toString()+"; Kekuatan Otot : "+tabMode.getValueAt(i,162).toString()+"; Kelainan Ekstremitas : "+tabMode.getValueAt(i,163).toString()+"; Kelainan Tulang Belakang : "+tabMode.getValueAt(i,164).toString()+"; Fraktur : "+tabMode.getValueAt(i,165).toString()+"; Traksi/Spalk/Gips : "+tabMode.getValueAt(i,166).toString()+"; Sindrom Kompartemen : "+tabMode.getValueAt(i,167).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,168).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Sistem Integumen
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Integumen\"" +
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
                                        "\"valueString\": \""+("Kulit : "+tabMode.getValueAt(i,169).toString()+"; Dekubitus : "+tabMode.getValueAt(i,170).toString()+"; Luka : "+tabMode.getValueAt(i,171).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,172).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Sistem Endokrin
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
                                                    "\"code\": \"29307-6\"," +
                                                    "\"display\": \"Physical findings of Endocrine system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Sistem Endokrin\"" +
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
                                        "\"valueString\": \""+("Hipoglikemia : "+tabMode.getValueAt(i,173).toString()+"; Hiperglikemia : "+tabMode.getValueAt(i,174).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,175).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Endokrin : "+e);
                        }
                    }

                    //Status Psikologis
                    if(!tabMode.getValueAt(i,178).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,178).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Status Psikologis\"" +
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
                                        "\"valueString\": \""+("Status Psikologis : "+tabMode.getValueAt(i,176).toString()+"; Keterangan : "+tabMode.getValueAt(i,177).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,178).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Hubungan Keluarga dan Tempat Tinggal
                    if(!tabMode.getValueAt(i,182).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,182).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Hubungan Keluarga dan Tempat Tinggal\"" +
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
                                        "\"valueString\": \""+("Hubungan Keluarga : "+tabMode.getValueAt(i,179).toString()+"; Tinggal Dengan : "+tabMode.getValueAt(i,180).toString()+"; Keterangan Tinggal Dengan : "+tabMode.getValueAt(i,181).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,182).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga dan Tempat Tinggal : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(!tabMode.getValueAt(i,187).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,187).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Spiritual dan Nilai Kepercayaan\"" +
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
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,183).toString()+"; Keterangan Kebutuhan Spiritual : "+tabMode.getValueAt(i,184).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,185).toString()+"; Keterangan Nilai Kepercayaan : "+tabMode.getValueAt(i,186).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,187).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
                    if(!tabMode.getValueAt(i,190).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,190).toString()+"\"," +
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
                                                    "\"code\": \"365550006\"," +
                                                    "\"display\": \"Financial circumstances - finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Kendala Biaya\"" +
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
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,188).toString()+"; Keterangan : "+tabMode.getValueAt(i,189).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,190).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(!tabMode.getValueAt(i,192).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,192).toString()+"\"," +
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
                                                    "\"code\": \"26436-6\"," +
                                                    "\"display\": \"Laboratory studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Laboratorium\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,191).toString().equals("")?"-":tabMode.getValueAt(i,191).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,192).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(!tabMode.getValueAt(i,194).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,194).toString()+"\"," +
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
                                                    "\"code\": \"18726-0\"," +
                                                    "\"display\": \"Radiology studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Radiologi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,193).toString().equals("")?"-":tabMode.getValueAt(i,193).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,194).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Komunikasi
                    if(!tabMode.getValueAt(i,201).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,201).toString()+"\"," +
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
                                                    "\"code\": \"106132005\"," +
                                                    "\"display\": \"Speech finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Komunikasi\"" +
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
                                        "\"valueString\": \""+("Bicara : "+tabMode.getValueAt(i,195).toString()+"; Keterangan Bicara : "+tabMode.getValueAt(i,196).toString()+"; Bahasa Aktif/Pasif : "+tabMode.getValueAt(i,197).toString()+"; Perlu Penerjemah : "+tabMode.getValueAt(i,198).toString()+"; Bahasa Penerjemah : "+tabMode.getValueAt(i,199).toString()+"; Bahasa Isyarat : "+tabMode.getValueAt(i,200).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,201).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Komunikasi : "+e);
                        }
                    }

                    //Hambatan dan Cara Belajar
                    if(!tabMode.getValueAt(i,221).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,221).toString()+"\"," +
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
                                                    "\"code\": \"106138009\"," +
                                                    "\"display\": \"Learning finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Hambatan dan Cara Belajar\"" +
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
                                        "\"valueString\": \""+("Hambatan Bahasa : "+tabMode.getValueAt(i,202).toString()+"; Cemas : "+tabMode.getValueAt(i,203).toString()+"; Kognitif : "+tabMode.getValueAt(i,204).toString()+"; Pendengaran : "+tabMode.getValueAt(i,205).toString()+"; Penglihatan : "+tabMode.getValueAt(i,206).toString()+"; Emosi : "+tabMode.getValueAt(i,207).toString()+"; Hilang Memori : "+tabMode.getValueAt(i,208).toString()+"; Motivasi Buruk : "+tabMode.getValueAt(i,209).toString()+"; Kesulitan Bicara : "+tabMode.getValueAt(i,210).toString()+"; Keterbatasan Fisik : "+tabMode.getValueAt(i,211).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,212).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,213).toString()+"; Hambatan Lainnya : "+tabMode.getValueAt(i,214).toString()+"; Cara Belajar Menulis : "+tabMode.getValueAt(i,215).toString()+"; Diskusi : "+tabMode.getValueAt(i,216).toString()+"; Mendengar : "+tabMode.getValueAt(i,217).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,218).toString()+"; Membaca : "+tabMode.getValueAt(i,219).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,220).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,221).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan dan Cara Belajar : "+e);
                        }
                    }

                    //Pendidikan Penanggung Jawab
                    if(!tabMode.getValueAt(i,224).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,224).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Pendidikan Penanggung Jawab\"" +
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
                                        "\"valueString\": \""+("Pendidikan : "+tabMode.getValueAt(i,222).toString()+"; Keterangan : "+tabMode.getValueAt(i,223).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,224).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                        }
                    }

                    //Informasi Yang Diinginkan
                    if(!tabMode.getValueAt(i,228).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,228).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Informasi Yang Diinginkan\"" +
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
                                        "\"valueString\": \""+("Proses Penyakit : "+tabMode.getValueAt(i,225).toString()+"; Terapi/Obat : "+tabMode.getValueAt(i,226).toString()+"; Lainnya : "+tabMode.getValueAt(i,227).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,228).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                        }
                    }

                    //Risiko Jatuh Morse
                    if(!tabMode.getValueAt(i,242).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,242).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Risiko Jatuh Morse\"" +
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
                                        "\"valueString\": \""+("Riwayat Jatuh : "+tabMode.getValueAt(i,229).toString()+"; Nilai Riwayat Jatuh : "+tabMode.getValueAt(i,230).toString()+"; Diagnosis Sekunder : "+tabMode.getValueAt(i,231).toString()+"; Nilai Diagnosis Sekunder : "+tabMode.getValueAt(i,232).toString()+"; Alat Bantu : "+tabMode.getValueAt(i,233).toString()+"; Nilai Alat Bantu : "+tabMode.getValueAt(i,234).toString()+"; Terpasang Infus : "+tabMode.getValueAt(i,235).toString()+"; Nilai Terpasang Infus : "+tabMode.getValueAt(i,236).toString()+"; Gaya Berjalan : "+tabMode.getValueAt(i,237).toString()+"; Nilai Gaya Berjalan : "+tabMode.getValueAt(i,238).toString()+"; Status Mental : "+tabMode.getValueAt(i,239).toString()+"; Nilai Status Mental : "+tabMode.getValueAt(i,240).toString()+"; Total Skor Morse : "+tabMode.getValueAt(i,241).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,242).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Morse : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(!tabMode.getValueAt(i,268).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,268).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Skrining Gizi\"" +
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
                                        "\"valueString\": \""+("Kategori Pasien : "+tabMode.getValueAt(i,243).toString()+(tabMode.getValueAt(i,243).toString().equals("Geriatri")?"; MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir : "+tabMode.getValueAt(i,251).toString()+"; Nilai Penurunan Asupan : "+tabMode.getValueAt(i,252).toString()+"; Penurunan Berat Badan 3 Bulan Terakhir : "+tabMode.getValueAt(i,253).toString()+"; Nilai Penurunan Berat Badan : "+tabMode.getValueAt(i,254).toString()+"; Mobilitas : "+tabMode.getValueAt(i,255).toString()+"; Nilai Mobilitas : "+tabMode.getValueAt(i,256).toString()+"; Stres Psikologis/Penyakit Akut 3 Bulan Terakhir : "+tabMode.getValueAt(i,257).toString()+"; Nilai Stres Psikologis/Penyakit Akut : "+tabMode.getValueAt(i,258).toString()+"; Gangguan Neuropsikologis : "+tabMode.getValueAt(i,259).toString()+"; Nilai Gangguan Neuropsikologis : "+tabMode.getValueAt(i,260).toString()+"; IMT/Lingkar Betis : "+tabMode.getValueAt(i,261).toString()+"; Nilai IMT/Lingkar Betis : "+tabMode.getValueAt(i,262).toString()+"; Total Skor MNA-SF : "+tabMode.getValueAt(i,263).toString():"; MST Penurunan BB 6 Bulan Terakhir : "+tabMode.getValueAt(i,244).toString()+"; Nilai Penurunan BB : "+tabMode.getValueAt(i,245).toString()+"; MST Asupan Makan Berkurang : "+tabMode.getValueAt(i,246).toString()+"; Nilai Asupan Makan : "+tabMode.getValueAt(i,247).toString()+"; Total Skor MST : "+tabMode.getValueAt(i,248).toString())+"; Diagnosis Khusus : "+tabMode.getValueAt(i,249).toString()+"; Keterangan Diagnosis Khusus : "+tabMode.getValueAt(i,250).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,264).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,265).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,266).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,267).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,268).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(!tabMode.getValueAt(i,292).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,292).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Dewasa - Skrining Nyeri\"" +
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
                                        "\"valueString\": \""+("Keluhan Nyeri : "+tabMode.getValueAt(i,269).toString()+"; Alat Ukur : "+tabMode.getValueAt(i,270).toString()+"; Skala : "+tabMode.getValueAt(i,271).toString()+"; Kategori : "+tabMode.getValueAt(i,272).toString()+(tabMode.getValueAt(i,269).toString().equals("Ya")?"; Lokasi : "+tabMode.getValueAt(i,273).toString()+"; Berpindah : "+tabMode.getValueAt(i,274).toString()+"; Lama : "+tabMode.getValueAt(i,275).toString()+"; Frekuensi Setiap : "+tabMode.getValueAt(i,276).toString()+"; Durasi : "+tabMode.getValueAt(i,277).toString()+"; Rasa Tajam : "+tabMode.getValueAt(i,278).toString()+"; Rasa Tumpul : "+tabMode.getValueAt(i,279).toString()+"; Rasa Seperti Ditarik : "+tabMode.getValueAt(i,280).toString()+"; Rasa Seperti Ditusuk : "+tabMode.getValueAt(i,281).toString()+"; Rasa Seperti Dipukul : "+tabMode.getValueAt(i,282).toString()+"; Rasa Seperti Dibakar : "+tabMode.getValueAt(i,283).toString()+"; Rasa Berdenyut : "+tabMode.getValueAt(i,284).toString()+"; Rasa Seperti Ditikam : "+tabMode.getValueAt(i,285).toString()+"; Rasa Seperti Kram : "+tabMode.getValueAt(i,286).toString()+"; Memperingan/Memperberat Dengan Kompres : "+tabMode.getValueAt(i,287).toString()+"; Aktivitas : "+tabMode.getValueAt(i,288).toString()+"; Minum Obat : "+tabMode.getValueAt(i,289).toString()+"; Berubah Posisi/Tidur : "+tabMode.getValueAt(i,290).toString()+"; Lainnya : "+tabMode.getValueAt(i,291).toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,292).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-")&&(!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,294).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,293).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,294).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Diagnosis Medis
                    if(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")&&(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Condition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,20).toString()+"\"," +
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
                                            "\"text\": \""+tabMode.getValueAt(i,19).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            json=kirimUbah("Condition",tabMode.getValueAt(i,20).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosis Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))&&!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah,penilaian_awal_keperawatan_intensif_dewasa_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_dewasa_masalah inner join master_masalah_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah"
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
                                "select penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana,master_rencana_keperawatan_intensif.rencana_keperawatan,penilaian_awal_keperawatan_intensif_dewasa_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_dewasa_rencana inner join master_rencana_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                                "where master_rencana_keperawatan_intensif.kode_masalah=? and penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana"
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

                    //Composition Pengkajian Awal Keperawatan Intensif Dewasa
                    if((!(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))||(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")))&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,36).toString().equals("")&&!tabMode.getValueAt(i,42).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,51).toString().equals("")&&!tabMode.getValueAt(i,57).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,73).toString().equals("")&&!tabMode.getValueAt(i,78).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,100).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,130).toString().equals("")&&!tabMode.getValueAt(i,132).toString().equals("")&&!tabMode.getValueAt(i,140).toString().equals("")&&!tabMode.getValueAt(i,147).toString().equals("")&&!tabMode.getValueAt(i,157).toString().equals("")&&!tabMode.getValueAt(i,160).toString().equals("")&&!tabMode.getValueAt(i,168).toString().equals("")&&!tabMode.getValueAt(i,172).toString().equals("")&&!tabMode.getValueAt(i,175).toString().equals("")&&!tabMode.getValueAt(i,178).toString().equals("")&&!tabMode.getValueAt(i,182).toString().equals("")&&!tabMode.getValueAt(i,187).toString().equals("")&&!tabMode.getValueAt(i,190).toString().equals("")&&!tabMode.getValueAt(i,192).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,201).toString().equals("")&&!tabMode.getValueAt(i,221).toString().equals("")&&!tabMode.getValueAt(i,224).toString().equals("")&&!tabMode.getValueAt(i,228).toString().equals("")&&!tabMode.getValueAt(i,242).toString().equals("")&&!tabMode.getValueAt(i,268).toString().equals("")&&!tabMode.getValueAt(i,292).toString().equals("")&&(!(!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))||(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-")))&&!tabMode.getValueAt(i,295).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,80).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,80).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,82).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,82).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,84).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,84).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,86).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,86).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,88).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,88).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,90).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,90).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,92).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,92).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,94).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,94).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,293).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("-"))&&!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,294).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosis Medis & Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,295).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Dewasa\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,18).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,73).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,42).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,51).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,57).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Asesmen Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,100).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,78).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,130).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,132).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,140).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,147).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,157).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,160).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,168).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,172).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,175).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,178).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,182).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,187).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,190).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,192).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi & Komunikasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,201).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,221).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,224).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,228).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,242).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,268).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,292).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,295).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Dewasa : "+e);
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
