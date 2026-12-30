package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanIntensifNeonatus extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("asal_pasien"),rsdata.getString("keterangan_asal_pasien"),rsdata.getString("cara_masuk"),
                        rsdata.getString("id_observation_cara_masuk"),rsdata.getString("informasi"),rsdata.getString("ket_informasi"),rsdata.getString("id_observation_informasi"),rsdata.getString("diagnosis_medis"),
                        rsdata.getString("id_condition_diagnosis_medis"),rsdata.getString("alasan_masuk"),rsdata.getString("id_observation_alasan_masuk"),rsdata.getString("alergi"),
                        rsdata.getString("id_observation_alergi"),rsdata.getString("gravida"),rsdata.getString("partus"),rsdata.getString("abortus"),rsdata.getString("usia_kehamilan"),rsdata.getString("anc"),
                        rsdata.getString("tempat_anc"),rsdata.getString("id_observation_kehamilan"),rsdata.getString("penyakit_ibu_diabetes"),rsdata.getString("penyakit_ibu_hipertensi_preeklamsia"),
                        rsdata.getString("penyakit_ibu_jantung"),rsdata.getString("penyakit_ibu_asma"),rsdata.getString("penyakit_ibu_tbc"),rsdata.getString("penyakit_ibu_hepatitis_b"),
                        rsdata.getString("penyakit_ibu_hiv"),rsdata.getString("penyakit_ibu_sifilis"),rsdata.getString("penyakit_ibu_isk"),rsdata.getString("penyakit_ibu_lainnya"),
                        rsdata.getString("id_observation_penyakit_ibu"),rsdata.getString("obat_selama_hamil"),rsdata.getString("steroid_antenatal"),rsdata.getString("mgso4"),rsdata.getString("id_observation_obat_ibu"),
                        rsdata.getString("golongan_darah_ibu"),rsdata.getString("id_observation_golongan_darah_ibu"),rsdata.getString("kebiasaan_ibu_merokok"),rsdata.getString("kebiasaan_ibu_alkohol"),
                        rsdata.getString("kebiasaan_ibu_narkoba"),rsdata.getString("id_observation_kebiasaan_ibu"),rsdata.getString("jam_lahir"),rsdata.getString("tempat_lahir"),rsdata.getString("kelahiran"),
                        rsdata.getString("presentasi"),rsdata.getString("cara_persalinan"),rsdata.getString("indikasi_persalinan"),rsdata.getString("air_ketuban"),rsdata.getString("kpd"),rsdata.getString("tali_pusat_lahir"),
                        rsdata.getString("id_observation_persalinan"),rsdata.getString("apgar_1"),rsdata.getString("id_observation_apgar_1"),rsdata.getString("apgar_5"),rsdata.getString("id_observation_apgar_5"),
                        rsdata.getString("apgar_10"),rsdata.getString("id_observation_apgar_10"),rsdata.getString("resusitasi_langkah_awal"),rsdata.getString("resusitasi_vtp"),
                        rsdata.getString("resusitasi_cpap_kamar_bersalin"),rsdata.getString("resusitasi_intubasi"),rsdata.getString("resusitasi_kompresi_dada"),rsdata.getString("resusitasi_obat_adrenalin"),
                        rsdata.getString("id_observation_resusitasi"),rsdata.getString("mayor_ibu_demam"),rsdata.getString("mayor_kpd_24_jam"),rsdata.getString("mayor_ketuban_hijau"),
                        rsdata.getString("mayor_korioamnionitis"),rsdata.getString("mayor_fetal_distress"),rsdata.getString("mayor_total"),rsdata.getString("id_observation_risiko_mayor"),
                        rsdata.getString("minor_kpd_12_jam"),rsdata.getString("minor_asfiksia"),rsdata.getString("minor_bblr"),rsdata.getString("minor_uk_37_minggu"),rsdata.getString("minor_gemelli"),
                        rsdata.getString("minor_keputihan"),rsdata.getString("minor_isk_ibu"),rsdata.getString("minor_ibu_suhu"),rsdata.getString("minor_total"),rsdata.getString("id_observation_risiko_minor"),
                        rsdata.getString("bb_lahir"),rsdata.getString("id_observation_bb_lahir"),rsdata.getString("bb_sekarang"),rsdata.getString("id_observation_bb_sekarang"),rsdata.getString("pb"),
                        rsdata.getString("id_observation_pb"),rsdata.getString("lk"),rsdata.getString("id_observation_lk"),rsdata.getString("ld"),rsdata.getString("id_observation_ld"),rsdata.getString("lp"),
                        rsdata.getString("id_observation_lp"),rsdata.getString("usia_gestasi"),rsdata.getString("masa_gestasi"),rsdata.getString("pertumbuhan"),rsdata.getString("id_observation_maturitas"),
                        rsdata.getString("golongan_darah_bayi"),rsdata.getString("id_observation_golongan_darah_bayi"),rsdata.getString("kelainan_kongenital"),rsdata.getString("id_observation_kelainan_kongenital"),
                        rsdata.getString("keadaan_umum"),rsdata.getString("aktivitas"),rsdata.getString("id_observation_keadaan_umum"),rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("hr"),
                        rsdata.getString("id_observation_hr"),rsdata.getString("rr"),rsdata.getString("id_observation_rr"),rsdata.getString("td"),rsdata.getString("id_observation_td"),rsdata.getString("spo2_pre_duktal"),
                        rsdata.getString("id_observation_spo2_pre_duktal"),rsdata.getString("spo2_post_duktal"),rsdata.getString("id_observation_spo2_post_duktal"),rsdata.getString("gds"),
                        rsdata.getString("id_observation_gds"),rsdata.getString("crt"),rsdata.getString("id_observation_crt"),rsdata.getString("termoregulasi"),rsdata.getString("suhu_alat"),rsdata.getString("kelembaban"),
                        rsdata.getString("id_observation_termoregulasi"),rsdata.getString("downes_skala1"),rsdata.getString("downes_nilai1"),rsdata.getString("downes_skala2"),rsdata.getString("downes_nilai2"),
                        rsdata.getString("downes_skala3"),rsdata.getString("downes_nilai3"),rsdata.getString("downes_skala4"),rsdata.getString("downes_nilai4"),rsdata.getString("downes_skala5"),
                        rsdata.getString("downes_nilai5"),rsdata.getString("downes_total"),rsdata.getString("id_observation_downes"),rsdata.getString("pola_napas"),rsdata.getString("suara_napas"),
                        rsdata.getString("episode_apnea"),rsdata.getString("pernapasan_cuping_hidung"),rsdata.getString("alat_bantu_napas"),rsdata.getString("setting_alat_bantu_napas"),rsdata.getString("ett"),
                        rsdata.getString("surfaktan"),rsdata.getString("keterangan_surfaktan"),rsdata.getString("id_observation_pernapasan"),rsdata.getString("irama_jantung"),rsdata.getString("bunyi_jantung"),
                        rsdata.getString("nadi_femoral"),rsdata.getString("akral"),rsdata.getString("edema"),rsdata.getString("warna_perfusi"),rsdata.getString("id_observation_kardiovaskuler"),
                        rsdata.getString("akses_iv_perifer"),rsdata.getString("akses_uvc"),rsdata.getString("akses_uac"),rsdata.getString("akses_picc"),rsdata.getString("keterangan_akses_vaskuler"),
                        rsdata.getString("id_observation_akses_vaskuler"),rsdata.getString("tangis"),rsdata.getString("tonus_otot"),rsdata.getString("ubun_ubun_besar"),rsdata.getString("kejang"),
                        rsdata.getString("keterangan_kejang"),rsdata.getString("refleks_hisap"),rsdata.getString("refleks_menelan"),rsdata.getString("refleks_moro"),rsdata.getString("refleks_rooting"),
                        rsdata.getString("refleks_genggam"),rsdata.getString("pupil"),rsdata.getString("id_observation_persyarafan"),rsdata.getString("abdomen"),rsdata.getString("bising_usus"),rsdata.getString("muntah"),
                        rsdata.getString("residu_lambung"),rsdata.getString("mekonium_pertama"),rsdata.getString("anus"),rsdata.getString("id_observation_pencernaan"),rsdata.getString("selang_makan"),
                        rsdata.getString("cara_minum"),rsdata.getString("jenis_nutrisi"),rsdata.getString("volume_frekuensi_nutrisi"),rsdata.getString("id_observation_nutrisi"),rsdata.getString("bak"),
                        rsdata.getString("produksi_urin"),rsdata.getString("id_observation_perkemihan"),rsdata.getString("genitalia"),rsdata.getString("keterangan_genitalia"),rsdata.getString("id_observation_genitalia"),
                        rsdata.getString("warna_kulit"),rsdata.getString("ikterik_kramer"),rsdata.getString("fototerapi"),rsdata.getString("tali_pusat"),rsdata.getString("kulit"),rsdata.getString("risiko_luka_tekan_alat"),
                        rsdata.getString("id_observation_integumen"),rsdata.getString("gerakan"),rsdata.getString("kelainan_trauma_lahir"),rsdata.getString("id_observation_muskuloskeletal"),
                        rsdata.getString("kondisi_psikologis_orang_tua"),rsdata.getString("keterangan_kondisi_psikologis"),rsdata.getString("menerima_kondisi_bayi"),rsdata.getString("id_observation_psikologis"),
                        rsdata.getString("bonding_ibu_bayi"),rsdata.getString("ibu_dirawat_di"),rsdata.getString("hubungan_keluarga"),rsdata.getString("id_observation_hubungan_keluarga"),
                        rsdata.getString("kebutuhan_spiritual"),rsdata.getString("keterangan_kebutuhan_spiritual"),rsdata.getString("nilai_kepercayaan"),rsdata.getString("keterangan_nilai_kepercayaan"),
                        rsdata.getString("id_observation_spiritual"),rsdata.getString("kendala_biaya"),rsdata.getString("keterangan_kendala_biaya"),rsdata.getString("id_observation_biaya"),
                        rsdata.getString("laboratorium"),rsdata.getString("id_observation_laboratorium"),rsdata.getString("radiologi"),rsdata.getString("id_observation_radiologi"),rsdata.getString("perlu_penerjemah"),
                        rsdata.getString("bahasa_penerjemah"),rsdata.getString("id_observation_penerjemah"),rsdata.getString("pendidikan_orang_tua"),rsdata.getString("id_observation_pendidikan"),
                        rsdata.getString("hambatan_bahasa"),rsdata.getString("hambatan_cemas"),rsdata.getString("hambatan_kognitif"),rsdata.getString("hambatan_pendengaran"),rsdata.getString("hambatan_penglihatan"),
                        rsdata.getString("hambatan_emosi"),rsdata.getString("hambatan_buta_huruf"),rsdata.getString("hambatan_budaya_spiritual_agama"),rsdata.getString("hambatan_lainnya"),
                        rsdata.getString("id_observation_hambatan_belajar"),rsdata.getString("belajar_menulis"),rsdata.getString("belajar_diskusi"),rsdata.getString("belajar_mendengar"),
                        rsdata.getString("belajar_demonstrasi"),rsdata.getString("belajar_membaca"),rsdata.getString("belajar_audio_visual"),rsdata.getString("id_observation_cara_belajar"),
                        rsdata.getString("info_kondisi_bayi"),rsdata.getString("info_asi"),rsdata.getString("info_pmk"),rsdata.getString("info_tali_pusat"),rsdata.getString("info_pencegahan_infeksi"),
                        rsdata.getString("info_tanda_bahaya"),rsdata.getString("info_lainnya"),rsdata.getString("id_observation_edukasi"),rsdata.getString("jatuh_pintu_inkubator_terkunci"),
                        rsdata.getString("jatuh_pagar_box_terpasang"),rsdata.getString("jatuh_tidak_ditinggal"),rsdata.getString("jatuh_gelang_penanda"),rsdata.getString("jatuh_edukasi_orang_tua"),
                        rsdata.getString("jatuh_lainnya"),rsdata.getString("id_observation_risiko_jatuh"),rsdata.getString("gizi_skala1"),rsdata.getString("gizi_nilai1"),rsdata.getString("gizi_skala2"),
                        rsdata.getString("gizi_nilai2"),rsdata.getString("gizi_skala3"),rsdata.getString("gizi_nilai3"),rsdata.getString("gizi_skala4"),rsdata.getString("gizi_nilai4"),rsdata.getString("gizi_total"),
                        rsdata.getString("diberitahukan_ke_gizi"),rsdata.getString("jam_diberitahukan_ke_gizi"),rsdata.getString("dibaca_ahli_gizi"),rsdata.getString("jam_dibaca_ahli_gizi"),
                        rsdata.getString("id_observation_skrining_gizi"),rsdata.getString("alat_ukur_nyeri"),rsdata.getString("nips_skala1"),rsdata.getString("nips_nilai1"),rsdata.getString("nips_skala2"),
                        rsdata.getString("nips_nilai2"),rsdata.getString("nips_skala3"),rsdata.getString("nips_nilai3"),rsdata.getString("nips_skala4"),rsdata.getString("nips_nilai4"),rsdata.getString("nips_skala5"),
                        rsdata.getString("nips_nilai5"),rsdata.getString("nips_skala6"),rsdata.getString("nips_nilai6"),rsdata.getString("nips_total"),rsdata.getString("pippr_skala1"),rsdata.getString("pippr_nilai1"),
                        rsdata.getString("pippr_skala2"),rsdata.getString("pippr_nilai2"),rsdata.getString("pippr_skala3"),rsdata.getString("pippr_nilai3"),rsdata.getString("pippr_skala4"),rsdata.getString("pippr_nilai4"),
                        rsdata.getString("pippr_skala5"),rsdata.getString("pippr_nilai5"),rsdata.getString("pippr_skala6"),rsdata.getString("pippr_nilai6"),rsdata.getString("pippr_skala7"),rsdata.getString("pippr_nilai7"),
                        rsdata.getString("pippr_total"),rsdata.getString("npass_skala1"),rsdata.getString("npass_nilai1"),rsdata.getString("npass_skala2"),rsdata.getString("npass_nilai2"),rsdata.getString("npass_skala3"),
                        rsdata.getString("npass_nilai3"),rsdata.getString("npass_skala4"),rsdata.getString("npass_nilai4"),rsdata.getString("npass_skala5"),rsdata.getString("npass_nilai5"),rsdata.getString("npass_skala6"),
                        rsdata.getString("npass_nilai6"),rsdata.getString("npass_nyeri_total"),rsdata.getString("npass_sedasi_total"),rsdata.getString("lokasi_nyeri"),rsdata.getString("tindakan_nyeri"),
                        rsdata.getString("id_observation_nyeri"),rsdata.getString("rencana"),rsdata.getString("id_careplan_rencana"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Intensif Neonatus : "+e);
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

                //Asal Pasien dan Cara Masuk
                if(baris[12].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asal Pasien : "+baris[9].toString()+(baris[10].toString().equals("")?"":", "+baris[10].toString())+"; Cara Masuk : "+baris[11].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                    }
                }

                //Informasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Informasi Dari : "+baris[13].toString()+(baris[14].toString().equals("")?"":", "+baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Alasan Masuk
                if(baris[19].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[18].toString().equals("")?"-":baris[18].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_alasan_masuk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alasan Masuk : "+e);
                    }
                }

                //Alergi
                if(baris[21].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[20].toString().equals("")?"-":baris[20].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Riwayat Kehamilan
                if(baris[28].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[22].toString()+"; P : "+baris[23].toString()+"; A : "+baris[24].toString()+"; Usia Kehamilan (Minggu) : "+baris[25].toString()+"; ANC : "+baris[26].toString()+"; Tempat ANC : "+baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kehamilan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                    }
                }

                //Penyakit Ibu Selama Hamil
                if(baris[39].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("DM/DM Gestasional : "+baris[29].toString()+"; Hipertensi/Preeklamsia : "+baris[30].toString()+"; Jantung : "+baris[31].toString()+"; Asma : "+baris[32].toString()+"; TBC : "+baris[33].toString()+"; Hepatitis B : "+baris[34].toString()+"; HIV : "+baris[35].toString()+"; Sifilis : "+baris[36].toString()+"; Infeksi Saluran Kemih : "+baris[37].toString()+"; Lain-lain : "+baris[38].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_penyakit_ibu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Penyakit Ibu Selama Hamil : "+e);
                    }
                }

                //Obat Ibu Selama Hamil
                if(baris[43].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat Selama Hamil : "+baris[40].toString()+"; Steroid Antenatal : "+baris[41].toString()+"; MgSO4 : "+baris[42].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_obat_ibu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[43]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Obat Ibu Selama Hamil : "+e);
                    }
                }

                //Golongan Darah Ibu
                if(baris[45].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[44].toString().equals("")?"-":baris[44].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_golongan_darah_ibu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[45]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah Ibu : "+e);
                    }
                }

                //Kebiasaan Ibu
                if(baris[49].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merokok : "+baris[46].toString()+"; Alkohol : "+baris[47].toString()+"; Narkoba : "+baris[48].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kebiasaan_ibu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[49]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                    }
                }

                //Riwayat Persalinan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Jam Lahir : "+baris[50].toString()+"; Tempat Lahir : "+baris[51].toString()+"; Kelahiran : "+baris[52].toString()+"; Presentasi : "+baris[53].toString()+"; Cara Persalinan : "+baris[54].toString()+"; Indikasi : "+baris[55].toString()+"; Air Ketuban : "+baris[56].toString()+"; KPD : "+baris[57].toString()+"; Tali Pusat : "+baris[58].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_persalinan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[59]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Persalinan : "+e);
                    }
                }

                //APGAR Menit 1
                if(baris[61].toString().equals("")&&!SatuSehatNilai.angka(baris[60].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[60].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_1=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[61]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 1 : "+e);
                    }
                }

                //APGAR Menit 5
                if(baris[63].toString().equals("")&&!SatuSehatNilai.angka(baris[62].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[62].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_5=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[63]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 5 : "+e);
                    }
                }

                //APGAR Menit 10
                if(baris[65].toString().equals("")&&!SatuSehatNilai.angka(baris[64].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[64].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_apgar_10=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[65]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 10 : "+e);
                    }
                }

                //Resusitasi Saat Lahir
                if(baris[72].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Langkah Awal : "+baris[66].toString()+"; VTP : "+baris[67].toString()+"; CPAP Kamar Bersalin : "+baris[68].toString()+"; Intubasi : "+baris[69].toString()+"; Kompresi Dada : "+baris[70].toString()+"; Obat/Adrenalin : "+baris[71].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_resusitasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[72]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Resusitasi Saat Lahir : "+e);
                    }
                }

                //Faktor Risiko Infeksi Mayor
                if(baris[79].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Ibu Demam >= 38 Derajat Celsius : "+baris[73].toString()+"; KPD > 24 Jam : "+baris[74].toString()+"; Ketuban Hijau/Berbau : "+baris[75].toString()+"; Korioamnionitis : "+baris[76].toString()+"; Fetal Distress (DJJ > 160 x/mnt) : "+baris[77].toString()+"; Jumlah Faktor Mayor : "+baris[78].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_mayor=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[79]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi Mayor : "+e);
                    }
                }

                //Faktor Risiko Infeksi Minor
                if(baris[89].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("KPD > 12 Jam : "+baris[80].toString()+"; Asfiksia (APGAR 1 < 5) : "+baris[81].toString()+"; BBLR (< 2500 g) : "+baris[82].toString()+"; Kehamilan < 37 Minggu : "+baris[83].toString()+"; Gemelli : "+baris[84].toString()+"; Keputihan Tak Diobati : "+baris[85].toString()+"; Ibu ISK/Tersangka : "+baris[86].toString()+"; Ibu Suhu > 37,5 Derajat Celsius : "+baris[87].toString()+"; Jumlah Faktor Minor : "+baris[88].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_minor=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[89]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi Minor : "+e);
                    }
                }

                //Berat Badan Lahir
                if(baris[91].toString().equals("")&&!SatuSehatNilai.ribuan(baris[90].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[90].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[91]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Lahir : "+e);
                    }
                }

                //Berat Badan Sekarang
                if(baris[93].toString().equals("")&&!SatuSehatNilai.ribuan(baris[92].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[92].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[93]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Sekarang : "+e);
                    }
                }

                //Panjang Badan
                if(baris[95].toString().equals("")&&!SatuSehatNilai.angka(baris[94].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[94].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[95]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Panjang Badan : "+e);
                    }
                }

                //Lingkar Kepala
                if(baris[97].toString().equals("")&&!SatuSehatNilai.angka(baris[96].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[96].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[97]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Lingkar Dada
                if(baris[99].toString().equals("")&&!SatuSehatNilai.angka(baris[98].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[98].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[99]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada : "+e);
                    }
                }

                //Lingkar Perut
                if(baris[101].toString().equals("")&&!SatuSehatNilai.angka(baris[100].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[100].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[101]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut : "+e);
                    }
                }

                //Maturitas dan Pertumbuhan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Usia Gestasi Ballard (Minggu) : "+baris[102].toString()+"; Masa Gestasi : "+baris[103].toString()+"; Pertumbuhan : "+baris[104].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_maturitas=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[105]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Maturitas dan Pertumbuhan : "+e);
                    }
                }

                //Golongan Darah Bayi
                if(baris[107].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[106].toString().equals("")?"-":baris[106].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_golongan_darah_bayi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[107]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah Bayi : "+e);
                    }
                }

                //Kelainan Kongenital
                if(baris[109].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[108].toString().equals("")?"-":baris[108].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kelainan_kongenital=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[109]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kelainan Kongenital : "+e);
                    }
                }

                //Keadaan Umum
                if(baris[112].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keadaan Umum : "+baris[110].toString()+"; Aktivitas : "+baris[111].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_keadaan_umum=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[112]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keadaan Umum : "+e);
                    }
                }

                //Suhu
                if(baris[114].toString().equals("")&&!SatuSehatNilai.angka(baris[113].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[113].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[114]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Nadi
                if(baris[116].toString().equals("")&&!SatuSehatNilai.angka(baris[115].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[115].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[116]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(baris[118].toString().equals("")&&!SatuSehatNilai.angka(baris[117].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[117].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[118]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[120].toString().equals("")&&SatuSehatNilai.tensi(baris[119].toString())){
                    arrSplit = baris[119].toString().split("/");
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
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_td=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[120]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Saturasi Oksigen Pre-Duktal
                if(baris[122].toString().equals("")&&!SatuSehatNilai.angka(baris[121].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[121].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[122]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen Pre-Duktal : "+e);
                    }
                }

                //Saturasi Oksigen Post-Duktal
                if(baris[124].toString().equals("")&&!SatuSehatNilai.angka(baris[123].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[123].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[124]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen Post-Duktal : "+e);
                    }
                }

                //Gula Darah Sewaktu
                if(baris[126].toString().equals("")&&!SatuSehatNilai.angka(baris[125].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[125].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[126]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Gula Darah Sewaktu : "+e);
                    }
                }

                //Capillary Refill Time
                if(baris[128].toString().equals("")&&!SatuSehatNilai.angka(baris[127].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[127].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[128]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Capillary Refill Time : "+e);
                    }
                }

                //Termoregulasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Termoregulasi : "+baris[129].toString()+"; Suhu Alat (Celsius) : "+baris[130].toString()+"; Kelembaban (%) : "+baris[131].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_termoregulasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[132]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Termoregulasi : "+e);
                    }
                }

                //Skor Downes
                if(baris[144].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Frekuensi Napas : "+baris[133].toString()+"; Nilai Frekuensi Napas : "+baris[134].toString()+"; Retraksi : "+baris[135].toString()+"; Nilai Retraksi : "+baris[136].toString()+"; Sianosis : "+baris[137].toString()+"; Nilai Sianosis : "+baris[138].toString()+"; Air Entry : "+baris[139].toString()+"; Nilai Air Entry : "+baris[140].toString()+"; Merintih : "+baris[141].toString()+"; Nilai Merintih : "+baris[142].toString()+"; Total Skor Downes : "+baris[143].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_downes=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[144]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skor Downes : "+e);
                    }
                }

                //Sistem Pernapasan
                if(baris[154].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pola Napas : "+baris[145].toString()+"; Suara Napas : "+baris[146].toString()+"; Episode Apnea : "+baris[147].toString()+"; Pernapasan Cuping Hidung : "+baris[148].toString()+"; Alat Bantu Napas : "+baris[149].toString()+"; Setting Alat Bantu Napas : "+baris[150].toString()+"; ETT : "+baris[151].toString()+"; Surfaktan : "+baris[152].toString()+(baris[153].toString().equals("")?"":", "+baris[153].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[154]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pernapasan : "+e);
                    }
                }

                //Sistem Kardiovaskuler
                if(baris[161].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Irama Jantung : "+baris[155].toString()+"; Bunyi Jantung : "+baris[156].toString()+"; Nadi Femoral : "+baris[157].toString()+"; Akral : "+baris[158].toString()+"; Edema : "+baris[159].toString()+"; Warna/Perfusi Kulit : "+baris[160].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[161]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                    }
                }

                //Akses Vaskuler
                if(baris[167].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("IV Perifer : "+baris[162].toString()+"; Kateter Vena Umbilikal (UVC) : "+baris[163].toString()+"; Kateter Arteri Umbilikal (UAC) : "+baris[164].toString()+"; PICC : "+baris[165].toString()+"; Lokasi/Tgl/Kedalaman : "+baris[166].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_akses_vaskuler=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[167]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Akses Vaskuler : "+e);
                    }
                }

                //Sistem Persyarafan
                if(baris[179].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tangis : "+baris[168].toString()+"; Tonus Otot : "+baris[169].toString()+"; Ubun-ubun : "+baris[170].toString()+"; Kejang : "+baris[171].toString()+(baris[172].toString().equals("")?"":", "+baris[172].toString())+"; Refleks Hisap : "+baris[173].toString()+"; Refleks Menelan : "+baris[174].toString()+"; Refleks Moro : "+baris[175].toString()+"; Refleks Rooting : "+baris[176].toString()+"; Refleks Genggam : "+baris[177].toString()+"; Pupil : "+baris[178].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_persyarafan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[179]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Persyarafan : "+e);
                    }
                }

                //Sistem Pencernaan
                if(baris[186].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Abdomen : "+baris[180].toString()+"; Bising Usus : "+baris[181].toString()+"; Muntah : "+baris[182].toString()+"; Residu Lambung : "+baris[183].toString()+"; Mekonium Pertama : "+baris[184].toString()+"; Anus : "+baris[185].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pencernaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[186]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pencernaan : "+e);
                    }
                }

                //Nutrisi
                if(baris[191].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Selang : "+baris[187].toString()+"; Cara Minum : "+baris[188].toString()+"; Jenis Nutrisi : "+baris[189].toString()+"; Volume/Frekuensi : "+baris[190].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_nutrisi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[191]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nutrisi : "+e);
                    }
                }

                //Sistem Perkemihan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BAK : "+baris[192].toString()+"; Produksi Urin : "+baris[193].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_perkemihan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[194]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Perkemihan : "+e);
                    }
                }

                //Genitalia
                if(baris[197].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Genitalia : "+baris[195].toString()+(baris[196].toString().equals("")?"":", "+baris[196].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_genitalia=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[197]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Genitalia : "+e);
                    }
                }

                //Sistem Integumen
                if(baris[204].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Warna Kulit : "+baris[198].toString()+"; Ikterik (Kramer) : "+baris[199].toString()+"; Fototerapi : "+baris[200].toString()+"; Tali Pusat : "+baris[201].toString()+"; Kulit : "+baris[202].toString()+"; Risiko Luka Tekan/Alat : "+baris[203].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[204]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Integumen : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(baris[207].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gerakan : "+baris[205].toString()+"; Kelainan/Trauma Lahir : "+baris[206].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[207]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Kondisi Psikologis Orang Tua
                if(baris[211].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi Psikologis Orang Tua : "+baris[208].toString()+(baris[209].toString().equals("")?"":", "+baris[209].toString())+"; Menerima Kondisi Bayi : "+baris[210].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[211]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                    }
                }

                //Hubungan Keluarga dan Bonding
                if(baris[215].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bonding Ibu-Bayi : "+baris[212].toString()+"; Ibu Dirawat Di : "+baris[213].toString()+"; Hubungan Keluarga : "+baris[214].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_hubungan_keluarga=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[215]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga dan Bonding : "+e);
                    }
                }

                //Spiritual dan Nilai Kepercayaan
                if(baris[220].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebutuhan Spiritual : "+baris[216].toString()+(baris[217].toString().equals("")?"":", "+baris[217].toString())+"; Nilai Kepercayaan : "+baris[218].toString()+(baris[219].toString().equals("")?"":", "+baris[219].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_spiritual=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[220]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                    }
                }

                //Kendala Biaya
                if(baris[223].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kendala Biaya : "+baris[221].toString()+(baris[222].toString().equals("")?"":", "+baris[222].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_biaya=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[223]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kendala Biaya : "+e);
                    }
                }

                //Laboratorium
                if(baris[225].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[224].toString().equals("")?"-":baris[224].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_laboratorium=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[225]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Laboratorium : "+e);
                    }
                }

                //Radiologi
                if(baris[227].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[226].toString().equals("")?"-":baris[226].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_radiologi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[227]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Radiologi : "+e);
                    }
                }

                //Kebutuhan Penerjemah
                if(baris[230].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Perlu Penerjemah : "+baris[228].toString()+(baris[229].toString().equals("")?"":", "+baris[229].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_penerjemah=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[230]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                    }
                }

                //Pendidikan Orang Tua
                if(baris[232].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[231].toString().equals("")?"-":baris[231].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_pendidikan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[232]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                    }
                }

                //Hambatan Edukasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bahasa : "+baris[233].toString()+"; Cemas : "+baris[234].toString()+"; Kognitif : "+baris[235].toString()+"; Pendengaran : "+baris[236].toString()+"; Penglihatan : "+baris[237].toString()+"; Emosi : "+baris[238].toString()+"; Buta Huruf : "+baris[239].toString()+"; Budaya/Spiritual/Agama : "+baris[240].toString()+"; Lain-lain : "+baris[241].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[242]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan Edukasi : "+e);
                    }
                }

                //Cara Belajar Yang Disukai
                if(baris[249].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Menulis : "+baris[243].toString()+"; Diskusi : "+baris[244].toString()+"; Mendengar : "+baris[245].toString()+"; Demonstrasi : "+baris[246].toString()+"; Membaca : "+baris[247].toString()+"; Audio/Visual : "+baris[248].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_cara_belajar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[249]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                    }
                }

                //Informasi Yang Diperlukan
                if(baris[257].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi/Penyakit Bayi : "+baris[250].toString()+"; Pemberian ASI/ASI Perah : "+baris[251].toString()+"; Perawatan Metode Kanguru : "+baris[252].toString()+"; Perawatan Tali Pusat : "+baris[253].toString()+"; Pencegahan Infeksi/Cuci Tangan : "+baris[254].toString()+"; Tanda Bahaya Bayi Baru Lahir : "+baris[255].toString()+"; Lain-lain : "+baris[256].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[257]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi Yang Diperlukan : "+e);
                    }
                }

                //Pencegahan Risiko Jatuh
                if(baris[264].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pintu/Jendela Inkubator Tertutup & Terkunci : "+baris[258].toString()+"; Pagar Box Bayi Terpasang : "+baris[259].toString()+"; Bayi Tidak Ditinggal Saat Inkubator/Box Terbuka : "+baris[260].toString()+"; Penanda Risiko Jatuh : "+baris[261].toString()+"; Edukasi Pencegahan Jatuh : "+baris[262].toString()+"; Lain-lain : "+baris[263].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[264]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pencegahan Risiko Jatuh : "+e);
                    }
                }

                //Skrining Gizi Neonatus
                if(baris[278].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BBLR/Prematur : "+baris[265].toString()+"; Nilai BBLR/Prematur : "+baris[266].toString()+"; Puasa/Parenteral : "+baris[267].toString()+"; Nilai Puasa/Parenteral : "+baris[268].toString()+"; Intoleransi Minum/Penurunan BB : "+baris[269].toString()+"; Nilai Intoleransi Minum/Penurunan BB : "+baris[270].toString()+"; Penyakit Berat/Kelainan Kongenital : "+baris[271].toString()+"; Nilai Penyakit Berat/Kelainan Kongenital : "+baris[272].toString()+"; Total Skor : "+baris[273].toString()+"; Diberitahukan Ke Gizi : "+baris[274].toString()+"; Jam Diberitahukan : "+baris[275].toString()+"; Dibaca Ahli Gizi : "+baris[276].toString()+"; Jam Dibaca : "+baris[277].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[278]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi Neonatus : "+e);
                    }
                }

                //Skrining Nyeri
                if(baris[324].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alat Ukur : "+baris[279].toString()+(baris[279].toString().equals("NIPS")?"; Ekspresi Wajah : "+baris[280].toString()+"; Nilai Ekspresi Wajah : "+baris[281].toString()+"; Tangisan : "+baris[282].toString()+"; Nilai Tangisan : "+baris[283].toString()+"; Pola Napas : "+baris[284].toString()+"; Nilai Pola Napas : "+baris[285].toString()+"; Lengan : "+baris[286].toString()+"; Nilai Lengan : "+baris[287].toString()+"; Tungkai : "+baris[288].toString()+"; Nilai Tungkai : "+baris[289].toString()+"; Tingkat Kesadaran : "+baris[290].toString()+"; Nilai Tingkat Kesadaran : "+baris[291].toString()+"; Total Skor NIPS : "+baris[292].toString():(baris[279].toString().equals("PIPP-R")?"; Perubahan Frekuensi Jantung : "+baris[293].toString()+"; Nilai Perubahan Frekuensi Jantung : "+baris[294].toString()+"; Penurunan Saturasi Oksigen : "+baris[295].toString()+"; Nilai Penurunan Saturasi Oksigen : "+baris[296].toString()+"; Kerutan Dahi : "+baris[297].toString()+"; Nilai Kerutan Dahi : "+baris[298].toString()+"; Mata Terpejam Kuat : "+baris[299].toString()+"; Nilai Mata Terpejam Kuat : "+baris[300].toString()+"; Lipatan Nasolabial : "+baris[301].toString()+"; Nilai Lipatan Nasolabial : "+baris[302].toString()+"; Usia Gestasi : "+baris[303].toString()+"; Nilai Usia Gestasi : "+baris[304].toString()+"; Status Perilaku Awal : "+baris[305].toString()+"; Nilai Status Perilaku Awal : "+baris[306].toString()+"; Total Skor PIPP-R : "+baris[307].toString():"; Menangis/Rewel : "+baris[308].toString()+"; Nilai Menangis/Rewel : "+baris[309].toString()+"; Perilaku : "+baris[310].toString()+"; Nilai Perilaku : "+baris[311].toString()+"; Ekspresi Wajah : "+baris[312].toString()+"; Nilai Ekspresi Wajah : "+baris[313].toString()+"; Ekstremitas/Tonus : "+baris[314].toString()+"; Nilai Ekstremitas/Tonus : "+baris[315].toString()+"; Tanda Vital : "+baris[316].toString()+"; Nilai Tanda Vital : "+baris[317].toString()+"; Koreksi Prematur : "+baris[318].toString()+"; Nilai Koreksi Prematur : "+baris[319].toString()+"; Total Skor Nyeri N-PASS : "+baris[320].toString()+"; Total Skor Sedasi N-PASS : "+baris[321].toString()))+"; Lokasi/Sumber Nyeri : "+baris[322].toString()+"; Tindakan : "+baris[323].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[324]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Nyeri : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if((baris[326].toString().equals("")||baris[326].toString().equals("-"))&&(!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[325].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[326]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Diagnosis Medis
                if((baris[17].toString().equals("")||baris[17].toString().equals("-"))&&(!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))){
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
                                        "\"text\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            if(simpanID("penilaian_awal_keperawatan_intensif_neonatus","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Medis : "+e);
                    }
                }
                if((!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))&&!baris[17].toString().equals("")&&!baris[17].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[17].toString()).append("\"},");
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_intensif_neonatus.kode_masalah,master_masalah_keperawatan_intensif_neonatus.nama_masalah,penilaian_awal_keperawatan_intensif_neonatus_masalah.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_intensif_neonatus_masalah inner join master_masalah_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah=master_masalah_keperawatan_intensif_neonatus.kode_masalah "+
                    "where penilaian_awal_keperawatan_intensif_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah"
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
                                    simpanID("penilaian_awal_keperawatan_intensif_neonatus_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                            "select penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana,master_rencana_keperawatan_intensif_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_intensif_neonatus_rencana.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_intensif_neonatus_rencana inner join master_rencana_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana=master_rencana_keperawatan_intensif_neonatus.kode_rencana "+
                            "where master_rencana_keperawatan_intensif_neonatus.kode_masalah=? and penilaian_awal_keperawatan_intensif_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana"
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
                                            simpanID("penilaian_awal_keperawatan_intensif_neonatus_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                //Composition Pengkajian Awal Keperawatan Intensif Neonatus
                if((!(!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))||(!baris[17].toString().equals("")&&!baris[17].toString().equals("-")))&&!baris[12].toString().equals("")&&!baris[15].toString().equals("")&&!baris[19].toString().equals("")&&!baris[21].toString().equals("")&&!baris[28].toString().equals("")&&!baris[39].toString().equals("")&&!baris[43].toString().equals("")&&!baris[45].toString().equals("")&&!baris[49].toString().equals("")&&!baris[59].toString().equals("")&&!baris[72].toString().equals("")&&!baris[79].toString().equals("")&&!baris[89].toString().equals("")&&!baris[105].toString().equals("")&&!baris[107].toString().equals("")&&!baris[109].toString().equals("")&&!baris[112].toString().equals("")&&!baris[132].toString().equals("")&&!baris[144].toString().equals("")&&!baris[154].toString().equals("")&&!baris[161].toString().equals("")&&!baris[167].toString().equals("")&&!baris[179].toString().equals("")&&!baris[186].toString().equals("")&&!baris[191].toString().equals("")&&!baris[194].toString().equals("")&&!baris[197].toString().equals("")&&!baris[204].toString().equals("")&&!baris[207].toString().equals("")&&!baris[211].toString().equals("")&&!baris[215].toString().equals("")&&!baris[220].toString().equals("")&&!baris[223].toString().equals("")&&!baris[225].toString().equals("")&&!baris[227].toString().equals("")&&!baris[230].toString().equals("")&&!baris[232].toString().equals("")&&!baris[242].toString().equals("")&&!baris[249].toString().equals("")&&!baris[257].toString().equals("")&&!baris[264].toString().equals("")&&!baris[278].toString().equals("")&&!baris[324].toString().equals("")&&(!(!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))||(!baris[326].toString().equals("")&&!baris[326].toString().equals("-")))&&baris[327].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[61].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[61].toString()).append("\"},");
                        }
                        if(!baris[63].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[63].toString()).append("\"},");
                        }
                        if(!baris[65].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[65].toString()).append("\"},");
                        }
                        if(!baris[91].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[91].toString()).append("\"},");
                        }
                        if(!baris[93].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[93].toString()).append("\"},");
                        }
                        if(!baris[95].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[95].toString()).append("\"},");
                        }
                        if(!baris[97].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[97].toString()).append("\"},");
                        }
                        if(!baris[99].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[99].toString()).append("\"},");
                        }
                        if(!baris[101].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[101].toString()).append("\"},");
                        }
                        if(!baris[114].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[114].toString()).append("\"},");
                        }
                        if(!baris[116].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[116].toString()).append("\"},");
                        }
                        if(!baris[118].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[118].toString()).append("\"},");
                        }
                        if(!baris[120].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[120].toString()).append("\"},");
                        }
                        if(!baris[122].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[122].toString()).append("\"},");
                        }
                        if(!baris[124].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[124].toString()).append("\"},");
                        }
                        if(!baris[126].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[126].toString()).append("\"},");
                        }
                        if(!baris[128].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[128].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))&&!baris[326].toString().equals("")&&!baris[326].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[326].toString()).append("\"},");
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
                                    "\"title\": \"Pengkajian Awal Keperawatan Intensif Neonatus\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Riwayat Kehamilan Ibu (Prenatal)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[43].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[45].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[49].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Riwayat Persalinan (Intranatal)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[72].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Faktor Risiko Infeksi (Sepsis)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[79].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[89].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Maturitas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[105].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[107].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[109].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[132].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[144].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[154].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[161].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[167].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[179].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[186].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[191].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[197].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[204].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[207].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Spiritual & Ekonomi Orang Tua\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[211].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[215].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[220].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[223].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[225].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[227].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[230].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[232].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[242].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[249].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[257].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[264].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[278].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[324].toString()+"\"}" +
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
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[327]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder rencanabuilder = new StringBuilder();

                //Asal Pasien dan Cara Masuk
                if(!baris[12].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[12].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asal Pasien : "+baris[9].toString()+(baris[10].toString().equals("")?"":", "+baris[10].toString())+"; Cara Masuk : "+baris[11].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                    }
                }

                //Informasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Informasi Dari : "+baris[13].toString()+(baris[14].toString().equals("")?"":", "+baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Alasan Masuk
                if(!baris[19].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[19].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[18].toString().equals("")?"-":baris[18].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alasan Masuk : "+e);
                    }
                }

                //Alergi
                if(!baris[21].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[21].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[20].toString().equals("")?"-":baris[20].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Riwayat Kehamilan
                if(!baris[28].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[28].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[22].toString()+"; P : "+baris[23].toString()+"; A : "+baris[24].toString()+"; Usia Kehamilan (Minggu) : "+baris[25].toString()+"; ANC : "+baris[26].toString()+"; Tempat ANC : "+baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Kehamilan : "+e);
                    }
                }

                //Penyakit Ibu Selama Hamil
                if(!baris[39].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[39].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("DM/DM Gestasional : "+baris[29].toString()+"; Hipertensi/Preeklamsia : "+baris[30].toString()+"; Jantung : "+baris[31].toString()+"; Asma : "+baris[32].toString()+"; TBC : "+baris[33].toString()+"; Hepatitis B : "+baris[34].toString()+"; HIV : "+baris[35].toString()+"; Sifilis : "+baris[36].toString()+"; Infeksi Saluran Kemih : "+baris[37].toString()+"; Lain-lain : "+baris[38].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Penyakit Ibu Selama Hamil : "+e);
                    }
                }

                //Obat Ibu Selama Hamil
                if(!baris[43].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[43].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat Selama Hamil : "+baris[40].toString()+"; Steroid Antenatal : "+baris[41].toString()+"; MgSO4 : "+baris[42].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[43].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Obat Ibu Selama Hamil : "+e);
                    }
                }

                //Golongan Darah Ibu
                if(!baris[45].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[45].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[44].toString().equals("")?"-":baris[44].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[45].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah Ibu : "+e);
                    }
                }

                //Kebiasaan Ibu
                if(!baris[49].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[49].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merokok : "+baris[46].toString()+"; Alkohol : "+baris[47].toString()+"; Narkoba : "+baris[48].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[49].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                    }
                }

                //Riwayat Persalinan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Jam Lahir : "+baris[50].toString()+"; Tempat Lahir : "+baris[51].toString()+"; Kelahiran : "+baris[52].toString()+"; Presentasi : "+baris[53].toString()+"; Cara Persalinan : "+baris[54].toString()+"; Indikasi : "+baris[55].toString()+"; Air Ketuban : "+baris[56].toString()+"; KPD : "+baris[57].toString()+"; Tali Pusat : "+baris[58].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[59].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Persalinan : "+e);
                    }
                }

                //APGAR Menit 1
                if(!baris[61].toString().equals("")&&!SatuSehatNilai.bulat(baris[60].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[61].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[60].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[61].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 1 : "+e);
                    }
                }

                //APGAR Menit 5
                if(!baris[63].toString().equals("")&&!SatuSehatNilai.bulat(baris[62].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[63].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[62].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[63].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 5 : "+e);
                    }
                }

                //APGAR Menit 10
                if(!baris[65].toString().equals("")&&!SatuSehatNilai.bulat(baris[64].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[65].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[64].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[65].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR Menit 10 : "+e);
                    }
                }

                //Resusitasi Saat Lahir
                if(!baris[72].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[72].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Langkah Awal : "+baris[66].toString()+"; VTP : "+baris[67].toString()+"; CPAP Kamar Bersalin : "+baris[68].toString()+"; Intubasi : "+baris[69].toString()+"; Kompresi Dada : "+baris[70].toString()+"; Obat/Adrenalin : "+baris[71].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[72].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Resusitasi Saat Lahir : "+e);
                    }
                }

                //Faktor Risiko Infeksi Mayor
                if(!baris[79].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[79].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Ibu Demam >= 38 Derajat Celsius : "+baris[73].toString()+"; KPD > 24 Jam : "+baris[74].toString()+"; Ketuban Hijau/Berbau : "+baris[75].toString()+"; Korioamnionitis : "+baris[76].toString()+"; Fetal Distress (DJJ > 160 x/mnt) : "+baris[77].toString()+"; Jumlah Faktor Mayor : "+baris[78].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[79].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi Mayor : "+e);
                    }
                }

                //Faktor Risiko Infeksi Minor
                if(!baris[89].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[89].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("KPD > 12 Jam : "+baris[80].toString()+"; Asfiksia (APGAR 1 < 5) : "+baris[81].toString()+"; BBLR (< 2500 g) : "+baris[82].toString()+"; Kehamilan < 37 Minggu : "+baris[83].toString()+"; Gemelli : "+baris[84].toString()+"; Keputihan Tak Diobati : "+baris[85].toString()+"; Ibu ISK/Tersangka : "+baris[86].toString()+"; Ibu Suhu > 37,5 Derajat Celsius : "+baris[87].toString()+"; Jumlah Faktor Minor : "+baris[88].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[89].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi Minor : "+e);
                    }
                }

                //Berat Badan Lahir
                if(!baris[91].toString().equals("")&&!SatuSehatNilai.ribuan(baris[90].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[91].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[90].toString()) + "," +
                                        "\"unit\": \"g\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"g\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[91].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Lahir : "+e);
                    }
                }

                //Berat Badan Sekarang
                if(!baris[93].toString().equals("")&&!SatuSehatNilai.ribuan(baris[92].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[93].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[92].toString()) + "," +
                                        "\"unit\": \"g\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"g\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[93].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Sekarang : "+e);
                    }
                }

                //Panjang Badan
                if(!baris[95].toString().equals("")&&!SatuSehatNilai.angka(baris[94].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[95].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[94].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[95].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Panjang Badan : "+e);
                    }
                }

                //Lingkar Kepala
                if(!baris[97].toString().equals("")&&!SatuSehatNilai.angka(baris[96].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[97].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[96].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[97].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Lingkar Dada
                if(!baris[99].toString().equals("")&&!SatuSehatNilai.angka(baris[98].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[99].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[98].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[99].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada : "+e);
                    }
                }

                //Lingkar Perut
                if(!baris[101].toString().equals("")&&!SatuSehatNilai.angka(baris[100].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[101].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[100].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[101].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut : "+e);
                    }
                }

                //Maturitas dan Pertumbuhan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Usia Gestasi Ballard (Minggu) : "+baris[102].toString()+"; Masa Gestasi : "+baris[103].toString()+"; Pertumbuhan : "+baris[104].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[105].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Maturitas dan Pertumbuhan : "+e);
                    }
                }

                //Golongan Darah Bayi
                if(!baris[107].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[107].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[106].toString().equals("")?"-":baris[106].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[107].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah Bayi : "+e);
                    }
                }

                //Kelainan Kongenital
                if(!baris[109].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[109].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[108].toString().equals("")?"-":baris[108].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[109].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kelainan Kongenital : "+e);
                    }
                }

                //Keadaan Umum
                if(!baris[112].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[112].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keadaan Umum : "+baris[110].toString()+"; Aktivitas : "+baris[111].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[112].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keadaan Umum : "+e);
                    }
                }

                //Suhu
                if(!baris[114].toString().equals("")&&!SatuSehatNilai.angka(baris[113].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[114].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[113].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[114].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Nadi
                if(!baris[116].toString().equals("")&&!SatuSehatNilai.angka(baris[115].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[116].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[115].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[116].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(!baris[118].toString().equals("")&&!SatuSehatNilai.angka(baris[117].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[118].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[117].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[118].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[120].toString().equals("")&&SatuSehatNilai.tensi(baris[119].toString())){
                    arrSplit = baris[119].toString().split("/");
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
                                    "\"id\": \""+baris[120].toString()+"\"," +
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
                        json=kirimUbah("Observation",baris[120].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Saturasi Oksigen Pre-Duktal
                if(!baris[122].toString().equals("")&&!SatuSehatNilai.angka(baris[121].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[122].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[121].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[122].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen Pre-Duktal : "+e);
                    }
                }

                //Saturasi Oksigen Post-Duktal
                if(!baris[124].toString().equals("")&&!SatuSehatNilai.angka(baris[123].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[124].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[123].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[124].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen Post-Duktal : "+e);
                    }
                }

                //Gula Darah Sewaktu
                if(!baris[126].toString().equals("")&&!SatuSehatNilai.angka(baris[125].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[126].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[125].toString()) + "," +
                                        "\"unit\": \"mg/dL\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mg/dL\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[126].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Gula Darah Sewaktu : "+e);
                    }
                }

                //Capillary Refill Time
                if(!baris[128].toString().equals("")&&!SatuSehatNilai.angka(baris[127].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[128].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[127].toString()) + "," +
                                        "\"unit\": \"s\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"s\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[128].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Capillary Refill Time : "+e);
                    }
                }

                //Termoregulasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Termoregulasi : "+baris[129].toString()+"; Suhu Alat (Celsius) : "+baris[130].toString()+"; Kelembaban (%) : "+baris[131].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[132].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Termoregulasi : "+e);
                    }
                }

                //Skor Downes
                if(!baris[144].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[144].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Frekuensi Napas : "+baris[133].toString()+"; Nilai Frekuensi Napas : "+baris[134].toString()+"; Retraksi : "+baris[135].toString()+"; Nilai Retraksi : "+baris[136].toString()+"; Sianosis : "+baris[137].toString()+"; Nilai Sianosis : "+baris[138].toString()+"; Air Entry : "+baris[139].toString()+"; Nilai Air Entry : "+baris[140].toString()+"; Merintih : "+baris[141].toString()+"; Nilai Merintih : "+baris[142].toString()+"; Total Skor Downes : "+baris[143].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[144].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skor Downes : "+e);
                    }
                }

                //Sistem Pernapasan
                if(!baris[154].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[154].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pola Napas : "+baris[145].toString()+"; Suara Napas : "+baris[146].toString()+"; Episode Apnea : "+baris[147].toString()+"; Pernapasan Cuping Hidung : "+baris[148].toString()+"; Alat Bantu Napas : "+baris[149].toString()+"; Setting Alat Bantu Napas : "+baris[150].toString()+"; ETT : "+baris[151].toString()+"; Surfaktan : "+baris[152].toString()+(baris[153].toString().equals("")?"":", "+baris[153].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[154].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pernapasan : "+e);
                    }
                }

                //Sistem Kardiovaskuler
                if(!baris[161].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[161].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Irama Jantung : "+baris[155].toString()+"; Bunyi Jantung : "+baris[156].toString()+"; Nadi Femoral : "+baris[157].toString()+"; Akral : "+baris[158].toString()+"; Edema : "+baris[159].toString()+"; Warna/Perfusi Kulit : "+baris[160].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[161].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Kardiovaskuler : "+e);
                    }
                }

                //Akses Vaskuler
                if(!baris[167].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[167].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("IV Perifer : "+baris[162].toString()+"; Kateter Vena Umbilikal (UVC) : "+baris[163].toString()+"; Kateter Arteri Umbilikal (UAC) : "+baris[164].toString()+"; PICC : "+baris[165].toString()+"; Lokasi/Tgl/Kedalaman : "+baris[166].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[167].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Akses Vaskuler : "+e);
                    }
                }

                //Sistem Persyarafan
                if(!baris[179].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[179].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tangis : "+baris[168].toString()+"; Tonus Otot : "+baris[169].toString()+"; Ubun-ubun : "+baris[170].toString()+"; Kejang : "+baris[171].toString()+(baris[172].toString().equals("")?"":", "+baris[172].toString())+"; Refleks Hisap : "+baris[173].toString()+"; Refleks Menelan : "+baris[174].toString()+"; Refleks Moro : "+baris[175].toString()+"; Refleks Rooting : "+baris[176].toString()+"; Refleks Genggam : "+baris[177].toString()+"; Pupil : "+baris[178].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[179].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Persyarafan : "+e);
                    }
                }

                //Sistem Pencernaan
                if(!baris[186].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[186].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Abdomen : "+baris[180].toString()+"; Bising Usus : "+baris[181].toString()+"; Muntah : "+baris[182].toString()+"; Residu Lambung : "+baris[183].toString()+"; Mekonium Pertama : "+baris[184].toString()+"; Anus : "+baris[185].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[186].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Pencernaan : "+e);
                    }
                }

                //Nutrisi
                if(!baris[191].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[191].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Selang : "+baris[187].toString()+"; Cara Minum : "+baris[188].toString()+"; Jenis Nutrisi : "+baris[189].toString()+"; Volume/Frekuensi : "+baris[190].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[191].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nutrisi : "+e);
                    }
                }

                //Sistem Perkemihan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BAK : "+baris[192].toString()+"; Produksi Urin : "+baris[193].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[194].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Perkemihan : "+e);
                    }
                }

                //Genitalia
                if(!baris[197].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[197].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Genitalia : "+baris[195].toString()+(baris[196].toString().equals("")?"":", "+baris[196].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[197].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Genitalia : "+e);
                    }
                }

                //Sistem Integumen
                if(!baris[204].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[204].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Warna Kulit : "+baris[198].toString()+"; Ikterik (Kramer) : "+baris[199].toString()+"; Fototerapi : "+baris[200].toString()+"; Tali Pusat : "+baris[201].toString()+"; Kulit : "+baris[202].toString()+"; Risiko Luka Tekan/Alat : "+baris[203].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[204].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Integumen : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(!baris[207].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[207].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gerakan : "+baris[205].toString()+"; Kelainan/Trauma Lahir : "+baris[206].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[207].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Kondisi Psikologis Orang Tua
                if(!baris[211].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[211].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi Psikologis Orang Tua : "+baris[208].toString()+(baris[209].toString().equals("")?"":", "+baris[209].toString())+"; Menerima Kondisi Bayi : "+baris[210].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[211].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                    }
                }

                //Hubungan Keluarga dan Bonding
                if(!baris[215].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[215].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bonding Ibu-Bayi : "+baris[212].toString()+"; Ibu Dirawat Di : "+baris[213].toString()+"; Hubungan Keluarga : "+baris[214].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[215].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga dan Bonding : "+e);
                    }
                }

                //Spiritual dan Nilai Kepercayaan
                if(!baris[220].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[220].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kebutuhan Spiritual : "+baris[216].toString()+(baris[217].toString().equals("")?"":", "+baris[217].toString())+"; Nilai Kepercayaan : "+baris[218].toString()+(baris[219].toString().equals("")?"":", "+baris[219].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[220].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Spiritual dan Nilai Kepercayaan : "+e);
                    }
                }

                //Kendala Biaya
                if(!baris[223].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[223].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kendala Biaya : "+baris[221].toString()+(baris[222].toString().equals("")?"":", "+baris[222].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[223].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kendala Biaya : "+e);
                    }
                }

                //Laboratorium
                if(!baris[225].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[225].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[224].toString().equals("")?"-":baris[224].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[225].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Laboratorium : "+e);
                    }
                }

                //Radiologi
                if(!baris[227].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[227].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[226].toString().equals("")?"-":baris[226].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[227].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Radiologi : "+e);
                    }
                }

                //Kebutuhan Penerjemah
                if(!baris[230].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[230].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Perlu Penerjemah : "+baris[228].toString()+(baris[229].toString().equals("")?"":", "+baris[229].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[230].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Penerjemah : "+e);
                    }
                }

                //Pendidikan Orang Tua
                if(!baris[232].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[232].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[231].toString().equals("")?"-":baris[231].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[232].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                    }
                }

                //Hambatan Edukasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bahasa : "+baris[233].toString()+"; Cemas : "+baris[234].toString()+"; Kognitif : "+baris[235].toString()+"; Pendengaran : "+baris[236].toString()+"; Penglihatan : "+baris[237].toString()+"; Emosi : "+baris[238].toString()+"; Buta Huruf : "+baris[239].toString()+"; Budaya/Spiritual/Agama : "+baris[240].toString()+"; Lain-lain : "+baris[241].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[242].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan Edukasi : "+e);
                    }
                }

                //Cara Belajar Yang Disukai
                if(!baris[249].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[249].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Menulis : "+baris[243].toString()+"; Diskusi : "+baris[244].toString()+"; Mendengar : "+baris[245].toString()+"; Demonstrasi : "+baris[246].toString()+"; Membaca : "+baris[247].toString()+"; Audio/Visual : "+baris[248].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[249].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Belajar Yang Disukai : "+e);
                    }
                }

                //Informasi Yang Diperlukan
                if(!baris[257].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[257].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi/Penyakit Bayi : "+baris[250].toString()+"; Pemberian ASI/ASI Perah : "+baris[251].toString()+"; Perawatan Metode Kanguru : "+baris[252].toString()+"; Perawatan Tali Pusat : "+baris[253].toString()+"; Pencegahan Infeksi/Cuci Tangan : "+baris[254].toString()+"; Tanda Bahaya Bayi Baru Lahir : "+baris[255].toString()+"; Lain-lain : "+baris[256].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[257].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi Yang Diperlukan : "+e);
                    }
                }

                //Pencegahan Risiko Jatuh
                if(!baris[264].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[264].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pintu/Jendela Inkubator Tertutup & Terkunci : "+baris[258].toString()+"; Pagar Box Bayi Terpasang : "+baris[259].toString()+"; Bayi Tidak Ditinggal Saat Inkubator/Box Terbuka : "+baris[260].toString()+"; Penanda Risiko Jatuh : "+baris[261].toString()+"; Edukasi Pencegahan Jatuh : "+baris[262].toString()+"; Lain-lain : "+baris[263].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[264].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pencegahan Risiko Jatuh : "+e);
                    }
                }

                //Skrining Gizi Neonatus
                if(!baris[278].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[278].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BBLR/Prematur : "+baris[265].toString()+"; Nilai BBLR/Prematur : "+baris[266].toString()+"; Puasa/Parenteral : "+baris[267].toString()+"; Nilai Puasa/Parenteral : "+baris[268].toString()+"; Intoleransi Minum/Penurunan BB : "+baris[269].toString()+"; Nilai Intoleransi Minum/Penurunan BB : "+baris[270].toString()+"; Penyakit Berat/Kelainan Kongenital : "+baris[271].toString()+"; Nilai Penyakit Berat/Kelainan Kongenital : "+baris[272].toString()+"; Total Skor : "+baris[273].toString()+"; Diberitahukan Ke Gizi : "+baris[274].toString()+"; Jam Diberitahukan : "+baris[275].toString()+"; Dibaca Ahli Gizi : "+baris[276].toString()+"; Jam Dibaca : "+baris[277].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[278].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi Neonatus : "+e);
                    }
                }

                //Skrining Nyeri
                if(!baris[324].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[324].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alat Ukur : "+baris[279].toString()+(baris[279].toString().equals("NIPS")?"; Ekspresi Wajah : "+baris[280].toString()+"; Nilai Ekspresi Wajah : "+baris[281].toString()+"; Tangisan : "+baris[282].toString()+"; Nilai Tangisan : "+baris[283].toString()+"; Pola Napas : "+baris[284].toString()+"; Nilai Pola Napas : "+baris[285].toString()+"; Lengan : "+baris[286].toString()+"; Nilai Lengan : "+baris[287].toString()+"; Tungkai : "+baris[288].toString()+"; Nilai Tungkai : "+baris[289].toString()+"; Tingkat Kesadaran : "+baris[290].toString()+"; Nilai Tingkat Kesadaran : "+baris[291].toString()+"; Total Skor NIPS : "+baris[292].toString():(baris[279].toString().equals("PIPP-R")?"; Perubahan Frekuensi Jantung : "+baris[293].toString()+"; Nilai Perubahan Frekuensi Jantung : "+baris[294].toString()+"; Penurunan Saturasi Oksigen : "+baris[295].toString()+"; Nilai Penurunan Saturasi Oksigen : "+baris[296].toString()+"; Kerutan Dahi : "+baris[297].toString()+"; Nilai Kerutan Dahi : "+baris[298].toString()+"; Mata Terpejam Kuat : "+baris[299].toString()+"; Nilai Mata Terpejam Kuat : "+baris[300].toString()+"; Lipatan Nasolabial : "+baris[301].toString()+"; Nilai Lipatan Nasolabial : "+baris[302].toString()+"; Usia Gestasi : "+baris[303].toString()+"; Nilai Usia Gestasi : "+baris[304].toString()+"; Status Perilaku Awal : "+baris[305].toString()+"; Nilai Status Perilaku Awal : "+baris[306].toString()+"; Total Skor PIPP-R : "+baris[307].toString():"; Menangis/Rewel : "+baris[308].toString()+"; Nilai Menangis/Rewel : "+baris[309].toString()+"; Perilaku : "+baris[310].toString()+"; Nilai Perilaku : "+baris[311].toString()+"; Ekspresi Wajah : "+baris[312].toString()+"; Nilai Ekspresi Wajah : "+baris[313].toString()+"; Ekstremitas/Tonus : "+baris[314].toString()+"; Nilai Ekstremitas/Tonus : "+baris[315].toString()+"; Tanda Vital : "+baris[316].toString()+"; Nilai Tanda Vital : "+baris[317].toString()+"; Koreksi Prematur : "+baris[318].toString()+"; Nilai Koreksi Prematur : "+baris[319].toString()+"; Total Skor Nyeri N-PASS : "+baris[320].toString()+"; Total Skor Sedasi N-PASS : "+baris[321].toString()))+"; Lokasi/Sumber Nyeri : "+baris[322].toString()+"; Tindakan : "+baris[323].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[324].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Nyeri : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if(!baris[326].toString().equals("")&&!baris[326].toString().equals("-")&&(!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[326].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[325].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                        json=kirimUbah("CarePlan",baris[326].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Diagnosis Medis
                if(!baris[17].toString().equals("")&&!baris[17].toString().equals("-")&&(!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[17].toString()+"\"," +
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
                                        "\"text\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                        json=kirimUbah("Condition",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Medis : "+e);
                    }
                }
                if((!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))&&!baris[17].toString().equals("")&&!baris[17].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[17].toString()).append("\"},");
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_intensif_neonatus.kode_masalah,master_masalah_keperawatan_intensif_neonatus.nama_masalah,penilaian_awal_keperawatan_intensif_neonatus_masalah.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_intensif_neonatus_masalah inner join master_masalah_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah=master_masalah_keperawatan_intensif_neonatus.kode_masalah "+
                    "where penilaian_awal_keperawatan_intensif_neonatus_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_masalah.kode_masalah"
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
                            "select penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana,master_rencana_keperawatan_intensif_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_intensif_neonatus_rencana.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_intensif_neonatus_rencana inner join master_rencana_keperawatan_intensif_neonatus on penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana=master_rencana_keperawatan_intensif_neonatus.kode_rencana "+
                            "where master_rencana_keperawatan_intensif_neonatus.kode_masalah=? and penilaian_awal_keperawatan_intensif_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_neonatus_rencana.kode_rencana"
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

                //Composition Pengkajian Awal Keperawatan Intensif Neonatus
                if((!(!baris[16].toString().equals("")&&!baris[16].toString().equals("-"))||(!baris[17].toString().equals("")&&!baris[17].toString().equals("-")))&&!baris[12].toString().equals("")&&!baris[15].toString().equals("")&&!baris[19].toString().equals("")&&!baris[21].toString().equals("")&&!baris[28].toString().equals("")&&!baris[39].toString().equals("")&&!baris[43].toString().equals("")&&!baris[45].toString().equals("")&&!baris[49].toString().equals("")&&!baris[59].toString().equals("")&&!baris[72].toString().equals("")&&!baris[79].toString().equals("")&&!baris[89].toString().equals("")&&!baris[105].toString().equals("")&&!baris[107].toString().equals("")&&!baris[109].toString().equals("")&&!baris[112].toString().equals("")&&!baris[132].toString().equals("")&&!baris[144].toString().equals("")&&!baris[154].toString().equals("")&&!baris[161].toString().equals("")&&!baris[167].toString().equals("")&&!baris[179].toString().equals("")&&!baris[186].toString().equals("")&&!baris[191].toString().equals("")&&!baris[194].toString().equals("")&&!baris[197].toString().equals("")&&!baris[204].toString().equals("")&&!baris[207].toString().equals("")&&!baris[211].toString().equals("")&&!baris[215].toString().equals("")&&!baris[220].toString().equals("")&&!baris[223].toString().equals("")&&!baris[225].toString().equals("")&&!baris[227].toString().equals("")&&!baris[230].toString().equals("")&&!baris[232].toString().equals("")&&!baris[242].toString().equals("")&&!baris[249].toString().equals("")&&!baris[257].toString().equals("")&&!baris[264].toString().equals("")&&!baris[278].toString().equals("")&&!baris[324].toString().equals("")&&(!(!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))||(!baris[326].toString().equals("")&&!baris[326].toString().equals("-")))&&!baris[327].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[61].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[61].toString()).append("\"},");
                        }
                        if(!baris[63].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[63].toString()).append("\"},");
                        }
                        if(!baris[65].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[65].toString()).append("\"},");
                        }
                        if(!baris[91].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[91].toString()).append("\"},");
                        }
                        if(!baris[93].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[93].toString()).append("\"},");
                        }
                        if(!baris[95].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[95].toString()).append("\"},");
                        }
                        if(!baris[97].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[97].toString()).append("\"},");
                        }
                        if(!baris[99].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[99].toString()).append("\"},");
                        }
                        if(!baris[101].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[101].toString()).append("\"},");
                        }
                        if(!baris[114].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[114].toString()).append("\"},");
                        }
                        if(!baris[116].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[116].toString()).append("\"},");
                        }
                        if(!baris[118].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[118].toString()).append("\"},");
                        }
                        if(!baris[120].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[120].toString()).append("\"},");
                        }
                        if(!baris[122].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[122].toString()).append("\"},");
                        }
                        if(!baris[124].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[124].toString()).append("\"},");
                        }
                        if(!baris[126].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[126].toString()).append("\"},");
                        }
                        if(!baris[128].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[128].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[325].toString().equals("")&&!baris[325].toString().equals("-"))&&!baris[326].toString().equals("")&&!baris[326].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[326].toString()).append("\"},");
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
                                    "\"id\": \""+baris[327].toString()+"\"," +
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
                                    "\"title\": \"Pengkajian Awal Keperawatan Intensif Neonatus\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Riwayat Kehamilan Ibu (Prenatal)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[43].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[45].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[49].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Riwayat Persalinan (Intranatal)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[72].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Faktor Risiko Infeksi (Sepsis)\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[79].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[89].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Maturitas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[105].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[107].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[109].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[132].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[144].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[154].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[161].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[167].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[179].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[186].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[191].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[197].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[204].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[207].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Spiritual & Ekonomi Orang Tua\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[211].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[215].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[220].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[223].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[225].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[227].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[230].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[232].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[242].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[249].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[257].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[264].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[278].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[324].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                                "}";
                        json=kirimUbah("Composition",baris[327].toString());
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
