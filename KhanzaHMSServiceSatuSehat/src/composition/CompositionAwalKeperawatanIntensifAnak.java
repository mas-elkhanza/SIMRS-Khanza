package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanIntensifAnak extends Composition {
    public CompositionAwalKeperawatanIntensifAnak() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Cara Masuk","Keterangan Cara Masuk","Kondisi Tiba","Keterangan Kondisi Tiba","Kasus Trauma","Keterangan Kasus Trauma","ID Observation Cara Masuk",
                "Anamnesis","Keterangan Anamnesis","ID Observation Informasi","Diagnosis Medis","ID Condition Diagnosis Medis","Keluhan Utama","ID Observation Keluhan Utama","Lama Keluhan","Riwayat Penyakit Sekarang","ID Observation Rps","Riwayat Asma",
                "Riwayat Kejang Epilepsi","Riwayat Jantung Bawaan","Riwayat TBC","Riwayat Thalasemia","Riwayat Diare","Riwayat DBD","Riwayat Lainnya","ID Observation Riwayat","Pernah Dirawat","Dirawat Kapan","Dirawat Dimana","Dirawat Sakit Apa",
                "ID Observation Riwayat Dirawat","Riwayat Operasi","ID Observation Riwayat Operasi","Riwayat Transfusi","Reaksi Transfusi","ID Observation Riwayat Transfusi","Obat Saat Ini","ID Observation Obat","Alergi","ID Observation Alergi","Riwayat Keluarga Asma",
                "Riwayat Keluarga Hipertensi","Riwayat Keluarga Jantung","Riwayat Keluarga Diabetes","Riwayat Keluarga Thalasemia","Riwayat Keluarga TBC","Riwayat Keluarga Lainnya","ID Observation Riwayat Keluarga","Anak Ke","Jumlah Saudara","ID Observation Urutan Anak",
                "Usia Kehamilan","Minggu Kehamilan","Cara Lahir","Menangis Spontan","Riwayat Kuning","Kelainan Bawaan","ID Observation Riwayat Kelahiran","BB Lahir","ID Observation BB Lahir","PB Lahir","ID Observation PB Lahir","Status Imunisasi","Imunisasi Hepatitis B",
                "Imunisasi BCG","Imunisasi Polio","Imunisasi DPT HB Hib","Imunisasi Campak MR","Imunisasi PCV","Imunisasi Rotavirus","Imunisasi Influenza","Imunisasi Lainnya","ID Observation Imunisasi","Usia Tengkurap","Usia Duduk","Usia Berdiri","Usia Berjalan",
                "Usia Bicara","Usia Gigi Pertama","Gangguan Perkembangan","ID Observation Tumbuh Kembang","ASI Sampai Usia","Susu Formula Mulai","MP-ASI Mulai","ID Observation Riwayat ASI","Kesadaran","GCS E","GCS M","GCS V","ID Observation Kesadaran","TD",
                "ID Observation TD","Nadi","ID Observation Nadi","Suhu","ID Observation Suhu","RR","ID Observation RR","SpO2","ID Observation SpO2","BB","ID Observation BB","TB","ID Observation TB","Lingkar Kepala","ID Observation Lingkar Kepala","LILA","ID Observation LILA",
                "Status Fungsional","ID Observation Status Fungsional","Bentuk Dada","Suara Napas","Obstruksi Jalan Napas","Jenis Napas","Irama Napas","Retraksi Dada","Keterangan Retraksi Dada","Pernapasan Cuping Hidung","Batuk","Sekret","Alat Bantu Napas",
                "Keterangan Alat Bantu Napas","Ukuran Jenis Airway","WSD","ID Observation Pernapasan","Nadi Perifer","Irama Jantung","Bunyi Jantung","CRT","Akral","Sianosis","ID Observation Kardiovaskuler","Akses IV Perifer","Akses CVC","Akses Arteri Line",
                "Akses Intraosseus","Keterangan Akses Vaskuler","ID Observation Akses Vaskuler","Ubun Ubun","Tangis","Kejang","Pupil","Refleks Fisiologis","Refleks Patologis","Rangsang Meningeal","ID Observation Persyarafan","Mukosa Mulut","Abdomen","Peristaltik",
                "Selang Makan","BAB","ID Observation Pencernaan","Produksi Urin","Intake Oral","Intake Parenteral","Alat Bantu Kateter","ID Observation Perkemihan","Diet","ID Observation Diet","Pergerakan","Kekuatan Otot","ID Observation Muskuloskeletal","Turgor Kulit",
                "Warna Kulit","Luka Dekubitus","ID Observation Integumen","Respon Anak","Kecemasan Orang Tua","ID Observation Psikologis","Tinggal Dengan","ID Observation Tinggal Dengan","Kebutuhan Spiritual","Keterangan Kebutuhan Spiritual","Nilai Kepercayaan",
                "Keterangan Nilai Kepercayaan","ID Observation Spiritual","Kendala Biaya","Keterangan Kendala Biaya","ID Observation Biaya","Laboratorium","ID Observation Laboratorium","Radiologi","ID Observation Radiologi","Perlu Penerjemah","Bahasa Penerjemah",
                "ID Observation Penerjemah","Pendidikan Orang Tua","ID Observation Pendidikan","Hambatan Bahasa","Hambatan Cemas","Hambatan Kognitif","Hambatan Pendengaran","Hambatan Penglihatan","Hambatan Emosi","Hambatan Buta Huruf","Hambatan Budaya Spiritual Agama",
                "Hambatan Lainnya","ID Observation Hambatan Belajar","Belajar Menulis","Belajar Diskusi","Belajar Mendengar","Belajar Demonstrasi","Belajar Membaca","Belajar Audio Visual","ID Observation Cara Belajar","Info Proses Penyakit","Info Terapi Obat",
                "Info Perawatan Di Rumah","Info Lainnya","ID Observation Edukasi","Humpty Dumpty Skala1","Humpty Dumpty Nilai1","Humpty Dumpty Skala2","Humpty Dumpty Nilai2","Humpty Dumpty Skala3","Humpty Dumpty Nilai3","Humpty Dumpty Skala4","Humpty Dumpty Nilai4",
                "Humpty Dumpty Skala5","Humpty Dumpty Nilai5","Humpty Dumpty Skala6","Humpty Dumpty Nilai6","Humpty Dumpty Skala7","Humpty Dumpty Nilai7","Humpty Dumpty Total","ID Observation Risiko Jatuh","STRONGkids Skala1","STRONGkids Nilai1","STRONGkids Skala2",
                "STRONGkids Nilai2","STRONGkids Skala3","STRONGkids Nilai3","STRONGkids Skala4","STRONGkids Nilai4","STRONGkids Total","Berisiko Diare Kronik","Berisiko Penyakit Jantung Bawaan","Berisiko HIV","Berisiko Kanker","Berisiko Hati Kronik","Berisiko Ginjal Kronik",
                "Berisiko TB Paru","Berisiko Kelainan Anatomi Mulut","Berisiko Trauma","Berisiko Kelainan Metabolik","Berisiko Retardasi Mental","Berisiko Keterlambatan Perkembangan","Berisiko Operasi Mayor","Berisiko Stoma","Berisiko Luka Bakar","Berisiko Lainnya",
                "Diberitahukan Ke Gizi","Jam Diberitahukan Ke Gizi","Dibaca Ahli Gizi","Jam Dibaca Ahli Gizi","ID Observation Skrining Gizi","Keluhan Nyeri","Alat Ukur Nyeri","Skala Nyeri","Kategori Nyeri","Lokasi Nyeri","Lama Nyeri","Peringan Nyeri Kompres",
                "Peringan Nyeri Digendong","Peringan Nyeri Minum Obat","Peringan Nyeri Berubah Posisi","Peringan Nyeri Lainnya","ID Observation Nyeri","Rencana","ID Careplan Rencana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_intensif_anak.tanggal,"+
               "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,"+
               "penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.id_observation_cara_masuk,"+
               "penilaian_awal_keperawatan_intensif_anak.informasi,penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.id_observation_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,"+
               "penilaian_awal_keperawatan_intensif_anak.id_condition_diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,penilaian_awal_keperawatan_intensif_anak.id_observation_keluhan_utama,"+
               "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.id_observation_rps,penilaian_awal_keperawatan_intensif_anak.rpd_asma,"+
               "penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,"+
               "penilaian_awal_keperawatan_intensif_anak.rpd_diare,penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.id_observation_rpd,"+
               "penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_riwayat_dirawat,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.id_observation_riwayat_operasi,"+
               "penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.id_observation_riwayat_transfusi,"+
               "penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.id_observation_obat,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.id_observation_alergi,"+
               "penilaian_awal_keperawatan_intensif_anak.rpk_asma,penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,"+
               "penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.id_observation_rpk,"+
               "penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,penilaian_awal_keperawatan_intensif_anak.id_observation_urutan_anak,penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,"+
               "penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,"+
               "penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,penilaian_awal_keperawatan_intensif_anak.id_observation_riwayat_kelahiran,penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.id_observation_bb_lahir,"+
               "penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.id_observation_pb_lahir,penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,"+
               "penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,"+
               "penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_imunisasi,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,penilaian_awal_keperawatan_intensif_anak.usia_berdiri,"+
               "penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_tumbuh_kembang,penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_riwayat_asi,penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,"+
               "penilaian_awal_keperawatan_intensif_anak.gcs_v,penilaian_awal_keperawatan_intensif_anak.id_observation_kesadaran,penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.id_observation_td,"+
               "penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.id_observation_nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.id_observation_suhu,"+
               "penilaian_awal_keperawatan_intensif_anak.rr,penilaian_awal_keperawatan_intensif_anak.id_observation_rr,penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.id_observation_spo2,"+
               "penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.id_observation_bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.id_observation_tb,"+
               "penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,penilaian_awal_keperawatan_intensif_anak.id_observation_lingkar_kepala,penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.id_observation_lila,"+
               "penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.id_observation_status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
               "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
               "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
               "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_pernapasan,penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,"+
               "penilaian_awal_keperawatan_intensif_anak.crt,penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.id_observation_kardiovaskuler,"+
               "penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,"+
               "penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.id_observation_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,penilaian_awal_keperawatan_intensif_anak.tangis,"+
               "penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,penilaian_awal_keperawatan_intensif_anak.refleks_patologis,"+
               "penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.id_observation_persyarafan,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
               "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.id_observation_pencernaan,"+
               "penilaian_awal_keperawatan_intensif_anak.produksi_urin,penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_perkemihan,penilaian_awal_keperawatan_intensif_anak.diet,penilaian_awal_keperawatan_intensif_anak.id_observation_diet,penilaian_awal_keperawatan_intensif_anak.pergerakan,"+
               "penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.id_observation_muskuloskeletal,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
               "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.id_observation_integumen,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_psikologis,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,penilaian_awal_keperawatan_intensif_anak.id_observation_tinggal_dengan,penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,"+
               "penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_spiritual,penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.id_observation_biaya,"+
               "penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.id_observation_laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,penilaian_awal_keperawatan_intensif_anak.id_observation_radiologi,"+
               "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.id_observation_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_pendidikan,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,"+
               "penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,"+
               "penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,penilaian_awal_keperawatan_intensif_anak.id_observation_hambatan_belajar,"+
               "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
               "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.id_observation_cara_belajar,"+
               "penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_edukasi,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
               "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
               "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
               "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
               "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.id_observation_risiko_jatuh,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,"+
               "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,"+
               "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,"+
               "penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,"+
               "penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,"+
               "penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
               "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,"+
               "penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,"+
               "penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.id_observation_skrining_gizi,"+
               "penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,"+
               "penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,"+
               "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,"+
               "penilaian_awal_keperawatan_intensif_anak.id_observation_nyeri,penilaian_awal_keperawatan_intensif_anak.rencana,penilaian_awal_keperawatan_intensif_anak.id_careplan_rencana,penilaian_awal_keperawatan_intensif_anak.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat inner join pegawai on penilaian_awal_keperawatan_intensif_anak.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_intensif_anak.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_intensif_anak.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("cara_masuk"),rs.getString("keterangan_cara_masuk"),
                        rs.getString("kondisi_tiba"),rs.getString("keterangan_kondisi_tiba"),rs.getString("kasus_trauma"),rs.getString("keterangan_kasus_trauma"),rs.getString("id_observation_cara_masuk"),rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("id_observation_informasi"),
                        rs.getString("diagnosis_medis"),rs.getString("id_condition_diagnosis_medis"),rs.getString("keluhan_utama"),rs.getString("id_observation_keluhan_utama"),rs.getString("lama_keluhan"),rs.getString("riwayat_penyakit_sekarang"),rs.getString("id_observation_rps"),rs.getString("rpd_asma"),
                        rs.getString("rpd_kejang_epilepsi"),rs.getString("rpd_jantung_bawaan"),rs.getString("rpd_tbc"),rs.getString("rpd_thalasemia"),rs.getString("rpd_diare"),rs.getString("rpd_dbd"),rs.getString("rpd_lainnya"),rs.getString("id_observation_rpd"),rs.getString("pernah_dirawat"),
                        rs.getString("dirawat_kapan"),rs.getString("dirawat_dimana"),rs.getString("dirawat_sakit_apa"),rs.getString("id_observation_riwayat_dirawat"),rs.getString("riwayat_operasi"),rs.getString("id_observation_riwayat_operasi"),rs.getString("riwayat_transfusi"),
                        rs.getString("reaksi_transfusi"),rs.getString("id_observation_riwayat_transfusi"),rs.getString("obat_saat_ini"),rs.getString("id_observation_obat"),rs.getString("alergi"),rs.getString("id_observation_alergi"),rs.getString("rpk_asma"),rs.getString("rpk_hipertensi"),
                        rs.getString("rpk_jantung"),rs.getString("rpk_diabetes"),rs.getString("rpk_thalasemia"),rs.getString("rpk_tbc"),rs.getString("rpk_lainnya"),rs.getString("id_observation_rpk"),rs.getString("anak_ke"),rs.getString("jumlah_saudara"),rs.getString("id_observation_urutan_anak"),
                        rs.getString("usia_kehamilan"),rs.getString("minggu_kehamilan"),rs.getString("cara_lahir"),rs.getString("menangis_spontan"),rs.getString("riwayat_kuning"),rs.getString("kelainan_bawaan"),rs.getString("id_observation_riwayat_kelahiran"),rs.getString("bb_lahir"),
                        rs.getString("id_observation_bb_lahir"),rs.getString("pb_lahir"),rs.getString("id_observation_pb_lahir"),rs.getString("status_imunisasi"),rs.getString("imunisasi_hepatitis_b"),rs.getString("imunisasi_bcg"),rs.getString("imunisasi_polio"),rs.getString("imunisasi_dpt_hb_hib"),
                        rs.getString("imunisasi_campak_mr"),rs.getString("imunisasi_pcv"),rs.getString("imunisasi_rotavirus"),rs.getString("imunisasi_influenza"),rs.getString("imunisasi_lainnya"),rs.getString("id_observation_imunisasi"),rs.getString("usia_tengkurap"),rs.getString("usia_duduk"),
                        rs.getString("usia_berdiri"),rs.getString("usia_berjalan"),rs.getString("usia_bicara"),rs.getString("usia_gigi_pertama"),rs.getString("gangguan_perkembangan"),rs.getString("id_observation_tumbuh_kembang"),rs.getString("asi_sampai_usia"),rs.getString("susu_formula_mulai"),
                        rs.getString("mpasi_mulai"),rs.getString("id_observation_riwayat_asi"),rs.getString("kesadaran"),rs.getString("gcs_e"),rs.getString("gcs_m"),rs.getString("gcs_v"),rs.getString("id_observation_kesadaran"),rs.getString("td"),rs.getString("id_observation_td"),
                        rs.getString("nadi"),rs.getString("id_observation_nadi"),rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("rr"),rs.getString("id_observation_rr"),rs.getString("spo2"),rs.getString("id_observation_spo2"),rs.getString("bb"),rs.getString("id_observation_bb"),
                        rs.getString("tb"),rs.getString("id_observation_tb"),rs.getString("lingkar_kepala"),rs.getString("id_observation_lingkar_kepala"),rs.getString("lila"),rs.getString("id_observation_lila"),rs.getString("status_fungsional"),rs.getString("id_observation_status_fungsional"),
                        rs.getString("bentuk_dada"),rs.getString("suara_napas"),rs.getString("obstruksi_jalan_napas"),rs.getString("jenis_napas"),rs.getString("irama_napas"),rs.getString("retraksi_dada"),rs.getString("keterangan_retraksi_dada"),rs.getString("pernapasan_cuping_hidung"),
                        rs.getString("batuk"),rs.getString("sekret"),rs.getString("alat_bantu_napas"),rs.getString("keterangan_alat_bantu_napas"),rs.getString("ukuran_jenis_airway"),rs.getString("wsd"),rs.getString("id_observation_pernapasan"),rs.getString("nadi_perifer"),rs.getString("irama_jantung"),
                        rs.getString("bunyi_jantung"),rs.getString("crt"),rs.getString("akral"),rs.getString("sianosis"),rs.getString("id_observation_kardiovaskuler"),rs.getString("akses_iv_perifer"),rs.getString("akses_cvc"),rs.getString("akses_arteri_line"),rs.getString("akses_intraosseus"),
                        rs.getString("keterangan_akses_vaskuler"),rs.getString("id_observation_akses_vaskuler"),rs.getString("ubun_ubun"),rs.getString("tangis"),rs.getString("kejang"),rs.getString("pupil"),rs.getString("refleks_fisiologis"),rs.getString("refleks_patologis"),rs.getString("rangsang_meningeal"),
                        rs.getString("id_observation_persyarafan"),rs.getString("mukosa_mulut"),rs.getString("abdomen"),rs.getString("peristaltik"),rs.getString("selang_makan"),rs.getString("bab"),rs.getString("id_observation_pencernaan"),rs.getString("produksi_urin"),rs.getString("intake_oral"),
                        rs.getString("intake_parenteral"),rs.getString("alat_bantu_kateter"),rs.getString("id_observation_perkemihan"),rs.getString("diet"),rs.getString("id_observation_diet"),rs.getString("pergerakan"),rs.getString("kekuatan_otot"),rs.getString("id_observation_muskuloskeletal"),
                        rs.getString("turgor_kulit"),rs.getString("warna_kulit"),rs.getString("luka_dekubitus"),rs.getString("id_observation_integumen"),rs.getString("respon_anak"),rs.getString("kecemasan_orang_tua"),rs.getString("id_observation_psikologis"),rs.getString("tinggal_dengan"),
                        rs.getString("id_observation_tinggal_dengan"),rs.getString("kebutuhan_spiritual"),rs.getString("keterangan_kebutuhan_spiritual"),rs.getString("nilai_kepercayaan"),rs.getString("keterangan_nilai_kepercayaan"),rs.getString("id_observation_spiritual"),rs.getString("kendala_biaya"),
                        rs.getString("keterangan_kendala_biaya"),rs.getString("id_observation_biaya"),rs.getString("laboratorium"),rs.getString("id_observation_laboratorium"),rs.getString("radiologi"),rs.getString("id_observation_radiologi"),rs.getString("perlu_penerjemah"),rs.getString("bahasa_penerjemah"),
                        rs.getString("id_observation_penerjemah"),rs.getString("pendidikan_orang_tua"),rs.getString("id_observation_pendidikan"),rs.getString("hambatan_bahasa"),rs.getString("hambatan_cemas"),rs.getString("hambatan_kognitif"),rs.getString("hambatan_pendengaran"),
                        rs.getString("hambatan_penglihatan"),rs.getString("hambatan_emosi"),rs.getString("hambatan_buta_huruf"),rs.getString("hambatan_budaya_spiritual_agama"),rs.getString("hambatan_lainnya"),rs.getString("id_observation_hambatan_belajar"),rs.getString("belajar_menulis"),
                        rs.getString("belajar_diskusi"),rs.getString("belajar_mendengar"),rs.getString("belajar_demonstrasi"),rs.getString("belajar_membaca"),rs.getString("belajar_audio_visual"),rs.getString("id_observation_cara_belajar"),rs.getString("info_proses_penyakit"),
                        rs.getString("info_terapi_obat"),rs.getString("info_perawatan_di_rumah"),rs.getString("info_lainnya"),rs.getString("id_observation_edukasi"),rs.getString("humpty_dumpty_skala1"),rs.getString("humpty_dumpty_nilai1"),rs.getString("humpty_dumpty_skala2"),
                        rs.getString("humpty_dumpty_nilai2"),rs.getString("humpty_dumpty_skala3"),rs.getString("humpty_dumpty_nilai3"),rs.getString("humpty_dumpty_skala4"),rs.getString("humpty_dumpty_nilai4"),rs.getString("humpty_dumpty_skala5"),rs.getString("humpty_dumpty_nilai5"),
                        rs.getString("humpty_dumpty_skala6"),rs.getString("humpty_dumpty_nilai6"),rs.getString("humpty_dumpty_skala7"),rs.getString("humpty_dumpty_nilai7"),rs.getString("humpty_dumpty_total"),rs.getString("id_observation_risiko_jatuh"),rs.getString("strongkids_skala1"),
                        rs.getString("strongkids_nilai1"),rs.getString("strongkids_skala2"),rs.getString("strongkids_nilai2"),rs.getString("strongkids_skala3"),rs.getString("strongkids_nilai3"),rs.getString("strongkids_skala4"),rs.getString("strongkids_nilai4"),rs.getString("strongkids_total"),
                        rs.getString("berisiko_diare_kronik"),rs.getString("berisiko_penyakit_jantung_bawaan"),rs.getString("berisiko_hiv"),rs.getString("berisiko_kanker"),rs.getString("berisiko_hati_kronik"),rs.getString("berisiko_ginjal_kronik"),rs.getString("berisiko_tb_paru"),
                        rs.getString("berisiko_kelainan_anatomi_mulut"),rs.getString("berisiko_trauma"),rs.getString("berisiko_kelainan_metabolik"),rs.getString("berisiko_retardasi_mental"),rs.getString("berisiko_keterlambatan_perkembangan"),rs.getString("berisiko_operasi_mayor"),rs.getString("berisiko_stoma"),
                        rs.getString("berisiko_luka_bakar"),rs.getString("berisiko_lainnya"),rs.getString("diberitahukan_ke_gizi"),rs.getString("jam_diberitahukan_ke_gizi"),rs.getString("dibaca_ahli_gizi"),rs.getString("jam_dibaca_ahli_gizi"),rs.getString("id_observation_skrining_gizi"),
                        rs.getString("keluhan_nyeri"),rs.getString("alat_ukur_nyeri"),rs.getString("skala_nyeri"),rs.getString("kategori_nyeri"),rs.getString("lokasi_nyeri"),rs.getString("lama_nyeri"),rs.getString("peringan_nyeri_kompres"),rs.getString("peringan_nyeri_digendong"),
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Intensif Anak : "+e);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Cara Masuk dan Kondisi Tiba\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Informasi\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,18);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Keluhan Utama
                    if(tabMode.getValueAt(i,22).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Keluhan Utama\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,21).toString().equals("")?"-":tabMode.getValueAt(i,21).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,22);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Penyakit Sekarang
                    if(tabMode.getValueAt(i,25).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Sekarang\"" +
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
                                        "\"valueString\": \""+("Lama Keluhan : "+tabMode.getValueAt(i,23).toString()+"; Riwayat Penyakit Sekarang : "+tabMode.getValueAt(i,24).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_rps=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,25);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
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
                                                    "\"code\": \"11348-0\"," +
                                                    "\"display\": \"History of Past illness note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Dahulu\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,26).toString()+"; Kejang/Epilepsi : "+tabMode.getValueAt(i,27).toString()+"; Jantung Bawaan : "+tabMode.getValueAt(i,28).toString()+"; TBC : "+tabMode.getValueAt(i,29).toString()+"; Thalasemia : "+tabMode.getValueAt(i,30).toString()+"; Diare : "+tabMode.getValueAt(i,31).toString()+"; DBD : "+tabMode.getValueAt(i,32).toString()+"; Lainnya : "+tabMode.getValueAt(i,33).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,34);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Dirawat
                    if(tabMode.getValueAt(i,39).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Dirawat\"" +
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
                                        "\"valueString\": \""+("Pernah Dirawat : "+tabMode.getValueAt(i,35).toString()+"; Kapan : "+tabMode.getValueAt(i,36).toString()+"; Dimana : "+tabMode.getValueAt(i,37).toString()+"; Sakit Apa : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_riwayat_dirawat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,39);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Dirawat : "+e);
                        }
                    }

                    //Riwayat Operasi
                    if(tabMode.getValueAt(i,41).toString().equals("")){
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
                                                    "\"code\": \"10167-5\"," +
                                                    "\"display\": \"History of Surgical procedures Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Operasi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,40).toString().equals("")?"-":tabMode.getValueAt(i,40).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_riwayat_operasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,41);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Operasi : "+e);
                        }
                    }

                    //Riwayat Transfusi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"161664006\"," +
                                                    "\"display\": \"History of blood transfusion\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Transfusi\"" +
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
                                        "\"valueString\": \""+("Riwayat Transfusi : "+tabMode.getValueAt(i,42).toString()+"; Reaksi : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_riwayat_transfusi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Transfusi : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Pengobatan\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_obat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,46);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Alergi\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,48);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(tabMode.getValueAt(i,56).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Keluarga\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,49).toString()+"; Hipertensi : "+tabMode.getValueAt(i,50).toString()+"; Jantung : "+tabMode.getValueAt(i,51).toString()+"; Diabetes Melitus : "+tabMode.getValueAt(i,52).toString()+"; Thalasemia : "+tabMode.getValueAt(i,53).toString()+"; TBC : "+tabMode.getValueAt(i,54).toString()+"; Lainnya : "+tabMode.getValueAt(i,55).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,56);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Urutan Anak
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
                                                    "\"code\": \"73771-8\"," +
                                                    "\"display\": \"Birth order\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Urutan Anak\"" +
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
                                        "\"valueString\": \""+("Anak Ke : "+tabMode.getValueAt(i,57).toString()+"; Dari Bersaudara : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_urutan_anak=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,59);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Urutan Anak : "+e);
                        }
                    }

                    //Riwayat Kehamilan dan Kelahiran
                    if(tabMode.getValueAt(i,66).toString().equals("")){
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Kehamilan dan Kelahiran\"" +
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
                                        "\"valueString\": \""+("Usia Kehamilan : "+tabMode.getValueAt(i,60).toString()+"; Minggu Kehamilan : "+tabMode.getValueAt(i,61).toString()+"; Cara Lahir : "+tabMode.getValueAt(i,62).toString()+"; Menangis Spontan : "+tabMode.getValueAt(i,63).toString()+"; Riwayat Kuning : "+tabMode.getValueAt(i,64).toString()+"; Kelainan Bawaan : "+tabMode.getValueAt(i,65).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_riwayat_kelahiran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,66);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan dan Kelahiran : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(tabMode.getValueAt(i,68).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,67).toString()).equals("")){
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
                                                    "\"code\": \"8339-4\"," +
                                                    "\"display\": \"Birth weight Measured\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,67).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_bb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,68);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan Lahir
                    if(tabMode.getValueAt(i,70).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,69).toString()).equals("")){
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
                                                    "\"code\": \"89269-5\"," +
                                                    "\"display\": \"Body height Measured --at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Panjang Badan Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,69).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_pb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,70);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                        }
                    }

                    //Riwayat Imunisasi
                    if(tabMode.getValueAt(i,81).toString().equals("")){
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
                                                    "\"code\": \"11369-6\"," +
                                                    "\"display\": \"History of Immunization note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Imunisasi\"" +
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
                                        "\"valueString\": \""+("Status Imunisasi : "+tabMode.getValueAt(i,71).toString()+"; Hepatitis B : "+tabMode.getValueAt(i,72).toString()+"; BCG : "+tabMode.getValueAt(i,73).toString()+"; Polio : "+tabMode.getValueAt(i,74).toString()+"; DPT-HB-Hib : "+tabMode.getValueAt(i,75).toString()+"; Campak/MR : "+tabMode.getValueAt(i,76).toString()+"; PCV : "+tabMode.getValueAt(i,77).toString()+"; Rotavirus : "+tabMode.getValueAt(i,78).toString()+"; Influenza : "+tabMode.getValueAt(i,79).toString()+"; Lainnya : "+tabMode.getValueAt(i,80).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_imunisasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,81);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                        }
                    }

                    //Riwayat Tumbuh Kembang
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Tumbuh Kembang\"" +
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
                                        "\"valueString\": \""+("Usia Tengkurap : "+tabMode.getValueAt(i,82).toString()+"; Usia Duduk : "+tabMode.getValueAt(i,83).toString()+"; Usia Berdiri : "+tabMode.getValueAt(i,84).toString()+"; Usia Berjalan : "+tabMode.getValueAt(i,85).toString()+"; Usia Bicara : "+tabMode.getValueAt(i,86).toString()+"; Usia Gigi Pertama : "+tabMode.getValueAt(i,87).toString()+"; Gangguan Perkembangan : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_tumbuh_kembang=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,89);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Tumbuh Kembang : "+e);
                        }
                    }

                    //Riwayat Pemberian ASI dan Makan
                    if(tabMode.getValueAt(i,93).toString().equals("")){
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
                                                    "\"code\": \"63895-7\"," +
                                                    "\"display\": \"Breastfeeding status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Pemberian ASI dan Makan\"" +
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
                                        "\"valueString\": \""+("ASI Sampai Usia : "+tabMode.getValueAt(i,90).toString()+"; Susu Formula Mulai : "+tabMode.getValueAt(i,91).toString()+"; MP-ASI Mulai : "+tabMode.getValueAt(i,92).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_riwayat_asi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,93);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pemberian ASI dan Makan : "+e);
                        }
                    }

                    //Kesadaran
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
                                                    "\"code\": \"10210-3\"," +
                                                    "\"display\": \"Physical findings of General status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kesadaran\"" +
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
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,94).toString()+"; GCS E : "+tabMode.getValueAt(i,95).toString()+"; GCS M : "+tabMode.getValueAt(i,96).toString()+"; GCS V : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_kesadaran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,98);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,100).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,99).toString())){
                        arrSplit = tabMode.getValueAt(i,99).toString().split("/");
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,100);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(tabMode.getValueAt(i,102).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,102);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Suhu
                    if(tabMode.getValueAt(i,104).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,104);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,106).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,105).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,105).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,106);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,108).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,107).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,107).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,108);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(tabMode.getValueAt(i,110).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,109).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,109).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,110);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi/Panjang Badan
                    if(tabMode.getValueAt(i,112).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()).equals("")){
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
                                            "\"text\": \"Tinggi/Panjang Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,112);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi/Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(tabMode.getValueAt(i,114).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_lingkar_kepala=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,114);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Lengan Atas
                    if(tabMode.getValueAt(i,116).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()).equals("")){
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"284473002\"," +
                                                    "\"display\": \"Mid upper arm circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Lengan Atas\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_lila=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,116);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Lengan Atas : "+e);
                        }
                    }

                    //Status Fungsional
                    if(tabMode.getValueAt(i,118).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Status Fungsional\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,117).toString().equals("")?"-":tabMode.getValueAt(i,117).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_status_fungsional=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,118);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Sistem Pernapasan
                    if(tabMode.getValueAt(i,133).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Pernapasan\"" +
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
                                        "\"valueString\": \""+("Bentuk Dada : "+tabMode.getValueAt(i,119).toString()+"; Suara Napas : "+tabMode.getValueAt(i,120).toString()+"; Obstruksi Jalan Napas : "+tabMode.getValueAt(i,121).toString()+"; Jenis Napas : "+tabMode.getValueAt(i,122).toString()+"; Irama Napas : "+tabMode.getValueAt(i,123).toString()+"; Retraksi Dada : "+tabMode.getValueAt(i,124).toString()+"; Keterangan Retraksi Dada : "+tabMode.getValueAt(i,125).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,126).toString()+"; Batuk : "+tabMode.getValueAt(i,127).toString()+"; Sekret : "+tabMode.getValueAt(i,128).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,129).toString()+"; Setting Alat Bantu Napas : "+tabMode.getValueAt(i,130).toString()+"; Ukuran/Jenis Airway : "+tabMode.getValueAt(i,131).toString()+"; WSD : "+tabMode.getValueAt(i,132).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,133);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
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
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Kardiovaskuler\"" +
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
                                        "\"valueString\": \""+("Nadi Perifer : "+tabMode.getValueAt(i,134).toString()+"; Irama Jantung : "+tabMode.getValueAt(i,135).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,136).toString()+"; CRT (Detik) : "+tabMode.getValueAt(i,137).toString()+"; Akral : "+tabMode.getValueAt(i,138).toString()+"; Sianosis : "+tabMode.getValueAt(i,139).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,140);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Akses Vaskuler
                    if(tabMode.getValueAt(i,146).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Akses Vaskuler\"" +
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
                                        "\"valueString\": \""+("IV Perifer : "+tabMode.getValueAt(i,141).toString()+"; CVC : "+tabMode.getValueAt(i,142).toString()+"; Arteri Line : "+tabMode.getValueAt(i,143).toString()+"; Intraosseus : "+tabMode.getValueAt(i,144).toString()+"; Lokasi/Tanggal : "+tabMode.getValueAt(i,145).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_akses_vaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,146);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Akses Vaskuler : "+e);
                        }
                    }

                    //Sistem Persyarafan
                    if(tabMode.getValueAt(i,154).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Persyarafan\"" +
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
                                        "\"valueString\": \""+("Ubun-ubun : "+tabMode.getValueAt(i,147).toString()+"; Tangis : "+tabMode.getValueAt(i,148).toString()+"; Kejang : "+tabMode.getValueAt(i,149).toString()+"; Pupil : "+tabMode.getValueAt(i,150).toString()+"; Refleks Fisiologis : "+tabMode.getValueAt(i,151).toString()+"; Refleks Patologis : "+tabMode.getValueAt(i,152).toString()+"; Tanda Rangsang Meningeal : "+tabMode.getValueAt(i,153).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_persyarafan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,154);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Pencernaan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Pencernaan\"" +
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
                                        "\"valueString\": \""+("Mukosa Mulut : "+tabMode.getValueAt(i,155).toString()+"; Abdomen : "+tabMode.getValueAt(i,156).toString()+"; Peristaltik : "+tabMode.getValueAt(i,157).toString()+"; Selang Makan : "+tabMode.getValueAt(i,158).toString()+"; BAB : "+tabMode.getValueAt(i,159).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_pencernaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,160);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Sistem Perkemihan
                    if(tabMode.getValueAt(i,165).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Perkemihan\"" +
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
                                        "\"valueString\": \""+("Produksi Urin : "+tabMode.getValueAt(i,161).toString()+"; Intake Oral (cc/hari) : "+tabMode.getValueAt(i,162).toString()+"; Intake Parenteral (cc/hari) : "+tabMode.getValueAt(i,163).toString()+"; Kateter : "+tabMode.getValueAt(i,164).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_perkemihan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,165);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Diet
                    if(tabMode.getValueAt(i,167).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Diet\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,166).toString().equals("")?"-":tabMode.getValueAt(i,166).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_diet=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,167);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diet : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Muskuloskeletal\"" +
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
                                        "\"valueString\": \""+("Pergerakan : "+tabMode.getValueAt(i,168).toString()+"; Kekuatan Otot : "+tabMode.getValueAt(i,169).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,170);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Sistem Integumen
                    if(tabMode.getValueAt(i,174).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Integumen\"" +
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
                                        "\"valueString\": \""+("Turgor Kulit : "+tabMode.getValueAt(i,171).toString()+"; Warna Kulit : "+tabMode.getValueAt(i,172).toString()+"; Luka/Dekubitus : "+tabMode.getValueAt(i,173).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,174);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Status Psikologis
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Status Psikologis\"" +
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
                                        "\"valueString\": \""+("Respon Anak Saat Dirawat : "+tabMode.getValueAt(i,175).toString()+"; Kecemasan Orang Tua : "+tabMode.getValueAt(i,176).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,177);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Tinggal Dengan
                    if(tabMode.getValueAt(i,179).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Tinggal Dengan\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,178).toString().equals("")?"-":tabMode.getValueAt(i,178).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_tinggal_dengan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,179);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Dengan : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(tabMode.getValueAt(i,184).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Spiritual dan Nilai Kepercayaan\"" +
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
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,180).toString()+"; Keterangan Kebutuhan Spiritual : "+tabMode.getValueAt(i,181).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,182).toString()+"; Keterangan Nilai Kepercayaan : "+tabMode.getValueAt(i,183).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_spiritual=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,184);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"365550006\"," +
                                                    "\"display\": \"Financial circumstances - finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kendala Biaya\"" +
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
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,185).toString()+"; Keterangan : "+tabMode.getValueAt(i,186).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_biaya=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,187);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(tabMode.getValueAt(i,189).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Laboratorium\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,188).toString().equals("")?"-":tabMode.getValueAt(i,188).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_laboratorium=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,189);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(tabMode.getValueAt(i,191).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Radiologi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,190).toString().equals("")?"-":tabMode.getValueAt(i,190).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_radiologi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,191);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Kebutuhan Penerjemah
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
                                                    "\"code\": \"54588-9\"," +
                                                    "\"display\": \"Interpreter needed\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kebutuhan Penerjemah\"" +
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
                                        "\"valueString\": \""+("Perlu Penerjemah : "+tabMode.getValueAt(i,192).toString()+"; Bahasa Penerjemah : "+tabMode.getValueAt(i,193).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_penerjemah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,194);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
                    if(tabMode.getValueAt(i,196).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Pendidikan Orang Tua\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,195).toString().equals("")?"-":tabMode.getValueAt(i,195).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_pendidikan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,196);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Hambatan Edukasi
                    if(tabMode.getValueAt(i,206).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Hambatan Edukasi\"" +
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
                                        "\"valueString\": \""+("Bahasa : "+tabMode.getValueAt(i,197).toString()+"; Cemas : "+tabMode.getValueAt(i,198).toString()+"; Kognitif : "+tabMode.getValueAt(i,199).toString()+"; Pendengaran : "+tabMode.getValueAt(i,200).toString()+"; Penglihatan : "+tabMode.getValueAt(i,201).toString()+"; Emosi : "+tabMode.getValueAt(i,202).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,203).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,204).toString()+"; Lainnya : "+tabMode.getValueAt(i,205).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,206);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Edukasi : "+e);
                        }
                    }

                    //Cara Belajar Yang Disukai
                    if(tabMode.getValueAt(i,213).toString().equals("")){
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
                                                    "\"code\": \"49213006\"," +
                                                    "\"display\": \"Learning ability\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Cara Belajar Yang Disukai\"" +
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
                                        "\"valueString\": \""+("Menulis : "+tabMode.getValueAt(i,207).toString()+"; Diskusi : "+tabMode.getValueAt(i,208).toString()+"; Mendengar : "+tabMode.getValueAt(i,209).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,210).toString()+"; Membaca : "+tabMode.getValueAt(i,211).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,212).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_cara_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,213);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                        }
                    }

                    //Informasi Yang Diinginkan
                    if(tabMode.getValueAt(i,218).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Informasi Yang Diinginkan\"" +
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
                                        "\"valueString\": \""+("Proses Penyakit : "+tabMode.getValueAt(i,214).toString()+"; Terapi/Obat : "+tabMode.getValueAt(i,215).toString()+"; Perawatan Di Rumah : "+tabMode.getValueAt(i,216).toString()+"; Lainnya : "+tabMode.getValueAt(i,217).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,218);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                        }
                    }

                    //Risiko Jatuh Humpty Dumpty
                    if(tabMode.getValueAt(i,234).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Risiko Jatuh Humpty Dumpty\"" +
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
                                        "\"valueString\": \""+("Umur : "+tabMode.getValueAt(i,219).toString()+"; Nilai Umur : "+tabMode.getValueAt(i,220).toString()+"; Jenis Kelamin : "+tabMode.getValueAt(i,221).toString()+"; Nilai Jenis Kelamin : "+tabMode.getValueAt(i,222).toString()+"; Diagnosa : "+tabMode.getValueAt(i,223).toString()+"; Nilai Diagnosa : "+tabMode.getValueAt(i,224).toString()+"; Gangguan Kognitif : "+tabMode.getValueAt(i,225).toString()+"; Nilai Gangguan Kognitif : "+tabMode.getValueAt(i,226).toString()+"; Faktor Lingkungan : "+tabMode.getValueAt(i,227).toString()+"; Nilai Faktor Lingkungan : "+tabMode.getValueAt(i,228).toString()+"; Respon Pembedahan/Sedasi/Anestesi : "+tabMode.getValueAt(i,229).toString()+"; Nilai Respon Pembedahan/Sedasi/Anestesi : "+tabMode.getValueAt(i,230).toString()+"; Penggunaan Obat-obatan : "+tabMode.getValueAt(i,231).toString()+"; Nilai Penggunaan Obat-obatan : "+tabMode.getValueAt(i,232).toString()+"; Total Skor Humpty Dumpty : "+tabMode.getValueAt(i,233).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,234);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                        }
                    }

                    //Skrining Gizi STRONGkids
                    if(tabMode.getValueAt(i,264).toString().equals("")){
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
                                                    "\"code\": \"1287354000\"," +
                                                    "\"display\": \"Screening Tool for Risk on Nutritional Status and Growth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Skrining Gizi STRONGkids\"" +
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
                                        "\"valueString\": \""+("Status Gizi Kurang/Buruk Secara Klinis : "+tabMode.getValueAt(i,235).toString()+"; Nilai Status Gizi Kurang/Buruk Secara Klinis : "+tabMode.getValueAt(i,236).toString()+"; Penurunan BB/BB Tidak Naik : "+tabMode.getValueAt(i,237).toString()+"; Nilai Penurunan BB/BB Tidak Naik : "+tabMode.getValueAt(i,238).toString()+"; Diare/Muntah/Asupan Berkurang : "+tabMode.getValueAt(i,239).toString()+"; Nilai Diare/Muntah/Asupan Berkurang : "+tabMode.getValueAt(i,240).toString()+"; Penyakit Berisiko Malnutrisi : "+tabMode.getValueAt(i,241).toString()+"; Nilai Penyakit Berisiko Malnutrisi : "+tabMode.getValueAt(i,242).toString()+"; Total Skor STRONGkids : "+tabMode.getValueAt(i,243).toString()+"; Diare Kronik : "+tabMode.getValueAt(i,244).toString()+"; Penyakit Jantung Bawaan : "+tabMode.getValueAt(i,245).toString()+"; HIV : "+tabMode.getValueAt(i,246).toString()+"; Kanker : "+tabMode.getValueAt(i,247).toString()+"; Penyakit Hati Kronik : "+tabMode.getValueAt(i,248).toString()+"; Penyakit Ginjal Kronik : "+tabMode.getValueAt(i,249).toString()+"; TB Paru : "+tabMode.getValueAt(i,250).toString()+"; Kelainan Anatomi Mulut : "+tabMode.getValueAt(i,251).toString()+"; Trauma : "+tabMode.getValueAt(i,252).toString()+"; Kelainan Metabolik Bawaan : "+tabMode.getValueAt(i,253).toString()+"; Retardasi Mental : "+tabMode.getValueAt(i,254).toString()+"; Keterlambatan Perkembangan : "+tabMode.getValueAt(i,255).toString()+"; Rencana/Pasca Operasi Mayor : "+tabMode.getValueAt(i,256).toString()+"; Terpasang Stoma : "+tabMode.getValueAt(i,257).toString()+"; Luka Bakar : "+tabMode.getValueAt(i,258).toString()+"; Lainnya : "+tabMode.getValueAt(i,259).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,260).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,261).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,262).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,263).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,264);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi STRONGkids : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(tabMode.getValueAt(i,276).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Skrining Nyeri\"" +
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
                                        "\"valueString\": \""+("Keluhan Nyeri : "+tabMode.getValueAt(i,265).toString()+"; Alat Ukur : "+tabMode.getValueAt(i,266).toString()+"; Skala : "+tabMode.getValueAt(i,267).toString()+"; Kategori : "+tabMode.getValueAt(i,268).toString()+(tabMode.getValueAt(i,265).toString().equals("Ya")?"; Lokasi : "+tabMode.getValueAt(i,269).toString()+"; Lama : "+tabMode.getValueAt(i,270).toString()+"; Memperingan/Memperberat Dengan Kompres : "+tabMode.getValueAt(i,271).toString()+"; Digendong/Dipeluk : "+tabMode.getValueAt(i,272).toString()+"; Minum Obat : "+tabMode.getValueAt(i,273).toString()+"; Berubah Posisi : "+tabMode.getValueAt(i,274).toString()+"; Lainnya : "+tabMode.getValueAt(i,275).toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,276);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if((tabMode.getValueAt(i,278).toString().equals("")||tabMode.getValueAt(i,278).toString().equals("-"))&&(!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,277).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,278);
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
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
                        "select master_masalah_keperawatan_intensif_anak.kode_masalah,master_masalah_keperawatan_intensif_anak.nama_masalah,penilaian_awal_keperawatan_intensif_anak_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_anak_masalah inner join master_masalah_keperawatan_intensif_anak on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah"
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
                                        simpanID("penilaian_awal_keperawatan_intensif_anak_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                                "select penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana,master_rencana_keperawatan_intensif_anak.rencana_keperawatan,penilaian_awal_keperawatan_intensif_anak_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_anak_rencana inner join master_rencana_keperawatan_intensif_anak on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                                "where master_rencana_keperawatan_intensif_anak.kode_masalah=? and penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana"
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
                                                simpanID("penilaian_awal_keperawatan_intensif_anak_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                    //Composition Pengkajian Awal Keperawatan Intensif Anak
                    if((!(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))||(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")))&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")&&!tabMode.getValueAt(i,34).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,46).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,56).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,66).toString().equals("")&&!tabMode.getValueAt(i,81).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,93).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,118).toString().equals("")&&!tabMode.getValueAt(i,133).toString().equals("")&&!tabMode.getValueAt(i,140).toString().equals("")&&!tabMode.getValueAt(i,146).toString().equals("")&&!tabMode.getValueAt(i,154).toString().equals("")&&!tabMode.getValueAt(i,160).toString().equals("")&&!tabMode.getValueAt(i,165).toString().equals("")&&!tabMode.getValueAt(i,167).toString().equals("")&&!tabMode.getValueAt(i,170).toString().equals("")&&!tabMode.getValueAt(i,174).toString().equals("")&&!tabMode.getValueAt(i,177).toString().equals("")&&!tabMode.getValueAt(i,179).toString().equals("")&&!tabMode.getValueAt(i,184).toString().equals("")&&!tabMode.getValueAt(i,187).toString().equals("")&&!tabMode.getValueAt(i,189).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,196).toString().equals("")&&!tabMode.getValueAt(i,206).toString().equals("")&&!tabMode.getValueAt(i,213).toString().equals("")&&!tabMode.getValueAt(i,218).toString().equals("")&&!tabMode.getValueAt(i,234).toString().equals("")&&!tabMode.getValueAt(i,264).toString().equals("")&&!tabMode.getValueAt(i,276).toString().equals("")&&(!(!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))||(!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("-")))&&tabMode.getValueAt(i,279).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,68).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,68).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,70).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,70).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,100).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,100).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,102).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,102).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,104).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,104).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,106).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,106).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,108).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,108).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,110).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,110).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,112).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,112).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,114).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,114).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,116).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,116).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))&&!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,278).toString()).append("\"},");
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Anak\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,18).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,34).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,46).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,56).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kelahiran & Tumbuh Kembang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,66).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,81).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,93).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Status Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,118).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,133).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,140).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,146).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,154).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,160).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,165).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,167).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,170).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,174).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,177).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,179).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,184).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,187).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,189).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,196).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,206).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,213).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,218).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,234).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,264).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,276).toString()+"\"}" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,279);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Anak : "+e);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Cara Masuk dan Kondisi Tiba\"" +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Informasi\"" +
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

                    //Keluhan Utama
                    if(!tabMode.getValueAt(i,22).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,22).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Keluhan Utama\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,21).toString().equals("")?"-":tabMode.getValueAt(i,21).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,22).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Penyakit Sekarang
                    if(!tabMode.getValueAt(i,25).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,25).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Sekarang\"" +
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
                                        "\"valueString\": \""+("Lama Keluhan : "+tabMode.getValueAt(i,23).toString()+"; Riwayat Penyakit Sekarang : "+tabMode.getValueAt(i,24).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,25).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                        }
                    }

                    //Riwayat Penyakit Dahulu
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
                                                    "\"code\": \"11348-0\"," +
                                                    "\"display\": \"History of Past illness note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Dahulu\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,26).toString()+"; Kejang/Epilepsi : "+tabMode.getValueAt(i,27).toString()+"; Jantung Bawaan : "+tabMode.getValueAt(i,28).toString()+"; TBC : "+tabMode.getValueAt(i,29).toString()+"; Thalasemia : "+tabMode.getValueAt(i,30).toString()+"; Diare : "+tabMode.getValueAt(i,31).toString()+"; DBD : "+tabMode.getValueAt(i,32).toString()+"; Lainnya : "+tabMode.getValueAt(i,33).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,34).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                        }
                    }

                    //Riwayat Dirawat
                    if(!tabMode.getValueAt(i,39).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,39).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Dirawat\"" +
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
                                        "\"valueString\": \""+("Pernah Dirawat : "+tabMode.getValueAt(i,35).toString()+"; Kapan : "+tabMode.getValueAt(i,36).toString()+"; Dimana : "+tabMode.getValueAt(i,37).toString()+"; Sakit Apa : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,39).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Dirawat : "+e);
                        }
                    }

                    //Riwayat Operasi
                    if(!tabMode.getValueAt(i,41).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,41).toString()+"\"," +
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
                                                    "\"code\": \"10167-5\"," +
                                                    "\"display\": \"History of Surgical procedures Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Operasi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,40).toString().equals("")?"-":tabMode.getValueAt(i,40).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,41).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Operasi : "+e);
                        }
                    }

                    //Riwayat Transfusi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"161664006\"," +
                                                    "\"display\": \"History of blood transfusion\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Transfusi\"" +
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
                                        "\"valueString\": \""+("Riwayat Transfusi : "+tabMode.getValueAt(i,42).toString()+"; Reaksi : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,44).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Transfusi : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Pengobatan\"" +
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
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Alergi\"" +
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
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(!tabMode.getValueAt(i,56).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Penyakit Keluarga\"" +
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
                                        "\"valueString\": \""+("Asma : "+tabMode.getValueAt(i,49).toString()+"; Hipertensi : "+tabMode.getValueAt(i,50).toString()+"; Jantung : "+tabMode.getValueAt(i,51).toString()+"; Diabetes Melitus : "+tabMode.getValueAt(i,52).toString()+"; Thalasemia : "+tabMode.getValueAt(i,53).toString()+"; TBC : "+tabMode.getValueAt(i,54).toString()+"; Lainnya : "+tabMode.getValueAt(i,55).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,56).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Urutan Anak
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
                                                    "\"code\": \"73771-8\"," +
                                                    "\"display\": \"Birth order\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Urutan Anak\"" +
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
                                        "\"valueString\": \""+("Anak Ke : "+tabMode.getValueAt(i,57).toString()+"; Dari Bersaudara : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,59).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Urutan Anak : "+e);
                        }
                    }

                    //Riwayat Kehamilan dan Kelahiran
                    if(!tabMode.getValueAt(i,66).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,66).toString()+"\"," +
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Kehamilan dan Kelahiran\"" +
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
                                        "\"valueString\": \""+("Usia Kehamilan : "+tabMode.getValueAt(i,60).toString()+"; Minggu Kehamilan : "+tabMode.getValueAt(i,61).toString()+"; Cara Lahir : "+tabMode.getValueAt(i,62).toString()+"; Menangis Spontan : "+tabMode.getValueAt(i,63).toString()+"; Riwayat Kuning : "+tabMode.getValueAt(i,64).toString()+"; Kelainan Bawaan : "+tabMode.getValueAt(i,65).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,66).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan dan Kelahiran : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(!tabMode.getValueAt(i,68).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,67).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,68).toString()+"\"," +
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
                                                    "\"code\": \"8339-4\"," +
                                                    "\"display\": \"Birth weight Measured\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,67).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,68).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan Lahir
                    if(!tabMode.getValueAt(i,70).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,69).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,70).toString()+"\"," +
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
                                                    "\"code\": \"89269-5\"," +
                                                    "\"display\": \"Body height Measured --at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Panjang Badan Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,69).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,70).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                        }
                    }

                    //Riwayat Imunisasi
                    if(!tabMode.getValueAt(i,81).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,81).toString()+"\"," +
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
                                                    "\"code\": \"11369-6\"," +
                                                    "\"display\": \"History of Immunization note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Imunisasi\"" +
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
                                        "\"valueString\": \""+("Status Imunisasi : "+tabMode.getValueAt(i,71).toString()+"; Hepatitis B : "+tabMode.getValueAt(i,72).toString()+"; BCG : "+tabMode.getValueAt(i,73).toString()+"; Polio : "+tabMode.getValueAt(i,74).toString()+"; DPT-HB-Hib : "+tabMode.getValueAt(i,75).toString()+"; Campak/MR : "+tabMode.getValueAt(i,76).toString()+"; PCV : "+tabMode.getValueAt(i,77).toString()+"; Rotavirus : "+tabMode.getValueAt(i,78).toString()+"; Influenza : "+tabMode.getValueAt(i,79).toString()+"; Lainnya : "+tabMode.getValueAt(i,80).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,81).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                        }
                    }

                    //Riwayat Tumbuh Kembang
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Tumbuh Kembang\"" +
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
                                        "\"valueString\": \""+("Usia Tengkurap : "+tabMode.getValueAt(i,82).toString()+"; Usia Duduk : "+tabMode.getValueAt(i,83).toString()+"; Usia Berdiri : "+tabMode.getValueAt(i,84).toString()+"; Usia Berjalan : "+tabMode.getValueAt(i,85).toString()+"; Usia Bicara : "+tabMode.getValueAt(i,86).toString()+"; Usia Gigi Pertama : "+tabMode.getValueAt(i,87).toString()+"; Gangguan Perkembangan : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,89).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Tumbuh Kembang : "+e);
                        }
                    }

                    //Riwayat Pemberian ASI dan Makan
                    if(!tabMode.getValueAt(i,93).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,93).toString()+"\"," +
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
                                                    "\"code\": \"63895-7\"," +
                                                    "\"display\": \"Breastfeeding status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Riwayat Pemberian ASI dan Makan\"" +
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
                                        "\"valueString\": \""+("ASI Sampai Usia : "+tabMode.getValueAt(i,90).toString()+"; Susu Formula Mulai : "+tabMode.getValueAt(i,91).toString()+"; MP-ASI Mulai : "+tabMode.getValueAt(i,92).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,93).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pemberian ASI dan Makan : "+e);
                        }
                    }

                    //Kesadaran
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
                                                    "\"code\": \"10210-3\"," +
                                                    "\"display\": \"Physical findings of General status Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kesadaran\"" +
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
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,94).toString()+"; GCS E : "+tabMode.getValueAt(i,95).toString()+"; GCS M : "+tabMode.getValueAt(i,96).toString()+"; GCS V : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,98).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,100).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,99).toString())){
                        arrSplit = tabMode.getValueAt(i,99).toString().split("/");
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
                                        "\"id\": \""+tabMode.getValueAt(i,100).toString()+"\"," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,100).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(!tabMode.getValueAt(i,102).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,102).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,102).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Suhu
                    if(!tabMode.getValueAt(i,104).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,104).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,104).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,106).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,105).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,106).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,105).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,106).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,108).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,107).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,108).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,107).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,108).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(!tabMode.getValueAt(i,110).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,109).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,110).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,109).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,110).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi/Panjang Badan
                    if(!tabMode.getValueAt(i,112).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,112).toString()+"\"," +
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
                                            "\"text\": \"Tinggi/Panjang Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,112).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi/Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(!tabMode.getValueAt(i,114).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,114).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,114).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Lengan Atas
                    if(!tabMode.getValueAt(i,116).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,116).toString()+"\"," +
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"284473002\"," +
                                                    "\"display\": \"Mid upper arm circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Lengan Atas\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,116).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Lengan Atas : "+e);
                        }
                    }

                    //Status Fungsional
                    if(!tabMode.getValueAt(i,118).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,118).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Status Fungsional\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,117).toString().equals("")?"-":tabMode.getValueAt(i,117).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,118).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Sistem Pernapasan
                    if(!tabMode.getValueAt(i,133).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,133).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Pernapasan\"" +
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
                                        "\"valueString\": \""+("Bentuk Dada : "+tabMode.getValueAt(i,119).toString()+"; Suara Napas : "+tabMode.getValueAt(i,120).toString()+"; Obstruksi Jalan Napas : "+tabMode.getValueAt(i,121).toString()+"; Jenis Napas : "+tabMode.getValueAt(i,122).toString()+"; Irama Napas : "+tabMode.getValueAt(i,123).toString()+"; Retraksi Dada : "+tabMode.getValueAt(i,124).toString()+"; Keterangan Retraksi Dada : "+tabMode.getValueAt(i,125).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,126).toString()+"; Batuk : "+tabMode.getValueAt(i,127).toString()+"; Sekret : "+tabMode.getValueAt(i,128).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,129).toString()+"; Setting Alat Bantu Napas : "+tabMode.getValueAt(i,130).toString()+"; Ukuran/Jenis Airway : "+tabMode.getValueAt(i,131).toString()+"; WSD : "+tabMode.getValueAt(i,132).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,133).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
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
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Kardiovaskuler\"" +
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
                                        "\"valueString\": \""+("Nadi Perifer : "+tabMode.getValueAt(i,134).toString()+"; Irama Jantung : "+tabMode.getValueAt(i,135).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,136).toString()+"; CRT (Detik) : "+tabMode.getValueAt(i,137).toString()+"; Akral : "+tabMode.getValueAt(i,138).toString()+"; Sianosis : "+tabMode.getValueAt(i,139).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,140).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Akses Vaskuler
                    if(!tabMode.getValueAt(i,146).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,146).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Akses Vaskuler\"" +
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
                                        "\"valueString\": \""+("IV Perifer : "+tabMode.getValueAt(i,141).toString()+"; CVC : "+tabMode.getValueAt(i,142).toString()+"; Arteri Line : "+tabMode.getValueAt(i,143).toString()+"; Intraosseus : "+tabMode.getValueAt(i,144).toString()+"; Lokasi/Tanggal : "+tabMode.getValueAt(i,145).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,146).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Akses Vaskuler : "+e);
                        }
                    }

                    //Sistem Persyarafan
                    if(!tabMode.getValueAt(i,154).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,154).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Persyarafan\"" +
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
                                        "\"valueString\": \""+("Ubun-ubun : "+tabMode.getValueAt(i,147).toString()+"; Tangis : "+tabMode.getValueAt(i,148).toString()+"; Kejang : "+tabMode.getValueAt(i,149).toString()+"; Pupil : "+tabMode.getValueAt(i,150).toString()+"; Refleks Fisiologis : "+tabMode.getValueAt(i,151).toString()+"; Refleks Patologis : "+tabMode.getValueAt(i,152).toString()+"; Tanda Rangsang Meningeal : "+tabMode.getValueAt(i,153).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,154).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Pencernaan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Pencernaan\"" +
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
                                        "\"valueString\": \""+("Mukosa Mulut : "+tabMode.getValueAt(i,155).toString()+"; Abdomen : "+tabMode.getValueAt(i,156).toString()+"; Peristaltik : "+tabMode.getValueAt(i,157).toString()+"; Selang Makan : "+tabMode.getValueAt(i,158).toString()+"; BAB : "+tabMode.getValueAt(i,159).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,160).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Sistem Perkemihan
                    if(!tabMode.getValueAt(i,165).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,165).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Perkemihan\"" +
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
                                        "\"valueString\": \""+("Produksi Urin : "+tabMode.getValueAt(i,161).toString()+"; Intake Oral (cc/hari) : "+tabMode.getValueAt(i,162).toString()+"; Intake Parenteral (cc/hari) : "+tabMode.getValueAt(i,163).toString()+"; Kateter : "+tabMode.getValueAt(i,164).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,165).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Diet
                    if(!tabMode.getValueAt(i,167).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,167).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Diet\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,166).toString().equals("")?"-":tabMode.getValueAt(i,166).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,167).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diet : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Muskuloskeletal\"" +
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
                                        "\"valueString\": \""+("Pergerakan : "+tabMode.getValueAt(i,168).toString()+"; Kekuatan Otot : "+tabMode.getValueAt(i,169).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,170).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Sistem Integumen
                    if(!tabMode.getValueAt(i,174).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,174).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Sistem Integumen\"" +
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
                                        "\"valueString\": \""+("Turgor Kulit : "+tabMode.getValueAt(i,171).toString()+"; Warna Kulit : "+tabMode.getValueAt(i,172).toString()+"; Luka/Dekubitus : "+tabMode.getValueAt(i,173).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,174).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Status Psikologis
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Status Psikologis\"" +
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
                                        "\"valueString\": \""+("Respon Anak Saat Dirawat : "+tabMode.getValueAt(i,175).toString()+"; Kecemasan Orang Tua : "+tabMode.getValueAt(i,176).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,177).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Tinggal Dengan
                    if(!tabMode.getValueAt(i,179).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,179).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Tinggal Dengan\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,178).toString().equals("")?"-":tabMode.getValueAt(i,178).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,179).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Dengan : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(!tabMode.getValueAt(i,184).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,184).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Spiritual dan Nilai Kepercayaan\"" +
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
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,180).toString()+"; Keterangan Kebutuhan Spiritual : "+tabMode.getValueAt(i,181).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,182).toString()+"; Keterangan Nilai Kepercayaan : "+tabMode.getValueAt(i,183).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,184).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"365550006\"," +
                                                    "\"display\": \"Financial circumstances - finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kendala Biaya\"" +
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
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,185).toString()+"; Keterangan : "+tabMode.getValueAt(i,186).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,187).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(!tabMode.getValueAt(i,189).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,189).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Laboratorium\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,188).toString().equals("")?"-":tabMode.getValueAt(i,188).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,189).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(!tabMode.getValueAt(i,191).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,191).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Radiologi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,190).toString().equals("")?"-":tabMode.getValueAt(i,190).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,191).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Kebutuhan Penerjemah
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
                                                    "\"code\": \"54588-9\"," +
                                                    "\"display\": \"Interpreter needed\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Kebutuhan Penerjemah\"" +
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
                                        "\"valueString\": \""+("Perlu Penerjemah : "+tabMode.getValueAt(i,192).toString()+"; Bahasa Penerjemah : "+tabMode.getValueAt(i,193).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,194).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
                    if(!tabMode.getValueAt(i,196).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,196).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Pendidikan Orang Tua\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,195).toString().equals("")?"-":tabMode.getValueAt(i,195).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,196).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Hambatan Edukasi
                    if(!tabMode.getValueAt(i,206).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,206).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Hambatan Edukasi\"" +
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
                                        "\"valueString\": \""+("Bahasa : "+tabMode.getValueAt(i,197).toString()+"; Cemas : "+tabMode.getValueAt(i,198).toString()+"; Kognitif : "+tabMode.getValueAt(i,199).toString()+"; Pendengaran : "+tabMode.getValueAt(i,200).toString()+"; Penglihatan : "+tabMode.getValueAt(i,201).toString()+"; Emosi : "+tabMode.getValueAt(i,202).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,203).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,204).toString()+"; Lainnya : "+tabMode.getValueAt(i,205).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,206).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Edukasi : "+e);
                        }
                    }

                    //Cara Belajar Yang Disukai
                    if(!tabMode.getValueAt(i,213).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,213).toString()+"\"," +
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
                                                    "\"code\": \"49213006\"," +
                                                    "\"display\": \"Learning ability\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Cara Belajar Yang Disukai\"" +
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
                                        "\"valueString\": \""+("Menulis : "+tabMode.getValueAt(i,207).toString()+"; Diskusi : "+tabMode.getValueAt(i,208).toString()+"; Mendengar : "+tabMode.getValueAt(i,209).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,210).toString()+"; Membaca : "+tabMode.getValueAt(i,211).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,212).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,213).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                        }
                    }

                    //Informasi Yang Diinginkan
                    if(!tabMode.getValueAt(i,218).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,218).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Informasi Yang Diinginkan\"" +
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
                                        "\"valueString\": \""+("Proses Penyakit : "+tabMode.getValueAt(i,214).toString()+"; Terapi/Obat : "+tabMode.getValueAt(i,215).toString()+"; Perawatan Di Rumah : "+tabMode.getValueAt(i,216).toString()+"; Lainnya : "+tabMode.getValueAt(i,217).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,218).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                        }
                    }

                    //Risiko Jatuh Humpty Dumpty
                    if(!tabMode.getValueAt(i,234).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,234).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Risiko Jatuh Humpty Dumpty\"" +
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
                                        "\"valueString\": \""+("Umur : "+tabMode.getValueAt(i,219).toString()+"; Nilai Umur : "+tabMode.getValueAt(i,220).toString()+"; Jenis Kelamin : "+tabMode.getValueAt(i,221).toString()+"; Nilai Jenis Kelamin : "+tabMode.getValueAt(i,222).toString()+"; Diagnosa : "+tabMode.getValueAt(i,223).toString()+"; Nilai Diagnosa : "+tabMode.getValueAt(i,224).toString()+"; Gangguan Kognitif : "+tabMode.getValueAt(i,225).toString()+"; Nilai Gangguan Kognitif : "+tabMode.getValueAt(i,226).toString()+"; Faktor Lingkungan : "+tabMode.getValueAt(i,227).toString()+"; Nilai Faktor Lingkungan : "+tabMode.getValueAt(i,228).toString()+"; Respon Pembedahan/Sedasi/Anestesi : "+tabMode.getValueAt(i,229).toString()+"; Nilai Respon Pembedahan/Sedasi/Anestesi : "+tabMode.getValueAt(i,230).toString()+"; Penggunaan Obat-obatan : "+tabMode.getValueAt(i,231).toString()+"; Nilai Penggunaan Obat-obatan : "+tabMode.getValueAt(i,232).toString()+"; Total Skor Humpty Dumpty : "+tabMode.getValueAt(i,233).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,234).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                        }
                    }

                    //Skrining Gizi STRONGkids
                    if(!tabMode.getValueAt(i,264).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,264).toString()+"\"," +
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
                                                    "\"code\": \"1287354000\"," +
                                                    "\"display\": \"Screening Tool for Risk on Nutritional Status and Growth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Skrining Gizi STRONGkids\"" +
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
                                        "\"valueString\": \""+("Status Gizi Kurang/Buruk Secara Klinis : "+tabMode.getValueAt(i,235).toString()+"; Nilai Status Gizi Kurang/Buruk Secara Klinis : "+tabMode.getValueAt(i,236).toString()+"; Penurunan BB/BB Tidak Naik : "+tabMode.getValueAt(i,237).toString()+"; Nilai Penurunan BB/BB Tidak Naik : "+tabMode.getValueAt(i,238).toString()+"; Diare/Muntah/Asupan Berkurang : "+tabMode.getValueAt(i,239).toString()+"; Nilai Diare/Muntah/Asupan Berkurang : "+tabMode.getValueAt(i,240).toString()+"; Penyakit Berisiko Malnutrisi : "+tabMode.getValueAt(i,241).toString()+"; Nilai Penyakit Berisiko Malnutrisi : "+tabMode.getValueAt(i,242).toString()+"; Total Skor STRONGkids : "+tabMode.getValueAt(i,243).toString()+"; Diare Kronik : "+tabMode.getValueAt(i,244).toString()+"; Penyakit Jantung Bawaan : "+tabMode.getValueAt(i,245).toString()+"; HIV : "+tabMode.getValueAt(i,246).toString()+"; Kanker : "+tabMode.getValueAt(i,247).toString()+"; Penyakit Hati Kronik : "+tabMode.getValueAt(i,248).toString()+"; Penyakit Ginjal Kronik : "+tabMode.getValueAt(i,249).toString()+"; TB Paru : "+tabMode.getValueAt(i,250).toString()+"; Kelainan Anatomi Mulut : "+tabMode.getValueAt(i,251).toString()+"; Trauma : "+tabMode.getValueAt(i,252).toString()+"; Kelainan Metabolik Bawaan : "+tabMode.getValueAt(i,253).toString()+"; Retardasi Mental : "+tabMode.getValueAt(i,254).toString()+"; Keterlambatan Perkembangan : "+tabMode.getValueAt(i,255).toString()+"; Rencana/Pasca Operasi Mayor : "+tabMode.getValueAt(i,256).toString()+"; Terpasang Stoma : "+tabMode.getValueAt(i,257).toString()+"; Luka Bakar : "+tabMode.getValueAt(i,258).toString()+"; Lainnya : "+tabMode.getValueAt(i,259).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,260).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,261).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,262).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,263).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,264).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi STRONGkids : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(!tabMode.getValueAt(i,276).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,276).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Anak - Skrining Nyeri\"" +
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
                                        "\"valueString\": \""+("Keluhan Nyeri : "+tabMode.getValueAt(i,265).toString()+"; Alat Ukur : "+tabMode.getValueAt(i,266).toString()+"; Skala : "+tabMode.getValueAt(i,267).toString()+"; Kategori : "+tabMode.getValueAt(i,268).toString()+(tabMode.getValueAt(i,265).toString().equals("Ya")?"; Lokasi : "+tabMode.getValueAt(i,269).toString()+"; Lama : "+tabMode.getValueAt(i,270).toString()+"; Memperingan/Memperberat Dengan Kompres : "+tabMode.getValueAt(i,271).toString()+"; Digendong/Dipeluk : "+tabMode.getValueAt(i,272).toString()+"; Minum Obat : "+tabMode.getValueAt(i,273).toString()+"; Berubah Posisi : "+tabMode.getValueAt(i,274).toString()+"; Lainnya : "+tabMode.getValueAt(i,275).toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,276).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if(!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("-")&&(!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,278).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,277).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,278).toString());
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
                        "select master_masalah_keperawatan_intensif_anak.kode_masalah,master_masalah_keperawatan_intensif_anak.nama_masalah,penilaian_awal_keperawatan_intensif_anak_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_anak_masalah inner join master_masalah_keperawatan_intensif_anak on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah"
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
                                "select penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana,master_rencana_keperawatan_intensif_anak.rencana_keperawatan,penilaian_awal_keperawatan_intensif_anak_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_anak_rencana inner join master_rencana_keperawatan_intensif_anak on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                                "where master_rencana_keperawatan_intensif_anak.kode_masalah=? and penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana"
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

                    //Composition Pengkajian Awal Keperawatan Intensif Anak
                    if((!(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-"))||(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")))&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")&&!tabMode.getValueAt(i,34).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,46).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,56).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,66).toString().equals("")&&!tabMode.getValueAt(i,81).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,93).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,118).toString().equals("")&&!tabMode.getValueAt(i,133).toString().equals("")&&!tabMode.getValueAt(i,140).toString().equals("")&&!tabMode.getValueAt(i,146).toString().equals("")&&!tabMode.getValueAt(i,154).toString().equals("")&&!tabMode.getValueAt(i,160).toString().equals("")&&!tabMode.getValueAt(i,165).toString().equals("")&&!tabMode.getValueAt(i,167).toString().equals("")&&!tabMode.getValueAt(i,170).toString().equals("")&&!tabMode.getValueAt(i,174).toString().equals("")&&!tabMode.getValueAt(i,177).toString().equals("")&&!tabMode.getValueAt(i,179).toString().equals("")&&!tabMode.getValueAt(i,184).toString().equals("")&&!tabMode.getValueAt(i,187).toString().equals("")&&!tabMode.getValueAt(i,189).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,196).toString().equals("")&&!tabMode.getValueAt(i,206).toString().equals("")&&!tabMode.getValueAt(i,213).toString().equals("")&&!tabMode.getValueAt(i,218).toString().equals("")&&!tabMode.getValueAt(i,234).toString().equals("")&&!tabMode.getValueAt(i,264).toString().equals("")&&!tabMode.getValueAt(i,276).toString().equals("")&&(!(!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))||(!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("-")))&&!tabMode.getValueAt(i,279).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,68).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,68).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,70).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,70).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,100).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,100).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,102).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,102).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,104).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,104).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,106).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,106).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,108).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,108).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,110).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,110).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,112).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,112).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,114).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,114).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,116).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,116).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,277).toString().equals("")&&!tabMode.getValueAt(i,277).toString().equals("-"))&&!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,278).toString()).append("\"},");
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
                                        "\"id\": \""+tabMode.getValueAt(i,279).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Anak\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,18).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,34).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,46).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,56).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kelahiran & Tumbuh Kembang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,66).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,81).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,93).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Status Fungsional\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,118).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,133).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,140).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,146).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,154).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,160).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,165).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,167).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,170).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,174).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,177).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,179).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,184).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,187).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,189).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,196).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,206).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,213).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,218).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,234).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,264).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,276).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,279).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Anak : "+e);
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
