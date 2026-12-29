package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanRanapNeonatus extends Composition {
    public CompositionAwalKeperawatanRanapNeonatus() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Asal Pasien","Cara Masuk","ID Observation Cara Masuk","Diperoleh Dari","Hubungan Dengan Pasien","ID Observation Informasi","Keluhan Utama",
                "ID Observation Keluhan Utama","Prenatal G","Prenatal P","Prenatal A","Prenatal UK","Prenatal Riwayat Penyakit Ibu","Prenatal Riwayat Penyakit Ibu Keterangan","Prenatal Riwayat Pengobatan Ibu Selama Hamil","Prenatal Pernah Dirawat",
                "Prenatal Pernah Dirawat Keterangan","Prenatal Status Gizi Ibu","ID Observation Prenatal","Intranatal G","Intranatal P","Intranatal A","Intranatal Kondisi Lahir","Intranatal Cara Persalinan","Intranatal Cara Persalinan Keterangan","Intranatal Letak",
                "Intranatal Tali Pusat","Intranatal Ketuban","ID Observation Intranatal","Intranatal APGAR","ID Observation APGAR","Intranatal BB","ID Observation BB Lahir","Intranatal PB","ID Observation PB Lahir","Intranatal LK","ID Observation LK Lahir","Intranatal LD",
                "ID Observation LD Lahir","Intranatal LP","ID Observation LP Lahir","Risiko Infeksi Mayor","Risiko Infeksi Mayor Keterangan","Risiko Infeksi Minor","Risiko Infeksi Minor Keterangan","ID Observation Risiko Infeksi","Kebutuhan Biologis Nutrisi",
                "Kebutuhan Biologis Nutrisi Keterangan","Kebutuhan Biologis Nutrisi Frekuensi","Kebutuhan Biologis Nutrisi Kali","ID Observation Nutrisi","Kebutuhan Biologis BAK","Kebutuhan Biologis BAK Keterangan","Kebutuhan Biologis BAB","Kebutuhan Biologis BAB Keterangan",
                "ID Observation Eliminasi","Alergi Obat","Alergi Obat Keterangan","Alergi Obat Reaksi","Alergi Makanan","Alergi Makanan Keterangan","Alergi Makanan Reaksi","Alergi Lainnya","Alergi Lainnya Keterangan","Alergi Lainnya Reaksi","ID Observation Alergi",
                "Riwayat Penyakit Keluarga","Riwayat Penyakit Keluarga Keterangan","ID Observation Riwayat Keluarga","Riwayat Imunisasi","Riwayat Imunisasi Keterangan","ID Observation Imunisasi","Riwayat Tranfusi Darah","Riwayat Tranfusi Darah Keterangan",
                "Riwayat Tranfusi Darah Reaksi","Riwayat Tranfusi Darah Reaksi Keterangan","ID Observation Riwayat Transfusi","Kebiasan Ibu Obat Diminum","Kebiasan Ibu Obat Diminum Keterangan","Kebiasan Ibu Narkoba","Kebiasan Ibu Narkoba Keterangan","Kebiasan Ibu Merokok",
                "Kebiasan Ibu Merokok Keterangan","Kebiasan Ibu Alkohol","Kebiasan Ibu Alkohol Keterangan","ID Observation Kebiasaan Ibu","Kesadaran","Keadaan Umum","GCS","ID Observation Kesadaran","TD","ID Observation TD","Suhu","ID Observation Suhu","HR",
                "ID Observation HR","RR","ID Observation RR","SpO2","ID Observation SpO2","Down Score","ID Observation Down Score","BB","ID Observation BB","TB","ID Observation TB","LK","ID Observation LK","LD","ID Observation LD","LP","ID Observation LP",
                "Golongan Darah Bayi","Golongan Darah Ibu","Golongan Darah Ayah","ID Observation Golongan Darah","Saraf Pusat Gerak Bayi","Saraf Pusat Kepala","Saraf Pusat Kepala Keterangan","Saraf Pusat Ubunubun","Saraf Pusat Ubunubun Keterangan","Saraf Pusat Wajah",
                "Saraf Pusat Wajah Keterangan","Saraf Pusat Kejang","Saraf Pusat Kejang Keterangan","Saraf Pusat Refleks","Saraf Pusat Refleks Keterangan","Saraf Pusat Tangisbayi","Saraf Pusat Tangisbayi Keterangan","ID Observation Saraf Pusat","Kardiovaskular Denyutnadi",
                "Kardiovaskular Sirkulasi","Kardiovaskular Sirkulasi Keterangan","Kardiovaskular Pulsasi","Kardiovaskular Pulsasi Keterangan","ID Observation Kardiovaskuler","Respirasi Polanafas","Respirasi Jenispernapasan","Respirasi Jenispernapasan Keterangan",
                "Respirasi Retraksi","Respirasi Airentry","Respirasi Merintih","Respirasi Suara Napas","ID Observation Respirasi","Gastrointestinal Mulut","Gastrointestinal Mulut Keterangan","Gastrointestinal Lidah","Gastrointestinal Lidah Keterangan",
                "Gastrointestinal Tenggorakan","Gastrointestinal Tenggorakan Keterangan","Gastrointestinal Abdomen","Gastrointestinal Abdomen Keterangan","Gastrointestinal BAB","Gastrointestinal BAB Keterangan","Gastrointestinal Warnabab",
                "Gastrointestinal Warnabab Keterangan","Gastrointestinal BAK","Gastrointestinal BAK Keterangan","Gastrointestinal Bakwarna","Gastrointestinal Bakwarna Keterangan","ID Observation Gastrointestinal","Neurologi Posisi Mata","Neurologi Kelopak Mata",
                "Neurologi Kelopak Mata Keterangan","Neurologi Besar Pupil","Neurologi Konjugtiva","Neurologi Konjugtiva Keterangan","Neurologi Sklera","Neurologi Sklera Keterangan","Neurologi Pendengaran","Neurologi Pendengaran Keterangan","Neurologi Penciuman",
                "Neurologi Penciuman Keterangan","ID Observation Neurologi","Integument Warna Kulit","Integument Warna Kulit Keterangan","Integument Vernic Kaseosa","Integument Vernic Kaseosa Keterangan","Integument Turgor","Integument Lanugo","Integument Kulit",
                "Integument Risiko Dekubitas","ID Observation Integumen","Reproduksi","Reproduksi Keterangan","ID Observation Reproduksi","Muskuloskeletal Rekoil Telinga","Muskuloskeletal Rekoil Telinga Keterangan","Muskuloskeletal Lengan","Muskuloskeletal Lengan Keterangan",
                "Muskuloskeletal Tungkai","Muskuloskeletal Tungkai Keterangan","Muskuloskeletal Telapak Kaki","ID Observation Muskuloskeletal","Kondisi Psikologis","Gangguan Jiwa","Menerima Kondisi Bayi","Respon Emosi","ID Observation Psikologis","Status Menikah",
                "Masalah Pernikahan","Masalah Pernikahan Keterangan","ID Observation Status Menikah","Pekerjaan","ID Observation Pekerjaan","Agama","Nilai Kepercayaan","Nilai Kepercayaan Keterangan","Suku","ID Observation Kepercayaan","Pendidikan","ID Observation Pendidikan",
                "Pembayaran","ID Observation Pembayaran","Tinggal Bersama","Tinggal Bersama Keterangan","Hubungan Keluarga","ID Observation Tinggal Bersama","Bahasa Sehari Hari","Kemampuan Bacatulis","Butuh Penterjemah","Butuh Penterjemah Keterangan","ID Observation Bahasa",
                "Terdapat Hambatan Belajar","Hambatan Belajar","Hambatan Belajar Keterangan","Hambatan Cara Bicara","Hambatan Bahasa Isyarat","ID Observation Hambatan Belajar","Cara Belajar Disukai","ID Observation Cara Belajar","Kesediaan Menerima Informasi",
                "Kesediaan Menerima Informasi Keterangan","Pemahaman Nutrisi","Pemahaman Penyakit","Pemahaman Pengobatan","Pemahaman Perawatan","ID Observation Edukasi","Masalah Gizi1","Nilai Gizi1","Masalah Gizi2","Nilai Gizi2","Masalah Gizi3","Nilai Gizi3","Totalgizi",
                "Keterangan Gizi","ID Observation Skrining Gizi","Penilaian Humptydumpty Skala1","Penilaian Humptydumpty Nilai1","Penilaian Humptydumpty Skala2","Penilaian Humptydumpty Nilai2","Penilaian Humptydumpty Skala3","Penilaian Humptydumpty Nilai3",
                "Penilaian Humptydumpty Skala4","Penilaian Humptydumpty Nilai4","Penilaian Humptydumpty Skala5","Penilaian Humptydumpty Nilai5","Penilaian Humptydumpty Skala6","Penilaian Humptydumpty Nilai6","Penilaian Humptydumpty Skala7","Penilaian Humptydumpty Nilai7",
                "Penilaian Humptydumpty Totalnilai","Penilaian Humptydumpty Hasil","ID Observation Risiko Jatuh","Skala Nips1","Skala Nips1 Nilai","Skala Nips2","Skala Nips2 Nilai","Skala Nips3","Skala Nips3 Nilai","Skala Nips4","Skala Nips4 Nilai","Skala Nips5",
                "Skala Nips5 Nilai","Skala NIPS Total","Skala NIPS Keterangan","ID Observation Nyeri","Informasi Perencanaan Pulang","Lama Ratarata","Perencanaan Pulang","Kondisi Klinis Pulang","Perawatan Lanjutan Dirumah","Cara Transportasi Pulang","Transportasi Digunakan",
                "ID Observation Perencanaan Pulang","Rencana","ID Careplan Rencana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_ranap_neonatus.tanggal,"+
               "penilaian_awal_keperawatan_ranap_neonatus.asal_pasien,penilaian_awal_keperawatan_ranap_neonatus.cara_masuk,penilaian_awal_keperawatan_ranap_neonatus.id_observation_cara_masuk,"+
               "penilaian_awal_keperawatan_ranap_neonatus.diperoleh_dari,penilaian_awal_keperawatan_ranap_neonatus.hubungan_dengan_pasien,penilaian_awal_keperawatan_ranap_neonatus.id_observation_informasi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.keluhan_utama,penilaian_awal_keperawatan_ranap_neonatus.id_observation_keluhan_utama,penilaian_awal_keperawatan_ranap_neonatus.prenatal_g,"+
               "penilaian_awal_keperawatan_ranap_neonatus.prenatal_p,penilaian_awal_keperawatan_ranap_neonatus.prenatal_a,penilaian_awal_keperawatan_ranap_neonatus.prenatal_uk,"+
               "penilaian_awal_keperawatan_ranap_neonatus.prenatal_riwayat_penyakit_ibu,penilaian_awal_keperawatan_ranap_neonatus.prenatal_riwayat_penyakit_ibu_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.prenatal_riwayat_pengobatan_ibu_selama_hamil,penilaian_awal_keperawatan_ranap_neonatus.prenatal_pernah_dirawat,"+
               "penilaian_awal_keperawatan_ranap_neonatus.prenatal_pernah_dirawat_keterangan,penilaian_awal_keperawatan_ranap_neonatus.prenatal_status_gizi_ibu,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_prenatal,penilaian_awal_keperawatan_ranap_neonatus.intranatal_g,penilaian_awal_keperawatan_ranap_neonatus.intranatal_p,"+
               "penilaian_awal_keperawatan_ranap_neonatus.intranatal_a,penilaian_awal_keperawatan_ranap_neonatus.intranatal_kondisi_lahir,penilaian_awal_keperawatan_ranap_neonatus.intranatal_cara_persalinan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.intranatal_cara_persalinan_keterangan,penilaian_awal_keperawatan_ranap_neonatus.intranatal_letak,"+
               "penilaian_awal_keperawatan_ranap_neonatus.intranatal_tali_pusat,penilaian_awal_keperawatan_ranap_neonatus.intranatal_ketuban,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_intranatal,penilaian_awal_keperawatan_ranap_neonatus.intranatal_apgar,penilaian_awal_keperawatan_ranap_neonatus.id_observation_apgar,"+
               "penilaian_awal_keperawatan_ranap_neonatus.intranatal_bb,penilaian_awal_keperawatan_ranap_neonatus.id_observation_bb_lahir,penilaian_awal_keperawatan_ranap_neonatus.intranatal_pb,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_pb_lahir,penilaian_awal_keperawatan_ranap_neonatus.intranatal_lk,penilaian_awal_keperawatan_ranap_neonatus.id_observation_lk_lahir,"+
               "penilaian_awal_keperawatan_ranap_neonatus.intranatal_ld,penilaian_awal_keperawatan_ranap_neonatus.id_observation_ld_lahir,penilaian_awal_keperawatan_ranap_neonatus.intranatal_lp,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_lp_lahir,penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_mayor,"+
               "penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_mayor_keterangan,penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_minor,"+
               "penilaian_awal_keperawatan_ranap_neonatus.risiko_infeksi_minor_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_risiko_infeksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_nutrisi,penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_nutrisi_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_nutrisi_frekuensi,penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_nutrisi_kali,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_nutrisi,penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_bak,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_bak_keterangan,penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_bab,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebutuhan_biologis_bab_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_eliminasi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.alergi_obat,penilaian_awal_keperawatan_ranap_neonatus.alergi_obat_keterangan,penilaian_awal_keperawatan_ranap_neonatus.alergi_obat_reaksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.alergi_makanan,penilaian_awal_keperawatan_ranap_neonatus.alergi_makanan_keterangan,penilaian_awal_keperawatan_ranap_neonatus.alergi_makanan_reaksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.alergi_lainnya,penilaian_awal_keperawatan_ranap_neonatus.alergi_lainnya_keterangan,penilaian_awal_keperawatan_ranap_neonatus.alergi_lainnya_reaksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_alergi,penilaian_awal_keperawatan_ranap_neonatus.riwayat_penyakit_keluarga,"+
               "penilaian_awal_keperawatan_ranap_neonatus.riwayat_penyakit_keluarga_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_rpk,"+
               "penilaian_awal_keperawatan_ranap_neonatus.riwayat_imunisasi,penilaian_awal_keperawatan_ranap_neonatus.riwayat_imunisasi_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_imunisasi,penilaian_awal_keperawatan_ranap_neonatus.riwayat_tranfusi_darah,"+
               "penilaian_awal_keperawatan_ranap_neonatus.riwayat_tranfusi_darah_keterangan,penilaian_awal_keperawatan_ranap_neonatus.riwayat_tranfusi_darah_reaksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.riwayat_tranfusi_darah_reaksi_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_riwayat_transfusi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_obat_diminum,penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_obat_diminum_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_narkoba,penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_narkoba_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_merokok,penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_merokok_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_alkohol,penilaian_awal_keperawatan_ranap_neonatus.kebiasan_ibu_alkohol_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_kebiasaan_ibu,penilaian_awal_keperawatan_ranap_neonatus.kesadaran,penilaian_awal_keperawatan_ranap_neonatus.keadaan_umum,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gcs,penilaian_awal_keperawatan_ranap_neonatus.id_observation_kesadaran,penilaian_awal_keperawatan_ranap_neonatus.td,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_td,penilaian_awal_keperawatan_ranap_neonatus.suhu,penilaian_awal_keperawatan_ranap_neonatus.id_observation_suhu,"+
               "penilaian_awal_keperawatan_ranap_neonatus.hr,penilaian_awal_keperawatan_ranap_neonatus.id_observation_hr,penilaian_awal_keperawatan_ranap_neonatus.rr,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_rr,penilaian_awal_keperawatan_ranap_neonatus.spo2,penilaian_awal_keperawatan_ranap_neonatus.id_observation_spo2,"+
               "penilaian_awal_keperawatan_ranap_neonatus.down_score,penilaian_awal_keperawatan_ranap_neonatus.id_observation_down_score,penilaian_awal_keperawatan_ranap_neonatus.bb,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_bb,penilaian_awal_keperawatan_ranap_neonatus.tb,penilaian_awal_keperawatan_ranap_neonatus.id_observation_tb,"+
               "penilaian_awal_keperawatan_ranap_neonatus.lk,penilaian_awal_keperawatan_ranap_neonatus.id_observation_lk,penilaian_awal_keperawatan_ranap_neonatus.ld,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_ld,penilaian_awal_keperawatan_ranap_neonatus.lp,penilaian_awal_keperawatan_ranap_neonatus.id_observation_lp,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gd_bayi,penilaian_awal_keperawatan_ranap_neonatus.gd_ibu,penilaian_awal_keperawatan_ranap_neonatus.gd_ayah,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_golongan_darah,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_gerak_bayi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_kepala,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_kepala_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_ubunubun,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_ubunubun_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_wajah,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_wajah_keterangan,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_kejang,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_kejang_keterangan,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_refleks,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_refleks_keterangan,penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_tangisbayi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.saraf_pusat_tangisbayi_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_saraf_pusat,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kardiovaskular_denyutnadi,penilaian_awal_keperawatan_ranap_neonatus.kardiovaskular_sirkulasi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kardiovaskular_sirkulasi_keterangan,penilaian_awal_keperawatan_ranap_neonatus.kardiovaskular_pulsasi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kardiovaskular_pulsasi_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_kardiovaskuler,"+
               "penilaian_awal_keperawatan_ranap_neonatus.respirasi_polanafas,penilaian_awal_keperawatan_ranap_neonatus.respirasi_jenispernapasan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.respirasi_jenispernapasan_keterangan,penilaian_awal_keperawatan_ranap_neonatus.respirasi_retraksi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.respirasi_airentry,penilaian_awal_keperawatan_ranap_neonatus.respirasi_merintih,penilaian_awal_keperawatan_ranap_neonatus.respirasi_suara_napas,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_respirasi,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_mulut,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_mulut_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_lidah,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_lidah_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_tenggorakan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_tenggorakan_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_abdomen,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_abdomen_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bab,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bab_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_warnabab,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_warnabab_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bak,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bak_keterangan,penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bakwarna,"+
               "penilaian_awal_keperawatan_ranap_neonatus.gastrointestinal_bakwarna_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_gastrointestinal,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_posisi_mata,penilaian_awal_keperawatan_ranap_neonatus.neurologi_kelopak_mata,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_kelopak_mata_keterangan,penilaian_awal_keperawatan_ranap_neonatus.neurologi_besar_pupil,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_konjugtiva,penilaian_awal_keperawatan_ranap_neonatus.neurologi_konjugtiva_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_sklera,penilaian_awal_keperawatan_ranap_neonatus.neurologi_sklera_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_pendengaran,penilaian_awal_keperawatan_ranap_neonatus.neurologi_pendengaran_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.neurologi_penciuman,penilaian_awal_keperawatan_ranap_neonatus.neurologi_penciuman_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_neurologi,penilaian_awal_keperawatan_ranap_neonatus.integument_warna_kulit,"+
               "penilaian_awal_keperawatan_ranap_neonatus.integument_warna_kulit_keterangan,penilaian_awal_keperawatan_ranap_neonatus.integument_vernic_kaseosa,"+
               "penilaian_awal_keperawatan_ranap_neonatus.integument_vernic_kaseosa_keterangan,penilaian_awal_keperawatan_ranap_neonatus.integument_turgor,"+
               "penilaian_awal_keperawatan_ranap_neonatus.integument_lanugo,penilaian_awal_keperawatan_ranap_neonatus.integument_kulit,penilaian_awal_keperawatan_ranap_neonatus.integument_risiko_dekubitas,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_integumen,penilaian_awal_keperawatan_ranap_neonatus.reproduksi,penilaian_awal_keperawatan_ranap_neonatus.reproduksi_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_reproduksi,penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_rekoil_telinga,"+
               "penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_rekoil_telinga_keterangan,penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_lengan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_lengan_keterangan,penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_tungkai,"+
               "penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_tungkai_keterangan,penilaian_awal_keperawatan_ranap_neonatus.muskuloskeletal_telapak_kaki,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_muskuloskeletal,penilaian_awal_keperawatan_ranap_neonatus.kondisi_psikologis,penilaian_awal_keperawatan_ranap_neonatus.gangguan_jiwa,"+
               "penilaian_awal_keperawatan_ranap_neonatus.menerima_kondisi_bayi,penilaian_awal_keperawatan_ranap_neonatus.respon_emosi,penilaian_awal_keperawatan_ranap_neonatus.id_observation_psikologis,"+
               "penilaian_awal_keperawatan_ranap_neonatus.status_menikah,penilaian_awal_keperawatan_ranap_neonatus.masalah_pernikahan,penilaian_awal_keperawatan_ranap_neonatus.masalah_pernikahan_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_status_menikah,penilaian_awal_keperawatan_ranap_neonatus.pekerjaan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_pekerjaan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.agama,penilaian_awal_keperawatan_ranap_neonatus.nilai_kepercayaan,penilaian_awal_keperawatan_ranap_neonatus.nilai_kepercayaan_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.suku,penilaian_awal_keperawatan_ranap_neonatus.id_observation_kepercayaan,penilaian_awal_keperawatan_ranap_neonatus.pendidikan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_pendidikan,penilaian_awal_keperawatan_ranap_neonatus.pembayaran,penilaian_awal_keperawatan_ranap_neonatus.id_observation_pembayaran,"+
               "penilaian_awal_keperawatan_ranap_neonatus.tinggal_bersama,penilaian_awal_keperawatan_ranap_neonatus.tinggal_bersama_keterangan,penilaian_awal_keperawatan_ranap_neonatus.hubungan_keluarga,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_tinggal_bersama,penilaian_awal_keperawatan_ranap_neonatus.bahasa_sehari_hari,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kemampuan_bacatulis,penilaian_awal_keperawatan_ranap_neonatus.butuh_penterjemah,"+
               "penilaian_awal_keperawatan_ranap_neonatus.butuh_penterjemah_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_bahasa,"+
               "penilaian_awal_keperawatan_ranap_neonatus.terdapat_hambatan_belajar,penilaian_awal_keperawatan_ranap_neonatus.hambatan_belajar,"+
               "penilaian_awal_keperawatan_ranap_neonatus.hambatan_belajar_keterangan,penilaian_awal_keperawatan_ranap_neonatus.hambatan_cara_bicara,"+
               "penilaian_awal_keperawatan_ranap_neonatus.hambatan_bahasa_isyarat,penilaian_awal_keperawatan_ranap_neonatus.id_observation_hambatan_belajar,"+
               "penilaian_awal_keperawatan_ranap_neonatus.cara_belajar_disukai,penilaian_awal_keperawatan_ranap_neonatus.id_observation_cara_belajar,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kesediaan_menerima_informasi,penilaian_awal_keperawatan_ranap_neonatus.kesediaan_menerima_informasi_keterangan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.pemahaman_nutrisi,penilaian_awal_keperawatan_ranap_neonatus.pemahaman_penyakit,penilaian_awal_keperawatan_ranap_neonatus.pemahaman_pengobatan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.pemahaman_perawatan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_edukasi,penilaian_awal_keperawatan_ranap_neonatus.masalah_gizi1,"+
               "penilaian_awal_keperawatan_ranap_neonatus.nilai_gizi1,penilaian_awal_keperawatan_ranap_neonatus.masalah_gizi2,penilaian_awal_keperawatan_ranap_neonatus.nilai_gizi2,"+
               "penilaian_awal_keperawatan_ranap_neonatus.masalah_gizi3,penilaian_awal_keperawatan_ranap_neonatus.nilai_gizi3,penilaian_awal_keperawatan_ranap_neonatus.totalgizi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.keterangan_gizi,penilaian_awal_keperawatan_ranap_neonatus.id_observation_skrining_gizi,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala1,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai1,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala2,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai2,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala3,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai3,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala4,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai4,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala5,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai5,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala6,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai6,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_skala7,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_nilai7,"+
               "penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_totalnilai,penilaian_awal_keperawatan_ranap_neonatus.penilaian_humptydumpty_hasil,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_risiko_jatuh,penilaian_awal_keperawatan_ranap_neonatus.skala_nips1,penilaian_awal_keperawatan_ranap_neonatus.skala_nips1_nilai,"+
               "penilaian_awal_keperawatan_ranap_neonatus.skala_nips2,penilaian_awal_keperawatan_ranap_neonatus.skala_nips2_nilai,penilaian_awal_keperawatan_ranap_neonatus.skala_nips3,"+
               "penilaian_awal_keperawatan_ranap_neonatus.skala_nips3_nilai,penilaian_awal_keperawatan_ranap_neonatus.skala_nips4,penilaian_awal_keperawatan_ranap_neonatus.skala_nips4_nilai,"+
               "penilaian_awal_keperawatan_ranap_neonatus.skala_nips5,penilaian_awal_keperawatan_ranap_neonatus.skala_nips5_nilai,penilaian_awal_keperawatan_ranap_neonatus.skala_nips_total,"+
               "penilaian_awal_keperawatan_ranap_neonatus.skala_nips_keterangan,penilaian_awal_keperawatan_ranap_neonatus.id_observation_nyeri,"+
               "penilaian_awal_keperawatan_ranap_neonatus.informasi_perencanaan_pulang,penilaian_awal_keperawatan_ranap_neonatus.lama_ratarata,penilaian_awal_keperawatan_ranap_neonatus.perencanaan_pulang,"+
               "penilaian_awal_keperawatan_ranap_neonatus.kondisi_klinis_pulang,penilaian_awal_keperawatan_ranap_neonatus.perawatan_lanjutan_dirumah,"+
               "penilaian_awal_keperawatan_ranap_neonatus.cara_transportasi_pulang,penilaian_awal_keperawatan_ranap_neonatus.transportasi_digunakan,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_observation_perencanaan_pulang,penilaian_awal_keperawatan_ranap_neonatus.rencana,penilaian_awal_keperawatan_ranap_neonatus.id_careplan_rencana,"+
               "penilaian_awal_keperawatan_ranap_neonatus.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_ranap_neonatus on reg_periksa.no_rawat=penilaian_awal_keperawatan_ranap_neonatus.no_rawat inner join pegawai on penilaian_awal_keperawatan_ranap_neonatus.nip1=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_ranap_neonatus.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_ranap_neonatus.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("asal_pasien"),rs.getString("cara_masuk"),rs.getString("id_observation_cara_masuk"),
                        rs.getString("diperoleh_dari"),rs.getString("hubungan_dengan_pasien"),rs.getString("id_observation_informasi"),rs.getString("keluhan_utama"),
                        rs.getString("id_observation_keluhan_utama"),rs.getString("prenatal_g"),rs.getString("prenatal_p"),rs.getString("prenatal_a"),rs.getString("prenatal_uk"),
                        rs.getString("prenatal_riwayat_penyakit_ibu"),rs.getString("prenatal_riwayat_penyakit_ibu_keterangan"),rs.getString("prenatal_riwayat_pengobatan_ibu_selama_hamil"),
                        rs.getString("prenatal_pernah_dirawat"),rs.getString("prenatal_pernah_dirawat_keterangan"),rs.getString("prenatal_status_gizi_ibu"),rs.getString("id_observation_prenatal"),
                        rs.getString("intranatal_g"),rs.getString("intranatal_p"),rs.getString("intranatal_a"),rs.getString("intranatal_kondisi_lahir"),rs.getString("intranatal_cara_persalinan"),
                        rs.getString("intranatal_cara_persalinan_keterangan"),rs.getString("intranatal_letak"),rs.getString("intranatal_tali_pusat"),rs.getString("intranatal_ketuban"),
                        rs.getString("id_observation_intranatal"),rs.getString("intranatal_apgar"),rs.getString("id_observation_apgar"),rs.getString("intranatal_bb"),
                        rs.getString("id_observation_bb_lahir"),rs.getString("intranatal_pb"),rs.getString("id_observation_pb_lahir"),rs.getString("intranatal_lk"),
                        rs.getString("id_observation_lk_lahir"),rs.getString("intranatal_ld"),rs.getString("id_observation_ld_lahir"),rs.getString("intranatal_lp"),
                        rs.getString("id_observation_lp_lahir"),rs.getString("risiko_infeksi_mayor"),rs.getString("risiko_infeksi_mayor_keterangan"),rs.getString("risiko_infeksi_minor"),
                        rs.getString("risiko_infeksi_minor_keterangan"),rs.getString("id_observation_risiko_infeksi"),rs.getString("kebutuhan_biologis_nutrisi"),
                        rs.getString("kebutuhan_biologis_nutrisi_keterangan"),rs.getString("kebutuhan_biologis_nutrisi_frekuensi"),rs.getString("kebutuhan_biologis_nutrisi_kali"),
                        rs.getString("id_observation_nutrisi"),rs.getString("kebutuhan_biologis_bak"),rs.getString("kebutuhan_biologis_bak_keterangan"),rs.getString("kebutuhan_biologis_bab"),
                        rs.getString("kebutuhan_biologis_bab_keterangan"),rs.getString("id_observation_eliminasi"),rs.getString("alergi_obat"),rs.getString("alergi_obat_keterangan"),
                        rs.getString("alergi_obat_reaksi"),rs.getString("alergi_makanan"),rs.getString("alergi_makanan_keterangan"),rs.getString("alergi_makanan_reaksi"),
                        rs.getString("alergi_lainnya"),rs.getString("alergi_lainnya_keterangan"),rs.getString("alergi_lainnya_reaksi"),rs.getString("id_observation_alergi"),
                        rs.getString("riwayat_penyakit_keluarga"),rs.getString("riwayat_penyakit_keluarga_keterangan"),rs.getString("id_observation_rpk"),rs.getString("riwayat_imunisasi"),
                        rs.getString("riwayat_imunisasi_keterangan"),rs.getString("id_observation_imunisasi"),rs.getString("riwayat_tranfusi_darah"),rs.getString("riwayat_tranfusi_darah_keterangan"),
                        rs.getString("riwayat_tranfusi_darah_reaksi"),rs.getString("riwayat_tranfusi_darah_reaksi_keterangan"),rs.getString("id_observation_riwayat_transfusi"),
                        rs.getString("kebiasan_ibu_obat_diminum"),rs.getString("kebiasan_ibu_obat_diminum_keterangan"),rs.getString("kebiasan_ibu_narkoba"),
                        rs.getString("kebiasan_ibu_narkoba_keterangan"),rs.getString("kebiasan_ibu_merokok"),rs.getString("kebiasan_ibu_merokok_keterangan"),rs.getString("kebiasan_ibu_alkohol"),
                        rs.getString("kebiasan_ibu_alkohol_keterangan"),rs.getString("id_observation_kebiasaan_ibu"),rs.getString("kesadaran"),rs.getString("keadaan_umum"),rs.getString("gcs"),
                        rs.getString("id_observation_kesadaran"),rs.getString("td"),rs.getString("id_observation_td"),rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("hr"),
                        rs.getString("id_observation_hr"),rs.getString("rr"),rs.getString("id_observation_rr"),rs.getString("spo2"),rs.getString("id_observation_spo2"),rs.getString("down_score"),
                        rs.getString("id_observation_down_score"),rs.getString("bb"),rs.getString("id_observation_bb"),rs.getString("tb"),rs.getString("id_observation_tb"),rs.getString("lk"),
                        rs.getString("id_observation_lk"),rs.getString("ld"),rs.getString("id_observation_ld"),rs.getString("lp"),rs.getString("id_observation_lp"),rs.getString("gd_bayi"),
                        rs.getString("gd_ibu"),rs.getString("gd_ayah"),rs.getString("id_observation_golongan_darah"),rs.getString("saraf_pusat_gerak_bayi"),rs.getString("saraf_pusat_kepala"),
                        rs.getString("saraf_pusat_kepala_keterangan"),rs.getString("saraf_pusat_ubunubun"),rs.getString("saraf_pusat_ubunubun_keterangan"),rs.getString("saraf_pusat_wajah"),
                        rs.getString("saraf_pusat_wajah_keterangan"),rs.getString("saraf_pusat_kejang"),rs.getString("saraf_pusat_kejang_keterangan"),rs.getString("saraf_pusat_refleks"),
                        rs.getString("saraf_pusat_refleks_keterangan"),rs.getString("saraf_pusat_tangisbayi"),rs.getString("saraf_pusat_tangisbayi_keterangan"),
                        rs.getString("id_observation_saraf_pusat"),rs.getString("kardiovaskular_denyutnadi"),rs.getString("kardiovaskular_sirkulasi"),
                        rs.getString("kardiovaskular_sirkulasi_keterangan"),rs.getString("kardiovaskular_pulsasi"),rs.getString("kardiovaskular_pulsasi_keterangan"),
                        rs.getString("id_observation_kardiovaskuler"),rs.getString("respirasi_polanafas"),rs.getString("respirasi_jenispernapasan"),
                        rs.getString("respirasi_jenispernapasan_keterangan"),rs.getString("respirasi_retraksi"),rs.getString("respirasi_airentry"),rs.getString("respirasi_merintih"),
                        rs.getString("respirasi_suara_napas"),rs.getString("id_observation_respirasi"),rs.getString("gastrointestinal_mulut"),rs.getString("gastrointestinal_mulut_keterangan"),
                        rs.getString("gastrointestinal_lidah"),rs.getString("gastrointestinal_lidah_keterangan"),rs.getString("gastrointestinal_tenggorakan"),
                        rs.getString("gastrointestinal_tenggorakan_keterangan"),rs.getString("gastrointestinal_abdomen"),rs.getString("gastrointestinal_abdomen_keterangan"),
                        rs.getString("gastrointestinal_bab"),rs.getString("gastrointestinal_bab_keterangan"),rs.getString("gastrointestinal_warnabab"),
                        rs.getString("gastrointestinal_warnabab_keterangan"),rs.getString("gastrointestinal_bak"),rs.getString("gastrointestinal_bak_keterangan"),
                        rs.getString("gastrointestinal_bakwarna"),rs.getString("gastrointestinal_bakwarna_keterangan"),rs.getString("id_observation_gastrointestinal"),
                        rs.getString("neurologi_posisi_mata"),rs.getString("neurologi_kelopak_mata"),rs.getString("neurologi_kelopak_mata_keterangan"),rs.getString("neurologi_besar_pupil"),
                        rs.getString("neurologi_konjugtiva"),rs.getString("neurologi_konjugtiva_keterangan"),rs.getString("neurologi_sklera"),rs.getString("neurologi_sklera_keterangan"),
                        rs.getString("neurologi_pendengaran"),rs.getString("neurologi_pendengaran_keterangan"),rs.getString("neurologi_penciuman"),rs.getString("neurologi_penciuman_keterangan"),
                        rs.getString("id_observation_neurologi"),rs.getString("integument_warna_kulit"),rs.getString("integument_warna_kulit_keterangan"),rs.getString("integument_vernic_kaseosa"),
                        rs.getString("integument_vernic_kaseosa_keterangan"),rs.getString("integument_turgor"),rs.getString("integument_lanugo"),rs.getString("integument_kulit"),
                        rs.getString("integument_risiko_dekubitas"),rs.getString("id_observation_integumen"),rs.getString("reproduksi"),rs.getString("reproduksi_keterangan"),
                        rs.getString("id_observation_reproduksi"),rs.getString("muskuloskeletal_rekoil_telinga"),rs.getString("muskuloskeletal_rekoil_telinga_keterangan"),
                        rs.getString("muskuloskeletal_lengan"),rs.getString("muskuloskeletal_lengan_keterangan"),rs.getString("muskuloskeletal_tungkai"),
                        rs.getString("muskuloskeletal_tungkai_keterangan"),rs.getString("muskuloskeletal_telapak_kaki"),rs.getString("id_observation_muskuloskeletal"),
                        rs.getString("kondisi_psikologis"),rs.getString("gangguan_jiwa"),rs.getString("menerima_kondisi_bayi"),rs.getString("respon_emosi"),rs.getString("id_observation_psikologis"),
                        rs.getString("status_menikah"),rs.getString("masalah_pernikahan"),rs.getString("masalah_pernikahan_keterangan"),rs.getString("id_observation_status_menikah"),
                        rs.getString("pekerjaan"),rs.getString("id_observation_pekerjaan"),rs.getString("agama"),rs.getString("nilai_kepercayaan"),rs.getString("nilai_kepercayaan_keterangan"),
                        rs.getString("suku"),rs.getString("id_observation_kepercayaan"),rs.getString("pendidikan"),rs.getString("id_observation_pendidikan"),rs.getString("pembayaran"),
                        rs.getString("id_observation_pembayaran"),rs.getString("tinggal_bersama"),rs.getString("tinggal_bersama_keterangan"),rs.getString("hubungan_keluarga"),
                        rs.getString("id_observation_tinggal_bersama"),rs.getString("bahasa_sehari_hari"),rs.getString("kemampuan_bacatulis"),rs.getString("butuh_penterjemah"),
                        rs.getString("butuh_penterjemah_keterangan"),rs.getString("id_observation_bahasa"),rs.getString("terdapat_hambatan_belajar"),rs.getString("hambatan_belajar"),
                        rs.getString("hambatan_belajar_keterangan"),rs.getString("hambatan_cara_bicara"),rs.getString("hambatan_bahasa_isyarat"),rs.getString("id_observation_hambatan_belajar"),
                        rs.getString("cara_belajar_disukai"),rs.getString("id_observation_cara_belajar"),rs.getString("kesediaan_menerima_informasi"),
                        rs.getString("kesediaan_menerima_informasi_keterangan"),rs.getString("pemahaman_nutrisi"),rs.getString("pemahaman_penyakit"),rs.getString("pemahaman_pengobatan"),
                        rs.getString("pemahaman_perawatan"),rs.getString("id_observation_edukasi"),rs.getString("masalah_gizi1"),rs.getString("nilai_gizi1"),rs.getString("masalah_gizi2"),
                        rs.getString("nilai_gizi2"),rs.getString("masalah_gizi3"),rs.getString("nilai_gizi3"),rs.getString("totalgizi"),rs.getString("keterangan_gizi"),
                        rs.getString("id_observation_skrining_gizi"),rs.getString("penilaian_humptydumpty_skala1"),rs.getString("penilaian_humptydumpty_nilai1"),
                        rs.getString("penilaian_humptydumpty_skala2"),rs.getString("penilaian_humptydumpty_nilai2"),rs.getString("penilaian_humptydumpty_skala3"),
                        rs.getString("penilaian_humptydumpty_nilai3"),rs.getString("penilaian_humptydumpty_skala4"),rs.getString("penilaian_humptydumpty_nilai4"),
                        rs.getString("penilaian_humptydumpty_skala5"),rs.getString("penilaian_humptydumpty_nilai5"),rs.getString("penilaian_humptydumpty_skala6"),
                        rs.getString("penilaian_humptydumpty_nilai6"),rs.getString("penilaian_humptydumpty_skala7"),rs.getString("penilaian_humptydumpty_nilai7"),
                        rs.getString("penilaian_humptydumpty_totalnilai"),rs.getString("penilaian_humptydumpty_hasil"),rs.getString("id_observation_risiko_jatuh"),rs.getString("skala_nips1"),
                        rs.getString("skala_nips1_nilai"),rs.getString("skala_nips2"),rs.getString("skala_nips2_nilai"),rs.getString("skala_nips3"),rs.getString("skala_nips3_nilai"),
                        rs.getString("skala_nips4"),rs.getString("skala_nips4_nilai"),rs.getString("skala_nips5"),rs.getString("skala_nips5_nilai"),rs.getString("skala_nips_total"),
                        rs.getString("skala_nips_keterangan"),rs.getString("id_observation_nyeri"),rs.getString("informasi_perencanaan_pulang"),rs.getString("lama_ratarata"),
                        rs.getString("perencanaan_pulang"),rs.getString("kondisi_klinis_pulang"),rs.getString("perawatan_lanjutan_dirumah"),rs.getString("cara_transportasi_pulang"),
                        rs.getString("transportasi_digunakan"),rs.getString("id_observation_perencanaan_pulang"),rs.getString("rencana"),rs.getString("id_careplan_rencana"),
                        rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Rawat Inap Neonatus : "+e);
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
                                                    "\"code\": \"11459-5\"," +
                                                    "\"display\": \"Transport mode EMS system\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Asal Pasien dan Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Asal Pasien : "+tabMode.getValueAt(i,9).toString()+"; Cara Masuk : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,11);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                        }
                    }

                    //Informasi
                    if(tabMode.getValueAt(i,14).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diperoleh Dari : "+tabMode.getValueAt(i,12).toString()+"; Hubungan Dengan Pasien : "+tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,14);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Keluhan Utama
                    if(tabMode.getValueAt(i,16).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Keluhan Utama\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,15).toString().equals("")?"-":tabMode.getValueAt(i,15).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,16);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Prenatal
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Prenatal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,17).toString()+"; P : "+tabMode.getValueAt(i,18).toString()+"; A : "+tabMode.getValueAt(i,19).toString()+"; UK : "+tabMode.getValueAt(i,20).toString()+"; Riwayat Penyakit Ibu : "+tabMode.getValueAt(i,21).toString()+(tabMode.getValueAt(i,22).toString().equals("")?"":", "+tabMode.getValueAt(i,22).toString())+"; Riwayat Pengobatan Ibu Selama Hamil : "+tabMode.getValueAt(i,23).toString()+"; Pernah Dirawat : "+tabMode.getValueAt(i,24).toString()+(tabMode.getValueAt(i,25).toString().equals("")?"":", "+tabMode.getValueAt(i,25).toString())+"; Status Gizi Ibu : "+tabMode.getValueAt(i,26).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_prenatal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,27);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Prenatal : "+e);
                        }
                    }

                    //Riwayat Intranatal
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Intranatal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,28).toString()+"; P : "+tabMode.getValueAt(i,29).toString()+"; A : "+tabMode.getValueAt(i,30).toString()+"; Kondisi Saat Lahir : "+tabMode.getValueAt(i,31).toString()+"; Cara Persalinan : "+tabMode.getValueAt(i,32).toString()+(tabMode.getValueAt(i,33).toString().equals("")?"":", "+tabMode.getValueAt(i,33).toString())+"; Letak : "+tabMode.getValueAt(i,34).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,35).toString()+"; Ketuban : "+tabMode.getValueAt(i,36).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_intranatal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,37);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Intranatal : "+e);
                        }
                    }

                    //APGAR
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"1287344004\"," +
                                                    "\"display\": \"Apgar score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - APGAR\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,38).toString().equals("")?"-":tabMode.getValueAt(i,38).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_apgar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,39);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(tabMode.getValueAt(i,41).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,40).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,40).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_bb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,41);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan Lahir
                    if(tabMode.getValueAt(i,43).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,42).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,42).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,43);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                        }
                    }

                    //Lingkar Kepala Lahir
                    if(tabMode.getValueAt(i,45).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,44).toString()).equals("")){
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
                                            "\"text\": \"Lingkar Kepala Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,44).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_lk_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,45);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala Lahir : "+e);
                        }
                    }

                    //Lingkar Dada Lahir
                    if(tabMode.getValueAt(i,47).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,46).toString()).equals("")){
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
                                            "\"text\": \"Lingkar Dada Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,46).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_ld_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,47);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada Lahir : "+e);
                        }
                    }

                    //Lingkar Perut Lahir
                    if(tabMode.getValueAt(i,49).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,48).toString()).equals("")){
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
                                            "\"text\": \"Lingkar Perut Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,48).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_lp_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,49);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut Lahir : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi
                    if(tabMode.getValueAt(i,54).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Faktor Risiko Infeksi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+(("Mayor : "+tabMode.getValueAt(i,50).toString()+(tabMode.getValueAt(i,51).toString().equals("")?"":", "+tabMode.getValueAt(i,51).toString())+"; Minor : "+tabMode.getValueAt(i,52).toString()+(tabMode.getValueAt(i,53).toString().equals("")?"":", "+tabMode.getValueAt(i,53).toString())).replace("°"," Derajat")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_risiko_infeksi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,54);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi : "+e);
                        }
                    }

                    //Kebutuhan Nutrisi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kebutuhan Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nutrisi : "+tabMode.getValueAt(i,55).toString()+(tabMode.getValueAt(i,56).toString().equals("")?"":", "+tabMode.getValueAt(i,56).toString())+"; Frekuensi : "+tabMode.getValueAt(i,57).toString()+"; Kali : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_nutrisi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,59);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Nutrisi : "+e);
                        }
                    }

                    //Eliminasi
                    if(tabMode.getValueAt(i,64).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Eliminasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BAK : "+tabMode.getValueAt(i,60).toString()+(tabMode.getValueAt(i,61).toString().equals("")?"":", "+tabMode.getValueAt(i,61).toString())+"; BAB : "+tabMode.getValueAt(i,62).toString()+(tabMode.getValueAt(i,63).toString().equals("")?"":", "+tabMode.getValueAt(i,63).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_eliminasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,64);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Eliminasi : "+e);
                        }
                    }

                    //Alergi Orang Tua
                    if(tabMode.getValueAt(i,74).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Alergi Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alergi Obat : "+tabMode.getValueAt(i,65).toString()+(tabMode.getValueAt(i,66).toString().equals("")?"":", "+tabMode.getValueAt(i,66).toString())+"; Reaksi : "+tabMode.getValueAt(i,67).toString()+"; Alergi Makanan : "+tabMode.getValueAt(i,68).toString()+(tabMode.getValueAt(i,69).toString().equals("")?"":", "+tabMode.getValueAt(i,69).toString())+"; Reaksi : "+tabMode.getValueAt(i,70).toString()+"; Alergi Lainnya : "+tabMode.getValueAt(i,71).toString()+(tabMode.getValueAt(i,72).toString().equals("")?"":", "+tabMode.getValueAt(i,72).toString())+"; Reaksi : "+tabMode.getValueAt(i,73).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,74);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi Orang Tua : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(tabMode.getValueAt(i,77).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Penyakit Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Penyakit Keluarga : "+tabMode.getValueAt(i,75).toString()+(tabMode.getValueAt(i,76).toString().equals("")?"":", "+tabMode.getValueAt(i,76).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,77);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Riwayat Imunisasi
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
                                                    "\"code\": \"11369-6\"," +
                                                    "\"display\": \"History of Immunization note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Imunisasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Imunisasi : "+tabMode.getValueAt(i,78).toString()+(tabMode.getValueAt(i,79).toString().equals("")?"":", "+tabMode.getValueAt(i,79).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_imunisasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,80);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                        }
                    }

                    //Riwayat Tranfusi Darah
                    if(tabMode.getValueAt(i,85).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Tranfusi Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Tranfusi Darah : "+tabMode.getValueAt(i,81).toString()+(tabMode.getValueAt(i,82).toString().equals("")?"":", "+tabMode.getValueAt(i,82).toString())+"; Reaksi : "+tabMode.getValueAt(i,83).toString()+(tabMode.getValueAt(i,84).toString().equals("")?"":", "+tabMode.getValueAt(i,84).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_riwayat_transfusi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,85);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Tranfusi Darah : "+e);
                        }
                    }

                    //Kebiasaan Ibu
                    if(tabMode.getValueAt(i,94).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kebiasaan Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat-obatan Diminum : "+tabMode.getValueAt(i,86).toString()+(tabMode.getValueAt(i,87).toString().equals("")?"":", "+tabMode.getValueAt(i,87).toString())+"; Obat Tidur/Narkoba : "+tabMode.getValueAt(i,88).toString()+(tabMode.getValueAt(i,89).toString().equals("")?"":", "+tabMode.getValueAt(i,89).toString())+"; Merokok : "+tabMode.getValueAt(i,90).toString()+(tabMode.getValueAt(i,91).toString().equals("")?"":", "+tabMode.getValueAt(i,91).toString())+"; Alkohol : "+tabMode.getValueAt(i,92).toString()+(tabMode.getValueAt(i,93).toString().equals("")?"":", "+tabMode.getValueAt(i,93).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kebiasaan_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,94);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                        }
                    }

                    //Kesadaran dan Keadaan Umum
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kesadaran dan Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,95).toString()+"; Keadaan Umum : "+tabMode.getValueAt(i,96).toString()+"; GCS(E,V,M) : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kesadaran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,98);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran dan Keadaan Umum : "+e);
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,100);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,102);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_hr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,104);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_rr=?",2,new String[]{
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,108);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Down Score
                    if(tabMode.getValueAt(i,110).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Down Score\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,109).toString().equals("")?"-":tabMode.getValueAt(i,109).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_down_score=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,110);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Down Score : "+e);
                        }
                    }

                    //Berat Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,112);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,114);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_lk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,116);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_ld=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,118);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Lingkar Perut
                    if(tabMode.getValueAt(i,120).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,119).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,119).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_lp=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,120);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut : "+e);
                        }
                    }

                    //Golongan Darah
                    if(tabMode.getValueAt(i,124).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Golongan Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Golongan Darah Bayi : "+tabMode.getValueAt(i,121).toString()+"; Ibu : "+tabMode.getValueAt(i,122).toString()+"; Ayah : "+tabMode.getValueAt(i,123).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_golongan_darah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,124);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah : "+e);
                        }
                    }

                    //Sistem Susunan Saraf Pusat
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
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Sistem Susunan Saraf Pusat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gerak Bayi : "+tabMode.getValueAt(i,125).toString()+"; Kepala : "+tabMode.getValueAt(i,126).toString()+(tabMode.getValueAt(i,127).toString().equals("")?"":", "+tabMode.getValueAt(i,127).toString())+"; Ubun-ubun : "+tabMode.getValueAt(i,128).toString()+(tabMode.getValueAt(i,129).toString().equals("")?"":", "+tabMode.getValueAt(i,129).toString())+"; Wajah : "+tabMode.getValueAt(i,130).toString()+(tabMode.getValueAt(i,131).toString().equals("")?"":", "+tabMode.getValueAt(i,131).toString())+"; Kejang : "+tabMode.getValueAt(i,132).toString()+(tabMode.getValueAt(i,133).toString().equals("")?"":", "+tabMode.getValueAt(i,133).toString())+"; Refleks : "+tabMode.getValueAt(i,134).toString()+(tabMode.getValueAt(i,135).toString().equals("")?"":", "+tabMode.getValueAt(i,135).toString())+"; Tangis Bayi : "+tabMode.getValueAt(i,136).toString()+(tabMode.getValueAt(i,137).toString().equals("")?"":", "+tabMode.getValueAt(i,137).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_saraf_pusat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,138);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Susunan Saraf Pusat : "+e);
                        }
                    }

                    //Kardiovaskuler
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Denyut Nadi : "+tabMode.getValueAt(i,139).toString()+"; Sirkulasi : "+tabMode.getValueAt(i,140).toString()+(tabMode.getValueAt(i,141).toString().equals("")?"":", "+tabMode.getValueAt(i,141).toString())+"; Pulsasi : "+tabMode.getValueAt(i,142).toString()+(tabMode.getValueAt(i,143).toString().equals("")?"":", "+tabMode.getValueAt(i,143).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,144);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kardiovaskuler : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,152).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pola Napas : "+tabMode.getValueAt(i,145).toString()+"; Jenis Pernapasan : "+tabMode.getValueAt(i,146).toString()+(tabMode.getValueAt(i,147).toString().equals("")?"":", "+tabMode.getValueAt(i,147).toString())+"; Retraksi : "+tabMode.getValueAt(i,148).toString()+"; Air Entry : "+tabMode.getValueAt(i,149).toString()+"; Merintih : "+tabMode.getValueAt(i,150).toString()+"; Suara Napas : "+tabMode.getValueAt(i,151).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_respirasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,152);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Gastrointestinal
                    if(tabMode.getValueAt(i,169).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Gastrointestinal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Mulut : "+tabMode.getValueAt(i,153).toString()+(tabMode.getValueAt(i,154).toString().equals("")?"":", "+tabMode.getValueAt(i,154).toString())+"; Lidah : "+tabMode.getValueAt(i,155).toString()+(tabMode.getValueAt(i,156).toString().equals("")?"":", "+tabMode.getValueAt(i,156).toString())+"; Tenggorokan : "+tabMode.getValueAt(i,157).toString()+(tabMode.getValueAt(i,158).toString().equals("")?"":", "+tabMode.getValueAt(i,158).toString())+"; Abdomen : "+tabMode.getValueAt(i,159).toString()+(tabMode.getValueAt(i,160).toString().equals("")?"":", "+tabMode.getValueAt(i,160).toString())+"; BAB : "+tabMode.getValueAt(i,161).toString()+(tabMode.getValueAt(i,162).toString().equals("")?"":", "+tabMode.getValueAt(i,162).toString())+"; Warna BAB : "+tabMode.getValueAt(i,163).toString()+(tabMode.getValueAt(i,164).toString().equals("")?"":", "+tabMode.getValueAt(i,164).toString())+"; BAK : "+tabMode.getValueAt(i,165).toString()+(tabMode.getValueAt(i,166).toString().equals("")?"":", "+tabMode.getValueAt(i,166).toString())+"; Warna BAK : "+tabMode.getValueAt(i,167).toString()+(tabMode.getValueAt(i,168).toString().equals("")?"":", "+tabMode.getValueAt(i,168).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_gastrointestinal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,169);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Gastrointestinal : "+e);
                        }
                    }

                    //Neurologi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Neurologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Posisi Mata : "+tabMode.getValueAt(i,170).toString()+"; Kelopak Mata : "+tabMode.getValueAt(i,171).toString()+(tabMode.getValueAt(i,172).toString().equals("")?"":", "+tabMode.getValueAt(i,172).toString())+"; Besar Pupil : "+tabMode.getValueAt(i,173).toString()+"; Konjungtiva : "+tabMode.getValueAt(i,174).toString()+(tabMode.getValueAt(i,175).toString().equals("")?"":", "+tabMode.getValueAt(i,175).toString())+"; Sklera : "+tabMode.getValueAt(i,176).toString()+(tabMode.getValueAt(i,177).toString().equals("")?"":", "+tabMode.getValueAt(i,177).toString())+"; Pendengaran : "+tabMode.getValueAt(i,178).toString()+(tabMode.getValueAt(i,179).toString().equals("")?"":", "+tabMode.getValueAt(i,179).toString())+"; Penciuman : "+tabMode.getValueAt(i,180).toString()+(tabMode.getValueAt(i,181).toString().equals("")?"":", "+tabMode.getValueAt(i,181).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_neurologi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,182);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Neurologi : "+e);
                        }
                    }

                    //Integument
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
                                                    "\"code\": \"29302-7\"," +
                                                    "\"display\": \"Physical findings of Integumentary system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Integument\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Kulit : "+tabMode.getValueAt(i,183).toString()+(tabMode.getValueAt(i,184).toString().equals("")?"":", "+tabMode.getValueAt(i,184).toString())+"; Vernic Kaseosa : "+tabMode.getValueAt(i,185).toString()+(tabMode.getValueAt(i,186).toString().equals("")?"":", "+tabMode.getValueAt(i,186).toString())+"; Turgor : "+tabMode.getValueAt(i,187).toString()+"; Lanugo : "+tabMode.getValueAt(i,188).toString()+"; Kulit : "+tabMode.getValueAt(i,189).toString()+"; Kriteria Risiko Dekubitus : "+tabMode.getValueAt(i,190).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,191);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Integument : "+e);
                        }
                    }

                    //Reproduksi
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
                                                    "\"code\": \"11400-9\"," +
                                                    "\"display\": \"Physical findings of Genitalia Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Reproduksi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Reproduksi : "+tabMode.getValueAt(i,192).toString()+(tabMode.getValueAt(i,193).toString().equals("")?"":", "+tabMode.getValueAt(i,193).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_reproduksi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,194);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Reproduksi : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Sistem Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Rekoil Telinga : "+tabMode.getValueAt(i,195).toString()+(tabMode.getValueAt(i,196).toString().equals("")?"":", "+tabMode.getValueAt(i,196).toString())+"; Lengan : "+tabMode.getValueAt(i,197).toString()+(tabMode.getValueAt(i,198).toString().equals("")?"":", "+tabMode.getValueAt(i,198).toString())+"; Tungkai : "+tabMode.getValueAt(i,199).toString()+(tabMode.getValueAt(i,200).toString().equals("")?"":", "+tabMode.getValueAt(i,200).toString())+"; Garis Telapak Kaki : "+tabMode.getValueAt(i,201).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,202);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Kondisi Psikologis Orang Tua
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kondisi Psikologis Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi Psikologis : "+tabMode.getValueAt(i,203).toString()+"; Gangguan Jiwa : "+tabMode.getValueAt(i,204).toString()+"; Menerima Kondisi Bayi : "+tabMode.getValueAt(i,205).toString()+"; Respon Emosi : "+tabMode.getValueAt(i,206).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,207);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                        }
                    }

                    //Status Pernikahan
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
                                                    "\"code\": \"45404-1\"," +
                                                    "\"display\": \"Marital status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Status Pernikahan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Status Menikah : "+tabMode.getValueAt(i,208).toString()+"; Masalah Pernikahan : "+tabMode.getValueAt(i,209).toString()+(tabMode.getValueAt(i,210).toString().equals("")?"":", "+tabMode.getValueAt(i,210).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_status_menikah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,211);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Pernikahan : "+e);
                        }
                    }

                    //Pekerjaan Orang Tua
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"85658-3\"," +
                                                    "\"display\": \"Occupation [Type]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pekerjaan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,212).toString().equals("")?"-":tabMode.getValueAt(i,212).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pekerjaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,213);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pekerjaan Orang Tua : "+e);
                        }
                    }

                    //Agama dan Nilai Kepercayaan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81364-2\"," +
                                                    "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Agama dan Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Agama : "+tabMode.getValueAt(i,214).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,215).toString()+(tabMode.getValueAt(i,216).toString().equals("")?"":", "+tabMode.getValueAt(i,216).toString())+"; Suku : "+tabMode.getValueAt(i,217).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kepercayaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,218);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Agama dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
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
                                                    "\"code\": \"82589-3\"," +
                                                    "\"display\": \"Highest level of education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pendidikan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,219).toString().equals("")?"-":tabMode.getValueAt(i,219).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pendidikan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,220);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Pembayaran
                    if(tabMode.getValueAt(i,222).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pembayaran\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,221).toString().equals("")?"-":tabMode.getValueAt(i,221).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pembayaran=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,222);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pembayaran : "+e);
                        }
                    }

                    //Tinggal Bersama dan Hubungan Keluarga
                    if(tabMode.getValueAt(i,226).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Tinggal Bersama dan Hubungan Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tinggal Bersama : "+tabMode.getValueAt(i,223).toString()+(tabMode.getValueAt(i,224).toString().equals("")?"":", "+tabMode.getValueAt(i,224).toString())+"; Hubungan Keluarga : "+tabMode.getValueAt(i,225).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_tinggal_bersama=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,226);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Bersama dan Hubungan Keluarga : "+e);
                        }
                    }

                    //Bahasa dan Penterjemah
                    if(tabMode.getValueAt(i,231).toString().equals("")){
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
                                                    "\"code\": \"54899-0\"," +
                                                    "\"display\": \"Preferred language\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Bahasa dan Penterjemah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bahasa Sehari-hari : "+tabMode.getValueAt(i,227).toString()+"; Kemampuan Baca Tulis : "+tabMode.getValueAt(i,228).toString()+"; Butuh Penterjemah : "+tabMode.getValueAt(i,229).toString()+(tabMode.getValueAt(i,230).toString().equals("")?"":", "+tabMode.getValueAt(i,230).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_bahasa=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,231);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Bahasa dan Penterjemah : "+e);
                        }
                    }

                    //Hambatan Belajar
                    if(tabMode.getValueAt(i,237).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Hambatan Belajar\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Terdapat Hambatan Belajar : "+tabMode.getValueAt(i,232).toString()+"; Hambatan : "+tabMode.getValueAt(i,233).toString()+(tabMode.getValueAt(i,234).toString().equals("")?"":", "+tabMode.getValueAt(i,234).toString())+"; Hambatan Cara Bicara : "+tabMode.getValueAt(i,235).toString()+"; Hambatan Bahasa Isyarat : "+tabMode.getValueAt(i,236).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,237);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Belajar : "+e);
                        }
                    }

                    //Cara Belajar Disukai
                    if(tabMode.getValueAt(i,239).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Cara Belajar Disukai\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,238).toString().equals("")?"-":tabMode.getValueAt(i,238).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_cara_belajar=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,239);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Disukai : "+e);
                        }
                    }

                    //Edukasi
                    if(tabMode.getValueAt(i,246).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kesediaan Menerima Informasi : "+tabMode.getValueAt(i,240).toString()+(tabMode.getValueAt(i,241).toString().equals("")?"":", "+tabMode.getValueAt(i,241).toString())+"; Pemahaman Nutrisi : "+tabMode.getValueAt(i,242).toString()+"; Pemahaman Penyakit : "+tabMode.getValueAt(i,243).toString()+"; Pemahaman Pengobatan : "+tabMode.getValueAt(i,244).toString()+"; Pemahaman Perawatan : "+tabMode.getValueAt(i,245).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,246);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(tabMode.getValueAt(i,255).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Skrining Gizi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Masalah Minum (ASI/PASI) : "+tabMode.getValueAt(i,247).toString()+"; Nilai Masalah Minum (ASI/PASI) : "+tabMode.getValueAt(i,248).toString()+"; Penurunan Berat Badan > 10% Dari BBL : "+tabMode.getValueAt(i,249).toString()+"; Nilai Penurunan Berat Badan > 10% Dari BBL : "+tabMode.getValueAt(i,250).toString()+"; Penyakit/Kelainan Yang Menyertai : "+tabMode.getValueAt(i,251).toString()+"; Nilai Penyakit/Kelainan Yang Menyertai : "+tabMode.getValueAt(i,252).toString()+"; Total Skor : "+tabMode.getValueAt(i,253).toString()+"; Keterangan : "+tabMode.getValueAt(i,254).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,255);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Risiko Jatuh Humpty Dumpty
                    if(tabMode.getValueAt(i,272).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Risiko Jatuh Humpty Dumpty\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Umur : "+tabMode.getValueAt(i,256).toString()+"; Nilai Umur : "+tabMode.getValueAt(i,257).toString()+"; Jenis Kelamin : "+tabMode.getValueAt(i,258).toString()+"; Nilai Jenis Kelamin : "+tabMode.getValueAt(i,259).toString()+"; Diagnosa : "+tabMode.getValueAt(i,260).toString()+"; Nilai Diagnosa : "+tabMode.getValueAt(i,261).toString()+"; Gangguan Kognitif : "+tabMode.getValueAt(i,262).toString()+"; Nilai Gangguan Kognitif : "+tabMode.getValueAt(i,263).toString()+"; Faktor Lingkungan : "+tabMode.getValueAt(i,264).toString()+"; Nilai Faktor Lingkungan : "+tabMode.getValueAt(i,265).toString()+"; Efek Obat Penenang/Operasi/Anastesi : "+tabMode.getValueAt(i,266).toString()+"; Nilai Efek Obat Penenang/Operasi/Anastesi : "+tabMode.getValueAt(i,267).toString()+"; Penggunaan Obat : "+tabMode.getValueAt(i,268).toString()+"; Nilai Penggunaan Obat : "+tabMode.getValueAt(i,269).toString()+"; Total Poin : "+tabMode.getValueAt(i,270).toString()+"; Keterangan : "+tabMode.getValueAt(i,271).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,272);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                        }
                    }

                    //Tingkat Nyeri Skala NIPS
                    if(tabMode.getValueAt(i,285).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Tingkat Nyeri Skala NIPS\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ekspresi Wajah : "+tabMode.getValueAt(i,273).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,274).toString()+"; Tangisan : "+tabMode.getValueAt(i,275).toString()+"; Nilai Tangisan : "+tabMode.getValueAt(i,276).toString()+"; Pola Napas : "+tabMode.getValueAt(i,277).toString()+"; Nilai Pola Napas : "+tabMode.getValueAt(i,278).toString()+"; Tungkai : "+tabMode.getValueAt(i,279).toString()+"; Nilai Tungkai : "+tabMode.getValueAt(i,280).toString()+"; Tingkat Kesadaran : "+tabMode.getValueAt(i,281).toString()+"; Nilai Tingkat Kesadaran : "+tabMode.getValueAt(i,282).toString()+"; Total Skor NIPS : "+tabMode.getValueAt(i,283).toString()+"; Keterangan : "+tabMode.getValueAt(i,284).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,285);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tingkat Nyeri Skala NIPS : "+e);
                        }
                    }

                    //Perencanaan Pulang
                    if(tabMode.getValueAt(i,293).toString().equals("")){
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
                                                    "\"code\": \"58222-1\"," +
                                                    "\"display\": \"Discharge plan\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Perencanaan Pulang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diberikan Informasi Perencanaan Pulang : "+tabMode.getValueAt(i,286).toString()+"; Lama Rawat Rata-rata : "+tabMode.getValueAt(i,287).toString()+"; Perencanaan Pulang : "+tabMode.getValueAt(i,288).toString()+"; Kondisi Klinis Saat Pulang : "+tabMode.getValueAt(i,289).toString()+"; Perawatan Lanjutan Di Rumah : "+tabMode.getValueAt(i,290).toString()+"; Cara Transportasi Pulang : "+tabMode.getValueAt(i,291).toString()+"; Transportasi Digunakan : "+tabMode.getValueAt(i,292).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_perencanaan_pulang=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,293);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Perencanaan Pulang : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if((tabMode.getValueAt(i,295).toString().equals("")||tabMode.getValueAt(i,295).toString().equals("-"))&&(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,294).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,295);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_neonatus.kode_masalah,master_masalah_keperawatan_neonatus.nama_masalah,penilaian_awal_keperawatan_ranap_neonatus_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_ranap_neonatus_masalah inner join master_masalah_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_masalah.kode_masalah=master_masalah_keperawatan_neonatus.kode_masalah "+
                        "where penilaian_awal_keperawatan_ranap_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_masalah.kode_masalah"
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
                                        simpanID("penilaian_awal_keperawatan_ranap_neonatus_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                                "select penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana,master_rencana_keperawatan_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_ranap_neonatus_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_ranap_neonatus_rencana inner join master_rencana_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana=master_rencana_keperawatan_neonatus.kode_rencana "+
                                "where master_rencana_keperawatan_neonatus.kode_masalah=? and penilaian_awal_keperawatan_ranap_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana"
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
                                                simpanID("penilaian_awal_keperawatan_ranap_neonatus_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                    //Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,27).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,54).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,64).toString().equals("")&&!tabMode.getValueAt(i,74).toString().equals("")&&!tabMode.getValueAt(i,77).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,85).toString().equals("")&&!tabMode.getValueAt(i,94).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,138).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,152).toString().equals("")&&!tabMode.getValueAt(i,169).toString().equals("")&&!tabMode.getValueAt(i,182).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,202).toString().equals("")&&!tabMode.getValueAt(i,207).toString().equals("")&&!tabMode.getValueAt(i,211).toString().equals("")&&!tabMode.getValueAt(i,213).toString().equals("")&&!tabMode.getValueAt(i,218).toString().equals("")&&!tabMode.getValueAt(i,220).toString().equals("")&&!tabMode.getValueAt(i,222).toString().equals("")&&!tabMode.getValueAt(i,226).toString().equals("")&&!tabMode.getValueAt(i,231).toString().equals("")&&!tabMode.getValueAt(i,237).toString().equals("")&&!tabMode.getValueAt(i,239).toString().equals("")&&!tabMode.getValueAt(i,246).toString().equals("")&&!tabMode.getValueAt(i,255).toString().equals("")&&!tabMode.getValueAt(i,272).toString().equals("")&&!tabMode.getValueAt(i,285).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("")&&(!(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))||(!tabMode.getValueAt(i,295).toString().equals("")&&!tabMode.getValueAt(i,295).toString().equals("-")))&&tabMode.getValueAt(i,296).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,41).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,41).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,43).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,43).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,45).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,45).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,47).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,47).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,49).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,49).toString()).append("\"},");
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
                            if(!tabMode.getValueAt(i,112).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,112).toString()).append("\"},");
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
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))&&!tabMode.getValueAt(i,295).toString().equals("")&&!tabMode.getValueAt(i,295).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,295).toString()).append("\"},");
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Riwayat Kesehatan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,16).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,54).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,64).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,74).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,77).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,85).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,94).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,138).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,152).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,169).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,182).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,202).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Ekonomi, Budaya & Spiritual Orang Tua\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,207).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,211).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,213).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,218).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,220).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,222).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,226).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Komunikasi & Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,231).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,237).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,239).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,246).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,255).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,272).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,285).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Perencanaan Pulang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,293).toString()+"\"}" +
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
                                if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,296);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus : "+e);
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
                                                    "\"code\": \"11459-5\"," +
                                                    "\"display\": \"Transport mode EMS system\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Asal Pasien dan Cara Masuk\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Asal Pasien : "+tabMode.getValueAt(i,9).toString()+"; Cara Masuk : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,11).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                        }
                    }

                    //Informasi
                    if(!tabMode.getValueAt(i,14).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,14).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diperoleh Dari : "+tabMode.getValueAt(i,12).toString()+"; Hubungan Dengan Pasien : "+tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,14).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Keluhan Utama
                    if(!tabMode.getValueAt(i,16).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,16).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Keluhan Utama\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,15).toString().equals("")?"-":tabMode.getValueAt(i,15).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,16).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Prenatal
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Prenatal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,17).toString()+"; P : "+tabMode.getValueAt(i,18).toString()+"; A : "+tabMode.getValueAt(i,19).toString()+"; UK : "+tabMode.getValueAt(i,20).toString()+"; Riwayat Penyakit Ibu : "+tabMode.getValueAt(i,21).toString()+(tabMode.getValueAt(i,22).toString().equals("")?"":", "+tabMode.getValueAt(i,22).toString())+"; Riwayat Pengobatan Ibu Selama Hamil : "+tabMode.getValueAt(i,23).toString()+"; Pernah Dirawat : "+tabMode.getValueAt(i,24).toString()+(tabMode.getValueAt(i,25).toString().equals("")?"":", "+tabMode.getValueAt(i,25).toString())+"; Status Gizi Ibu : "+tabMode.getValueAt(i,26).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,27).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Prenatal : "+e);
                        }
                    }

                    //Riwayat Intranatal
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Intranatal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("G : "+tabMode.getValueAt(i,28).toString()+"; P : "+tabMode.getValueAt(i,29).toString()+"; A : "+tabMode.getValueAt(i,30).toString()+"; Kondisi Saat Lahir : "+tabMode.getValueAt(i,31).toString()+"; Cara Persalinan : "+tabMode.getValueAt(i,32).toString()+(tabMode.getValueAt(i,33).toString().equals("")?"":", "+tabMode.getValueAt(i,33).toString())+"; Letak : "+tabMode.getValueAt(i,34).toString()+"; Tali Pusat : "+tabMode.getValueAt(i,35).toString()+"; Ketuban : "+tabMode.getValueAt(i,36).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,37).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Intranatal : "+e);
                        }
                    }

                    //APGAR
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"1287344004\"," +
                                                    "\"display\": \"Apgar score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - APGAR\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,38).toString().equals("")?"-":tabMode.getValueAt(i,38).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,39).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(!tabMode.getValueAt(i,41).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,40).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,40).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,41).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan Lahir
                    if(!tabMode.getValueAt(i,43).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,42).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,42).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,43).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                        }
                    }

                    //Lingkar Kepala Lahir
                    if(!tabMode.getValueAt(i,45).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,44).toString()).equals("")){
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
                                            "\"text\": \"Lingkar Kepala Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,44).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,45).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala Lahir : "+e);
                        }
                    }

                    //Lingkar Dada Lahir
                    if(!tabMode.getValueAt(i,47).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,46).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,47).toString()+"\"," +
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
                                            "\"text\": \"Lingkar Dada Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,46).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,47).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada Lahir : "+e);
                        }
                    }

                    //Lingkar Perut Lahir
                    if(!tabMode.getValueAt(i,49).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,48).toString()).equals("")){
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
                                            "\"text\": \"Lingkar Perut Lahir\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,48).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,49).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut Lahir : "+e);
                        }
                    }

                    //Faktor Risiko Infeksi
                    if(!tabMode.getValueAt(i,54).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Faktor Risiko Infeksi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+(("Mayor : "+tabMode.getValueAt(i,50).toString()+(tabMode.getValueAt(i,51).toString().equals("")?"":", "+tabMode.getValueAt(i,51).toString())+"; Minor : "+tabMode.getValueAt(i,52).toString()+(tabMode.getValueAt(i,53).toString().equals("")?"":", "+tabMode.getValueAt(i,53).toString())).replace("°"," Derajat")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,54).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Infeksi : "+e);
                        }
                    }

                    //Kebutuhan Nutrisi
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"405033005\"," +
                                                    "\"display\": \"Nutritional status: food and fluid intake\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kebutuhan Nutrisi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nutrisi : "+tabMode.getValueAt(i,55).toString()+(tabMode.getValueAt(i,56).toString().equals("")?"":", "+tabMode.getValueAt(i,56).toString())+"; Frekuensi : "+tabMode.getValueAt(i,57).toString()+"; Kali : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,59).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebutuhan Nutrisi : "+e);
                        }
                    }

                    //Eliminasi
                    if(!tabMode.getValueAt(i,64).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Eliminasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("BAK : "+tabMode.getValueAt(i,60).toString()+(tabMode.getValueAt(i,61).toString().equals("")?"":", "+tabMode.getValueAt(i,61).toString())+"; BAB : "+tabMode.getValueAt(i,62).toString()+(tabMode.getValueAt(i,63).toString().equals("")?"":", "+tabMode.getValueAt(i,63).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,64).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Eliminasi : "+e);
                        }
                    }

                    //Alergi Orang Tua
                    if(!tabMode.getValueAt(i,74).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,74).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Alergi Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Alergi Obat : "+tabMode.getValueAt(i,65).toString()+(tabMode.getValueAt(i,66).toString().equals("")?"":", "+tabMode.getValueAt(i,66).toString())+"; Reaksi : "+tabMode.getValueAt(i,67).toString()+"; Alergi Makanan : "+tabMode.getValueAt(i,68).toString()+(tabMode.getValueAt(i,69).toString().equals("")?"":", "+tabMode.getValueAt(i,69).toString())+"; Reaksi : "+tabMode.getValueAt(i,70).toString()+"; Alergi Lainnya : "+tabMode.getValueAt(i,71).toString()+(tabMode.getValueAt(i,72).toString().equals("")?"":", "+tabMode.getValueAt(i,72).toString())+"; Reaksi : "+tabMode.getValueAt(i,73).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,74).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi Orang Tua : "+e);
                        }
                    }

                    //Riwayat Penyakit Keluarga
                    if(!tabMode.getValueAt(i,77).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,77).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Penyakit Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Penyakit Keluarga : "+tabMode.getValueAt(i,75).toString()+(tabMode.getValueAt(i,76).toString().equals("")?"":", "+tabMode.getValueAt(i,76).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,77).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                        }
                    }

                    //Riwayat Imunisasi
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
                                                    "\"code\": \"11369-6\"," +
                                                    "\"display\": \"History of Immunization note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Imunisasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Imunisasi : "+tabMode.getValueAt(i,78).toString()+(tabMode.getValueAt(i,79).toString().equals("")?"":", "+tabMode.getValueAt(i,79).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,80).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                        }
                    }

                    //Riwayat Tranfusi Darah
                    if(!tabMode.getValueAt(i,85).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,85).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Riwayat Tranfusi Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Riwayat Tranfusi Darah : "+tabMode.getValueAt(i,81).toString()+(tabMode.getValueAt(i,82).toString().equals("")?"":", "+tabMode.getValueAt(i,82).toString())+"; Reaksi : "+tabMode.getValueAt(i,83).toString()+(tabMode.getValueAt(i,84).toString().equals("")?"":", "+tabMode.getValueAt(i,84).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,85).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Tranfusi Darah : "+e);
                        }
                    }

                    //Kebiasaan Ibu
                    if(!tabMode.getValueAt(i,94).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kebiasaan Ibu\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat-obatan Diminum : "+tabMode.getValueAt(i,86).toString()+(tabMode.getValueAt(i,87).toString().equals("")?"":", "+tabMode.getValueAt(i,87).toString())+"; Obat Tidur/Narkoba : "+tabMode.getValueAt(i,88).toString()+(tabMode.getValueAt(i,89).toString().equals("")?"":", "+tabMode.getValueAt(i,89).toString())+"; Merokok : "+tabMode.getValueAt(i,90).toString()+(tabMode.getValueAt(i,91).toString().equals("")?"":", "+tabMode.getValueAt(i,91).toString())+"; Alkohol : "+tabMode.getValueAt(i,92).toString()+(tabMode.getValueAt(i,93).toString().equals("")?"":", "+tabMode.getValueAt(i,93).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,94).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                        }
                    }

                    //Kesadaran dan Keadaan Umum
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kesadaran dan Keadaan Umum\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kesadaran : "+tabMode.getValueAt(i,95).toString()+"; Keadaan Umum : "+tabMode.getValueAt(i,96).toString()+"; GCS(E,V,M) : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,98).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kesadaran dan Keadaan Umum : "+e);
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

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,101).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,102).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,103).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,104).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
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

                    //Down Score
                    if(!tabMode.getValueAt(i,110).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Down Score\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,109).toString().equals("")?"-":tabMode.getValueAt(i,109).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,110).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Down Score : "+e);
                        }
                    }

                    //Berat Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,111).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,112).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,113).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,114).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,115).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,116).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,117).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,118).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Lingkar Perut
                    if(!tabMode.getValueAt(i,120).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,119).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,119).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,120).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Perut : "+e);
                        }
                    }

                    //Golongan Darah
                    if(!tabMode.getValueAt(i,124).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Golongan Darah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Golongan Darah Bayi : "+tabMode.getValueAt(i,121).toString()+"; Ibu : "+tabMode.getValueAt(i,122).toString()+"; Ayah : "+tabMode.getValueAt(i,123).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,124).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Golongan Darah : "+e);
                        }
                    }

                    //Sistem Susunan Saraf Pusat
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
                                                    "\"code\": \"10202-0\"," +
                                                    "\"display\": \"Physical findings of Nervous system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Sistem Susunan Saraf Pusat\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Gerak Bayi : "+tabMode.getValueAt(i,125).toString()+"; Kepala : "+tabMode.getValueAt(i,126).toString()+(tabMode.getValueAt(i,127).toString().equals("")?"":", "+tabMode.getValueAt(i,127).toString())+"; Ubun-ubun : "+tabMode.getValueAt(i,128).toString()+(tabMode.getValueAt(i,129).toString().equals("")?"":", "+tabMode.getValueAt(i,129).toString())+"; Wajah : "+tabMode.getValueAt(i,130).toString()+(tabMode.getValueAt(i,131).toString().equals("")?"":", "+tabMode.getValueAt(i,131).toString())+"; Kejang : "+tabMode.getValueAt(i,132).toString()+(tabMode.getValueAt(i,133).toString().equals("")?"":", "+tabMode.getValueAt(i,133).toString())+"; Refleks : "+tabMode.getValueAt(i,134).toString()+(tabMode.getValueAt(i,135).toString().equals("")?"":", "+tabMode.getValueAt(i,135).toString())+"; Tangis Bayi : "+tabMode.getValueAt(i,136).toString()+(tabMode.getValueAt(i,137).toString().equals("")?"":", "+tabMode.getValueAt(i,137).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,138).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Susunan Saraf Pusat : "+e);
                        }
                    }

                    //Kardiovaskuler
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"11390-2\"," +
                                                    "\"display\": \"Physical findings of Cardiovascular system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kardiovaskuler\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Denyut Nadi : "+tabMode.getValueAt(i,139).toString()+"; Sirkulasi : "+tabMode.getValueAt(i,140).toString()+(tabMode.getValueAt(i,141).toString().equals("")?"":", "+tabMode.getValueAt(i,141).toString())+"; Pulsasi : "+tabMode.getValueAt(i,142).toString()+(tabMode.getValueAt(i,143).toString().equals("")?"":", "+tabMode.getValueAt(i,143).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,144).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kardiovaskuler : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,152).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,152).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Respirasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Pola Napas : "+tabMode.getValueAt(i,145).toString()+"; Jenis Pernapasan : "+tabMode.getValueAt(i,146).toString()+(tabMode.getValueAt(i,147).toString().equals("")?"":", "+tabMode.getValueAt(i,147).toString())+"; Retraksi : "+tabMode.getValueAt(i,148).toString()+"; Air Entry : "+tabMode.getValueAt(i,149).toString()+"; Merintih : "+tabMode.getValueAt(i,150).toString()+"; Suara Napas : "+tabMode.getValueAt(i,151).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,152).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Gastrointestinal
                    if(!tabMode.getValueAt(i,169).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,169).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Gastrointestinal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Mulut : "+tabMode.getValueAt(i,153).toString()+(tabMode.getValueAt(i,154).toString().equals("")?"":", "+tabMode.getValueAt(i,154).toString())+"; Lidah : "+tabMode.getValueAt(i,155).toString()+(tabMode.getValueAt(i,156).toString().equals("")?"":", "+tabMode.getValueAt(i,156).toString())+"; Tenggorokan : "+tabMode.getValueAt(i,157).toString()+(tabMode.getValueAt(i,158).toString().equals("")?"":", "+tabMode.getValueAt(i,158).toString())+"; Abdomen : "+tabMode.getValueAt(i,159).toString()+(tabMode.getValueAt(i,160).toString().equals("")?"":", "+tabMode.getValueAt(i,160).toString())+"; BAB : "+tabMode.getValueAt(i,161).toString()+(tabMode.getValueAt(i,162).toString().equals("")?"":", "+tabMode.getValueAt(i,162).toString())+"; Warna BAB : "+tabMode.getValueAt(i,163).toString()+(tabMode.getValueAt(i,164).toString().equals("")?"":", "+tabMode.getValueAt(i,164).toString())+"; BAK : "+tabMode.getValueAt(i,165).toString()+(tabMode.getValueAt(i,166).toString().equals("")?"":", "+tabMode.getValueAt(i,166).toString())+"; Warna BAK : "+tabMode.getValueAt(i,167).toString()+(tabMode.getValueAt(i,168).toString().equals("")?"":", "+tabMode.getValueAt(i,168).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,169).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Gastrointestinal : "+e);
                        }
                    }

                    //Neurologi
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Neurologi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Posisi Mata : "+tabMode.getValueAt(i,170).toString()+"; Kelopak Mata : "+tabMode.getValueAt(i,171).toString()+(tabMode.getValueAt(i,172).toString().equals("")?"":", "+tabMode.getValueAt(i,172).toString())+"; Besar Pupil : "+tabMode.getValueAt(i,173).toString()+"; Konjungtiva : "+tabMode.getValueAt(i,174).toString()+(tabMode.getValueAt(i,175).toString().equals("")?"":", "+tabMode.getValueAt(i,175).toString())+"; Sklera : "+tabMode.getValueAt(i,176).toString()+(tabMode.getValueAt(i,177).toString().equals("")?"":", "+tabMode.getValueAt(i,177).toString())+"; Pendengaran : "+tabMode.getValueAt(i,178).toString()+(tabMode.getValueAt(i,179).toString().equals("")?"":", "+tabMode.getValueAt(i,179).toString())+"; Penciuman : "+tabMode.getValueAt(i,180).toString()+(tabMode.getValueAt(i,181).toString().equals("")?"":", "+tabMode.getValueAt(i,181).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,182).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Neurologi : "+e);
                        }
                    }

                    //Integument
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
                                                    "\"code\": \"29302-7\"," +
                                                    "\"display\": \"Physical findings of Integumentary system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Integument\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Kulit : "+tabMode.getValueAt(i,183).toString()+(tabMode.getValueAt(i,184).toString().equals("")?"":", "+tabMode.getValueAt(i,184).toString())+"; Vernic Kaseosa : "+tabMode.getValueAt(i,185).toString()+(tabMode.getValueAt(i,186).toString().equals("")?"":", "+tabMode.getValueAt(i,186).toString())+"; Turgor : "+tabMode.getValueAt(i,187).toString()+"; Lanugo : "+tabMode.getValueAt(i,188).toString()+"; Kulit : "+tabMode.getValueAt(i,189).toString()+"; Kriteria Risiko Dekubitus : "+tabMode.getValueAt(i,190).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,191).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Integument : "+e);
                        }
                    }

                    //Reproduksi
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
                                                    "\"code\": \"11400-9\"," +
                                                    "\"display\": \"Physical findings of Genitalia Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Reproduksi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Reproduksi : "+tabMode.getValueAt(i,192).toString()+(tabMode.getValueAt(i,193).toString().equals("")?"":", "+tabMode.getValueAt(i,193).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,194).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Reproduksi : "+e);
                        }
                    }

                    //Sistem Muskuloskeletal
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
                                                    "\"code\": \"11410-8\"," +
                                                    "\"display\": \"Physical findings of Musculoskeletal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Sistem Muskuloskeletal\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Rekoil Telinga : "+tabMode.getValueAt(i,195).toString()+(tabMode.getValueAt(i,196).toString().equals("")?"":", "+tabMode.getValueAt(i,196).toString())+"; Lengan : "+tabMode.getValueAt(i,197).toString()+(tabMode.getValueAt(i,198).toString().equals("")?"":", "+tabMode.getValueAt(i,198).toString())+"; Tungkai : "+tabMode.getValueAt(i,199).toString()+(tabMode.getValueAt(i,200).toString().equals("")?"":", "+tabMode.getValueAt(i,200).toString())+"; Garis Telapak Kaki : "+tabMode.getValueAt(i,201).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,202).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                        }
                    }

                    //Kondisi Psikologis Orang Tua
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Kondisi Psikologis Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kondisi Psikologis : "+tabMode.getValueAt(i,203).toString()+"; Gangguan Jiwa : "+tabMode.getValueAt(i,204).toString()+"; Menerima Kondisi Bayi : "+tabMode.getValueAt(i,205).toString()+"; Respon Emosi : "+tabMode.getValueAt(i,206).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,207).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                        }
                    }

                    //Status Pernikahan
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
                                                    "\"code\": \"45404-1\"," +
                                                    "\"display\": \"Marital status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Status Pernikahan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Status Menikah : "+tabMode.getValueAt(i,208).toString()+"; Masalah Pernikahan : "+tabMode.getValueAt(i,209).toString()+(tabMode.getValueAt(i,210).toString().equals("")?"":", "+tabMode.getValueAt(i,210).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,211).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Pernikahan : "+e);
                        }
                    }

                    //Pekerjaan Orang Tua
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"85658-3\"," +
                                                    "\"display\": \"Occupation [Type]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pekerjaan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,212).toString().equals("")?"-":tabMode.getValueAt(i,212).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,213).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pekerjaan Orang Tua : "+e);
                        }
                    }

                    //Agama dan Nilai Kepercayaan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"81364-2\"," +
                                                    "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Agama dan Nilai Kepercayaan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Agama : "+tabMode.getValueAt(i,214).toString()+"; Nilai Kepercayaan : "+tabMode.getValueAt(i,215).toString()+(tabMode.getValueAt(i,216).toString().equals("")?"":", "+tabMode.getValueAt(i,216).toString())+"; Suku : "+tabMode.getValueAt(i,217).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,218).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Agama dan Nilai Kepercayaan : "+e);
                        }
                    }

                    //Pendidikan Orang Tua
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
                                                    "\"code\": \"82589-3\"," +
                                                    "\"display\": \"Highest level of education\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pendidikan Orang Tua\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,219).toString().equals("")?"-":tabMode.getValueAt(i,219).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,220).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                        }
                    }

                    //Pembayaran
                    if(!tabMode.getValueAt(i,222).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,222).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Pembayaran\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,221).toString().equals("")?"-":tabMode.getValueAt(i,221).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,222).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pembayaran : "+e);
                        }
                    }

                    //Tinggal Bersama dan Hubungan Keluarga
                    if(!tabMode.getValueAt(i,226).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,226).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Tinggal Bersama dan Hubungan Keluarga\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Tinggal Bersama : "+tabMode.getValueAt(i,223).toString()+(tabMode.getValueAt(i,224).toString().equals("")?"":", "+tabMode.getValueAt(i,224).toString())+"; Hubungan Keluarga : "+tabMode.getValueAt(i,225).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,226).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggal Bersama dan Hubungan Keluarga : "+e);
                        }
                    }

                    //Bahasa dan Penterjemah
                    if(!tabMode.getValueAt(i,231).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,231).toString()+"\"," +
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
                                                    "\"code\": \"54899-0\"," +
                                                    "\"display\": \"Preferred language\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Bahasa dan Penterjemah\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Bahasa Sehari-hari : "+tabMode.getValueAt(i,227).toString()+"; Kemampuan Baca Tulis : "+tabMode.getValueAt(i,228).toString()+"; Butuh Penterjemah : "+tabMode.getValueAt(i,229).toString()+(tabMode.getValueAt(i,230).toString().equals("")?"":", "+tabMode.getValueAt(i,230).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,231).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Bahasa dan Penterjemah : "+e);
                        }
                    }

                    //Hambatan Belajar
                    if(!tabMode.getValueAt(i,237).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,237).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Hambatan Belajar\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Terdapat Hambatan Belajar : "+tabMode.getValueAt(i,232).toString()+"; Hambatan : "+tabMode.getValueAt(i,233).toString()+(tabMode.getValueAt(i,234).toString().equals("")?"":", "+tabMode.getValueAt(i,234).toString())+"; Hambatan Cara Bicara : "+tabMode.getValueAt(i,235).toString()+"; Hambatan Bahasa Isyarat : "+tabMode.getValueAt(i,236).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,237).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hambatan Belajar : "+e);
                        }
                    }

                    //Cara Belajar Disukai
                    if(!tabMode.getValueAt(i,239).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,239).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Cara Belajar Disukai\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,238).toString().equals("")?"-":tabMode.getValueAt(i,238).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,239).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Belajar Disukai : "+e);
                        }
                    }

                    //Edukasi
                    if(!tabMode.getValueAt(i,246).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,246).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Kesediaan Menerima Informasi : "+tabMode.getValueAt(i,240).toString()+(tabMode.getValueAt(i,241).toString().equals("")?"":", "+tabMode.getValueAt(i,241).toString())+"; Pemahaman Nutrisi : "+tabMode.getValueAt(i,242).toString()+"; Pemahaman Penyakit : "+tabMode.getValueAt(i,243).toString()+"; Pemahaman Pengobatan : "+tabMode.getValueAt(i,244).toString()+"; Pemahaman Perawatan : "+tabMode.getValueAt(i,245).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,246).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi : "+e);
                        }
                    }

                    //Skrining Gizi
                    if(!tabMode.getValueAt(i,255).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,255).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Skrining Gizi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Masalah Minum (ASI/PASI) : "+tabMode.getValueAt(i,247).toString()+"; Nilai Masalah Minum (ASI/PASI) : "+tabMode.getValueAt(i,248).toString()+"; Penurunan Berat Badan > 10% Dari BBL : "+tabMode.getValueAt(i,249).toString()+"; Nilai Penurunan Berat Badan > 10% Dari BBL : "+tabMode.getValueAt(i,250).toString()+"; Penyakit/Kelainan Yang Menyertai : "+tabMode.getValueAt(i,251).toString()+"; Nilai Penyakit/Kelainan Yang Menyertai : "+tabMode.getValueAt(i,252).toString()+"; Total Skor : "+tabMode.getValueAt(i,253).toString()+"; Keterangan : "+tabMode.getValueAt(i,254).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,255).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Skrining Gizi : "+e);
                        }
                    }

                    //Risiko Jatuh Humpty Dumpty
                    if(!tabMode.getValueAt(i,272).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,272).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Risiko Jatuh Humpty Dumpty\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Umur : "+tabMode.getValueAt(i,256).toString()+"; Nilai Umur : "+tabMode.getValueAt(i,257).toString()+"; Jenis Kelamin : "+tabMode.getValueAt(i,258).toString()+"; Nilai Jenis Kelamin : "+tabMode.getValueAt(i,259).toString()+"; Diagnosa : "+tabMode.getValueAt(i,260).toString()+"; Nilai Diagnosa : "+tabMode.getValueAt(i,261).toString()+"; Gangguan Kognitif : "+tabMode.getValueAt(i,262).toString()+"; Nilai Gangguan Kognitif : "+tabMode.getValueAt(i,263).toString()+"; Faktor Lingkungan : "+tabMode.getValueAt(i,264).toString()+"; Nilai Faktor Lingkungan : "+tabMode.getValueAt(i,265).toString()+"; Efek Obat Penenang/Operasi/Anastesi : "+tabMode.getValueAt(i,266).toString()+"; Nilai Efek Obat Penenang/Operasi/Anastesi : "+tabMode.getValueAt(i,267).toString()+"; Penggunaan Obat : "+tabMode.getValueAt(i,268).toString()+"; Nilai Penggunaan Obat : "+tabMode.getValueAt(i,269).toString()+"; Total Poin : "+tabMode.getValueAt(i,270).toString()+"; Keterangan : "+tabMode.getValueAt(i,271).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,272).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                        }
                    }

                    //Tingkat Nyeri Skala NIPS
                    if(!tabMode.getValueAt(i,285).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,285).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Tingkat Nyeri Skala NIPS\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Ekspresi Wajah : "+tabMode.getValueAt(i,273).toString()+"; Nilai Ekspresi Wajah : "+tabMode.getValueAt(i,274).toString()+"; Tangisan : "+tabMode.getValueAt(i,275).toString()+"; Nilai Tangisan : "+tabMode.getValueAt(i,276).toString()+"; Pola Napas : "+tabMode.getValueAt(i,277).toString()+"; Nilai Pola Napas : "+tabMode.getValueAt(i,278).toString()+"; Tungkai : "+tabMode.getValueAt(i,279).toString()+"; Nilai Tungkai : "+tabMode.getValueAt(i,280).toString()+"; Tingkat Kesadaran : "+tabMode.getValueAt(i,281).toString()+"; Nilai Tingkat Kesadaran : "+tabMode.getValueAt(i,282).toString()+"; Total Skor NIPS : "+tabMode.getValueAt(i,283).toString()+"; Keterangan : "+tabMode.getValueAt(i,284).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,285).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tingkat Nyeri Skala NIPS : "+e);
                        }
                    }

                    //Perencanaan Pulang
                    if(!tabMode.getValueAt(i,293).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,293).toString()+"\"," +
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
                                                    "\"code\": \"58222-1\"," +
                                                    "\"display\": \"Discharge plan\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus - Perencanaan Pulang\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diberikan Informasi Perencanaan Pulang : "+tabMode.getValueAt(i,286).toString()+"; Lama Rawat Rata-rata : "+tabMode.getValueAt(i,287).toString()+"; Perencanaan Pulang : "+tabMode.getValueAt(i,288).toString()+"; Kondisi Klinis Saat Pulang : "+tabMode.getValueAt(i,289).toString()+"; Perawatan Lanjutan Di Rumah : "+tabMode.getValueAt(i,290).toString()+"; Cara Transportasi Pulang : "+tabMode.getValueAt(i,291).toString()+"; Transportasi Digunakan : "+tabMode.getValueAt(i,292).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,293).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Perencanaan Pulang : "+e);
                        }
                    }

                    //Rencana Keperawatan Lainnya
                    if(!tabMode.getValueAt(i,295).toString().equals("")&&!tabMode.getValueAt(i,295).toString().equals("-")&&(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,295).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,294).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,295).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Keperawatan : "+e);
                        }
                    }

                    //Masalah Keperawatan
                    ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_neonatus.kode_masalah,master_masalah_keperawatan_neonatus.nama_masalah,penilaian_awal_keperawatan_ranap_neonatus_masalah.id_condition_masalah "+
                        "from penilaian_awal_keperawatan_ranap_neonatus_masalah inner join master_masalah_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_masalah.kode_masalah=master_masalah_keperawatan_neonatus.kode_masalah "+
                        "where penilaian_awal_keperawatan_ranap_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_masalah.kode_masalah"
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
                                "select penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana,master_rencana_keperawatan_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_ranap_neonatus_rencana.id_careplan_rencana "+
                                "from penilaian_awal_keperawatan_ranap_neonatus_rencana inner join master_rencana_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana=master_rencana_keperawatan_neonatus.kode_rencana "+
                                "where master_rencana_keperawatan_neonatus.kode_masalah=? and penilaian_awal_keperawatan_ranap_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana"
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

                    //Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,27).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,54).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,64).toString().equals("")&&!tabMode.getValueAt(i,74).toString().equals("")&&!tabMode.getValueAt(i,77).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,85).toString().equals("")&&!tabMode.getValueAt(i,94).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,138).toString().equals("")&&!tabMode.getValueAt(i,144).toString().equals("")&&!tabMode.getValueAt(i,152).toString().equals("")&&!tabMode.getValueAt(i,169).toString().equals("")&&!tabMode.getValueAt(i,182).toString().equals("")&&!tabMode.getValueAt(i,191).toString().equals("")&&!tabMode.getValueAt(i,194).toString().equals("")&&!tabMode.getValueAt(i,202).toString().equals("")&&!tabMode.getValueAt(i,207).toString().equals("")&&!tabMode.getValueAt(i,211).toString().equals("")&&!tabMode.getValueAt(i,213).toString().equals("")&&!tabMode.getValueAt(i,218).toString().equals("")&&!tabMode.getValueAt(i,220).toString().equals("")&&!tabMode.getValueAt(i,222).toString().equals("")&&!tabMode.getValueAt(i,226).toString().equals("")&&!tabMode.getValueAt(i,231).toString().equals("")&&!tabMode.getValueAt(i,237).toString().equals("")&&!tabMode.getValueAt(i,239).toString().equals("")&&!tabMode.getValueAt(i,246).toString().equals("")&&!tabMode.getValueAt(i,255).toString().equals("")&&!tabMode.getValueAt(i,272).toString().equals("")&&!tabMode.getValueAt(i,285).toString().equals("")&&!tabMode.getValueAt(i,293).toString().equals("")&&(!(!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))||(!tabMode.getValueAt(i,295).toString().equals("")&&!tabMode.getValueAt(i,295).toString().equals("-")))&&!tabMode.getValueAt(i,296).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,41).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,41).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,43).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,43).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,45).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,45).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,47).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,47).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,49).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,49).toString()).append("\"},");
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
                            if(!tabMode.getValueAt(i,112).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,112).toString()).append("\"},");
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
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,294).toString().equals("")&&!tabMode.getValueAt(i,294).toString().equals("-"))&&!tabMode.getValueAt(i,295).toString().equals("")&&!tabMode.getValueAt(i,295).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,295).toString()).append("\"},");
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
                                        "\"id\": \""+tabMode.getValueAt(i,296).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Riwayat Kesehatan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,16).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,54).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,64).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,74).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,77).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,85).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,94).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,138).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,144).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,152).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,169).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,182).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,191).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,194).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,202).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Psikososial, Ekonomi, Budaya & Spiritual Orang Tua\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,207).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,211).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,213).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,218).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,220).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,222).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,226).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kebutuhan Komunikasi & Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,231).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,237).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,239).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,246).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skrining Gizi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,255).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,272).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,285).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Perencanaan Pulang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,293).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                    "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,296).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus : "+e);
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
