package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanIntensifNeonatus extends Composition {
    public CompositionAwalKeperawatanIntensifNeonatus() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Asal Pasien","Keterangan Asal Pasien","Cara Masuk","ID Observation Cara Masuk","Informasi","Ket Informasi","ID Observation Informasi","Diagnosis Medis",
                "ID Condition Diagnosis Medis","Alasan Masuk","ID Observation Alasan Masuk","Alergi","ID Observation Alergi","Gravida","Partus","Abortus","Usia Kehamilan","ANC","Tempat ANC","ID Observation Kehamilan","Penyakit Ibu Diabetes",
                "Penyakit Ibu Hipertensi Preeklamsia","Penyakit Ibu Jantung","Penyakit Ibu Asma","Penyakit Ibu TBC","Penyakit Ibu Hepatitis B","Penyakit Ibu HIV","Penyakit Ibu Sifilis","Penyakit Ibu ISK","Penyakit Ibu Lainnya","ID Observation Penyakit Ibu",
                "Obat Selama Hamil","Steroid Antenatal","MgSO4","ID Observation Obat Ibu","Golongan Darah Ibu","ID Observation Golongan Darah Ibu","Kebiasaan Ibu Merokok","Kebiasaan Ibu Alkohol","Kebiasaan Ibu Narkoba","ID Observation Kebiasaan Ibu","Jam Lahir",
                "Tempat Lahir","Kelahiran","Presentasi","Cara Persalinan","Indikasi Persalinan","Air Ketuban","KPD","Tali Pusat Lahir","ID Observation Persalinan","APGAR 1","ID Observation APGAR 1","APGAR 5","ID Observation APGAR 5","APGAR 10","ID Observation APGAR 10",
                "Resusitasi Langkah Awal","Resusitasi VTP","Resusitasi CPAP Kamar Bersalin","Resusitasi Intubasi","Resusitasi Kompresi Dada","Resusitasi Obat Adrenalin","ID Observation Resusitasi","Mayor Ibu Demam","Mayor KPD 24 Jam","Mayor Ketuban Hijau",
                "Mayor Korioamnionitis","Mayor Fetal Distress","Mayor Total","ID Observation Risiko Mayor","Minor KPD 12 Jam","Minor Asfiksia","Minor BBLR","Minor UK 37 Minggu","Minor Gemelli","Minor Keputihan","Minor ISK Ibu","Minor Ibu Suhu","Minor Total",
                "ID Observation Risiko Minor","BB Lahir","ID Observation BB Lahir","BB Sekarang","ID Observation BB Sekarang","PB","ID Observation PB","LK","ID Observation LK","LD","ID Observation LD","LP","ID Observation LP","Usia Gestasi","Masa Gestasi","Pertumbuhan",
                "ID Observation Maturitas","Golongan Darah Bayi","ID Observation Golongan Darah Bayi","Kelainan Kongenital","ID Observation Kelainan Kongenital","Keadaan Umum","Aktivitas","ID Observation Keadaan Umum","Suhu","ID Observation Suhu","HR","ID Observation HR",
                "RR","ID Observation RR","TD","ID Observation TD","SpO2 Pre Duktal","ID Observation SpO2 Pre Duktal","SpO2 Post Duktal","ID Observation SpO2 Post Duktal","GDS","ID Observation GDS","CRT","ID Observation CRT","Termoregulasi","Suhu Alat","Kelembaban",
                "ID Observation Termoregulasi","Downes Skala1","Downes Nilai1","Downes Skala2","Downes Nilai2","Downes Skala3","Downes Nilai3","Downes Skala4","Downes Nilai4","Downes Skala5","Downes Nilai5","Downes Total","ID Observation Downes","Pola Napas","Suara Napas",
                "Episode Apnea","Pernapasan Cuping Hidung","Alat Bantu Napas","Setting Alat Bantu Napas","ETT","Surfaktan","Keterangan Surfaktan","ID Observation Pernapasan","Irama Jantung","Bunyi Jantung","Nadi Femoral","Akral","Edema","Warna Perfusi",
                "ID Observation Kardiovaskuler","Akses IV Perifer","Akses UVC","Akses UAC","Akses PICC","Keterangan Akses Vaskuler","ID Observation Akses Vaskuler","Tangis","Tonus Otot","Ubun Ubun Besar","Kejang","Keterangan Kejang","Refleks Hisap","Refleks Menelan",
                "Refleks Moro","Refleks Rooting","Refleks Genggam","Pupil","ID Observation Persyarafan","Abdomen","Bising Usus","Muntah","Residu Lambung","Mekonium Pertama","Anus","ID Observation Pencernaan","Selang Makan","Cara Minum","Jenis Nutrisi",
                "Volume Frekuensi Nutrisi","ID Observation Nutrisi","BAK","Produksi Urin","ID Observation Perkemihan","Genitalia","Keterangan Genitalia","ID Observation Genitalia","Warna Kulit","Ikterik Kramer","Fototerapi","Tali Pusat","Kulit","Risiko Luka Tekan Alat",
                "ID Observation Integumen","Gerakan","Kelainan Trauma Lahir","ID Observation Muskuloskeletal","Kondisi Psikologis Orang Tua","Keterangan Kondisi Psikologis","Menerima Kondisi Bayi","ID Observation Psikologis","Bonding Ibu Bayi","Ibu Dirawat Di",
                "Hubungan Keluarga","ID Observation Hubungan Keluarga","Kebutuhan Spiritual","Keterangan Kebutuhan Spiritual","Nilai Kepercayaan","Keterangan Nilai Kepercayaan","ID Observation Spiritual","Kendala Biaya","Keterangan Kendala Biaya","ID Observation Biaya",
                "Laboratorium","ID Observation Laboratorium","Radiologi","ID Observation Radiologi","Perlu Penerjemah","Bahasa Penerjemah","ID Observation Penerjemah","Pendidikan Orang Tua","ID Observation Pendidikan","Hambatan Bahasa","Hambatan Cemas","Hambatan Kognitif",
                "Hambatan Pendengaran","Hambatan Penglihatan","Hambatan Emosi","Hambatan Buta Huruf","Hambatan Budaya Spiritual Agama","Hambatan Lainnya","ID Observation Hambatan Belajar","Belajar Menulis","Belajar Diskusi","Belajar Mendengar","Belajar Demonstrasi",
                "Belajar Membaca","Belajar Audio Visual","ID Observation Cara Belajar","Info Kondisi Bayi","Info ASI","Info PMK","Info Tali Pusat","Info Pencegahan Infeksi","Info Tanda Bahaya","Info Lainnya","ID Observation Edukasi","Jatuh Pintu Inkubator Terkunci",
                "Jatuh Pagar Box Terpasang","Jatuh Tidak Ditinggal","Jatuh Gelang Penanda","Jatuh Edukasi Orang Tua","Jatuh Lainnya","ID Observation Risiko Jatuh","Gizi Skala1","Gizi Nilai1","Gizi Skala2","Gizi Nilai2","Gizi Skala3","Gizi Nilai3","Gizi Skala4","Gizi Nilai4",
                "Gizi Total","Diberitahukan Ke Gizi","Jam Diberitahukan Ke Gizi","Dibaca Ahli Gizi","Jam Dibaca Ahli Gizi","ID Observation Skrining Gizi","Alat Ukur Nyeri","NIPS Skala1","NIPS Nilai1","NIPS Skala2","NIPS Nilai2","NIPS Skala3","NIPS Nilai3","NIPS Skala4",
                "NIPS Nilai4","NIPS Skala5","NIPS Nilai5","NIPS Skala6","NIPS Nilai6","NIPS Total","PIPP-R Skala1","PIPP-R Nilai1","PIPP-R Skala2","PIPP-R Nilai2","PIPP-R Skala3","PIPP-R Nilai3","PIPP-R Skala4","PIPP-R Nilai4","PIPP-R Skala5","PIPP-R Nilai5","PIPP-R Skala6",
                "PIPP-R Nilai6","PIPP-R Skala7","PIPP-R Nilai7","PIPP-R Total","N-PASS Skala1","N-PASS Nilai1","N-PASS Skala2","N-PASS Nilai2","N-PASS Skala3","N-PASS Nilai3","N-PASS Skala4","N-PASS Nilai4","N-PASS Skala5","N-PASS Nilai5","N-PASS Skala6","N-PASS Nilai6",
                "N-PASS Nyeri Total","N-PASS Sedasi Total","Lokasi Nyeri","Tindakan Nyeri","ID Observation Nyeri","Rencana","ID Careplan Rencana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_intensif_neonatus.tanggal,"+
               "penilaian_awal_keperawatan_intensif_neonatus.asal_pasien,penilaian_awal_keperawatan_intensif_neonatus.keterangan_asal_pasien,penilaian_awal_keperawatan_intensif_neonatus.cara_masuk,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_cara_masuk,penilaian_awal_keperawatan_intensif_neonatus.informasi,penilaian_awal_keperawatan_intensif_neonatus.ket_informasi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_informasi,penilaian_awal_keperawatan_intensif_neonatus.diagnosis_medis,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_condition_diagnosis_medis,penilaian_awal_keperawatan_intensif_neonatus.alasan_masuk,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_alasan_masuk,penilaian_awal_keperawatan_intensif_neonatus.alergi,penilaian_awal_keperawatan_intensif_neonatus.id_observation_alergi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.gravida,penilaian_awal_keperawatan_intensif_neonatus.partus,penilaian_awal_keperawatan_intensif_neonatus.abortus,"+
               "penilaian_awal_keperawatan_intensif_neonatus.usia_kehamilan,penilaian_awal_keperawatan_intensif_neonatus.anc,penilaian_awal_keperawatan_intensif_neonatus.tempat_anc,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_kehamilan,penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_diabetes,"+
               "penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_hipertensi_preeklamsia,penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_jantung,"+
               "penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_asma,penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_tbc,"+
               "penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_hepatitis_b,penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_hiv,"+
               "penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_sifilis,penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_isk,"+
               "penilaian_awal_keperawatan_intensif_neonatus.penyakit_ibu_lainnya,penilaian_awal_keperawatan_intensif_neonatus.id_observation_penyakit_ibu,"+
               "penilaian_awal_keperawatan_intensif_neonatus.obat_selama_hamil,penilaian_awal_keperawatan_intensif_neonatus.steroid_antenatal,penilaian_awal_keperawatan_intensif_neonatus.mgso4,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_obat_ibu,penilaian_awal_keperawatan_intensif_neonatus.golongan_darah_ibu,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_golongan_darah_ibu,penilaian_awal_keperawatan_intensif_neonatus.kebiasaan_ibu_merokok,"+
               "penilaian_awal_keperawatan_intensif_neonatus.kebiasaan_ibu_alkohol,penilaian_awal_keperawatan_intensif_neonatus.kebiasaan_ibu_narkoba,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_kebiasaan_ibu,penilaian_awal_keperawatan_intensif_neonatus.jam_lahir,penilaian_awal_keperawatan_intensif_neonatus.tempat_lahir,"+
               "penilaian_awal_keperawatan_intensif_neonatus.kelahiran,penilaian_awal_keperawatan_intensif_neonatus.presentasi,penilaian_awal_keperawatan_intensif_neonatus.cara_persalinan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.indikasi_persalinan,penilaian_awal_keperawatan_intensif_neonatus.air_ketuban,penilaian_awal_keperawatan_intensif_neonatus.kpd,"+
               "penilaian_awal_keperawatan_intensif_neonatus.tali_pusat_lahir,penilaian_awal_keperawatan_intensif_neonatus.id_observation_persalinan,penilaian_awal_keperawatan_intensif_neonatus.apgar_1,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_apgar_1,penilaian_awal_keperawatan_intensif_neonatus.apgar_5,penilaian_awal_keperawatan_intensif_neonatus.id_observation_apgar_5,"+
               "penilaian_awal_keperawatan_intensif_neonatus.apgar_10,penilaian_awal_keperawatan_intensif_neonatus.id_observation_apgar_10,penilaian_awal_keperawatan_intensif_neonatus.resusitasi_langkah_awal,"+
               "penilaian_awal_keperawatan_intensif_neonatus.resusitasi_vtp,penilaian_awal_keperawatan_intensif_neonatus.resusitasi_cpap_kamar_bersalin,"+
               "penilaian_awal_keperawatan_intensif_neonatus.resusitasi_intubasi,penilaian_awal_keperawatan_intensif_neonatus.resusitasi_kompresi_dada,"+
               "penilaian_awal_keperawatan_intensif_neonatus.resusitasi_obat_adrenalin,penilaian_awal_keperawatan_intensif_neonatus.id_observation_resusitasi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.mayor_ibu_demam,penilaian_awal_keperawatan_intensif_neonatus.mayor_kpd_24_jam,penilaian_awal_keperawatan_intensif_neonatus.mayor_ketuban_hijau,"+
               "penilaian_awal_keperawatan_intensif_neonatus.mayor_korioamnionitis,penilaian_awal_keperawatan_intensif_neonatus.mayor_fetal_distress,penilaian_awal_keperawatan_intensif_neonatus.mayor_total,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_risiko_mayor,penilaian_awal_keperawatan_intensif_neonatus.minor_kpd_12_jam,"+
               "penilaian_awal_keperawatan_intensif_neonatus.minor_asfiksia,penilaian_awal_keperawatan_intensif_neonatus.minor_bblr,penilaian_awal_keperawatan_intensif_neonatus.minor_uk_37_minggu,"+
               "penilaian_awal_keperawatan_intensif_neonatus.minor_gemelli,penilaian_awal_keperawatan_intensif_neonatus.minor_keputihan,penilaian_awal_keperawatan_intensif_neonatus.minor_isk_ibu,"+
               "penilaian_awal_keperawatan_intensif_neonatus.minor_ibu_suhu,penilaian_awal_keperawatan_intensif_neonatus.minor_total,penilaian_awal_keperawatan_intensif_neonatus.id_observation_risiko_minor,"+
               "penilaian_awal_keperawatan_intensif_neonatus.bb_lahir,penilaian_awal_keperawatan_intensif_neonatus.id_observation_bb_lahir,penilaian_awal_keperawatan_intensif_neonatus.bb_sekarang,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_bb_sekarang,penilaian_awal_keperawatan_intensif_neonatus.pb,penilaian_awal_keperawatan_intensif_neonatus.id_observation_pb,"+
               "penilaian_awal_keperawatan_intensif_neonatus.lk,penilaian_awal_keperawatan_intensif_neonatus.id_observation_lk,penilaian_awal_keperawatan_intensif_neonatus.ld,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_ld,penilaian_awal_keperawatan_intensif_neonatus.lp,penilaian_awal_keperawatan_intensif_neonatus.id_observation_lp,"+
               "penilaian_awal_keperawatan_intensif_neonatus.usia_gestasi,penilaian_awal_keperawatan_intensif_neonatus.masa_gestasi,penilaian_awal_keperawatan_intensif_neonatus.pertumbuhan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_maturitas,penilaian_awal_keperawatan_intensif_neonatus.golongan_darah_bayi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_golongan_darah_bayi,penilaian_awal_keperawatan_intensif_neonatus.kelainan_kongenital,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_kelainan_kongenital,penilaian_awal_keperawatan_intensif_neonatus.keadaan_umum,"+
               "penilaian_awal_keperawatan_intensif_neonatus.aktivitas,penilaian_awal_keperawatan_intensif_neonatus.id_observation_keadaan_umum,penilaian_awal_keperawatan_intensif_neonatus.suhu,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_suhu,penilaian_awal_keperawatan_intensif_neonatus.hr,penilaian_awal_keperawatan_intensif_neonatus.id_observation_hr,"+
               "penilaian_awal_keperawatan_intensif_neonatus.rr,penilaian_awal_keperawatan_intensif_neonatus.id_observation_rr,penilaian_awal_keperawatan_intensif_neonatus.td,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_td,penilaian_awal_keperawatan_intensif_neonatus.spo2_pre_duktal,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_spo2_pre_duktal,penilaian_awal_keperawatan_intensif_neonatus.spo2_post_duktal,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_spo2_post_duktal,penilaian_awal_keperawatan_intensif_neonatus.gds,penilaian_awal_keperawatan_intensif_neonatus.id_observation_gds,"+
               "penilaian_awal_keperawatan_intensif_neonatus.crt,penilaian_awal_keperawatan_intensif_neonatus.id_observation_crt,penilaian_awal_keperawatan_intensif_neonatus.termoregulasi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.suhu_alat,penilaian_awal_keperawatan_intensif_neonatus.kelembaban,penilaian_awal_keperawatan_intensif_neonatus.id_observation_termoregulasi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.downes_skala1,penilaian_awal_keperawatan_intensif_neonatus.downes_nilai1,penilaian_awal_keperawatan_intensif_neonatus.downes_skala2,"+
               "penilaian_awal_keperawatan_intensif_neonatus.downes_nilai2,penilaian_awal_keperawatan_intensif_neonatus.downes_skala3,penilaian_awal_keperawatan_intensif_neonatus.downes_nilai3,"+
               "penilaian_awal_keperawatan_intensif_neonatus.downes_skala4,penilaian_awal_keperawatan_intensif_neonatus.downes_nilai4,penilaian_awal_keperawatan_intensif_neonatus.downes_skala5,"+
               "penilaian_awal_keperawatan_intensif_neonatus.downes_nilai5,penilaian_awal_keperawatan_intensif_neonatus.downes_total,penilaian_awal_keperawatan_intensif_neonatus.id_observation_downes,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pola_napas,penilaian_awal_keperawatan_intensif_neonatus.suara_napas,penilaian_awal_keperawatan_intensif_neonatus.episode_apnea,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_neonatus.alat_bantu_napas,"+
               "penilaian_awal_keperawatan_intensif_neonatus.setting_alat_bantu_napas,penilaian_awal_keperawatan_intensif_neonatus.ett,penilaian_awal_keperawatan_intensif_neonatus.surfaktan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.keterangan_surfaktan,penilaian_awal_keperawatan_intensif_neonatus.id_observation_pernapasan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.irama_jantung,penilaian_awal_keperawatan_intensif_neonatus.bunyi_jantung,penilaian_awal_keperawatan_intensif_neonatus.nadi_femoral,"+
               "penilaian_awal_keperawatan_intensif_neonatus.akral,penilaian_awal_keperawatan_intensif_neonatus.edema,penilaian_awal_keperawatan_intensif_neonatus.warna_perfusi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_kardiovaskuler,penilaian_awal_keperawatan_intensif_neonatus.akses_iv_perifer,penilaian_awal_keperawatan_intensif_neonatus.akses_uvc,"+
               "penilaian_awal_keperawatan_intensif_neonatus.akses_uac,penilaian_awal_keperawatan_intensif_neonatus.akses_picc,penilaian_awal_keperawatan_intensif_neonatus.keterangan_akses_vaskuler,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_akses_vaskuler,penilaian_awal_keperawatan_intensif_neonatus.tangis,penilaian_awal_keperawatan_intensif_neonatus.tonus_otot,"+
               "penilaian_awal_keperawatan_intensif_neonatus.ubun_ubun_besar,penilaian_awal_keperawatan_intensif_neonatus.kejang,penilaian_awal_keperawatan_intensif_neonatus.keterangan_kejang,"+
               "penilaian_awal_keperawatan_intensif_neonatus.refleks_hisap,penilaian_awal_keperawatan_intensif_neonatus.refleks_menelan,penilaian_awal_keperawatan_intensif_neonatus.refleks_moro,"+
               "penilaian_awal_keperawatan_intensif_neonatus.refleks_rooting,penilaian_awal_keperawatan_intensif_neonatus.refleks_genggam,penilaian_awal_keperawatan_intensif_neonatus.pupil,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_persyarafan,penilaian_awal_keperawatan_intensif_neonatus.abdomen,penilaian_awal_keperawatan_intensif_neonatus.bising_usus,"+
               "penilaian_awal_keperawatan_intensif_neonatus.muntah,penilaian_awal_keperawatan_intensif_neonatus.residu_lambung,penilaian_awal_keperawatan_intensif_neonatus.mekonium_pertama,"+
               "penilaian_awal_keperawatan_intensif_neonatus.anus,penilaian_awal_keperawatan_intensif_neonatus.id_observation_pencernaan,penilaian_awal_keperawatan_intensif_neonatus.selang_makan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.cara_minum,penilaian_awal_keperawatan_intensif_neonatus.jenis_nutrisi,penilaian_awal_keperawatan_intensif_neonatus.volume_frekuensi_nutrisi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_nutrisi,penilaian_awal_keperawatan_intensif_neonatus.bak,penilaian_awal_keperawatan_intensif_neonatus.produksi_urin,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_perkemihan,penilaian_awal_keperawatan_intensif_neonatus.genitalia,penilaian_awal_keperawatan_intensif_neonatus.keterangan_genitalia,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_genitalia,penilaian_awal_keperawatan_intensif_neonatus.warna_kulit,penilaian_awal_keperawatan_intensif_neonatus.ikterik_kramer,"+
               "penilaian_awal_keperawatan_intensif_neonatus.fototerapi,penilaian_awal_keperawatan_intensif_neonatus.tali_pusat,penilaian_awal_keperawatan_intensif_neonatus.kulit,"+
               "penilaian_awal_keperawatan_intensif_neonatus.risiko_luka_tekan_alat,penilaian_awal_keperawatan_intensif_neonatus.id_observation_integumen,penilaian_awal_keperawatan_intensif_neonatus.gerakan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.kelainan_trauma_lahir,penilaian_awal_keperawatan_intensif_neonatus.id_observation_muskuloskeletal,"+
               "penilaian_awal_keperawatan_intensif_neonatus.kondisi_psikologis_orang_tua,penilaian_awal_keperawatan_intensif_neonatus.keterangan_kondisi_psikologis,"+
               "penilaian_awal_keperawatan_intensif_neonatus.menerima_kondisi_bayi,penilaian_awal_keperawatan_intensif_neonatus.id_observation_psikologis,"+
               "penilaian_awal_keperawatan_intensif_neonatus.bonding_ibu_bayi,penilaian_awal_keperawatan_intensif_neonatus.ibu_dirawat_di,penilaian_awal_keperawatan_intensif_neonatus.hubungan_keluarga,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_hubungan_keluarga,penilaian_awal_keperawatan_intensif_neonatus.kebutuhan_spiritual,"+
               "penilaian_awal_keperawatan_intensif_neonatus.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_neonatus.nilai_kepercayaan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_neonatus.id_observation_spiritual,"+
               "penilaian_awal_keperawatan_intensif_neonatus.kendala_biaya,penilaian_awal_keperawatan_intensif_neonatus.keterangan_kendala_biaya,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_biaya,penilaian_awal_keperawatan_intensif_neonatus.laboratorium,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_laboratorium,penilaian_awal_keperawatan_intensif_neonatus.radiologi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_radiologi,penilaian_awal_keperawatan_intensif_neonatus.perlu_penerjemah,"+
               "penilaian_awal_keperawatan_intensif_neonatus.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_neonatus.id_observation_penerjemah,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_neonatus.id_observation_pendidikan,"+
               "penilaian_awal_keperawatan_intensif_neonatus.hambatan_bahasa,penilaian_awal_keperawatan_intensif_neonatus.hambatan_cemas,penilaian_awal_keperawatan_intensif_neonatus.hambatan_kognitif,"+
               "penilaian_awal_keperawatan_intensif_neonatus.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_neonatus.hambatan_penglihatan,penilaian_awal_keperawatan_intensif_neonatus.hambatan_emosi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_neonatus.hambatan_budaya_spiritual_agama,"+
               "penilaian_awal_keperawatan_intensif_neonatus.hambatan_lainnya,penilaian_awal_keperawatan_intensif_neonatus.id_observation_hambatan_belajar,"+
               "penilaian_awal_keperawatan_intensif_neonatus.belajar_menulis,penilaian_awal_keperawatan_intensif_neonatus.belajar_diskusi,penilaian_awal_keperawatan_intensif_neonatus.belajar_mendengar,"+
               "penilaian_awal_keperawatan_intensif_neonatus.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_neonatus.belajar_membaca,penilaian_awal_keperawatan_intensif_neonatus.belajar_audio_visual,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_cara_belajar,penilaian_awal_keperawatan_intensif_neonatus.info_kondisi_bayi,penilaian_awal_keperawatan_intensif_neonatus.info_asi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.info_pmk,penilaian_awal_keperawatan_intensif_neonatus.info_tali_pusat,penilaian_awal_keperawatan_intensif_neonatus.info_pencegahan_infeksi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.info_tanda_bahaya,penilaian_awal_keperawatan_intensif_neonatus.info_lainnya,penilaian_awal_keperawatan_intensif_neonatus.id_observation_edukasi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.jatuh_pintu_inkubator_terkunci,penilaian_awal_keperawatan_intensif_neonatus.jatuh_pagar_box_terpasang,"+
               "penilaian_awal_keperawatan_intensif_neonatus.jatuh_tidak_ditinggal,penilaian_awal_keperawatan_intensif_neonatus.jatuh_gelang_penanda,"+
               "penilaian_awal_keperawatan_intensif_neonatus.jatuh_edukasi_orang_tua,penilaian_awal_keperawatan_intensif_neonatus.jatuh_lainnya,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_risiko_jatuh,penilaian_awal_keperawatan_intensif_neonatus.gizi_skala1,penilaian_awal_keperawatan_intensif_neonatus.gizi_nilai1,"+
               "penilaian_awal_keperawatan_intensif_neonatus.gizi_skala2,penilaian_awal_keperawatan_intensif_neonatus.gizi_nilai2,penilaian_awal_keperawatan_intensif_neonatus.gizi_skala3,"+
               "penilaian_awal_keperawatan_intensif_neonatus.gizi_nilai3,penilaian_awal_keperawatan_intensif_neonatus.gizi_skala4,penilaian_awal_keperawatan_intensif_neonatus.gizi_nilai4,"+
               "penilaian_awal_keperawatan_intensif_neonatus.gizi_total,penilaian_awal_keperawatan_intensif_neonatus.diberitahukan_ke_gizi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.jam_diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_neonatus.dibaca_ahli_gizi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_neonatus.id_observation_skrining_gizi,"+
               "penilaian_awal_keperawatan_intensif_neonatus.alat_ukur_nyeri,penilaian_awal_keperawatan_intensif_neonatus.nips_skala1,penilaian_awal_keperawatan_intensif_neonatus.nips_nilai1,"+
               "penilaian_awal_keperawatan_intensif_neonatus.nips_skala2,penilaian_awal_keperawatan_intensif_neonatus.nips_nilai2,penilaian_awal_keperawatan_intensif_neonatus.nips_skala3,"+
               "penilaian_awal_keperawatan_intensif_neonatus.nips_nilai3,penilaian_awal_keperawatan_intensif_neonatus.nips_skala4,penilaian_awal_keperawatan_intensif_neonatus.nips_nilai4,"+
               "penilaian_awal_keperawatan_intensif_neonatus.nips_skala5,penilaian_awal_keperawatan_intensif_neonatus.nips_nilai5,penilaian_awal_keperawatan_intensif_neonatus.nips_skala6,"+
               "penilaian_awal_keperawatan_intensif_neonatus.nips_nilai6,penilaian_awal_keperawatan_intensif_neonatus.nips_total,penilaian_awal_keperawatan_intensif_neonatus.pippr_skala1,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai1,penilaian_awal_keperawatan_intensif_neonatus.pippr_skala2,penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai2,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pippr_skala3,penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai3,penilaian_awal_keperawatan_intensif_neonatus.pippr_skala4,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai4,penilaian_awal_keperawatan_intensif_neonatus.pippr_skala5,penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai5,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pippr_skala6,penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai6,penilaian_awal_keperawatan_intensif_neonatus.pippr_skala7,"+
               "penilaian_awal_keperawatan_intensif_neonatus.pippr_nilai7,penilaian_awal_keperawatan_intensif_neonatus.pippr_total,penilaian_awal_keperawatan_intensif_neonatus.npass_skala1,"+
               "penilaian_awal_keperawatan_intensif_neonatus.npass_nilai1,penilaian_awal_keperawatan_intensif_neonatus.npass_skala2,penilaian_awal_keperawatan_intensif_neonatus.npass_nilai2,"+
               "penilaian_awal_keperawatan_intensif_neonatus.npass_skala3,penilaian_awal_keperawatan_intensif_neonatus.npass_nilai3,penilaian_awal_keperawatan_intensif_neonatus.npass_skala4,"+
               "penilaian_awal_keperawatan_intensif_neonatus.npass_nilai4,penilaian_awal_keperawatan_intensif_neonatus.npass_skala5,penilaian_awal_keperawatan_intensif_neonatus.npass_nilai5,"+
               "penilaian_awal_keperawatan_intensif_neonatus.npass_skala6,penilaian_awal_keperawatan_intensif_neonatus.npass_nilai6,penilaian_awal_keperawatan_intensif_neonatus.npass_nyeri_total,"+
               "penilaian_awal_keperawatan_intensif_neonatus.npass_sedasi_total,penilaian_awal_keperawatan_intensif_neonatus.lokasi_nyeri,penilaian_awal_keperawatan_intensif_neonatus.tindakan_nyeri,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_observation_nyeri,penilaian_awal_keperawatan_intensif_neonatus.rencana,penilaian_awal_keperawatan_intensif_neonatus.id_careplan_rencana,"+
               "penilaian_awal_keperawatan_intensif_neonatus.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_intensif_neonatus on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_neonatus.no_rawat inner join pegawai on penilaian_awal_keperawatan_intensif_neonatus.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_intensif_neonatus.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_intensif_neonatus.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("asal_pasien"),rs.getString("keterangan_asal_pasien"),rs.getString("cara_masuk"),
                        rs.getString("id_observation_cara_masuk"),rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("id_observation_informasi"),rs.getString("diagnosis_medis"),
                        rs.getString("id_condition_diagnosis_medis"),rs.getString("alasan_masuk"),rs.getString("id_observation_alasan_masuk"),rs.getString("alergi"),
                        rs.getString("id_observation_alergi"),rs.getString("gravida"),rs.getString("partus"),rs.getString("abortus"),rs.getString("usia_kehamilan"),rs.getString("anc"),
                        rs.getString("tempat_anc"),rs.getString("id_observation_kehamilan"),rs.getString("penyakit_ibu_diabetes"),rs.getString("penyakit_ibu_hipertensi_preeklamsia"),
                        rs.getString("penyakit_ibu_jantung"),rs.getString("penyakit_ibu_asma"),rs.getString("penyakit_ibu_tbc"),rs.getString("penyakit_ibu_hepatitis_b"),
                        rs.getString("penyakit_ibu_hiv"),rs.getString("penyakit_ibu_sifilis"),rs.getString("penyakit_ibu_isk"),rs.getString("penyakit_ibu_lainnya"),
                        rs.getString("id_observation_penyakit_ibu"),rs.getString("obat_selama_hamil"),rs.getString("steroid_antenatal"),rs.getString("mgso4"),rs.getString("id_observation_obat_ibu"),
                        rs.getString("golongan_darah_ibu"),rs.getString("id_observation_golongan_darah_ibu"),rs.getString("kebiasaan_ibu_merokok"),rs.getString("kebiasaan_ibu_alkohol"),
                        rs.getString("kebiasaan_ibu_narkoba"),rs.getString("id_observation_kebiasaan_ibu"),rs.getString("jam_lahir"),rs.getString("tempat_lahir"),rs.getString("kelahiran"),
                        rs.getString("presentasi"),rs.getString("cara_persalinan"),rs.getString("indikasi_persalinan"),rs.getString("air_ketuban"),rs.getString("kpd"),rs.getString("tali_pusat_lahir"),
                        rs.getString("id_observation_persalinan"),rs.getString("apgar_1"),rs.getString("id_observation_apgar_1"),rs.getString("apgar_5"),rs.getString("id_observation_apgar_5"),
                        rs.getString("apgar_10"),rs.getString("id_observation_apgar_10"),rs.getString("resusitasi_langkah_awal"),rs.getString("resusitasi_vtp"),
                        rs.getString("resusitasi_cpap_kamar_bersalin"),rs.getString("resusitasi_intubasi"),rs.getString("resusitasi_kompresi_dada"),rs.getString("resusitasi_obat_adrenalin"),
                        rs.getString("id_observation_resusitasi"),rs.getString("mayor_ibu_demam"),rs.getString("mayor_kpd_24_jam"),rs.getString("mayor_ketuban_hijau"),
                        rs.getString("mayor_korioamnionitis"),rs.getString("mayor_fetal_distress"),rs.getString("mayor_total"),rs.getString("id_observation_risiko_mayor"),
                        rs.getString("minor_kpd_12_jam"),rs.getString("minor_asfiksia"),rs.getString("minor_bblr"),rs.getString("minor_uk_37_minggu"),rs.getString("minor_gemelli"),
                        rs.getString("minor_keputihan"),rs.getString("minor_isk_ibu"),rs.getString("minor_ibu_suhu"),rs.getString("minor_total"),rs.getString("id_observation_risiko_minor"),
                        rs.getString("bb_lahir"),rs.getString("id_observation_bb_lahir"),rs.getString("bb_sekarang"),rs.getString("id_observation_bb_sekarang"),rs.getString("pb"),
                        rs.getString("id_observation_pb"),rs.getString("lk"),rs.getString("id_observation_lk"),rs.getString("ld"),rs.getString("id_observation_ld"),rs.getString("lp"),
                        rs.getString("id_observation_lp"),rs.getString("usia_gestasi"),rs.getString("masa_gestasi"),rs.getString("pertumbuhan"),rs.getString("id_observation_maturitas"),
                        rs.getString("golongan_darah_bayi"),rs.getString("id_observation_golongan_darah_bayi"),rs.getString("kelainan_kongenital"),rs.getString("id_observation_kelainan_kongenital"),
                        rs.getString("keadaan_umum"),rs.getString("aktivitas"),rs.getString("id_observation_keadaan_umum"),rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("hr"),
                        rs.getString("id_observation_hr"),rs.getString("rr"),rs.getString("id_observation_rr"),rs.getString("td"),rs.getString("id_observation_td"),rs.getString("spo2_pre_duktal"),
                        rs.getString("id_observation_spo2_pre_duktal"),rs.getString("spo2_post_duktal"),rs.getString("id_observation_spo2_post_duktal"),rs.getString("gds"),
                        rs.getString("id_observation_gds"),rs.getString("crt"),rs.getString("id_observation_crt"),rs.getString("termoregulasi"),rs.getString("suhu_alat"),rs.getString("kelembaban"),
                        rs.getString("id_observation_termoregulasi"),rs.getString("downes_skala1"),rs.getString("downes_nilai1"),rs.getString("downes_skala2"),rs.getString("downes_nilai2"),
                        rs.getString("downes_skala3"),rs.getString("downes_nilai3"),rs.getString("downes_skala4"),rs.getString("downes_nilai4"),rs.getString("downes_skala5"),
                        rs.getString("downes_nilai5"),rs.getString("downes_total"),rs.getString("id_observation_downes"),rs.getString("pola_napas"),rs.getString("suara_napas"),
                        rs.getString("episode_apnea"),rs.getString("pernapasan_cuping_hidung"),rs.getString("alat_bantu_napas"),rs.getString("setting_alat_bantu_napas"),rs.getString("ett"),
                        rs.getString("surfaktan"),rs.getString("keterangan_surfaktan"),rs.getString("id_observation_pernapasan"),rs.getString("irama_jantung"),rs.getString("bunyi_jantung"),
                        rs.getString("nadi_femoral"),rs.getString("akral"),rs.getString("edema"),rs.getString("warna_perfusi"),rs.getString("id_observation_kardiovaskuler"),
                        rs.getString("akses_iv_perifer"),rs.getString("akses_uvc"),rs.getString("akses_uac"),rs.getString("akses_picc"),rs.getString("keterangan_akses_vaskuler"),
                        rs.getString("id_observation_akses_vaskuler"),rs.getString("tangis"),rs.getString("tonus_otot"),rs.getString("ubun_ubun_besar"),rs.getString("kejang"),
                        rs.getString("keterangan_kejang"),rs.getString("refleks_hisap"),rs.getString("refleks_menelan"),rs.getString("refleks_moro"),rs.getString("refleks_rooting"),
                        rs.getString("refleks_genggam"),rs.getString("pupil"),rs.getString("id_observation_persyarafan"),rs.getString("abdomen"),rs.getString("bising_usus"),rs.getString("muntah"),
                        rs.getString("residu_lambung"),rs.getString("mekonium_pertama"),rs.getString("anus"),rs.getString("id_observation_pencernaan"),rs.getString("selang_makan"),
                        rs.getString("cara_minum"),rs.getString("jenis_nutrisi"),rs.getString("volume_frekuensi_nutrisi"),rs.getString("id_observation_nutrisi"),rs.getString("bak"),
                        rs.getString("produksi_urin"),rs.getString("id_observation_perkemihan"),rs.getString("genitalia"),rs.getString("keterangan_genitalia"),rs.getString("id_observation_genitalia"),
                        rs.getString("warna_kulit"),rs.getString("ikterik_kramer"),rs.getString("fototerapi"),rs.getString("tali_pusat"),rs.getString("kulit"),rs.getString("risiko_luka_tekan_alat"),
                        rs.getString("id_observation_integumen"),rs.getString("gerakan"),rs.getString("kelainan_trauma_lahir"),rs.getString("id_observation_muskuloskeletal"),
                        rs.getString("kondisi_psikologis_orang_tua"),rs.getString("keterangan_kondisi_psikologis"),rs.getString("menerima_kondisi_bayi"),rs.getString("id_observation_psikologis"),
                        rs.getString("bonding_ibu_bayi"),rs.getString("ibu_dirawat_di"),rs.getString("hubungan_keluarga"),rs.getString("id_observation_hubungan_keluarga"),
                        rs.getString("kebutuhan_spiritual"),rs.getString("keterangan_kebutuhan_spiritual"),rs.getString("nilai_kepercayaan"),rs.getString("keterangan_nilai_kepercayaan"),
                        rs.getString("id_observation_spiritual"),rs.getString("kendala_biaya"),rs.getString("keterangan_kendala_biaya"),rs.getString("id_observation_biaya"),
                        rs.getString("laboratorium"),rs.getString("id_observation_laboratorium"),rs.getString("radiologi"),rs.getString("id_observation_radiologi"),rs.getString("perlu_penerjemah"),
                        rs.getString("bahasa_penerjemah"),rs.getString("id_observation_penerjemah"),rs.getString("pendidikan_orang_tua"),rs.getString("id_observation_pendidikan"),
                        rs.getString("hambatan_bahasa"),rs.getString("hambatan_cemas"),rs.getString("hambatan_kognitif"),rs.getString("hambatan_pendengaran"),rs.getString("hambatan_penglihatan"),
                        rs.getString("hambatan_emosi"),rs.getString("hambatan_buta_huruf"),rs.getString("hambatan_budaya_spiritual_agama"),rs.getString("hambatan_lainnya"),
                        rs.getString("id_observation_hambatan_belajar"),rs.getString("belajar_menulis"),rs.getString("belajar_diskusi"),rs.getString("belajar_mendengar"),
                        rs.getString("belajar_demonstrasi"),rs.getString("belajar_membaca"),rs.getString("belajar_audio_visual"),rs.getString("id_observation_cara_belajar"),
                        rs.getString("info_kondisi_bayi"),rs.getString("info_asi"),rs.getString("info_pmk"),rs.getString("info_tali_pusat"),rs.getString("info_pencegahan_infeksi"),
                        rs.getString("info_tanda_bahaya"),rs.getString("info_lainnya"),rs.getString("id_observation_edukasi"),rs.getString("jatuh_pintu_inkubator_terkunci"),
                        rs.getString("jatuh_pagar_box_terpasang"),rs.getString("jatuh_tidak_ditinggal"),rs.getString("jatuh_gelang_penanda"),rs.getString("jatuh_edukasi_orang_tua"),
                        rs.getString("jatuh_lainnya"),rs.getString("id_observation_risiko_jatuh"),rs.getString("gizi_skala1"),rs.getString("gizi_nilai1"),rs.getString("gizi_skala2"),
                        rs.getString("gizi_nilai2"),rs.getString("gizi_skala3"),rs.getString("gizi_nilai3"),rs.getString("gizi_skala4"),rs.getString("gizi_nilai4"),rs.getString("gizi_total"),
                        rs.getString("diberitahukan_ke_gizi"),rs.getString("jam_diberitahukan_ke_gizi"),rs.getString("dibaca_ahli_gizi"),rs.getString("jam_dibaca_ahli_gizi"),
                        rs.getString("id_observation_skrining_gizi"),rs.getString("alat_ukur_nyeri"),rs.getString("nips_skala1"),rs.getString("nips_nilai1"),rs.getString("nips_skala2"),
                        rs.getString("nips_nilai2"),rs.getString("nips_skala3"),rs.getString("nips_nilai3"),rs.getString("nips_skala4"),rs.getString("nips_nilai4"),rs.getString("nips_skala5"),
                        rs.getString("nips_nilai5"),rs.getString("nips_skala6"),rs.getString("nips_nilai6"),rs.getString("nips_total"),rs.getString("pippr_skala1"),rs.getString("pippr_nilai1"),
                        rs.getString("pippr_skala2"),rs.getString("pippr_nilai2"),rs.getString("pippr_skala3"),rs.getString("pippr_nilai3"),rs.getString("pippr_skala4"),rs.getString("pippr_nilai4"),
                        rs.getString("pippr_skala5"),rs.getString("pippr_nilai5"),rs.getString("pippr_skala6"),rs.getString("pippr_nilai6"),rs.getString("pippr_skala7"),rs.getString("pippr_nilai7"),
                        rs.getString("pippr_total"),rs.getString("npass_skala1"),rs.getString("npass_nilai1"),rs.getString("npass_skala2"),rs.getString("npass_nilai2"),rs.getString("npass_skala3"),
                        rs.getString("npass_nilai3"),rs.getString("npass_skala4"),rs.getString("npass_nilai4"),rs.getString("npass_skala5"),rs.getString("npass_nilai5"),rs.getString("npass_skala6"),
                        rs.getString("npass_nilai6"),rs.getString("npass_nyeri_total"),rs.getString("npass_sedasi_total"),rs.getString("lokasi_nyeri"),rs.getString("tindakan_nyeri"),
                        rs.getString("id_observation_nyeri"),rs.getString("rencana"),rs.getString("id_careplan_rencana"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Intensif Neonatus : "+e);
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

                    //Asal Pasien dan Cara Masuk
                    if(tabMode.getValueAt(i,12).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Asal Pasien dan Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Asal Pasien : "+tabMode.getValueAt(i,9).toString()+(tabMode.getValueAt(i,10).toString().equals("")?"":", "+tabMode.getValueAt(i,10).toString())+"; Cara Masuk : "+tabMode.getValueAt(i,11).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,12);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                        }
                    }

                    //Informasi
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
                                                    "\"code\": \"8674-4\"," +
                                                    "\"display\": \"History source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Informasi Dari : "+tabMode.getValueAt(i,13).toString()+(tabMode.getValueAt(i,14).toString().equals("")?"":", "+tabMode.getValueAt(i,14).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,15);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Alasan Masuk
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
                                                    "\"code\": \"104889-1\"," +
                                                    "\"display\": \"Admission reason Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Alasan Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_alasan_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alasan Masuk : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,21);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Kehamilan
                    if(tabMode.getValueAt(i,28).toString().equals("")){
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Riwayat Kehamilan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,22).toString()+"; P : "+tabMode.getValueAt(i,23).toString()+"; A : "+tabMode.getValueAt(i,24).toString()+"; Usia Kehamilan (Minggu) : "+tabMode.getValueAt(i,25).toString()+"; ANC : "+tabMode.getValueAt(i,26).toString()+"; Tempat ANC : "+tabMode.getValueAt(i,27).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kehamilan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,28);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                        }
                    }

                    //Penyakit Ibu Selama Hamil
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Penyakit Ibu Selama Hamil\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("DM/DM Gestasional : "+tabMode.getValueAt(i,29).toString()+"; Hipertensi/Preeklamsia : "+tabMode.getValueAt(i,30).toString()+"; Jantung : "+tabMode.getValueAt(i,31).toString()+"; Asma : "+tabMode.getValueAt(i,32).toString()+"; TBC : "+tabMode.getValueAt(i,33).toString()+"; Hepatitis B : "+tabMode.getValueAt(i,34).toString()+"; HIV : "+tabMode.getValueAt(i,35).toString()+"; Sifilis : "+tabMode.getValueAt(i,36).toString()+"; Infeksi Saluran Kemih : "+tabMode.getValueAt(i,37).toString()+"; Lain-lain : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_penyakit_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,39);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyakit Ibu Selama Hamil : "+e);
                        }
                    }

                    //Obat Ibu Selama Hamil
                    if(tabMode.getValueAt(i,43).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Obat Ibu Selama Hamil\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat Selama Hamil : "+tabMode.getValueAt(i,40).toString()+"; Steroid Antenatal : "+tabMode.getValueAt(i,41).toString()+"; MgSO4 : "+tabMode.getValueAt(i,42).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_obat_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,43);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Obat Ibu Selama Hamil : "+e);
                        }
                    }

                    //Golongan Darah Ibu
                    if(tabMode.getValueAt(i,45).toString().equals("")){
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
                                                    "\"code\": \"882-1\"," +
                                                    "\"display\": \"ABO and Rh group [Type] in Blood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Golongan Darah Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,44).toString().equals("")?"-":tabMode.getValueAt(i,44).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_golongan_darah_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,45);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah Ibu : "+e);
                        }
                    }

                    //Kebiasaan Ibu
                    if(tabMode.getValueAt(i,49).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kebiasaan Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,46).toString()+"; Alkohol : "+tabMode.getValueAt(i,47).toString()+"; Narkoba : "+tabMode.getValueAt(i,48).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kebiasaan_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,49);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                        }
                    }

                    //Riwayat Persalinan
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Riwayat Persalinan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jam Lahir : "+tabMode.getValueAt(i,50).toString()+"; Tempat Lahir : "+tabMode.getValueAt(i,51).toString()+"; Kelahiran : "+tabMode.getValueAt(i,52).toString()+"; Presentasi : "+tabMode.getValueAt(i,53).toString()+"; Cara Persalinan : "+tabMode.getValueAt(i,54).toString()+"; Indikasi : "+tabMode.getValueAt(i,55).toString()+"; Air Ketuban : "+tabMode.getValueAt(i,56).toString()+"; KPD : "+tabMode.getValueAt(i,57).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_persalinan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,59);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Persalinan : "+e);
                        }
                    }

                    //APGAR Menit 1
                    if(tabMode.getValueAt(i,61).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,60).toString()).equals("")){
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
                                                    "\"code\": \"9272-6\"," +
                                                    "\"display\": \"1 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 1\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,60).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,61);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 1 : "+e);
                        }
                    }

                    //APGAR Menit 5
                    if(tabMode.getValueAt(i,63).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,62).toString()).equals("")){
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
                                                    "\"code\": \"9274-2\"," +
                                                    "\"display\": \"5 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 5\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,62).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_5=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,63);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 5 : "+e);
                        }
                    }

                    //APGAR Menit 10
                    if(tabMode.getValueAt(i,65).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,64).toString()).equals("")){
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
                                                    "\"code\": \"9271-8\"," +
                                                    "\"display\": \"10 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 10\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,64).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_10=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,65);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 10 : "+e);
                        }
                    }

                    //Resusitasi Saat Lahir
                    if(tabMode.getValueAt(i,72).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Resusitasi Saat Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Langkah Awal : "+tabMode.getValueAt(i,66).toString()+"; VTP : "+tabMode.getValueAt(i,67).toString()+"; CPAP Kamar Bersalin : "+tabMode.getValueAt(i,68).toString()+"; Intubasi : "+tabMode.getValueAt(i,69).toString()+"; Kompresi Dada : "+tabMode.getValueAt(i,70).toString()+"; Obat/Adrenalin : "+tabMode.getValueAt(i,71).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_resusitasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,72);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Resusitasi Saat Lahir : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi Mayor
                    if(tabMode.getValueAt(i,79).toString().equals("")){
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
                                                    "\"code\": \"225338004\"," +
                                                    "\"display\": \"Risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Faktor Risiko Infeksi Mayor\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ibu Demam >= 38 Derajat Celsius : "+tabMode.getValueAt(i,73).toString()+"; KPD > 24 Jam : "+tabMode.getValueAt(i,74).toString()+"; Ketuban Hijau/Berbau : "+tabMode.getValueAt(i,75).toString()+"; Korioamnionitis : "+tabMode.getValueAt(i,76).toString()+"; Fetal Distress (DJJ > 160 x/mnt) : "+tabMode.getValueAt(i,77).toString()+"; Jumlah Faktor Mayor : "+tabMode.getValueAt(i,78).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_mayor=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,79);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi Mayor : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi Minor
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"225338004\"," +
                                                    "\"display\": \"Risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Faktor Risiko Infeksi Minor\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("KPD > 12 Jam : "+tabMode.getValueAt(i,80).toString()+"; Asfiksia (APGAR 1 < 5) : "+tabMode.getValueAt(i,81).toString()+"; BBLR (< 2500 g) : "+tabMode.getValueAt(i,82).toString()+"; Kehamilan < 37 Minggu : "+tabMode.getValueAt(i,83).toString()+"; Gemelli : "+tabMode.getValueAt(i,84).toString()+"; Keputihan Tak Diobati : "+tabMode.getValueAt(i,85).toString()+"; Ibu ISK/Tersangka : "+tabMode.getValueAt(i,86).toString()+"; Ibu Suhu > 37,5 Derajat Celsius : "+tabMode.getValueAt(i,87).toString()+"; Jumlah Faktor Minor : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_minor=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,89);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi Minor : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(tabMode.getValueAt(i,91).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,90).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,90).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_bb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,91);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Berat Badan Sekarang
                    if(tabMode.getValueAt(i,93).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,92).toString()).equals("")){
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
                                            "\"text\": \"Berat Badan Sekarang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,92).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_bb_sekarang=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,93);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Sekarang : "+e);
                        }
                    }

                    //Panjang Badan
                    if(tabMode.getValueAt(i,95).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,94).toString()).equals("")){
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
                                            "\"text\": \"Panjang Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,94).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,95);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(tabMode.getValueAt(i,97).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,96).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,96).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_lk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,97);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
                    if(tabMode.getValueAt(i,99).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,98).toString()).equals("")){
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
                                                    "\"code\": \"8279-2\"," +
                                                    "\"display\": \"Chest Circumference at nipple line\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Dada\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,98).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_ld=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,99);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Lingkar Perut
                    if(tabMode.getValueAt(i,101).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,100).toString()).equals("")){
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
                                                    "\"code\": \"8280-0\"," +
                                                    "\"display\": \"Waist Circumference at umbilicus by Tape measure\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Perut\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,100).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_lp=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,101);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut : "+e);
                        }
                    }

                    //Maturitas dan Pertumbuhan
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
                                                    "\"code\": \"18185-9\"," +
                                                    "\"display\": \"Gestational age\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Maturitas dan Pertumbuhan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Usia Gestasi Ballard (Minggu) : "+tabMode.getValueAt(i,102).toString()+"; Masa Gestasi : "+tabMode.getValueAt(i,103).toString()+"; Pertumbuhan : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_maturitas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,105);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Maturitas dan Pertumbuhan : "+e);
                        }
                    }

                    //Golongan Darah Bayi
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
                                                    "\"code\": \"882-1\"," +
                                                    "\"display\": \"ABO and Rh group [Type] in Blood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Golongan Darah Bayi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,106).toString().equals("")?"-":tabMode.getValueAt(i,106).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_golongan_darah_bayi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,107);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah Bayi : "+e);
                        }
                    }

                    //Kelainan Kongenital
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"276654001\"," +
                                                    "\"display\": \"Congenital malformation\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kelainan Kongenital\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kelainan_kongenital=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,109);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kelainan Kongenital : "+e);
                        }
                    }

                    //Keadaan Umum
                    if(tabMode.getValueAt(i,112).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Keadaan Umum : "+tabMode.getValueAt(i,110).toString()+"; Aktivitas : "+tabMode.getValueAt(i,111).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_keadaan_umum=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,112);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Umum : "+e);
                        }
                    }

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,114);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_hr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,116);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,118).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,118);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,120).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,119).toString())){
                        arrSplit = tabMode.getValueAt(i,119).toString().split("/");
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,120);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Saturasi Oksigen Pre-Duktal
                    if(tabMode.getValueAt(i,122).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,121).toString()).equals("")){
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
                                            "\"text\": \"Saturasi Oksigen Pre-Duktal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,121).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_spo2_pre_duktal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,122);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen Pre-Duktal : "+e);
                        }
                    }

                    //Saturasi Oksigen Post-Duktal
                    if(tabMode.getValueAt(i,124).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,123).toString()).equals("")){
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
                                            "\"text\": \"Saturasi Oksigen Post-Duktal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,123).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_spo2_post_duktal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,124);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen Post-Duktal : "+e);
                        }
                    }

                    //Gula Darah Sewaktu
                    if(tabMode.getValueAt(i,126).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,125).toString()).equals("")){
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
                                                    "\"code\": \"41653-7\"," +
                                                    "\"display\": \"Glucose [Mass/volume] in Capillary blood by Glucometer\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Gula Darah Sewaktu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,125).toString()) + "," +
                                            "\"unit\": \"mg/dL\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"mg/dL\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_gds=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,126);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Gula Darah Sewaktu : "+e);
                        }
                    }

                    //Capillary Refill Time
                    if(tabMode.getValueAt(i,128).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,127).toString()).equals("")){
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
                                                    "\"code\": \"44971-0\"," +
                                                    "\"display\": \"Capillary refill [Time]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Capillary Refill Time\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,127).toString()) + "," +
                                            "\"unit\": \"s\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"s\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_crt=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,128);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Capillary Refill Time : "+e);
                        }
                    }

                    //Termoregulasi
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Termoregulasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Termoregulasi : "+tabMode.getValueAt(i,129).toString()+"; Suhu Alat (Celsius) : "+tabMode.getValueAt(i,130).toString()+"; Kelembaban (%) : "+tabMode.getValueAt(i,131).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_termoregulasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,132);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Termoregulasi : "+e);
                        }
                    }

                    //Skor Downes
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
                                                    "\"code\": \"271825005\"," +
                                                    "\"display\": \"Respiratory distress\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skor Downes\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Frekuensi Napas : "+tabMode.getValueAt(i,133).toString()+"; Nilai Frekuensi Napas : "+tabMode.getValueAt(i,134).toString()+"; Retraksi : "+tabMode.getValueAt(i,135).toString()+"; Nilai Retraksi : "+tabMode.getValueAt(i,136).toString()+"; Sianosis : "+tabMode.getValueAt(i,137).toString()+"; Nilai Sianosis : "+tabMode.getValueAt(i,138).toString()+"; Air Entry : "+tabMode.getValueAt(i,139).toString()+"; Nilai Air Entry : "+tabMode.getValueAt(i,140).toString()+"; Merintih : "+tabMode.getValueAt(i,141).toString()+"; Nilai Merintih : "+tabMode.getValueAt(i,142).toString()+"; Total Skor Downes : "+tabMode.getValueAt(i,143).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_downes=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,144);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skor Downes : "+e);
                        }
                    }

                    //Sistem Pernapasan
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
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Pernapasan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pola Napas : "+tabMode.getValueAt(i,145).toString()+"; Suara Napas : "+tabMode.getValueAt(i,146).toString()+"; Episode Apnea : "+tabMode.getValueAt(i,147).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,148).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,149).toString()+"; Setting Alat Bantu Napas : "+tabMode.getValueAt(i,150).toString()+"; ETT : "+tabMode.getValueAt(i,151).toString()+"; Surfaktan : "+tabMode.getValueAt(i,152).toString()+(tabMode.getValueAt(i,153).toString().equals("")?"":", "+tabMode.getValueAt(i,153).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,154);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
                    if(tabMode.getValueAt(i,161).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Irama Jantung : "+tabMode.getValueAt(i,155).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,156).toString()+"; Nadi Femoral : "+tabMode.getValueAt(i,157).toString()+"; Akral : "+tabMode.getValueAt(i,158).toString()+"; Edema : "+tabMode.getValueAt(i,159).toString()+"; Warna/Perfusi Kulit : "+tabMode.getValueAt(i,160).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,161);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Akses Vaskuler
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Akses Vaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("IV Perifer : "+tabMode.getValueAt(i,162).toString()+"; Kateter Vena Umbilikal (UVC) : "+tabMode.getValueAt(i,163).toString()+"; Kateter Arteri Umbilikal (UAC) : "+tabMode.getValueAt(i,164).toString()+"; PICC : "+tabMode.getValueAt(i,165).toString()+"; Lokasi/Tgl/Kedalaman : "+tabMode.getValueAt(i,166).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_akses_vaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,167);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Akses Vaskuler : "+e);
                        }
                    }

                    //Sistem Persyarafan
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Persyarafan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tangis : "+tabMode.getValueAt(i,168).toString()+"; Tonus Otot : "+tabMode.getValueAt(i,169).toString()+"; Ubun-ubun : "+tabMode.getValueAt(i,170).toString()+"; Kejang : "+tabMode.getValueAt(i,171).toString()+(tabMode.getValueAt(i,172).toString().equals("")?"":", "+tabMode.getValueAt(i,172).toString())+"; Refleks Hisap : "+tabMode.getValueAt(i,173).toString()+"; Refleks Menelan : "+tabMode.getValueAt(i,174).toString()+"; Refleks Moro : "+tabMode.getValueAt(i,175).toString()+"; Refleks Rooting : "+tabMode.getValueAt(i,176).toString()+"; Refleks Genggam : "+tabMode.getValueAt(i,177).toString()+"; Pupil : "+tabMode.getValueAt(i,178).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_persyarafan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,179);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Pencernaan
                    if(tabMode.getValueAt(i,186).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Pencernaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Abdomen : "+tabMode.getValueAt(i,180).toString()+"; Bising Usus : "+tabMode.getValueAt(i,181).toString()+"; Muntah : "+tabMode.getValueAt(i,182).toString()+"; Residu Lambung : "+tabMode.getValueAt(i,183).toString()+"; Mekonium Pertama : "+tabMode.getValueAt(i,184).toString()+"; Anus : "+tabMode.getValueAt(i,185).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pencernaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,186);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Nutrisi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Selang : "+tabMode.getValueAt(i,187).toString()+"; Cara Minum : "+tabMode.getValueAt(i,188).toString()+"; Jenis Nutrisi : "+tabMode.getValueAt(i,189).toString()+"; Volume/Frekuensi : "+tabMode.getValueAt(i,190).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_nutrisi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,191);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nutrisi : "+e);
                        }
                    }

                    //Sistem Perkemihan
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
                                                    "\"code\": \"81677-7\"," +
                                                    "\"display\": \"Output assessment panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Perkemihan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BAK : "+tabMode.getValueAt(i,192).toString()+"; Produksi Urin : "+tabMode.getValueAt(i,193).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_perkemihan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,194);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Genitalia
                    if(tabMode.getValueAt(i,197).toString().equals("")){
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
                                                    "\"code\": \"11400-9\"," +
                                                    "\"display\": \"Physical findings of Genitalia Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Genitalia\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Genitalia : "+tabMode.getValueAt(i,195).toString()+(tabMode.getValueAt(i,196).toString().equals("")?"":", "+tabMode.getValueAt(i,196).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_genitalia=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,197);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Genitalia : "+e);
                        }
                    }

                    //Sistem Integumen
                    if(tabMode.getValueAt(i,204).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Integumen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Kulit : "+tabMode.getValueAt(i,198).toString()+"; Ikterik (Kramer) : "+tabMode.getValueAt(i,199).toString()+"; Fototerapi : "+tabMode.getValueAt(i,200).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,201).toString()+"; Kulit : "+tabMode.getValueAt(i,202).toString()+"; Risiko Luka Tekan/Alat : "+tabMode.getValueAt(i,203).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,204);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
                    if(tabMode.getValueAt(i,207).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gerakan : "+tabMode.getValueAt(i,205).toString()+"; Kelainan/Trauma Lahir : "+tabMode.getValueAt(i,206).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,207);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Kondisi Psikologis Orang Tua
                    if(tabMode.getValueAt(i,211).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kondisi Psikologis Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi Psikologis Orang Tua : "+tabMode.getValueAt(i,208).toString()+(tabMode.getValueAt(i,209).toString().equals("")?"":", "+tabMode.getValueAt(i,209).toString())+"; Menerima Kondisi Bayi : "+tabMode.getValueAt(i,210).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,211);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                        }
                    }

                    //Hubungan Keluarga dan Bonding
                    if(tabMode.getValueAt(i,215).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Hubungan Keluarga dan Bonding\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bonding Ibu-Bayi : "+tabMode.getValueAt(i,212).toString()+"; Ibu Dirawat Di : "+tabMode.getValueAt(i,213).toString()+"; Hubungan Keluarga : "+tabMode.getValueAt(i,214).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_hubungan_keluarga=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,215);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga dan Bonding : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(tabMode.getValueAt(i,220).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Spiritual dan Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,216).toString()+(tabMode.getValueAt(i,217).toString().equals("")?"":", "+tabMode.getValueAt(i,217).toString())+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,218).toString()+(tabMode.getValueAt(i,219).toString().equals("")?"":", "+tabMode.getValueAt(i,219).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_spiritual=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,220);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
                    if(tabMode.getValueAt(i,223).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kendala Biaya\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,221).toString()+(tabMode.getValueAt(i,222).toString().equals("")?"":", "+tabMode.getValueAt(i,222).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_biaya=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,223);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(tabMode.getValueAt(i,225).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Laboratorium\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,224).toString().equals("")?"-":tabMode.getValueAt(i,224).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_laboratorium=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,225);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(tabMode.getValueAt(i,227).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Radiologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,226).toString().equals("")?"-":tabMode.getValueAt(i,226).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_radiologi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,227);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Kebutuhan Penerjemah
                    if(tabMode.getValueAt(i,230).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kebutuhan Penerjemah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Perlu Penerjemah : "+tabMode.getValueAt(i,228).toString()+(tabMode.getValueAt(i,229).toString().equals("")?"":", "+tabMode.getValueAt(i,229).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_penerjemah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,230);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
                    if(tabMode.getValueAt(i,232).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Pendidikan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,231).toString().equals("")?"-":tabMode.getValueAt(i,231).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pendidikan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,232);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Hambatan Edukasi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Hambatan Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bahasa : "+tabMode.getValueAt(i,233).toString()+"; Cemas : "+tabMode.getValueAt(i,234).toString()+"; Kognitif : "+tabMode.getValueAt(i,235).toString()+"; Pendengaran : "+tabMode.getValueAt(i,236).toString()+"; Penglihatan : "+tabMode.getValueAt(i,237).toString()+"; Emosi : "+tabMode.getValueAt(i,238).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,239).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,240).toString()+"; Lain-lain : "+tabMode.getValueAt(i,241).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,242);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Edukasi : "+e);
                        }
                    }

                    //Cara Belajar Yang Disukai
                    if(tabMode.getValueAt(i,249).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Cara Belajar Yang Disukai\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Menulis : "+tabMode.getValueAt(i,243).toString()+"; Diskusi : "+tabMode.getValueAt(i,244).toString()+"; Mendengar : "+tabMode.getValueAt(i,245).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,246).toString()+"; Membaca : "+tabMode.getValueAt(i,247).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,248).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_cara_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,249);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                        }
                    }

                    //Informasi Yang Diperlukan
                    if(tabMode.getValueAt(i,257).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Informasi Yang Diperlukan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi/Penyakit Bayi : "+tabMode.getValueAt(i,250).toString()+"; Pemberian ASI/ASI Perah : "+tabMode.getValueAt(i,251).toString()+"; Perawatan Metode Kanguru : "+tabMode.getValueAt(i,252).toString()+"; Perawatan Tali Pusat : "+tabMode.getValueAt(i,253).toString()+"; Pencegahan Infeksi/Cuci Tangan : "+tabMode.getValueAt(i,254).toString()+"; Tanda Bahaya Bayi Baru Lahir : "+tabMode.getValueAt(i,255).toString()+"; Lain-lain : "+tabMode.getValueAt(i,256).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,257);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diperlukan : "+e);
                        }
                    }

                    //Pencegahan Risiko Jatuh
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
                                                    "\"code\": \"386296001\"," +
                                                    "\"display\": \"Fall prevention\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Pencegahan Risiko Jatuh\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pintu/Jendela Inkubator Tertutup & Terkunci : "+tabMode.getValueAt(i,258).toString()+"; Pagar Box Bayi Terpasang : "+tabMode.getValueAt(i,259).toString()+"; Bayi Tidak Ditinggal Saat Inkubator/Box Terbuka : "+tabMode.getValueAt(i,260).toString()+"; Penanda Risiko Jatuh : "+tabMode.getValueAt(i,261).toString()+"; Edukasi Pencegahan Jatuh : "+tabMode.getValueAt(i,262).toString()+"; Lain-lain : "+tabMode.getValueAt(i,263).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,264);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pencegahan Risiko Jatuh : "+e);
                        }
                    }

                    //Skrining Gizi Neonatus
                    if(tabMode.getValueAt(i,278).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skrining Gizi Neonatus\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BBLR/Prematur : "+tabMode.getValueAt(i,265).toString()+"; Nilai BBLR/Prematur : "+tabMode.getValueAt(i,266).toString()+"; Puasa/Parenteral : "+tabMode.getValueAt(i,267).toString()+"; Nilai Puasa/Parenteral : "+tabMode.getValueAt(i,268).toString()+"; Intoleransi Minum/Penurunan BB : "+tabMode.getValueAt(i,269).toString()+"; Nilai Intoleransi Minum/Penurunan BB : "+tabMode.getValueAt(i,270).toString()+"; Penyakit Berat/Kelainan Kongenital : "+tabMode.getValueAt(i,271).toString()+"; Nilai Penyakit Berat/Kelainan Kongenital : "+tabMode.getValueAt(i,272).toString()+"; Total Skor : "+tabMode.getValueAt(i,273).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,274).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,275).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,276).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,277).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,278);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi Neonatus : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(tabMode.getValueAt(i,324).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skrining Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alat Ukur : "+tabMode.getValueAt(i,279).toString()+(tabMode.getValueAt(i,279).toString().equals("NIPS")?"; Ekspresi Wajah : "+tabMode.getValueAt(i,280).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,281).toString()+"; Tangisan : "+tabMode.getValueAt(i,282).toString()+"; Nilai Tangisan : "+tabMode.getValueAt(i,283).toString()+"; Pola Napas : "+tabMode.getValueAt(i,284).toString()+"; Nilai Pola Napas : "+tabMode.getValueAt(i,285).toString()+"; Lengan : "+tabMode.getValueAt(i,286).toString()+"; Nilai Lengan : "+tabMode.getValueAt(i,287).toString()+"; Tungkai : "+tabMode.getValueAt(i,288).toString()+"; Nilai Tungkai : "+tabMode.getValueAt(i,289).toString()+"; Tingkat Kesadaran : "+tabMode.getValueAt(i,290).toString()+"; Nilai Tingkat Kesadaran : "+tabMode.getValueAt(i,291).toString()+"; Total Skor NIPS : "+tabMode.getValueAt(i,292).toString():(tabMode.getValueAt(i,279).toString().equals("PIPP-R")?"; Perubahan Frekuensi Jantung : "+tabMode.getValueAt(i,293).toString()+"; Nilai Perubahan Frekuensi Jantung : "+tabMode.getValueAt(i,294).toString()+"; Penurunan Saturasi Oksigen : "+tabMode.getValueAt(i,295).toString()+"; Nilai Penurunan Saturasi Oksigen : "+tabMode.getValueAt(i,296).toString()+"; Kerutan Dahi : "+tabMode.getValueAt(i,297).toString()+"; Nilai Kerutan Dahi : "+tabMode.getValueAt(i,298).toString()+"; Mata Terpejam Kuat : "+tabMode.getValueAt(i,299).toString()+"; Nilai Mata Terpejam Kuat : "+tabMode.getValueAt(i,300).toString()+"; Lipatan Nasolabial : "+tabMode.getValueAt(i,301).toString()+"; Nilai Lipatan Nasolabial : "+tabMode.getValueAt(i,302).toString()+"; Usia Gestasi : "+tabMode.getValueAt(i,303).toString()+"; Nilai Usia Gestasi : "+tabMode.getValueAt(i,304).toString()+"; Status Perilaku Awal : "+tabMode.getValueAt(i,305).toString()+"; Nilai Status Perilaku Awal : "+tabMode.getValueAt(i,306).toString()+"; Total Skor PIPP-R : "+tabMode.getValueAt(i,307).toString():"; Menangis/Rewel : "+tabMode.getValueAt(i,308).toString()+"; Nilai Menangis/Rewel : "+tabMode.getValueAt(i,309).toString()+"; Perilaku : "+tabMode.getValueAt(i,310).toString()+"; Nilai Perilaku : "+tabMode.getValueAt(i,311).toString()+"; Ekspresi Wajah : "+tabMode.getValueAt(i,312).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,313).toString()+"; Ekstremitas/Tonus : "+tabMode.getValueAt(i,314).toString()+"; Nilai Ekstremitas/Tonus : "+tabMode.getValueAt(i,315).toString()+"; Tanda Vital : "+tabMode.getValueAt(i,316).toString()+"; Nilai Tanda Vital : "+tabMode.getValueAt(i,317).toString()+"; Koreksi Prematur : "+tabMode.getValueAt(i,318).toString()+"; Nilai Koreksi Prematur : "+tabMode.getValueAt(i,319).toString()+"; Total Skor Nyeri N-PASS : "+tabMode.getValueAt(i,320).toString()+"; Total Skor Sedasi N-PASS : "+tabMode.getValueAt(i,321).toString()))+"; Lokasi/Sumber Nyeri : "+tabMode.getValueAt(i,322).toString()+"; Tindakan : "+tabMode.getValueAt(i,323).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,324);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if((tabMode.getValueAt(i,326).toString().equals("")||tabMode.getValueAt(i,326).toString().equals("-"))&&(!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,325).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,326);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Diagnosis Medis
                    if((tabMode.getValueAt(i,17).toString().equals("")||tabMode.getValueAt(i,17).toString().equals("-"))&&(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))){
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
                                            "\"text\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosis Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,17).toString()).append("\"},");
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif_neonatus.kode_masalah,master_masalah_keperawatan_intensif_neonatus.nama_masalah,penilaian_awal_keperawatan_intensif_neonatus_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_neonatus_masalah inner join master_masalah_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah=master_masalah_keperawatan_intensif_neonatus.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah"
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
                                        simpanID("penilaian_awal_keperawatan_intensif_neonatus_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                                "select penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana,master_rencana_keperawatan_intensif_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_intensif_neonatus_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_neonatus_rencana inner join master_rencana_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana=master_rencana_keperawatan_intensif_neonatus.kode_rencana "+
                                "where master_rencana_keperawatan_intensif_neonatus.kode_masalah=? and penilaian_awal_keperawatan_intensif_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana"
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
                                                simpanID("penilaian_awal_keperawatan_intensif_neonatus_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                    //Composition Pengkajian Awal Keperawatan Intensif Neonatus
                    if((!(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))||(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("-")))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,43).toString().equals("")&&!tabMode.getValueAt(i,45).toString().equals("")&&!tabMode.getValueAt(i,49).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,72).toString().equals("")&&!tabMode.getValueAt(i,79).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,109).toString().equals("")&&!tabMode.getValueAt(i,112).toString().equals("")&&!tabMode.getValueAt(i,132).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,154).toString().equals("")&&!tabMode.getValueAt(i,161).toString().equals("")&&!tabMode.getValueAt(i,167).toString().equals("")&&!tabMode.getValueAt(i,179).toString().equals("")&&!tabMode.getValueAt(i,186).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,197).toString().equals("")&&!tabMode.getValueAt(i,204).toString().equals("")&&!tabMode.getValueAt(i,207).toString().equals("")&&!tabMode.getValueAt(i,211).toString().equals("")&&!tabMode.getValueAt(i,215).toString().equals("")&&!tabMode.getValueAt(i,220).toString().equals("")&&!tabMode.getValueAt(i,223).toString().equals("")&&!tabMode.getValueAt(i,225).toString().equals("")&&!tabMode.getValueAt(i,227).toString().equals("")&&!tabMode.getValueAt(i,230).toString().equals("")&&!tabMode.getValueAt(i,232).toString().equals("")&&!tabMode.getValueAt(i,242).toString().equals("")&&!tabMode.getValueAt(i,249).toString().equals("")&&!tabMode.getValueAt(i,257).toString().equals("")&&!tabMode.getValueAt(i,264).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,324).toString().equals("")&&(!(!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))||(!tabMode.getValueAt(i,326).toString().equals("")&&!tabMode.getValueAt(i,326).toString().equals("-")))&&tabMode.getValueAt(i,327).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,61).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,61).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,63).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,63).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,65).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,65).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,91).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,91).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,93).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,93).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,95).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,95).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,97).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,97).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,99).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,99).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,101).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,101).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,114).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,114).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,116).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,116).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,118).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,118).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,120).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,120).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,122).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,122).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,124).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,124).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,126).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,126).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,128).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,128).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))&&!tabMode.getValueAt(i,326).toString().equals("")&&!tabMode.getValueAt(i,326).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,326).toString()).append("\"},");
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Neonatus\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kehamilan Ibu (Prenatal)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,43).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,45).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,49).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Riwayat Persalinan (Intranatal)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,72).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Faktor Risiko Infeksi (Sepsis)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,79).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Maturitas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,109).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,112).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,132).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,154).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,161).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,167).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,179).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,186).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,197).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,204).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,207).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi Orang Tua\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,211).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,215).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,220).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,223).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,225).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,227).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,230).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,232).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,242).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,249).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,257).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,264).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,278).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,324).toString()+"\"}" +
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
                                if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,327);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Neonatus : "+e);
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

                    //Asal Pasien dan Cara Masuk
                    if(!tabMode.getValueAt(i,12).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,12).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Asal Pasien dan Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Asal Pasien : "+tabMode.getValueAt(i,9).toString()+(tabMode.getValueAt(i,10).toString().equals("")?"":", "+tabMode.getValueAt(i,10).toString())+"; Cara Masuk : "+tabMode.getValueAt(i,11).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,12).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                        }
                    }

                    //Informasi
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
                                                    "\"code\": \"8674-4\"," +
                                                    "\"display\": \"History source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Informasi Dari : "+tabMode.getValueAt(i,13).toString()+(tabMode.getValueAt(i,14).toString().equals("")?"":", "+tabMode.getValueAt(i,14).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,15).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Alasan Masuk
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
                                                    "\"code\": \"104889-1\"," +
                                                    "\"display\": \"Admission reason Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Alasan Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Alasan Masuk : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Kehamilan
                    if(!tabMode.getValueAt(i,28).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,28).toString()+"\"," +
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Riwayat Kehamilan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,22).toString()+"; P : "+tabMode.getValueAt(i,23).toString()+"; A : "+tabMode.getValueAt(i,24).toString()+"; Usia Kehamilan (Minggu) : "+tabMode.getValueAt(i,25).toString()+"; ANC : "+tabMode.getValueAt(i,26).toString()+"; Tempat ANC : "+tabMode.getValueAt(i,27).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,28).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                        }
                    }

                    //Penyakit Ibu Selama Hamil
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Penyakit Ibu Selama Hamil\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("DM/DM Gestasional : "+tabMode.getValueAt(i,29).toString()+"; Hipertensi/Preeklamsia : "+tabMode.getValueAt(i,30).toString()+"; Jantung : "+tabMode.getValueAt(i,31).toString()+"; Asma : "+tabMode.getValueAt(i,32).toString()+"; TBC : "+tabMode.getValueAt(i,33).toString()+"; Hepatitis B : "+tabMode.getValueAt(i,34).toString()+"; HIV : "+tabMode.getValueAt(i,35).toString()+"; Sifilis : "+tabMode.getValueAt(i,36).toString()+"; Infeksi Saluran Kemih : "+tabMode.getValueAt(i,37).toString()+"; Lain-lain : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,39).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyakit Ibu Selama Hamil : "+e);
                        }
                    }

                    //Obat Ibu Selama Hamil
                    if(!tabMode.getValueAt(i,43).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,43).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Obat Ibu Selama Hamil\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat Selama Hamil : "+tabMode.getValueAt(i,40).toString()+"; Steroid Antenatal : "+tabMode.getValueAt(i,41).toString()+"; MgSO4 : "+tabMode.getValueAt(i,42).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,43).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Obat Ibu Selama Hamil : "+e);
                        }
                    }

                    //Golongan Darah Ibu
                    if(!tabMode.getValueAt(i,45).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,45).toString()+"\"," +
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
                                                    "\"code\": \"882-1\"," +
                                                    "\"display\": \"ABO and Rh group [Type] in Blood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Golongan Darah Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,44).toString().equals("")?"-":tabMode.getValueAt(i,44).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,45).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah Ibu : "+e);
                        }
                    }

                    //Kebiasaan Ibu
                    if(!tabMode.getValueAt(i,49).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,49).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kebiasaan Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Merokok : "+tabMode.getValueAt(i,46).toString()+"; Alkohol : "+tabMode.getValueAt(i,47).toString()+"; Narkoba : "+tabMode.getValueAt(i,48).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,49).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                        }
                    }

                    //Riwayat Persalinan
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
                                                    "\"code\": \"68665-9\"," +
                                                    "\"display\": \"Developmental-Behavioral Pediatrics History and Physical Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Riwayat Persalinan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Jam Lahir : "+tabMode.getValueAt(i,50).toString()+"; Tempat Lahir : "+tabMode.getValueAt(i,51).toString()+"; Kelahiran : "+tabMode.getValueAt(i,52).toString()+"; Presentasi : "+tabMode.getValueAt(i,53).toString()+"; Cara Persalinan : "+tabMode.getValueAt(i,54).toString()+"; Indikasi : "+tabMode.getValueAt(i,55).toString()+"; Air Ketuban : "+tabMode.getValueAt(i,56).toString()+"; KPD : "+tabMode.getValueAt(i,57).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,59).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Persalinan : "+e);
                        }
                    }

                    //APGAR Menit 1
                    if(!tabMode.getValueAt(i,61).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,60).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,61).toString()+"\"," +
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
                                                    "\"code\": \"9272-6\"," +
                                                    "\"display\": \"1 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 1\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,60).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,61).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 1 : "+e);
                        }
                    }

                    //APGAR Menit 5
                    if(!tabMode.getValueAt(i,63).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,62).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,63).toString()+"\"," +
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
                                                    "\"code\": \"9274-2\"," +
                                                    "\"display\": \"5 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 5\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,62).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,63).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 5 : "+e);
                        }
                    }

                    //APGAR Menit 10
                    if(!tabMode.getValueAt(i,65).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,64).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,65).toString()+"\"," +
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
                                                    "\"code\": \"9271-8\"," +
                                                    "\"display\": \"10 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Menit 10\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,64).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,65).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR Menit 10 : "+e);
                        }
                    }

                    //Resusitasi Saat Lahir
                    if(!tabMode.getValueAt(i,72).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,72).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Resusitasi Saat Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Langkah Awal : "+tabMode.getValueAt(i,66).toString()+"; VTP : "+tabMode.getValueAt(i,67).toString()+"; CPAP Kamar Bersalin : "+tabMode.getValueAt(i,68).toString()+"; Intubasi : "+tabMode.getValueAt(i,69).toString()+"; Kompresi Dada : "+tabMode.getValueAt(i,70).toString()+"; Obat/Adrenalin : "+tabMode.getValueAt(i,71).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,72).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Resusitasi Saat Lahir : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi Mayor
                    if(!tabMode.getValueAt(i,79).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,79).toString()+"\"," +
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
                                                    "\"code\": \"225338004\"," +
                                                    "\"display\": \"Risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Faktor Risiko Infeksi Mayor\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ibu Demam >= 38 Derajat Celsius : "+tabMode.getValueAt(i,73).toString()+"; KPD > 24 Jam : "+tabMode.getValueAt(i,74).toString()+"; Ketuban Hijau/Berbau : "+tabMode.getValueAt(i,75).toString()+"; Korioamnionitis : "+tabMode.getValueAt(i,76).toString()+"; Fetal Distress (DJJ > 160 x/mnt) : "+tabMode.getValueAt(i,77).toString()+"; Jumlah Faktor Mayor : "+tabMode.getValueAt(i,78).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,79).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi Mayor : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi Minor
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"225338004\"," +
                                                    "\"display\": \"Risk assessment\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Faktor Risiko Infeksi Minor\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("KPD > 12 Jam : "+tabMode.getValueAt(i,80).toString()+"; Asfiksia (APGAR 1 < 5) : "+tabMode.getValueAt(i,81).toString()+"; BBLR (< 2500 g) : "+tabMode.getValueAt(i,82).toString()+"; Kehamilan < 37 Minggu : "+tabMode.getValueAt(i,83).toString()+"; Gemelli : "+tabMode.getValueAt(i,84).toString()+"; Keputihan Tak Diobati : "+tabMode.getValueAt(i,85).toString()+"; Ibu ISK/Tersangka : "+tabMode.getValueAt(i,86).toString()+"; Ibu Suhu > 37,5 Derajat Celsius : "+tabMode.getValueAt(i,87).toString()+"; Jumlah Faktor Minor : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,89).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi Minor : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(!tabMode.getValueAt(i,91).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,90).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,91).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,90).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,91).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Berat Badan Sekarang
                    if(!tabMode.getValueAt(i,93).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,92).toString()).equals("")){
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
                                            "\"text\": \"Berat Badan Sekarang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,92).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,93).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Sekarang : "+e);
                        }
                    }

                    //Panjang Badan
                    if(!tabMode.getValueAt(i,95).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,94).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,95).toString()+"\"," +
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
                                            "\"text\": \"Panjang Badan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,94).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,95).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(!tabMode.getValueAt(i,97).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,96).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,97).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,96).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,97).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
                    if(!tabMode.getValueAt(i,99).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,98).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,99).toString()+"\"," +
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
                                                    "\"code\": \"8279-2\"," +
                                                    "\"display\": \"Chest Circumference at nipple line\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Dada\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,98).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,99).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Lingkar Perut
                    if(!tabMode.getValueAt(i,101).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,100).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,101).toString()+"\"," +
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
                                                    "\"code\": \"8280-0\"," +
                                                    "\"display\": \"Waist Circumference at umbilicus by Tape measure\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Perut\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,100).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,101).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut : "+e);
                        }
                    }

                    //Maturitas dan Pertumbuhan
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
                                                    "\"code\": \"18185-9\"," +
                                                    "\"display\": \"Gestational age\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Maturitas dan Pertumbuhan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Usia Gestasi Ballard (Minggu) : "+tabMode.getValueAt(i,102).toString()+"; Masa Gestasi : "+tabMode.getValueAt(i,103).toString()+"; Pertumbuhan : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,105).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Maturitas dan Pertumbuhan : "+e);
                        }
                    }

                    //Golongan Darah Bayi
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
                                                    "\"code\": \"882-1\"," +
                                                    "\"display\": \"ABO and Rh group [Type] in Blood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Golongan Darah Bayi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,106).toString().equals("")?"-":tabMode.getValueAt(i,106).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,107).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah Bayi : "+e);
                        }
                    }

                    //Kelainan Kongenital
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"276654001\"," +
                                                    "\"display\": \"Congenital malformation\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kelainan Kongenital\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Kelainan Kongenital : "+e);
                        }
                    }

                    //Keadaan Umum
                    if(!tabMode.getValueAt(i,112).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Keadaan Umum : "+tabMode.getValueAt(i,110).toString()+"; Aktivitas : "+tabMode.getValueAt(i,111).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,112).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Umum : "+e);
                        }
                    }

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,114).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,116).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,118).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,118).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,120).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,119).toString())){
                        arrSplit = tabMode.getValueAt(i,119).toString().split("/");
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
                                        "\"id\": \""+tabMode.getValueAt(i,120).toString()+"\"," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,120).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Saturasi Oksigen Pre-Duktal
                    if(!tabMode.getValueAt(i,122).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,121).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,122).toString()+"\"," +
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
                                            "\"text\": \"Saturasi Oksigen Pre-Duktal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,121).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,122).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen Pre-Duktal : "+e);
                        }
                    }

                    //Saturasi Oksigen Post-Duktal
                    if(!tabMode.getValueAt(i,124).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,123).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,124).toString()+"\"," +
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
                                            "\"text\": \"Saturasi Oksigen Post-Duktal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,123).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,124).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen Post-Duktal : "+e);
                        }
                    }

                    //Gula Darah Sewaktu
                    if(!tabMode.getValueAt(i,126).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,125).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,126).toString()+"\"," +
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
                                                    "\"code\": \"41653-7\"," +
                                                    "\"display\": \"Glucose [Mass/volume] in Capillary blood by Glucometer\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Gula Darah Sewaktu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,125).toString()) + "," +
                                            "\"unit\": \"mg/dL\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"mg/dL\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,126).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Gula Darah Sewaktu : "+e);
                        }
                    }

                    //Capillary Refill Time
                    if(!tabMode.getValueAt(i,128).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,127).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,128).toString()+"\"," +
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
                                                    "\"code\": \"44971-0\"," +
                                                    "\"display\": \"Capillary refill [Time]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Capillary Refill Time\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,127).toString()) + "," +
                                            "\"unit\": \"s\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"s\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,128).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Capillary Refill Time : "+e);
                        }
                    }

                    //Termoregulasi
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Termoregulasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Termoregulasi : "+tabMode.getValueAt(i,129).toString()+"; Suhu Alat (Celsius) : "+tabMode.getValueAt(i,130).toString()+"; Kelembaban (%) : "+tabMode.getValueAt(i,131).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,132).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Termoregulasi : "+e);
                        }
                    }

                    //Skor Downes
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
                                                    "\"code\": \"271825005\"," +
                                                    "\"display\": \"Respiratory distress\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skor Downes\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Frekuensi Napas : "+tabMode.getValueAt(i,133).toString()+"; Nilai Frekuensi Napas : "+tabMode.getValueAt(i,134).toString()+"; Retraksi : "+tabMode.getValueAt(i,135).toString()+"; Nilai Retraksi : "+tabMode.getValueAt(i,136).toString()+"; Sianosis : "+tabMode.getValueAt(i,137).toString()+"; Nilai Sianosis : "+tabMode.getValueAt(i,138).toString()+"; Air Entry : "+tabMode.getValueAt(i,139).toString()+"; Nilai Air Entry : "+tabMode.getValueAt(i,140).toString()+"; Merintih : "+tabMode.getValueAt(i,141).toString()+"; Nilai Merintih : "+tabMode.getValueAt(i,142).toString()+"; Total Skor Downes : "+tabMode.getValueAt(i,143).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,144).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skor Downes : "+e);
                        }
                    }

                    //Sistem Pernapasan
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
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Pernapasan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pola Napas : "+tabMode.getValueAt(i,145).toString()+"; Suara Napas : "+tabMode.getValueAt(i,146).toString()+"; Episode Apnea : "+tabMode.getValueAt(i,147).toString()+"; Pernapasan Cuping Hidung : "+tabMode.getValueAt(i,148).toString()+"; Alat Bantu Napas : "+tabMode.getValueAt(i,149).toString()+"; Setting Alat Bantu Napas : "+tabMode.getValueAt(i,150).toString()+"; ETT : "+tabMode.getValueAt(i,151).toString()+"; Surfaktan : "+tabMode.getValueAt(i,152).toString()+(tabMode.getValueAt(i,153).toString().equals("")?"":", "+tabMode.getValueAt(i,153).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,154).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pernapasan : "+e);
                        }
                    }

                    //Sistem Kardiovaskuler
                    if(!tabMode.getValueAt(i,161).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,161).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Irama Jantung : "+tabMode.getValueAt(i,155).toString()+"; Bunyi Jantung : "+tabMode.getValueAt(i,156).toString()+"; Nadi Femoral : "+tabMode.getValueAt(i,157).toString()+"; Akral : "+tabMode.getValueAt(i,158).toString()+"; Edema : "+tabMode.getValueAt(i,159).toString()+"; Warna/Perfusi Kulit : "+tabMode.getValueAt(i,160).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,161).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                        }
                    }

                    //Akses Vaskuler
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Akses Vaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("IV Perifer : "+tabMode.getValueAt(i,162).toString()+"; Kateter Vena Umbilikal (UVC) : "+tabMode.getValueAt(i,163).toString()+"; Kateter Arteri Umbilikal (UAC) : "+tabMode.getValueAt(i,164).toString()+"; PICC : "+tabMode.getValueAt(i,165).toString()+"; Lokasi/Tgl/Kedalaman : "+tabMode.getValueAt(i,166).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,167).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Akses Vaskuler : "+e);
                        }
                    }

                    //Sistem Persyarafan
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Persyarafan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tangis : "+tabMode.getValueAt(i,168).toString()+"; Tonus Otot : "+tabMode.getValueAt(i,169).toString()+"; Ubun-ubun : "+tabMode.getValueAt(i,170).toString()+"; Kejang : "+tabMode.getValueAt(i,171).toString()+(tabMode.getValueAt(i,172).toString().equals("")?"":", "+tabMode.getValueAt(i,172).toString())+"; Refleks Hisap : "+tabMode.getValueAt(i,173).toString()+"; Refleks Menelan : "+tabMode.getValueAt(i,174).toString()+"; Refleks Moro : "+tabMode.getValueAt(i,175).toString()+"; Refleks Rooting : "+tabMode.getValueAt(i,176).toString()+"; Refleks Genggam : "+tabMode.getValueAt(i,177).toString()+"; Pupil : "+tabMode.getValueAt(i,178).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,179).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Persyarafan : "+e);
                        }
                    }

                    //Sistem Pencernaan
                    if(!tabMode.getValueAt(i,186).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,186).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Pencernaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Abdomen : "+tabMode.getValueAt(i,180).toString()+"; Bising Usus : "+tabMode.getValueAt(i,181).toString()+"; Muntah : "+tabMode.getValueAt(i,182).toString()+"; Residu Lambung : "+tabMode.getValueAt(i,183).toString()+"; Mekonium Pertama : "+tabMode.getValueAt(i,184).toString()+"; Anus : "+tabMode.getValueAt(i,185).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,186).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Pencernaan : "+e);
                        }
                    }

                    //Nutrisi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Selang : "+tabMode.getValueAt(i,187).toString()+"; Cara Minum : "+tabMode.getValueAt(i,188).toString()+"; Jenis Nutrisi : "+tabMode.getValueAt(i,189).toString()+"; Volume/Frekuensi : "+tabMode.getValueAt(i,190).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,191).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nutrisi : "+e);
                        }
                    }

                    //Sistem Perkemihan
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
                                                    "\"code\": \"81677-7\"," +
                                                    "\"display\": \"Output assessment panel\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Perkemihan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BAK : "+tabMode.getValueAt(i,192).toString()+"; Produksi Urin : "+tabMode.getValueAt(i,193).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,194).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Perkemihan : "+e);
                        }
                    }

                    //Genitalia
                    if(!tabMode.getValueAt(i,197).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,197).toString()+"\"," +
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
                                                    "\"code\": \"11400-9\"," +
                                                    "\"display\": \"Physical findings of Genitalia Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Genitalia\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Genitalia : "+tabMode.getValueAt(i,195).toString()+(tabMode.getValueAt(i,196).toString().equals("")?"":", "+tabMode.getValueAt(i,196).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,197).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Genitalia : "+e);
                        }
                    }

                    //Sistem Integumen
                    if(!tabMode.getValueAt(i,204).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,204).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Integumen\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Kulit : "+tabMode.getValueAt(i,198).toString()+"; Ikterik (Kramer) : "+tabMode.getValueAt(i,199).toString()+"; Fototerapi : "+tabMode.getValueAt(i,200).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,201).toString()+"; Kulit : "+tabMode.getValueAt(i,202).toString()+"; Risiko Luka Tekan/Alat : "+tabMode.getValueAt(i,203).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,204).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Integumen : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
                    if(!tabMode.getValueAt(i,207).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,207).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Sistem Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gerakan : "+tabMode.getValueAt(i,205).toString()+"; Kelainan/Trauma Lahir : "+tabMode.getValueAt(i,206).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,207).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Kondisi Psikologis Orang Tua
                    if(!tabMode.getValueAt(i,211).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,211).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kondisi Psikologis Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi Psikologis Orang Tua : "+tabMode.getValueAt(i,208).toString()+(tabMode.getValueAt(i,209).toString().equals("")?"":", "+tabMode.getValueAt(i,209).toString())+"; Menerima Kondisi Bayi : "+tabMode.getValueAt(i,210).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,211).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                        }
                    }

                    //Hubungan Keluarga dan Bonding
                    if(!tabMode.getValueAt(i,215).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,215).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Hubungan Keluarga dan Bonding\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bonding Ibu-Bayi : "+tabMode.getValueAt(i,212).toString()+"; Ibu Dirawat Di : "+tabMode.getValueAt(i,213).toString()+"; Hubungan Keluarga : "+tabMode.getValueAt(i,214).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,215).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hubungan Keluarga dan Bonding : "+e);
                        }
                    }

                    //Spiritual dan Nilai Kepercayaan
                    if(!tabMode.getValueAt(i,220).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,220).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Spiritual dan Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kebutuhan Spiritual : "+tabMode.getValueAt(i,216).toString()+(tabMode.getValueAt(i,217).toString().equals("")?"":", "+tabMode.getValueAt(i,217).toString())+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,218).toString()+(tabMode.getValueAt(i,219).toString().equals("")?"":", "+tabMode.getValueAt(i,219).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,220).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Kendala Biaya
                    if(!tabMode.getValueAt(i,223).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,223).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kendala Biaya\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kendala Biaya : "+tabMode.getValueAt(i,221).toString()+(tabMode.getValueAt(i,222).toString().equals("")?"":", "+tabMode.getValueAt(i,222).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,223).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kendala Biaya : "+e);
                        }
                    }

                    //Laboratorium
                    if(!tabMode.getValueAt(i,225).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,225).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Laboratorium\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,224).toString().equals("")?"-":tabMode.getValueAt(i,224).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,225).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Radiologi
                    if(!tabMode.getValueAt(i,227).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,227).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Radiologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,226).toString().equals("")?"-":tabMode.getValueAt(i,226).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,227).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Radiologi : "+e);
                        }
                    }

                    //Kebutuhan Penerjemah
                    if(!tabMode.getValueAt(i,230).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,230).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Kebutuhan Penerjemah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Perlu Penerjemah : "+tabMode.getValueAt(i,228).toString()+(tabMode.getValueAt(i,229).toString().equals("")?"":", "+tabMode.getValueAt(i,229).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,230).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
                    if(!tabMode.getValueAt(i,232).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,232).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Pendidikan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,231).toString().equals("")?"-":tabMode.getValueAt(i,231).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,232).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Hambatan Edukasi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Hambatan Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bahasa : "+tabMode.getValueAt(i,233).toString()+"; Cemas : "+tabMode.getValueAt(i,234).toString()+"; Kognitif : "+tabMode.getValueAt(i,235).toString()+"; Pendengaran : "+tabMode.getValueAt(i,236).toString()+"; Penglihatan : "+tabMode.getValueAt(i,237).toString()+"; Emosi : "+tabMode.getValueAt(i,238).toString()+"; Buta Huruf : "+tabMode.getValueAt(i,239).toString()+"; Budaya/Spiritual/Agama : "+tabMode.getValueAt(i,240).toString()+"; Lain-lain : "+tabMode.getValueAt(i,241).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,242).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Edukasi : "+e);
                        }
                    }

                    //Cara Belajar Yang Disukai
                    if(!tabMode.getValueAt(i,249).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,249).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Cara Belajar Yang Disukai\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Menulis : "+tabMode.getValueAt(i,243).toString()+"; Diskusi : "+tabMode.getValueAt(i,244).toString()+"; Mendengar : "+tabMode.getValueAt(i,245).toString()+"; Demonstrasi : "+tabMode.getValueAt(i,246).toString()+"; Membaca : "+tabMode.getValueAt(i,247).toString()+"; Audio/Visual : "+tabMode.getValueAt(i,248).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,249).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                        }
                    }

                    //Informasi Yang Diperlukan
                    if(!tabMode.getValueAt(i,257).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,257).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Informasi Yang Diperlukan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi/Penyakit Bayi : "+tabMode.getValueAt(i,250).toString()+"; Pemberian ASI/ASI Perah : "+tabMode.getValueAt(i,251).toString()+"; Perawatan Metode Kanguru : "+tabMode.getValueAt(i,252).toString()+"; Perawatan Tali Pusat : "+tabMode.getValueAt(i,253).toString()+"; Pencegahan Infeksi/Cuci Tangan : "+tabMode.getValueAt(i,254).toString()+"; Tanda Bahaya Bayi Baru Lahir : "+tabMode.getValueAt(i,255).toString()+"; Lain-lain : "+tabMode.getValueAt(i,256).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,257).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi Yang Diperlukan : "+e);
                        }
                    }

                    //Pencegahan Risiko Jatuh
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
                                                    "\"code\": \"386296001\"," +
                                                    "\"display\": \"Fall prevention\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Pencegahan Risiko Jatuh\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pintu/Jendela Inkubator Tertutup & Terkunci : "+tabMode.getValueAt(i,258).toString()+"; Pagar Box Bayi Terpasang : "+tabMode.getValueAt(i,259).toString()+"; Bayi Tidak Ditinggal Saat Inkubator/Box Terbuka : "+tabMode.getValueAt(i,260).toString()+"; Penanda Risiko Jatuh : "+tabMode.getValueAt(i,261).toString()+"; Edukasi Pencegahan Jatuh : "+tabMode.getValueAt(i,262).toString()+"; Lain-lain : "+tabMode.getValueAt(i,263).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,264).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pencegahan Risiko Jatuh : "+e);
                        }
                    }

                    //Skrining Gizi Neonatus
                    if(!tabMode.getValueAt(i,278).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,278).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skrining Gizi Neonatus\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BBLR/Prematur : "+tabMode.getValueAt(i,265).toString()+"; Nilai BBLR/Prematur : "+tabMode.getValueAt(i,266).toString()+"; Puasa/Parenteral : "+tabMode.getValueAt(i,267).toString()+"; Nilai Puasa/Parenteral : "+tabMode.getValueAt(i,268).toString()+"; Intoleransi Minum/Penurunan BB : "+tabMode.getValueAt(i,269).toString()+"; Nilai Intoleransi Minum/Penurunan BB : "+tabMode.getValueAt(i,270).toString()+"; Penyakit Berat/Kelainan Kongenital : "+tabMode.getValueAt(i,271).toString()+"; Nilai Penyakit Berat/Kelainan Kongenital : "+tabMode.getValueAt(i,272).toString()+"; Total Skor : "+tabMode.getValueAt(i,273).toString()+"; Diberitahukan Ke Gizi : "+tabMode.getValueAt(i,274).toString()+"; Jam Diberitahukan : "+tabMode.getValueAt(i,275).toString()+"; Dibaca Ahli Gizi : "+tabMode.getValueAt(i,276).toString()+"; Jam Dibaca : "+tabMode.getValueAt(i,277).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,278).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi Neonatus : "+e);
                        }
                    }

                    //Skrining Nyeri
                    if(!tabMode.getValueAt(i,324).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,324).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Intensif Neonatus - Skrining Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alat Ukur : "+tabMode.getValueAt(i,279).toString()+(tabMode.getValueAt(i,279).toString().equals("NIPS")?"; Ekspresi Wajah : "+tabMode.getValueAt(i,280).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,281).toString()+"; Tangisan : "+tabMode.getValueAt(i,282).toString()+"; Nilai Tangisan : "+tabMode.getValueAt(i,283).toString()+"; Pola Napas : "+tabMode.getValueAt(i,284).toString()+"; Nilai Pola Napas : "+tabMode.getValueAt(i,285).toString()+"; Lengan : "+tabMode.getValueAt(i,286).toString()+"; Nilai Lengan : "+tabMode.getValueAt(i,287).toString()+"; Tungkai : "+tabMode.getValueAt(i,288).toString()+"; Nilai Tungkai : "+tabMode.getValueAt(i,289).toString()+"; Tingkat Kesadaran : "+tabMode.getValueAt(i,290).toString()+"; Nilai Tingkat Kesadaran : "+tabMode.getValueAt(i,291).toString()+"; Total Skor NIPS : "+tabMode.getValueAt(i,292).toString():(tabMode.getValueAt(i,279).toString().equals("PIPP-R")?"; Perubahan Frekuensi Jantung : "+tabMode.getValueAt(i,293).toString()+"; Nilai Perubahan Frekuensi Jantung : "+tabMode.getValueAt(i,294).toString()+"; Penurunan Saturasi Oksigen : "+tabMode.getValueAt(i,295).toString()+"; Nilai Penurunan Saturasi Oksigen : "+tabMode.getValueAt(i,296).toString()+"; Kerutan Dahi : "+tabMode.getValueAt(i,297).toString()+"; Nilai Kerutan Dahi : "+tabMode.getValueAt(i,298).toString()+"; Mata Terpejam Kuat : "+tabMode.getValueAt(i,299).toString()+"; Nilai Mata Terpejam Kuat : "+tabMode.getValueAt(i,300).toString()+"; Lipatan Nasolabial : "+tabMode.getValueAt(i,301).toString()+"; Nilai Lipatan Nasolabial : "+tabMode.getValueAt(i,302).toString()+"; Usia Gestasi : "+tabMode.getValueAt(i,303).toString()+"; Nilai Usia Gestasi : "+tabMode.getValueAt(i,304).toString()+"; Status Perilaku Awal : "+tabMode.getValueAt(i,305).toString()+"; Nilai Status Perilaku Awal : "+tabMode.getValueAt(i,306).toString()+"; Total Skor PIPP-R : "+tabMode.getValueAt(i,307).toString():"; Menangis/Rewel : "+tabMode.getValueAt(i,308).toString()+"; Nilai Menangis/Rewel : "+tabMode.getValueAt(i,309).toString()+"; Perilaku : "+tabMode.getValueAt(i,310).toString()+"; Nilai Perilaku : "+tabMode.getValueAt(i,311).toString()+"; Ekspresi Wajah : "+tabMode.getValueAt(i,312).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,313).toString()+"; Ekstremitas/Tonus : "+tabMode.getValueAt(i,314).toString()+"; Nilai Ekstremitas/Tonus : "+tabMode.getValueAt(i,315).toString()+"; Tanda Vital : "+tabMode.getValueAt(i,316).toString()+"; Nilai Tanda Vital : "+tabMode.getValueAt(i,317).toString()+"; Koreksi Prematur : "+tabMode.getValueAt(i,318).toString()+"; Nilai Koreksi Prematur : "+tabMode.getValueAt(i,319).toString()+"; Total Skor Nyeri N-PASS : "+tabMode.getValueAt(i,320).toString()+"; Total Skor Sedasi N-PASS : "+tabMode.getValueAt(i,321).toString()))+"; Lokasi/Sumber Nyeri : "+tabMode.getValueAt(i,322).toString()+"; Tindakan : "+tabMode.getValueAt(i,323).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,324).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Nyeri : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if(!tabMode.getValueAt(i,326).toString().equals("")&&!tabMode.getValueAt(i,326).toString().equals("-")&&(!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,326).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,325).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,326).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Diagnosis Medis
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("-")&&(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Condition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,17).toString()+"\"," +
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
                                            "\"text\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            json=kirimUbah("Condition",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosis Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,17).toString()).append("\"},");
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif_neonatus.kode_masalah,master_masalah_keperawatan_intensif_neonatus.nama_masalah,penilaian_awal_keperawatan_intensif_neonatus_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_intensif_neonatus_masalah inner join master_masalah_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah=master_masalah_keperawatan_intensif_neonatus.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah"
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
                                "select penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana,master_rencana_keperawatan_intensif_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_intensif_neonatus_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_intensif_neonatus_rencana inner join master_rencana_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana=master_rencana_keperawatan_intensif_neonatus.kode_rencana "+
                                "where master_rencana_keperawatan_intensif_neonatus.kode_masalah=? and penilaian_awal_keperawatan_intensif_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana"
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

                    //Composition Pengkajian Awal Keperawatan Intensif Neonatus
                    if((!(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("-"))||(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("-")))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,43).toString().equals("")&&!tabMode.getValueAt(i,45).toString().equals("")&&!tabMode.getValueAt(i,49).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,72).toString().equals("")&&!tabMode.getValueAt(i,79).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,109).toString().equals("")&&!tabMode.getValueAt(i,112).toString().equals("")&&!tabMode.getValueAt(i,132).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,154).toString().equals("")&&!tabMode.getValueAt(i,161).toString().equals("")&&!tabMode.getValueAt(i,167).toString().equals("")&&!tabMode.getValueAt(i,179).toString().equals("")&&!tabMode.getValueAt(i,186).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,197).toString().equals("")&&!tabMode.getValueAt(i,204).toString().equals("")&&!tabMode.getValueAt(i,207).toString().equals("")&&!tabMode.getValueAt(i,211).toString().equals("")&&!tabMode.getValueAt(i,215).toString().equals("")&&!tabMode.getValueAt(i,220).toString().equals("")&&!tabMode.getValueAt(i,223).toString().equals("")&&!tabMode.getValueAt(i,225).toString().equals("")&&!tabMode.getValueAt(i,227).toString().equals("")&&!tabMode.getValueAt(i,230).toString().equals("")&&!tabMode.getValueAt(i,232).toString().equals("")&&!tabMode.getValueAt(i,242).toString().equals("")&&!tabMode.getValueAt(i,249).toString().equals("")&&!tabMode.getValueAt(i,257).toString().equals("")&&!tabMode.getValueAt(i,264).toString().equals("")&&!tabMode.getValueAt(i,278).toString().equals("")&&!tabMode.getValueAt(i,324).toString().equals("")&&(!(!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))||(!tabMode.getValueAt(i,326).toString().equals("")&&!tabMode.getValueAt(i,326).toString().equals("-")))&&!tabMode.getValueAt(i,327).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,61).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,61).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,63).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,63).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,65).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,65).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,91).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,91).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,93).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,93).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,95).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,95).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,97).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,97).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,99).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,99).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,101).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,101).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,114).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,114).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,116).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,116).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,118).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,118).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,120).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,120).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,122).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,122).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,124).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,124).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,126).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,126).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,128).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,128).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,325).toString().equals("")&&!tabMode.getValueAt(i,325).toString().equals("-"))&&!tabMode.getValueAt(i,326).toString().equals("")&&!tabMode.getValueAt(i,326).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,326).toString()).append("\"},");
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
                                        "\"id\": \""+tabMode.getValueAt(i,327).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Intensif Neonatus\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kehamilan Ibu (Prenatal)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,43).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,45).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,49).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Riwayat Persalinan (Intranatal)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,72).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Faktor Risiko Infeksi (Sepsis)\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,79).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Maturitas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,109).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,112).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,132).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,154).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,161).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,167).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,179).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,186).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,197).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,204).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,207).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Spiritual & Ekonomi Orang Tua\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,211).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,215).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,220).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,223).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,225).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,227).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,230).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,232).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,242).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,249).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,257).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,264).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,278).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,324).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                    "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,327).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Intensif Neonatus : "+e);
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
