package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanIntensifDewasa extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("cara_masuk"),rsdata.getString("keterangan_cara_masuk"),
                        rsdata.getString("kondisi_tiba"),rsdata.getString("keterangan_kondisi_tiba"),rsdata.getString("kasus_trauma"),rsdata.getString("keterangan_kasus_trauma"),rsdata.getString("id_observation_cara_masuk"),rsdata.getString("informasi"),rsdata.getString("ket_informasi"),rsdata.getString("id_observation_informasi"),
                        rsdata.getString("diagnosis_medis"),rsdata.getString("id_condition_diagnosis_medis"),rsdata.getString("rpd_diabetes"),rsdata.getString("rpd_hepatitis"),rsdata.getString("rpd_stroke"),rsdata.getString("rpd_ginjal"),rsdata.getString("rpd_hipertensi"),rsdata.getString("rpd_tbc"),rsdata.getString("rpd_jantung"),
                        rsdata.getString("rpd_keganasan"),rsdata.getString("rpd_lainnya"),rsdata.getString("id_observation_rpd"),rsdata.getString("pernah_dirawat"),rsdata.getString("dirawat_kapan"),rsdata.getString("dirawat_dimana"),rsdata.getString("dirawat_sakit_apa"),rsdata.getString("riwayat_operasi"),
                        rsdata.getString("id_observation_riwayat_dirawat"),rsdata.getString("obat_saat_ini"),rsdata.getString("komplementer_jamu_herbal"),rsdata.getString("komplementer_akupunktur"),rsdata.getString("komplementer_pijat_massage"),rsdata.getString("komplementer_lainnya"),rsdata.getString("id_observation_obat"),
                        rsdata.getString("alergi"),rsdata.getString("id_observation_alergi"),rsdata.getString("merokok"),rsdata.getString("jumlah_rokok"),rsdata.getString("alkohol"),rsdata.getString("jumlah_alkohol"),rsdata.getString("obat_tidur_narkoba"),rsdata.getString("olahraga"),rsdata.getString("id_observation_kebiasaan"),
                        rsdata.getString("rpk_asma"),rsdata.getString("rpk_hipertensi"),rsdata.getString("rpk_jantung"),rsdata.getString("rpk_diabetes"),rsdata.getString("rpk_lainnya"),rsdata.getString("id_observation_rpk"),rsdata.getString("keluhan_utama"),rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("lama_keluhan"),
                        rsdata.getString("mulai_timbul_keluhan"),rsdata.getString("sifat_keluhan"),rsdata.getString("penyerta_nyeri"),rsdata.getString("penyerta_deformitas"),rsdata.getString("penyerta_hilang_fungsi"),rsdata.getString("penyerta_kekakuan_sendi"),rsdata.getString("penyerta_bengkak_hematoma"),
                        rsdata.getString("penyerta_keterbatasan_gerak"),rsdata.getString("faktor_pencetus"),rsdata.getString("keterangan_faktor_pencetus"),rsdata.getString("perjalanan_penyakit"),rsdata.getString("pengobatan_dilakukan"),rsdata.getString("id_observation_rps"),rsdata.getString("kesadaran"),rsdata.getString("gcs_e"),
                        rsdata.getString("gcs_m"),rsdata.getString("gcs_v"),rsdata.getString("id_observation_kesadaran"),rsdata.getString("td"),rsdata.getString("id_observation_td"),rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("rr"),
                        rsdata.getString("id_observation_rr"),rsdata.getString("spo2"),rsdata.getString("id_observation_spo2"),rsdata.getString("bb"),rsdata.getString("id_observation_bb"),rsdata.getString("tb"),rsdata.getString("id_observation_tb"),rsdata.getString("lingkar_kepala"),rsdata.getString("id_observation_lingkar_kepala"),
                        rsdata.getString("penglihatan"),rsdata.getString("penciuman"),rsdata.getString("pendengaran"),rsdata.getString("id_observation_sensorik"),rsdata.getString("kognitif"),rsdata.getString("id_observation_kognitif"),rsdata.getString("aktivitas_sehari_hari"),rsdata.getString("berjalan"),
                        rsdata.getString("personal_hygiene"),rsdata.getString("kebutuhan_tidur"),rsdata.getString("id_observation_status_fungsional"),rsdata.getString("bentuk_dada"),rsdata.getString("suara_napas"),rsdata.getString("obstruksi_jalan_napas"),rsdata.getString("jenis_napas"),rsdata.getString("irama_napas"),
                        rsdata.getString("batuk"),rsdata.getString("sekret"),rsdata.getString("retraksi_dada"),rsdata.getString("keterangan_retraksi_dada"),rsdata.getString("pernapasan_cuping_hidung"),rsdata.getString("alat_bantu_napas"),rsdata.getString("keterangan_alat_bantu_napas"),rsdata.getString("penggunaan_ventilator"),
                        rsdata.getString("wsd"),rsdata.getString("id_observation_pernapasan"),rsdata.getString("nadi_karotis"),rsdata.getString("nadi_perifer"),rsdata.getString("nyeri_dada"),rsdata.getString("irama_jantung"),rsdata.getString("bunyi_jantung"),rsdata.getString("crt"),rsdata.getString("akral"),rsdata.getString("jvp"),
                        rsdata.getString("cvp"),rsdata.getString("id_observation_kardiovaskuler"),rsdata.getString("interpretasi_ekg"),rsdata.getString("id_observation_ekg"),rsdata.getString("refleks_fisiologis"),rsdata.getString("refleks_patologis"),rsdata.getString("keluhan_pusing"),rsdata.getString("pupil"),
                        rsdata.getString("tanda_ptik"),rsdata.getString("curiga_fraktur_cervikal"),rsdata.getString("tekanan_intrakranial"),rsdata.getString("id_observation_persyarafan"),rsdata.getString("kebersihan_genital"),rsdata.getString("keluhan_kencing"),rsdata.getString("produksi_urin"),rsdata.getString("intake_oral"),
                        rsdata.getString("intake_parenteral"),rsdata.getString("alat_bantu_kateter"),rsdata.getString("id_observation_perkemihan"),rsdata.getString("mukosa_mulut"),rsdata.getString("tenggorokan"),rsdata.getString("abdomen"),rsdata.getString("nyeri_tekan"),rsdata.getString("luka_operasi"),rsdata.getString("jejas_abdomen"),
                        rsdata.getString("peristaltik"),rsdata.getString("bab"),rsdata.getString("konsistensi_bab"),rsdata.getString("id_observation_pencernaan"),rsdata.getString("diet"),rsdata.getString("porsi_makan"),rsdata.getString("id_observation_diet"),rsdata.getString("pergerakan_sendi"),rsdata.getString("kekuatan_otot"),
                        rsdata.getString("kelainan_ekstremitas"),rsdata.getString("kelainan_tulang_belakang"),rsdata.getString("fraktur"),rsdata.getString("traksi_spalk_gips"),rsdata.getString("sindrom_kompartemen"),rsdata.getString("id_observation_muskuloskeletal"),rsdata.getString("kulit"),rsdata.getString("dekubitus"),
                        rsdata.getString("luka"),rsdata.getString("id_observation_integumen"),rsdata.getString("hipoglikemia"),rsdata.getString("hiperglikemia"),rsdata.getString("id_observation_endokrin"),rsdata.getString("status_psikologis"),rsdata.getString("keterangan_psikologis"),rsdata.getString("id_observation_psikologis"),
                        rsdata.getString("hubungan_keluarga"),rsdata.getString("tinggal_dengan"),rsdata.getString("keterangan_tinggal_dengan"),rsdata.getString("id_observation_hubungan"),rsdata.getString("kebutuhan_spiritual"),rsdata.getString("keterangan_kebutuhan_spiritual"),rsdata.getString("nilai_kepercayaan"),
                        rsdata.getString("keterangan_nilai_kepercayaan"),rsdata.getString("id_observation_spiritual"),rsdata.getString("kendala_biaya"),rsdata.getString("keterangan_kendala_biaya"),rsdata.getString("id_observation_biaya"),rsdata.getString("laboratorium"),rsdata.getString("id_observation_laboratorium"),
                        rsdata.getString("radiologi"),rsdata.getString("id_observation_radiologi"),rsdata.getString("bicara"),rsdata.getString("keterangan_bicara"),rsdata.getString("bahasa_aktif_pasif"),rsdata.getString("perlu_penerjemah"),rsdata.getString("bahasa_penerjemah"),rsdata.getString("bahasa_isyarat"),
                        rsdata.getString("id_observation_komunikasi"),rsdata.getString("hambatan_bahasa"),rsdata.getString("hambatan_cemas"),rsdata.getString("hambatan_kognitif"),rsdata.getString("hambatan_pendengaran"),rsdata.getString("hambatan_penglihatan"),rsdata.getString("hambatan_emosi"),rsdata.getString("hambatan_hilang_memori"),
                        rsdata.getString("hambatan_motivasi_buruk"),rsdata.getString("hambatan_kesulitan_bicara"),rsdata.getString("hambatan_keterbatasan_fisik"),rsdata.getString("hambatan_buta_huruf"),rsdata.getString("hambatan_budaya_spiritual_agama"),rsdata.getString("hambatan_lainnya"),rsdata.getString("belajar_menulis"),
                        rsdata.getString("belajar_diskusi"),rsdata.getString("belajar_mendengar"),rsdata.getString("belajar_demonstrasi"),rsdata.getString("belajar_membaca"),rsdata.getString("belajar_audio_visual"),rsdata.getString("id_observation_hambatan_belajar"),rsdata.getString("pendidikan_pj"),
                        rsdata.getString("keterangan_pendidikan_pj"),rsdata.getString("id_observation_pendidikan_pj"),rsdata.getString("info_proses_penyakit"),rsdata.getString("info_terapi_obat"),rsdata.getString("info_lainnya"),rsdata.getString("id_observation_edukasi"),rsdata.getString("morse_skala1"),
                        rsdata.getString("morse_nilai1"),rsdata.getString("morse_skala2"),rsdata.getString("morse_nilai2"),rsdata.getString("morse_skala3"),rsdata.getString("morse_nilai3"),rsdata.getString("morse_skala4"),rsdata.getString("morse_nilai4"),rsdata.getString("morse_skala5"),rsdata.getString("morse_nilai5"),
                        rsdata.getString("morse_skala6"),rsdata.getString("morse_nilai6"),rsdata.getString("morse_total"),rsdata.getString("id_observation_risiko_jatuh"),rsdata.getString("kategori_pasien"),rsdata.getString("mst_skala1"),rsdata.getString("mst_nilai1"),rsdata.getString("mst_skala2"),rsdata.getString("mst_nilai2"),
                        rsdata.getString("mst_total"),rsdata.getString("diagnosis_khusus_gizi"),rsdata.getString("keterangan_diagnosis_khusus_gizi"),rsdata.getString("mna_skala1"),rsdata.getString("mna_nilai1"),rsdata.getString("mna_skala2"),rsdata.getString("mna_nilai2"),rsdata.getString("mna_skala3"),rsdata.getString("mna_nilai3"),
                        rsdata.getString("mna_skala4"),rsdata.getString("mna_nilai4"),rsdata.getString("mna_skala5"),rsdata.getString("mna_nilai5"),rsdata.getString("mna_skala6"),rsdata.getString("mna_nilai6"),rsdata.getString("mna_total"),rsdata.getString("diberitahukan_ke_gizi"),rsdata.getString("jam_diberitahukan_ke_gizi"),
                        rsdata.getString("dibaca_ahli_gizi"),rsdata.getString("jam_dibaca_ahli_gizi"),rsdata.getString("id_observation_skrining_gizi"),rsdata.getString("keluhan_nyeri"),rsdata.getString("alat_ukur_nyeri"),rsdata.getString("skala_nyeri"),rsdata.getString("kategori_nyeri"),rsdata.getString("lokasi_nyeri"),
                        rsdata.getString("nyeri_berpindah"),rsdata.getString("lama_nyeri"),rsdata.getString("frekuensi_nyeri"),rsdata.getString("durasi_nyeri"),rsdata.getString("rasa_nyeri_tajam"),rsdata.getString("rasa_nyeri_tumpul"),rsdata.getString("rasa_nyeri_ditarik"),rsdata.getString("rasa_nyeri_ditusuk"),
                        rsdata.getString("rasa_nyeri_dipukul"),rsdata.getString("rasa_nyeri_dibakar"),rsdata.getString("rasa_nyeri_berdenyut"),rsdata.getString("rasa_nyeri_ditikam"),rsdata.getString("rasa_nyeri_kram"),rsdata.getString("peringan_nyeri_kompres"),rsdata.getString("peringan_nyeri_aktivitas"),
                        rsdata.getString("peringan_nyeri_minum_obat"),rsdata.getString("peringan_nyeri_berubah_posisi"),rsdata.getString("peringan_nyeri_lainnya"),rsdata.getString("id_observation_nyeri"),rsdata.getString("rencana"),rsdata.getString("id_careplan_rencana"),rsdata.getString("id_composition")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rsdata!=null){
                    rsdata.close();
                }
                if(psdata!=null){
                    psdata.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Intensif Dewasa : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder rencanabuilder = new StringBuilder();

                //Cara Masuk dan Kondisi Tiba
                if(baris[15].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Cara Masuk : "+baris[9].toString()+"; Keterangan Cara Masuk : "+baris[10].toString()+"; Kondisi Saat Tiba : "+baris[11].toString()+"; Keterangan Kondisi Tiba : "+baris[12].toString()+"; Kasus Trauma : "+baris[13].toString()+"; Keterangan Kasus Trauma : "+baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Masuk dan Kondisi Tiba : "+e);
                    }
                }

                //Informasi
                if(baris[18].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Anamnesis : "+baris[16].toString()+"; Keterangan : "+baris[17].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
                if(baris[30].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diabetes Melitus : "+baris[21].toString()+"; Hepatitis : "+baris[22].toString()+"; Stroke : "+baris[23].toString()+"; Ginjal : "+baris[24].toString()+"; Hipertensi : "+baris[25].toString()+"; TBC : "+baris[26].toString()+"; Jantung : "+baris[27].toString()+"; Keganasan : "+baris[28].toString()+"; Lainnya : "+baris[29].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Dirawat dan Operasi
                if(baris[36].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pernah Dirawat : "+baris[31].toString()+"; Kapan : "+baris[32].toString()+"; Dimana : "+baris[33].toString()+"; Sakit Apa : "+baris[34].toString()+"; Riwayat Operasi : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_riwayat_dirawat=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Dirawat dan Operasi : "+e);
                    }
                }

                //Riwayat Pengobatan
                if(baris[42].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat Saat Ini : "+baris[37].toString()+"; Jamu/Herbal : "+baris[38].toString()+"; Akupunktur : "+baris[39].toString()+"; Pijat/Massage : "+baris[40].toString()+"; Terapi Komplementer Lainnya : "+baris[41].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_obat=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[42]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                    }
                }

                //Alergi
                if(baris[44].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[43].toString().equals("")?"-":baris[43].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[44]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Kebiasaan
                if(baris[51].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merokok : "+baris[45].toString()+"; Batang/Hari : "+baris[46].toString()+"; Alkohol : "+baris[47].toString()+"; Gelas/Hari : "+baris[48].toString()+"; Obat Tidur/Narkoba : "+baris[49].toString()+"; Olahraga : "+baris[50].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kebiasaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[51]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(baris[57].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asma : "+baris[52].toString()+"; Hipertensi : "+baris[53].toString()+"; Jantung : "+baris[54].toString()+"; Diabetes Melitus : "+baris[55].toString()+"; Lainnya : "+baris[56].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[57]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Keluhan Utama
                if(baris[59].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[58].toString().equals("")?"-":baris[58].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[59]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Kesehatan Sekarang
                if(baris[73].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Lama Keluhan : "+baris[60].toString()+"; Mulai Timbul Keluhan : "+baris[61].toString()+"; Sifat Keluhan : "+baris[62].toString()+"; Nyeri : "+baris[63].toString()+"; Deformitas : "+baris[64].toString()+"; Hilang Fungsi : "+baris[65].toString()+"; Kekakuan Sendi : "+baris[66].toString()+"; Bengkak/Hematoma : "+baris[67].toString()+"; Keterbatasan Gerak : "+baris[68].toString()+"; Faktor Pencetus : "+baris[69].toString()+"; Keterangan Faktor Pencetus : "+baris[70].toString()+"; Perjalanan Penyakit : "+baris[71].toString()+"; Pengobatan Yang Dilakukan : "+baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_rps=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[73]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Kesehatan Sekarang : "+e);
                    }
                }

                //Kesadaran
                if(baris[78].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesadaran : "+baris[74].toString()+"; GCS E : "+baris[75].toString()+"; GCS M : "+baris[76].toString()+"; GCS V : "+baris[77].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kesadaran=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[78]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kesadaran : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[80].toString().equals("")&&SatuSehatNilai.tensi(baris[79].toString())){
                    arrSplit = baris[79].toString().split("/");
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[80]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(baris[82].toString().equals("")&&!SatuSehatNilai.angka(baris[81].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[81].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[82]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Suhu
                if(baris[84].toString().equals("")&&!SatuSehatNilai.angka(baris[83].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[83].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[84]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Respirasi
                if(baris[86].toString().equals("")&&!SatuSehatNilai.angka(baris[85].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[85].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[86]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Saturasi Oksigen
                if(baris[88].toString().equals("")&&!SatuSehatNilai.angka(baris[87].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[87].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[88]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //Berat Badan
                if(baris[90].toString().equals("")&&!SatuSehatNilai.angka(baris[89].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[89].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[90]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(baris[92].toString().equals("")&&!SatuSehatNilai.angka(baris[91].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[91].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[92]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Lingkar Kepala
                if(baris[94].toString().equals("")&&!SatuSehatNilai.angka(baris[93].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[93].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[94]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Fungsi Sensorik
                if(baris[98].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Penglihatan : "+baris[95].toString()+"; Penciuman : "+baris[96].toString()+"; Pendengaran : "+baris[97].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_sensorik=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[98]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Fungsi Sensorik : "+e);
                    }
                }

                //Fungsi Kognitif
                if(baris[100].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[99].toString().equals("")?"-":baris[99].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kognitif=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[100]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Fungsi Kognitif : "+e);
                    }
                }

                //Status Fungsional
                if(baris[105].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Aktivitas Sehari-hari : "+baris[101].toString()+"; Berjalan : "+baris[102].toString()+"; Personal Hygiene : "+baris[103].toString()+"; Kebutuhan Tidur : "+baris[104].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_status_fungsional=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[105]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Fungsional : "+e);
                    }
                }

                //Sistem Pernapasan
                if(baris[120].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bentuk Dada : "+baris[106].toString()+"; Suara Napas : "+baris[107].toString()+"; Obstruksi Jalan Napas : "+baris[108].toString()+"; Jenis Napas : "+baris[109].toString()+"; Irama Napas : "+baris[110].toString()+"; Batuk : "+baris[111].toString()+"; Sekret : "+baris[112].toString()+"; Retraksi Dada : "+baris[113].toString()+"; Keterangan Retraksi Dada : "+baris[114].toString()+"; Pernapasan Cuping Hidung : "+baris[115].toString()+"; Alat Bantu Napas : "+baris[116].toString()+"; Keterangan Alat Bantu Napas : "+baris[117].toString()+"; Penggunaan Ventilator : "+baris[118].toString()+"; WSD : "+baris[119].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[120]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pernapasan : "+e);
                    }
                }

                //Sistem Kardiovaskuler
                if(baris[130].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Nadi Karotis : "+baris[121].toString()+"; Nadi Perifer : "+baris[122].toString()+"; Nyeri Dada : "+baris[123].toString()+"; Irama Jantung : "+baris[124].toString()+"; Bunyi Jantung : "+baris[125].toString()+"; CRT (Detik) : "+baris[126].toString()+"; Akral : "+baris[127].toString()+"; JVP : "+baris[128].toString()+"; CVP : "+baris[129].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[130]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                    }
                }

                //Interpretasi EKG
                if(baris[132].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[131].toString().equals("")?"-":baris[131].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_ekg=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[132]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Interpretasi EKG : "+e);
                    }
                }

                //Sistem Persyarafan
                if(baris[140].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Refleks Fisiologis : "+baris[133].toString()+"; Refleks Patologis : "+baris[134].toString()+"; Keluhan Pusing : "+baris[135].toString()+"; Pupil : "+baris[136].toString()+"; Tanda PTIK : "+baris[137].toString()+"; Curiga Fraktur Cervikal : "+baris[138].toString()+"; Tekanan Intrakranial : "+baris[139].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_persyarafan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[140]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Persyarafan : "+e);
                    }
                }

                //Sistem Perkemihan
                if(baris[147].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebersihan : "+baris[141].toString()+"; Keluhan Kencing : "+baris[142].toString()+"; Produksi Urin : "+baris[143].toString()+"; Intake Oral (cc/hari) : "+baris[144].toString()+"; Intake Parenteral (cc/hari) : "+baris[145].toString()+"; Kateter : "+baris[146].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_perkemihan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[147]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Perkemihan : "+e);
                    }
                }

                //Sistem Pencernaan
                if(baris[157].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mukosa Mulut : "+baris[148].toString()+"; Tenggorokan : "+baris[149].toString()+"; Abdomen : "+baris[150].toString()+"; Nyeri Tekan : "+baris[151].toString()+"; Luka Operasi : "+baris[152].toString()+"; Jejas Abdomen : "+baris[153].toString()+"; Peristaltik : "+baris[154].toString()+"; BAB : "+baris[155].toString()+"; Konsistensi BAB : "+baris[156].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pencernaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[157]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pencernaan : "+e);
                    }
                }

                //Diet
                if(baris[160].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diet : "+baris[158].toString()+"; Porsi Makan : "+baris[159].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_diet=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[160]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diet : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(baris[168].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pergerakan Sendi : "+baris[161].toString()+"; Kekuatan Otot : "+baris[162].toString()+"; Kelainan Ekstremitas : "+baris[163].toString()+"; Kelainan Tulang Belakang : "+baris[164].toString()+"; Fraktur : "+baris[165].toString()+"; Traksi/Spalk/Gips : "+baris[166].toString()+"; Sindrom Kompartemen : "+baris[167].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[168]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Sistem Integumen
                if(baris[172].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kulit : "+baris[169].toString()+"; Dekubitus : "+baris[170].toString()+"; Luka : "+baris[171].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[172]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Integumen : "+e);
                    }
                }

                //Sistem Endokrin
                if(baris[175].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hipoglikemia : "+baris[173].toString()+"; Hiperglikemia : "+baris[174].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_endokrin=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[175]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Endokrin : "+e);
                    }
                }

                //Status Psikologis
                if(baris[178].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Status Psikologis : "+baris[176].toString()+"; Keterangan : "+baris[177].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[178]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Psikologis : "+e);
                    }
                }

                //Hubungan Keluarga dan Tempat Tinggal
                if(baris[182].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hubungan Keluarga : "+baris[179].toString()+"; Tinggal Dengan : "+baris[180].toString()+"; Keterangan Tinggal Dengan : "+baris[181].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_hubungan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[182]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga dan Tempat Tinggal : "+e);
                    }
                }

                //Spiritual dan Nilai Kepercayaan
                if(baris[187].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebutuhan Spiritual : "+baris[183].toString()+"; Keterangan Kebutuhan Spiritual : "+baris[184].toString()+"; Nilai Kepercayaan : "+baris[185].toString()+"; Keterangan Nilai Kepercayaan : "+baris[186].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_spiritual=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[187]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                    }
                }

                //Kendala Biaya
                if(baris[190].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kendala Biaya : "+baris[188].toString()+"; Keterangan : "+baris[189].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_biaya=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[190]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kendala Biaya : "+e);
                    }
                }

                //Laboratorium
                if(baris[192].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[191].toString().equals("")?"-":baris[191].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_laboratorium=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[192]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Laboratorium : "+e);
                    }
                }

                //Radiologi
                if(baris[194].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[193].toString().equals("")?"-":baris[193].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_radiologi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[194]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Radiologi : "+e);
                    }
                }

                //Komunikasi
                if(baris[201].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bicara : "+baris[195].toString()+"; Keterangan Bicara : "+baris[196].toString()+"; Bahasa Aktif/Pasif : "+baris[197].toString()+"; Perlu Penerjemah : "+baris[198].toString()+"; Bahasa Penerjemah : "+baris[199].toString()+"; Bahasa Isyarat : "+baris[200].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_komunikasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[201]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Komunikasi : "+e);
                    }
                }

                //Hambatan dan Cara Belajar
                if(baris[221].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hambatan Bahasa : "+baris[202].toString()+"; Cemas : "+baris[203].toString()+"; Kognitif : "+baris[204].toString()+"; Pendengaran : "+baris[205].toString()+"; Penglihatan : "+baris[206].toString()+"; Emosi : "+baris[207].toString()+"; Hilang Memori : "+baris[208].toString()+"; Motivasi Buruk : "+baris[209].toString()+"; Kesulitan Bicara : "+baris[210].toString()+"; Keterbatasan Fisik : "+baris[211].toString()+"; Buta Huruf : "+baris[212].toString()+"; Budaya/Spiritual/Agama : "+baris[213].toString()+"; Hambatan Lainnya : "+baris[214].toString()+"; Cara Belajar Menulis : "+baris[215].toString()+"; Diskusi : "+baris[216].toString()+"; Mendengar : "+baris[217].toString()+"; Demonstrasi : "+baris[218].toString()+"; Membaca : "+baris[219].toString()+"; Audio/Visual : "+baris[220].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[221]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan dan Cara Belajar : "+e);
                    }
                }

                //Pendidikan Penanggung Jawab
                if(baris[224].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pendidikan : "+baris[222].toString()+"; Keterangan : "+baris[223].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_pendidikan_pj=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[224]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                    }
                }

                //Informasi Yang Diinginkan
                if(baris[228].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Proses Penyakit : "+baris[225].toString()+"; Terapi/Obat : "+baris[226].toString()+"; Lainnya : "+baris[227].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[228]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                    }
                }

                //Risiko Jatuh Morse
                if(baris[242].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Jatuh : "+baris[229].toString()+"; Nilai Riwayat Jatuh : "+baris[230].toString()+"; Diagnosis Sekunder : "+baris[231].toString()+"; Nilai Diagnosis Sekunder : "+baris[232].toString()+"; Alat Bantu : "+baris[233].toString()+"; Nilai Alat Bantu : "+baris[234].toString()+"; Terpasang Infus : "+baris[235].toString()+"; Nilai Terpasang Infus : "+baris[236].toString()+"; Gaya Berjalan : "+baris[237].toString()+"; Nilai Gaya Berjalan : "+baris[238].toString()+"; Status Mental : "+baris[239].toString()+"; Nilai Status Mental : "+baris[240].toString()+"; Total Skor Morse : "+baris[241].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[242]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Risiko Jatuh Morse : "+e);
                    }
                }

                //Skrining Gizi
                if(baris[268].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kategori Pasien : "+baris[243].toString()+(baris[243].toString().equals("Geriatri")?"; MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir : "+baris[251].toString()+"; Nilai Penurunan Asupan : "+baris[252].toString()+"; Penurunan Berat Badan 3 Bulan Terakhir : "+baris[253].toString()+"; Nilai Penurunan Berat Badan : "+baris[254].toString()+"; Mobilitas : "+baris[255].toString()+"; Nilai Mobilitas : "+baris[256].toString()+"; Stres Psikologis/Penyakit Akut 3 Bulan Terakhir : "+baris[257].toString()+"; Nilai Stres Psikologis/Penyakit Akut : "+baris[258].toString()+"; Gangguan Neuropsikologis : "+baris[259].toString()+"; Nilai Gangguan Neuropsikologis : "+baris[260].toString()+"; IMT/Lingkar Betis : "+baris[261].toString()+"; Nilai IMT/Lingkar Betis : "+baris[262].toString()+"; Total Skor MNA-SF : "+baris[263].toString():"; MST Penurunan BB 6 Bulan Terakhir : "+baris[244].toString()+"; Nilai Penurunan BB : "+baris[245].toString()+"; MST Asupan Makan Berkurang : "+baris[246].toString()+"; Nilai Asupan Makan : "+baris[247].toString()+"; Total Skor MST : "+baris[248].toString())+"; Diagnosis Khusus : "+baris[249].toString()+"; Keterangan Diagnosis Khusus : "+baris[250].toString()+"; Diberitahukan Ke Gizi : "+baris[264].toString()+"; Jam Diberitahukan : "+baris[265].toString()+"; Dibaca Ahli Gizi : "+baris[266].toString()+"; Jam Dibaca : "+baris[267].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[268]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Skrining Nyeri
                if(baris[292].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keluhan Nyeri : "+baris[269].toString()+"; Alat Ukur : "+baris[270].toString()+"; Skala : "+baris[271].toString()+"; Kategori : "+baris[272].toString()+(baris[269].toString().equals("Ya")?"; Lokasi : "+baris[273].toString()+"; Berpindah : "+baris[274].toString()+"; Lama : "+baris[275].toString()+"; Frekuensi Setiap : "+baris[276].toString()+"; Durasi : "+baris[277].toString()+"; Rasa Tajam : "+baris[278].toString()+"; Rasa Tumpul : "+baris[279].toString()+"; Rasa Seperti Ditarik : "+baris[280].toString()+"; Rasa Seperti Ditusuk : "+baris[281].toString()+"; Rasa Seperti Dipukul : "+baris[282].toString()+"; Rasa Seperti Dibakar : "+baris[283].toString()+"; Rasa Berdenyut : "+baris[284].toString()+"; Rasa Seperti Ditikam : "+baris[285].toString()+"; Rasa Seperti Kram : "+baris[286].toString()+"; Memperingan/Memperberat Dengan Kompres : "+baris[287].toString()+"; Aktivitas : "+baris[288].toString()+"; Minum Obat : "+baris[289].toString()+"; Berubah Posisi/Tidur : "+baris[290].toString()+"; Lainnya : "+baris[291].toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[292]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Nyeri : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if((baris[294].toString().equals("")||baris[294].toString().equals("-"))&&(!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[293].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"author\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"period\": {"+
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                    "}" +
                               "}";
                        json=kirimBaru("CarePlan");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[294]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Diagnosis Medis
                if((baris[20].toString().equals("")||baris[20].toString().equals("-"))&&(!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))){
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
                                        "\"text\": \""+baris[19].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recorder\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Condition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Medis : "+e);
                    }
                }
                if((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))&&!baris[20].toString().equals("")&&!baris[20].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[20].toString()).append("\"},");
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah,penilaian_awal_keperawatan_intensif_dewasa_masalah.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_intensif_dewasa_masalah inner join master_masalah_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                    "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah"
                );
                try {
                    ps.setString(1,baris[1].toString());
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"recorder\": {" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                       "}";
                                json=kirimBaru("Condition");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    simpanID("penilaian_awal_keperawatan_intensif_dewasa_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
                                        response.asText(),baris[1].toString(),rs.getString("kode_masalah")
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
                            ps2.setString(2,baris[1].toString());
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
                                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                    "}," +
                                                    "\"author\": {"+
                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                    "}," +
                                                    "\"period\": {"+
                                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                                    "}" +
                                               "}";
                                        json=kirimBaru("CarePlan");
                                        root = mapper.readTree(json);
                                        response = root.path("id");
                                        if(!response.asText().equals("")){
                                            simpanID("penilaian_awal_keperawatan_intensif_dewasa_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
                                                response.asText(),baris[1].toString(),rs2.getString("kode_rencana")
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
                if((!(!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))&&!baris[15].toString().equals("")&&!baris[18].toString().equals("")&&!baris[30].toString().equals("")&&!baris[36].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[51].toString().equals("")&&!baris[57].toString().equals("")&&!baris[59].toString().equals("")&&!baris[73].toString().equals("")&&!baris[78].toString().equals("")&&!baris[98].toString().equals("")&&!baris[100].toString().equals("")&&!baris[105].toString().equals("")&&!baris[120].toString().equals("")&&!baris[130].toString().equals("")&&!baris[132].toString().equals("")&&!baris[140].toString().equals("")&&!baris[147].toString().equals("")&&!baris[157].toString().equals("")&&!baris[160].toString().equals("")&&!baris[168].toString().equals("")&&!baris[172].toString().equals("")&&!baris[175].toString().equals("")&&!baris[178].toString().equals("")&&!baris[182].toString().equals("")&&!baris[187].toString().equals("")&&!baris[190].toString().equals("")&&!baris[192].toString().equals("")&&!baris[194].toString().equals("")&&!baris[201].toString().equals("")&&!baris[221].toString().equals("")&&!baris[224].toString().equals("")&&!baris[228].toString().equals("")&&!baris[242].toString().equals("")&&!baris[268].toString().equals("")&&!baris[292].toString().equals("")&&(!(!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))||(!baris[294].toString().equals("")&&!baris[294].toString().equals("-")))&&baris[295].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[80].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[80].toString()).append("\"},");
                        }
                        if(!baris[82].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[82].toString()).append("\"},");
                        }
                        if(!baris[84].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[84].toString()).append("\"},");
                        }
                        if(!baris[86].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[86].toString()).append("\"},");
                        }
                        if(!baris[88].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[88].toString()).append("\"},");
                        }
                        if(!baris[90].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[90].toString()).append("\"},");
                        }
                        if(!baris[92].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[92].toString()).append("\"},");
                        }
                        if(!baris[94].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[94].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))&&!baris[294].toString().equals("")&&!baris[294].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[294].toString()).append("\"},");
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pengkajian Awal Keperawatan Intensif Dewasa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[51].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Asesmen Fungsional\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[98].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[100].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[105].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[78].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[120].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[130].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[132].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[140].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[147].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[157].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[160].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[168].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[172].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[175].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[178].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[182].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[187].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[190].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[192].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi & Komunikasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[201].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[221].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[224].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[228].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[242].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[268].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[292].toString()+"\"}" +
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
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[295]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder rencanabuilder = new StringBuilder();

                //Cara Masuk dan Kondisi Tiba
                if(!baris[15].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[15].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Cara Masuk : "+baris[9].toString()+"; Keterangan Cara Masuk : "+baris[10].toString()+"; Kondisi Saat Tiba : "+baris[11].toString()+"; Keterangan Kondisi Tiba : "+baris[12].toString()+"; Kasus Trauma : "+baris[13].toString()+"; Keterangan Kasus Trauma : "+baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Masuk dan Kondisi Tiba : "+e);
                    }
                }

                //Informasi
                if(!baris[18].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[18].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Anamnesis : "+baris[16].toString()+"; Keterangan : "+baris[17].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
                if(!baris[30].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[30].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diabetes Melitus : "+baris[21].toString()+"; Hepatitis : "+baris[22].toString()+"; Stroke : "+baris[23].toString()+"; Ginjal : "+baris[24].toString()+"; Hipertensi : "+baris[25].toString()+"; TBC : "+baris[26].toString()+"; Jantung : "+baris[27].toString()+"; Keganasan : "+baris[28].toString()+"; Lainnya : "+baris[29].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Dirawat dan Operasi
                if(!baris[36].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[36].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pernah Dirawat : "+baris[31].toString()+"; Kapan : "+baris[32].toString()+"; Dimana : "+baris[33].toString()+"; Sakit Apa : "+baris[34].toString()+"; Riwayat Operasi : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Dirawat dan Operasi : "+e);
                    }
                }

                //Riwayat Pengobatan
                if(!baris[42].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[42].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat Saat Ini : "+baris[37].toString()+"; Jamu/Herbal : "+baris[38].toString()+"; Akupunktur : "+baris[39].toString()+"; Pijat/Massage : "+baris[40].toString()+"; Terapi Komplementer Lainnya : "+baris[41].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[42].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                    }
                }

                //Alergi
                if(!baris[44].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[44].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[43].toString().equals("")?"-":baris[43].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[44].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Kebiasaan
                if(!baris[51].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[51].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merokok : "+baris[45].toString()+"; Batang/Hari : "+baris[46].toString()+"; Alkohol : "+baris[47].toString()+"; Gelas/Hari : "+baris[48].toString()+"; Obat Tidur/Narkoba : "+baris[49].toString()+"; Olahraga : "+baris[50].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[51].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(!baris[57].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[57].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asma : "+baris[52].toString()+"; Hipertensi : "+baris[53].toString()+"; Jantung : "+baris[54].toString()+"; Diabetes Melitus : "+baris[55].toString()+"; Lainnya : "+baris[56].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[57].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Keluhan Utama
                if(!baris[59].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[59].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[58].toString().equals("")?"-":baris[58].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[59].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Kesehatan Sekarang
                if(!baris[73].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[73].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Lama Keluhan : "+baris[60].toString()+"; Mulai Timbul Keluhan : "+baris[61].toString()+"; Sifat Keluhan : "+baris[62].toString()+"; Nyeri : "+baris[63].toString()+"; Deformitas : "+baris[64].toString()+"; Hilang Fungsi : "+baris[65].toString()+"; Kekakuan Sendi : "+baris[66].toString()+"; Bengkak/Hematoma : "+baris[67].toString()+"; Keterbatasan Gerak : "+baris[68].toString()+"; Faktor Pencetus : "+baris[69].toString()+"; Keterangan Faktor Pencetus : "+baris[70].toString()+"; Perjalanan Penyakit : "+baris[71].toString()+"; Pengobatan Yang Dilakukan : "+baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[73].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Kesehatan Sekarang : "+e);
                    }
                }

                //Kesadaran
                if(!baris[78].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[78].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesadaran : "+baris[74].toString()+"; GCS E : "+baris[75].toString()+"; GCS M : "+baris[76].toString()+"; GCS V : "+baris[77].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[78].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kesadaran : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[80].toString().equals("")&&SatuSehatNilai.tensi(baris[79].toString())){
                    arrSplit = baris[79].toString().split("/");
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
                                    "\"id\": \""+baris[80].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                        json=kirimUbah("Observation",baris[80].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(!baris[82].toString().equals("")&&!SatuSehatNilai.angka(baris[81].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[82].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[81].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[82].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Suhu
                if(!baris[84].toString().equals("")&&!SatuSehatNilai.angka(baris[83].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[84].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[83].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[84].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Respirasi
                if(!baris[86].toString().equals("")&&!SatuSehatNilai.angka(baris[85].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[86].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[85].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[86].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Saturasi Oksigen
                if(!baris[88].toString().equals("")&&!SatuSehatNilai.angka(baris[87].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[88].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[87].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[88].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //Berat Badan
                if(!baris[90].toString().equals("")&&!SatuSehatNilai.angka(baris[89].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[90].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[89].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[90].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(!baris[92].toString().equals("")&&!SatuSehatNilai.angka(baris[91].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[92].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[91].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[92].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Lingkar Kepala
                if(!baris[94].toString().equals("")&&!SatuSehatNilai.angka(baris[93].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[94].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[93].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[94].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Fungsi Sensorik
                if(!baris[98].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[98].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Penglihatan : "+baris[95].toString()+"; Penciuman : "+baris[96].toString()+"; Pendengaran : "+baris[97].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[98].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Fungsi Sensorik : "+e);
                    }
                }

                //Fungsi Kognitif
                if(!baris[100].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[100].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[99].toString().equals("")?"-":baris[99].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[100].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Fungsi Kognitif : "+e);
                    }
                }

                //Status Fungsional
                if(!baris[105].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[105].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Aktivitas Sehari-hari : "+baris[101].toString()+"; Berjalan : "+baris[102].toString()+"; Personal Hygiene : "+baris[103].toString()+"; Kebutuhan Tidur : "+baris[104].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[105].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Fungsional : "+e);
                    }
                }

                //Sistem Pernapasan
                if(!baris[120].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[120].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bentuk Dada : "+baris[106].toString()+"; Suara Napas : "+baris[107].toString()+"; Obstruksi Jalan Napas : "+baris[108].toString()+"; Jenis Napas : "+baris[109].toString()+"; Irama Napas : "+baris[110].toString()+"; Batuk : "+baris[111].toString()+"; Sekret : "+baris[112].toString()+"; Retraksi Dada : "+baris[113].toString()+"; Keterangan Retraksi Dada : "+baris[114].toString()+"; Pernapasan Cuping Hidung : "+baris[115].toString()+"; Alat Bantu Napas : "+baris[116].toString()+"; Keterangan Alat Bantu Napas : "+baris[117].toString()+"; Penggunaan Ventilator : "+baris[118].toString()+"; WSD : "+baris[119].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[120].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pernapasan : "+e);
                    }
                }

                //Sistem Kardiovaskuler
                if(!baris[130].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[130].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Nadi Karotis : "+baris[121].toString()+"; Nadi Perifer : "+baris[122].toString()+"; Nyeri Dada : "+baris[123].toString()+"; Irama Jantung : "+baris[124].toString()+"; Bunyi Jantung : "+baris[125].toString()+"; CRT (Detik) : "+baris[126].toString()+"; Akral : "+baris[127].toString()+"; JVP : "+baris[128].toString()+"; CVP : "+baris[129].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[130].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                    }
                }

                //Interpretasi EKG
                if(!baris[132].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[132].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[131].toString().equals("")?"-":baris[131].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[132].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Interpretasi EKG : "+e);
                    }
                }

                //Sistem Persyarafan
                if(!baris[140].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[140].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Refleks Fisiologis : "+baris[133].toString()+"; Refleks Patologis : "+baris[134].toString()+"; Keluhan Pusing : "+baris[135].toString()+"; Pupil : "+baris[136].toString()+"; Tanda PTIK : "+baris[137].toString()+"; Curiga Fraktur Cervikal : "+baris[138].toString()+"; Tekanan Intrakranial : "+baris[139].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[140].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Persyarafan : "+e);
                    }
                }

                //Sistem Perkemihan
                if(!baris[147].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[147].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebersihan : "+baris[141].toString()+"; Keluhan Kencing : "+baris[142].toString()+"; Produksi Urin : "+baris[143].toString()+"; Intake Oral (cc/hari) : "+baris[144].toString()+"; Intake Parenteral (cc/hari) : "+baris[145].toString()+"; Kateter : "+baris[146].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[147].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Perkemihan : "+e);
                    }
                }

                //Sistem Pencernaan
                if(!baris[157].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[157].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mukosa Mulut : "+baris[148].toString()+"; Tenggorokan : "+baris[149].toString()+"; Abdomen : "+baris[150].toString()+"; Nyeri Tekan : "+baris[151].toString()+"; Luka Operasi : "+baris[152].toString()+"; Jejas Abdomen : "+baris[153].toString()+"; Peristaltik : "+baris[154].toString()+"; BAB : "+baris[155].toString()+"; Konsistensi BAB : "+baris[156].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[157].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pencernaan : "+e);
                    }
                }

                //Diet
                if(!baris[160].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[160].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diet : "+baris[158].toString()+"; Porsi Makan : "+baris[159].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[160].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diet : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(!baris[168].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[168].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pergerakan Sendi : "+baris[161].toString()+"; Kekuatan Otot : "+baris[162].toString()+"; Kelainan Ekstremitas : "+baris[163].toString()+"; Kelainan Tulang Belakang : "+baris[164].toString()+"; Fraktur : "+baris[165].toString()+"; Traksi/Spalk/Gips : "+baris[166].toString()+"; Sindrom Kompartemen : "+baris[167].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[168].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Sistem Integumen
                if(!baris[172].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[172].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kulit : "+baris[169].toString()+"; Dekubitus : "+baris[170].toString()+"; Luka : "+baris[171].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[172].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Integumen : "+e);
                    }
                }

                //Sistem Endokrin
                if(!baris[175].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[175].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hipoglikemia : "+baris[173].toString()+"; Hiperglikemia : "+baris[174].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[175].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Endokrin : "+e);
                    }
                }

                //Status Psikologis
                if(!baris[178].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[178].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Status Psikologis : "+baris[176].toString()+"; Keterangan : "+baris[177].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[178].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Psikologis : "+e);
                    }
                }

                //Hubungan Keluarga dan Tempat Tinggal
                if(!baris[182].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[182].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hubungan Keluarga : "+baris[179].toString()+"; Tinggal Dengan : "+baris[180].toString()+"; Keterangan Tinggal Dengan : "+baris[181].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[182].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga dan Tempat Tinggal : "+e);
                    }
                }

                //Spiritual dan Nilai Kepercayaan
                if(!baris[187].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[187].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebutuhan Spiritual : "+baris[183].toString()+"; Keterangan Kebutuhan Spiritual : "+baris[184].toString()+"; Nilai Kepercayaan : "+baris[185].toString()+"; Keterangan Nilai Kepercayaan : "+baris[186].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[187].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                    }
                }

                //Kendala Biaya
                if(!baris[190].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[190].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kendala Biaya : "+baris[188].toString()+"; Keterangan : "+baris[189].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[190].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kendala Biaya : "+e);
                    }
                }

                //Laboratorium
                if(!baris[192].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[192].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[191].toString().equals("")?"-":baris[191].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[192].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Laboratorium : "+e);
                    }
                }

                //Radiologi
                if(!baris[194].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[194].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[193].toString().equals("")?"-":baris[193].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[194].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Radiologi : "+e);
                    }
                }

                //Komunikasi
                if(!baris[201].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[201].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bicara : "+baris[195].toString()+"; Keterangan Bicara : "+baris[196].toString()+"; Bahasa Aktif/Pasif : "+baris[197].toString()+"; Perlu Penerjemah : "+baris[198].toString()+"; Bahasa Penerjemah : "+baris[199].toString()+"; Bahasa Isyarat : "+baris[200].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[201].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Komunikasi : "+e);
                    }
                }

                //Hambatan dan Cara Belajar
                if(!baris[221].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[221].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hambatan Bahasa : "+baris[202].toString()+"; Cemas : "+baris[203].toString()+"; Kognitif : "+baris[204].toString()+"; Pendengaran : "+baris[205].toString()+"; Penglihatan : "+baris[206].toString()+"; Emosi : "+baris[207].toString()+"; Hilang Memori : "+baris[208].toString()+"; Motivasi Buruk : "+baris[209].toString()+"; Kesulitan Bicara : "+baris[210].toString()+"; Keterbatasan Fisik : "+baris[211].toString()+"; Buta Huruf : "+baris[212].toString()+"; Budaya/Spiritual/Agama : "+baris[213].toString()+"; Hambatan Lainnya : "+baris[214].toString()+"; Cara Belajar Menulis : "+baris[215].toString()+"; Diskusi : "+baris[216].toString()+"; Mendengar : "+baris[217].toString()+"; Demonstrasi : "+baris[218].toString()+"; Membaca : "+baris[219].toString()+"; Audio/Visual : "+baris[220].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[221].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan dan Cara Belajar : "+e);
                    }
                }

                //Pendidikan Penanggung Jawab
                if(!baris[224].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[224].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pendidikan : "+baris[222].toString()+"; Keterangan : "+baris[223].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[224].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Penanggung Jawab : "+e);
                    }
                }

                //Informasi Yang Diinginkan
                if(!baris[228].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[228].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Proses Penyakit : "+baris[225].toString()+"; Terapi/Obat : "+baris[226].toString()+"; Lainnya : "+baris[227].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[228].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi Yang Diinginkan : "+e);
                    }
                }

                //Risiko Jatuh Morse
                if(!baris[242].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[242].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Jatuh : "+baris[229].toString()+"; Nilai Riwayat Jatuh : "+baris[230].toString()+"; Diagnosis Sekunder : "+baris[231].toString()+"; Nilai Diagnosis Sekunder : "+baris[232].toString()+"; Alat Bantu : "+baris[233].toString()+"; Nilai Alat Bantu : "+baris[234].toString()+"; Terpasang Infus : "+baris[235].toString()+"; Nilai Terpasang Infus : "+baris[236].toString()+"; Gaya Berjalan : "+baris[237].toString()+"; Nilai Gaya Berjalan : "+baris[238].toString()+"; Status Mental : "+baris[239].toString()+"; Nilai Status Mental : "+baris[240].toString()+"; Total Skor Morse : "+baris[241].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[242].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Risiko Jatuh Morse : "+e);
                    }
                }

                //Skrining Gizi
                if(!baris[268].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[268].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kategori Pasien : "+baris[243].toString()+(baris[243].toString().equals("Geriatri")?"; MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir : "+baris[251].toString()+"; Nilai Penurunan Asupan : "+baris[252].toString()+"; Penurunan Berat Badan 3 Bulan Terakhir : "+baris[253].toString()+"; Nilai Penurunan Berat Badan : "+baris[254].toString()+"; Mobilitas : "+baris[255].toString()+"; Nilai Mobilitas : "+baris[256].toString()+"; Stres Psikologis/Penyakit Akut 3 Bulan Terakhir : "+baris[257].toString()+"; Nilai Stres Psikologis/Penyakit Akut : "+baris[258].toString()+"; Gangguan Neuropsikologis : "+baris[259].toString()+"; Nilai Gangguan Neuropsikologis : "+baris[260].toString()+"; IMT/Lingkar Betis : "+baris[261].toString()+"; Nilai IMT/Lingkar Betis : "+baris[262].toString()+"; Total Skor MNA-SF : "+baris[263].toString():"; MST Penurunan BB 6 Bulan Terakhir : "+baris[244].toString()+"; Nilai Penurunan BB : "+baris[245].toString()+"; MST Asupan Makan Berkurang : "+baris[246].toString()+"; Nilai Asupan Makan : "+baris[247].toString()+"; Total Skor MST : "+baris[248].toString())+"; Diagnosis Khusus : "+baris[249].toString()+"; Keterangan Diagnosis Khusus : "+baris[250].toString()+"; Diberitahukan Ke Gizi : "+baris[264].toString()+"; Jam Diberitahukan : "+baris[265].toString()+"; Dibaca Ahli Gizi : "+baris[266].toString()+"; Jam Dibaca : "+baris[267].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[268].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Skrining Nyeri
                if(!baris[292].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[292].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keluhan Nyeri : "+baris[269].toString()+"; Alat Ukur : "+baris[270].toString()+"; Skala : "+baris[271].toString()+"; Kategori : "+baris[272].toString()+(baris[269].toString().equals("Ya")?"; Lokasi : "+baris[273].toString()+"; Berpindah : "+baris[274].toString()+"; Lama : "+baris[275].toString()+"; Frekuensi Setiap : "+baris[276].toString()+"; Durasi : "+baris[277].toString()+"; Rasa Tajam : "+baris[278].toString()+"; Rasa Tumpul : "+baris[279].toString()+"; Rasa Seperti Ditarik : "+baris[280].toString()+"; Rasa Seperti Ditusuk : "+baris[281].toString()+"; Rasa Seperti Dipukul : "+baris[282].toString()+"; Rasa Seperti Dibakar : "+baris[283].toString()+"; Rasa Berdenyut : "+baris[284].toString()+"; Rasa Seperti Ditikam : "+baris[285].toString()+"; Rasa Seperti Kram : "+baris[286].toString()+"; Memperingan/Memperberat Dengan Kompres : "+baris[287].toString()+"; Aktivitas : "+baris[288].toString()+"; Minum Obat : "+baris[289].toString()+"; Berubah Posisi/Tidur : "+baris[290].toString()+"; Lainnya : "+baris[291].toString():"")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[292].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Nyeri : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if(!baris[294].toString().equals("")&&!baris[294].toString().equals("-")&&(!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[294].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[293].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"author\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"period\": {"+
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                    "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[294].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Diagnosis Medis
                if(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")&&(!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[20].toString()+"\"," +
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
                                        "\"text\": \""+baris[19].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recorder\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Condition",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Medis : "+e);
                    }
                }
                if((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))&&!baris[20].toString().equals("")&&!baris[20].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[20].toString()).append("\"},");
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah,penilaian_awal_keperawatan_intensif_dewasa_masalah.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_intensif_dewasa_masalah inner join master_masalah_keperawatan_intensif on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                    "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah"
                );
                try {
                    ps.setString(1,baris[1].toString());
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                            ps2.setString(2,baris[1].toString());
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
                                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                    "}," +
                                                    "\"author\": {"+
                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                    "}," +
                                                    "\"period\": {"+
                                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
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
                if((!(!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))&&!baris[15].toString().equals("")&&!baris[18].toString().equals("")&&!baris[30].toString().equals("")&&!baris[36].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[51].toString().equals("")&&!baris[57].toString().equals("")&&!baris[59].toString().equals("")&&!baris[73].toString().equals("")&&!baris[78].toString().equals("")&&!baris[98].toString().equals("")&&!baris[100].toString().equals("")&&!baris[105].toString().equals("")&&!baris[120].toString().equals("")&&!baris[130].toString().equals("")&&!baris[132].toString().equals("")&&!baris[140].toString().equals("")&&!baris[147].toString().equals("")&&!baris[157].toString().equals("")&&!baris[160].toString().equals("")&&!baris[168].toString().equals("")&&!baris[172].toString().equals("")&&!baris[175].toString().equals("")&&!baris[178].toString().equals("")&&!baris[182].toString().equals("")&&!baris[187].toString().equals("")&&!baris[190].toString().equals("")&&!baris[192].toString().equals("")&&!baris[194].toString().equals("")&&!baris[201].toString().equals("")&&!baris[221].toString().equals("")&&!baris[224].toString().equals("")&&!baris[228].toString().equals("")&&!baris[242].toString().equals("")&&!baris[268].toString().equals("")&&!baris[292].toString().equals("")&&(!(!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))||(!baris[294].toString().equals("")&&!baris[294].toString().equals("-")))&&!baris[295].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[80].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[80].toString()).append("\"},");
                        }
                        if(!baris[82].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[82].toString()).append("\"},");
                        }
                        if(!baris[84].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[84].toString()).append("\"},");
                        }
                        if(!baris[86].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[86].toString()).append("\"},");
                        }
                        if(!baris[88].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[88].toString()).append("\"},");
                        }
                        if(!baris[90].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[90].toString()).append("\"},");
                        }
                        if(!baris[92].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[92].toString()).append("\"},");
                        }
                        if(!baris[94].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[94].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[293].toString().equals("")&&!baris[293].toString().equals("-"))&&!baris[294].toString().equals("")&&!baris[294].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[294].toString()).append("\"},");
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
                                    "\"id\": \""+baris[295].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pengkajian Awal Keperawatan Intensif Dewasa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[51].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Asesmen Fungsional\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[98].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[100].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[105].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[78].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[120].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[130].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[132].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[140].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[147].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[157].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[160].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[168].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[172].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[175].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Spiritual & Ekonomi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[178].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[182].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[187].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[190].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[192].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi & Komunikasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[201].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[221].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[224].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[228].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[242].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[268].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[292].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[295].toString());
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
