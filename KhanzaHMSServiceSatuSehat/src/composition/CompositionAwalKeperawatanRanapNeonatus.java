package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanRanapNeonatus extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("asal_pasien"),rsdata.getString("cara_masuk"),rsdata.getString("id_observation_cara_masuk"),
                        rsdata.getString("diperoleh_dari"),rsdata.getString("hubungan_dengan_pasien"),rsdata.getString("id_observation_informasi"),rsdata.getString("keluhan_utama"),
                        rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("prenatal_g"),rsdata.getString("prenatal_p"),rsdata.getString("prenatal_a"),rsdata.getString("prenatal_uk"),
                        rsdata.getString("prenatal_riwayat_penyakit_ibu"),rsdata.getString("prenatal_riwayat_penyakit_ibu_keterangan"),rsdata.getString("prenatal_riwayat_pengobatan_ibu_selama_hamil"),
                        rsdata.getString("prenatal_pernah_dirawat"),rsdata.getString("prenatal_pernah_dirawat_keterangan"),rsdata.getString("prenatal_status_gizi_ibu"),rsdata.getString("id_observation_prenatal"),
                        rsdata.getString("intranatal_g"),rsdata.getString("intranatal_p"),rsdata.getString("intranatal_a"),rsdata.getString("intranatal_kondisi_lahir"),rsdata.getString("intranatal_cara_persalinan"),
                        rsdata.getString("intranatal_cara_persalinan_keterangan"),rsdata.getString("intranatal_letak"),rsdata.getString("intranatal_tali_pusat"),rsdata.getString("intranatal_ketuban"),
                        rsdata.getString("id_observation_intranatal"),rsdata.getString("intranatal_apgar"),rsdata.getString("id_observation_apgar"),rsdata.getString("intranatal_bb"),
                        rsdata.getString("id_observation_bb_lahir"),rsdata.getString("intranatal_pb"),rsdata.getString("id_observation_pb_lahir"),rsdata.getString("intranatal_lk"),
                        rsdata.getString("id_observation_lk_lahir"),rsdata.getString("intranatal_ld"),rsdata.getString("id_observation_ld_lahir"),rsdata.getString("intranatal_lp"),
                        rsdata.getString("id_observation_lp_lahir"),rsdata.getString("risiko_infeksi_mayor"),rsdata.getString("risiko_infeksi_mayor_keterangan"),rsdata.getString("risiko_infeksi_minor"),
                        rsdata.getString("risiko_infeksi_minor_keterangan"),rsdata.getString("id_observation_risiko_infeksi"),rsdata.getString("kebutuhan_biologis_nutrisi"),
                        rsdata.getString("kebutuhan_biologis_nutrisi_keterangan"),rsdata.getString("kebutuhan_biologis_nutrisi_frekuensi"),rsdata.getString("kebutuhan_biologis_nutrisi_kali"),
                        rsdata.getString("id_observation_nutrisi"),rsdata.getString("kebutuhan_biologis_bak"),rsdata.getString("kebutuhan_biologis_bak_keterangan"),rsdata.getString("kebutuhan_biologis_bab"),
                        rsdata.getString("kebutuhan_biologis_bab_keterangan"),rsdata.getString("id_observation_eliminasi"),rsdata.getString("alergi_obat"),rsdata.getString("alergi_obat_keterangan"),
                        rsdata.getString("alergi_obat_reaksi"),rsdata.getString("alergi_makanan"),rsdata.getString("alergi_makanan_keterangan"),rsdata.getString("alergi_makanan_reaksi"),
                        rsdata.getString("alergi_lainnya"),rsdata.getString("alergi_lainnya_keterangan"),rsdata.getString("alergi_lainnya_reaksi"),rsdata.getString("id_observation_alergi"),
                        rsdata.getString("riwayat_penyakit_keluarga"),rsdata.getString("riwayat_penyakit_keluarga_keterangan"),rsdata.getString("id_observation_rpk"),rsdata.getString("riwayat_imunisasi"),
                        rsdata.getString("riwayat_imunisasi_keterangan"),rsdata.getString("id_observation_imunisasi"),rsdata.getString("riwayat_tranfusi_darah"),rsdata.getString("riwayat_tranfusi_darah_keterangan"),
                        rsdata.getString("riwayat_tranfusi_darah_reaksi"),rsdata.getString("riwayat_tranfusi_darah_reaksi_keterangan"),rsdata.getString("id_observation_riwayat_transfusi"),
                        rsdata.getString("kebiasan_ibu_obat_diminum"),rsdata.getString("kebiasan_ibu_obat_diminum_keterangan"),rsdata.getString("kebiasan_ibu_narkoba"),
                        rsdata.getString("kebiasan_ibu_narkoba_keterangan"),rsdata.getString("kebiasan_ibu_merokok"),rsdata.getString("kebiasan_ibu_merokok_keterangan"),rsdata.getString("kebiasan_ibu_alkohol"),
                        rsdata.getString("kebiasan_ibu_alkohol_keterangan"),rsdata.getString("id_observation_kebiasaan_ibu"),rsdata.getString("kesadaran"),rsdata.getString("keadaan_umum"),rsdata.getString("gcs"),
                        rsdata.getString("id_observation_kesadaran"),rsdata.getString("td"),rsdata.getString("id_observation_td"),rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("hr"),
                        rsdata.getString("id_observation_hr"),rsdata.getString("rr"),rsdata.getString("id_observation_rr"),rsdata.getString("spo2"),rsdata.getString("id_observation_spo2"),rsdata.getString("down_score"),
                        rsdata.getString("id_observation_down_score"),rsdata.getString("bb"),rsdata.getString("id_observation_bb"),rsdata.getString("tb"),rsdata.getString("id_observation_tb"),rsdata.getString("lk"),
                        rsdata.getString("id_observation_lk"),rsdata.getString("ld"),rsdata.getString("id_observation_ld"),rsdata.getString("lp"),rsdata.getString("id_observation_lp"),rsdata.getString("gd_bayi"),
                        rsdata.getString("gd_ibu"),rsdata.getString("gd_ayah"),rsdata.getString("id_observation_golongan_darah"),rsdata.getString("saraf_pusat_gerak_bayi"),rsdata.getString("saraf_pusat_kepala"),
                        rsdata.getString("saraf_pusat_kepala_keterangan"),rsdata.getString("saraf_pusat_ubunubun"),rsdata.getString("saraf_pusat_ubunubun_keterangan"),rsdata.getString("saraf_pusat_wajah"),
                        rsdata.getString("saraf_pusat_wajah_keterangan"),rsdata.getString("saraf_pusat_kejang"),rsdata.getString("saraf_pusat_kejang_keterangan"),rsdata.getString("saraf_pusat_refleks"),
                        rsdata.getString("saraf_pusat_refleks_keterangan"),rsdata.getString("saraf_pusat_tangisbayi"),rsdata.getString("saraf_pusat_tangisbayi_keterangan"),
                        rsdata.getString("id_observation_saraf_pusat"),rsdata.getString("kardiovaskular_denyutnadi"),rsdata.getString("kardiovaskular_sirkulasi"),
                        rsdata.getString("kardiovaskular_sirkulasi_keterangan"),rsdata.getString("kardiovaskular_pulsasi"),rsdata.getString("kardiovaskular_pulsasi_keterangan"),
                        rsdata.getString("id_observation_kardiovaskuler"),rsdata.getString("respirasi_polanafas"),rsdata.getString("respirasi_jenispernapasan"),
                        rsdata.getString("respirasi_jenispernapasan_keterangan"),rsdata.getString("respirasi_retraksi"),rsdata.getString("respirasi_airentry"),rsdata.getString("respirasi_merintih"),
                        rsdata.getString("respirasi_suara_napas"),rsdata.getString("id_observation_respirasi"),rsdata.getString("gastrointestinal_mulut"),rsdata.getString("gastrointestinal_mulut_keterangan"),
                        rsdata.getString("gastrointestinal_lidah"),rsdata.getString("gastrointestinal_lidah_keterangan"),rsdata.getString("gastrointestinal_tenggorakan"),
                        rsdata.getString("gastrointestinal_tenggorakan_keterangan"),rsdata.getString("gastrointestinal_abdomen"),rsdata.getString("gastrointestinal_abdomen_keterangan"),
                        rsdata.getString("gastrointestinal_bab"),rsdata.getString("gastrointestinal_bab_keterangan"),rsdata.getString("gastrointestinal_warnabab"),
                        rsdata.getString("gastrointestinal_warnabab_keterangan"),rsdata.getString("gastrointestinal_bak"),rsdata.getString("gastrointestinal_bak_keterangan"),
                        rsdata.getString("gastrointestinal_bakwarna"),rsdata.getString("gastrointestinal_bakwarna_keterangan"),rsdata.getString("id_observation_gastrointestinal"),
                        rsdata.getString("neurologi_posisi_mata"),rsdata.getString("neurologi_kelopak_mata"),rsdata.getString("neurologi_kelopak_mata_keterangan"),rsdata.getString("neurologi_besar_pupil"),
                        rsdata.getString("neurologi_konjugtiva"),rsdata.getString("neurologi_konjugtiva_keterangan"),rsdata.getString("neurologi_sklera"),rsdata.getString("neurologi_sklera_keterangan"),
                        rsdata.getString("neurologi_pendengaran"),rsdata.getString("neurologi_pendengaran_keterangan"),rsdata.getString("neurologi_penciuman"),rsdata.getString("neurologi_penciuman_keterangan"),
                        rsdata.getString("id_observation_neurologi"),rsdata.getString("integument_warna_kulit"),rsdata.getString("integument_warna_kulit_keterangan"),rsdata.getString("integument_vernic_kaseosa"),
                        rsdata.getString("integument_vernic_kaseosa_keterangan"),rsdata.getString("integument_turgor"),rsdata.getString("integument_lanugo"),rsdata.getString("integument_kulit"),
                        rsdata.getString("integument_risiko_dekubitas"),rsdata.getString("id_observation_integumen"),rsdata.getString("reproduksi"),rsdata.getString("reproduksi_keterangan"),
                        rsdata.getString("id_observation_reproduksi"),rsdata.getString("muskuloskeletal_rekoil_telinga"),rsdata.getString("muskuloskeletal_rekoil_telinga_keterangan"),
                        rsdata.getString("muskuloskeletal_lengan"),rsdata.getString("muskuloskeletal_lengan_keterangan"),rsdata.getString("muskuloskeletal_tungkai"),
                        rsdata.getString("muskuloskeletal_tungkai_keterangan"),rsdata.getString("muskuloskeletal_telapak_kaki"),rsdata.getString("id_observation_muskuloskeletal"),
                        rsdata.getString("kondisi_psikologis"),rsdata.getString("gangguan_jiwa"),rsdata.getString("menerima_kondisi_bayi"),rsdata.getString("respon_emosi"),rsdata.getString("id_observation_psikologis"),
                        rsdata.getString("status_menikah"),rsdata.getString("masalah_pernikahan"),rsdata.getString("masalah_pernikahan_keterangan"),rsdata.getString("id_observation_status_menikah"),
                        rsdata.getString("pekerjaan"),rsdata.getString("id_observation_pekerjaan"),rsdata.getString("agama"),rsdata.getString("nilai_kepercayaan"),rsdata.getString("nilai_kepercayaan_keterangan"),
                        rsdata.getString("suku"),rsdata.getString("id_observation_kepercayaan"),rsdata.getString("pendidikan"),rsdata.getString("id_observation_pendidikan"),rsdata.getString("pembayaran"),
                        rsdata.getString("id_observation_pembayaran"),rsdata.getString("tinggal_bersama"),rsdata.getString("tinggal_bersama_keterangan"),rsdata.getString("hubungan_keluarga"),
                        rsdata.getString("id_observation_tinggal_bersama"),rsdata.getString("bahasa_sehari_hari"),rsdata.getString("kemampuan_bacatulis"),rsdata.getString("butuh_penterjemah"),
                        rsdata.getString("butuh_penterjemah_keterangan"),rsdata.getString("id_observation_bahasa"),rsdata.getString("terdapat_hambatan_belajar"),rsdata.getString("hambatan_belajar"),
                        rsdata.getString("hambatan_belajar_keterangan"),rsdata.getString("hambatan_cara_bicara"),rsdata.getString("hambatan_bahasa_isyarat"),rsdata.getString("id_observation_hambatan_belajar"),
                        rsdata.getString("cara_belajar_disukai"),rsdata.getString("id_observation_cara_belajar"),rsdata.getString("kesediaan_menerima_informasi"),
                        rsdata.getString("kesediaan_menerima_informasi_keterangan"),rsdata.getString("pemahaman_nutrisi"),rsdata.getString("pemahaman_penyakit"),rsdata.getString("pemahaman_pengobatan"),
                        rsdata.getString("pemahaman_perawatan"),rsdata.getString("id_observation_edukasi"),rsdata.getString("masalah_gizi1"),rsdata.getString("nilai_gizi1"),rsdata.getString("masalah_gizi2"),
                        rsdata.getString("nilai_gizi2"),rsdata.getString("masalah_gizi3"),rsdata.getString("nilai_gizi3"),rsdata.getString("totalgizi"),rsdata.getString("keterangan_gizi"),
                        rsdata.getString("id_observation_skrining_gizi"),rsdata.getString("penilaian_humptydumpty_skala1"),rsdata.getString("penilaian_humptydumpty_nilai1"),
                        rsdata.getString("penilaian_humptydumpty_skala2"),rsdata.getString("penilaian_humptydumpty_nilai2"),rsdata.getString("penilaian_humptydumpty_skala3"),
                        rsdata.getString("penilaian_humptydumpty_nilai3"),rsdata.getString("penilaian_humptydumpty_skala4"),rsdata.getString("penilaian_humptydumpty_nilai4"),
                        rsdata.getString("penilaian_humptydumpty_skala5"),rsdata.getString("penilaian_humptydumpty_nilai5"),rsdata.getString("penilaian_humptydumpty_skala6"),
                        rsdata.getString("penilaian_humptydumpty_nilai6"),rsdata.getString("penilaian_humptydumpty_skala7"),rsdata.getString("penilaian_humptydumpty_nilai7"),
                        rsdata.getString("penilaian_humptydumpty_totalnilai"),rsdata.getString("penilaian_humptydumpty_hasil"),rsdata.getString("id_observation_risiko_jatuh"),rsdata.getString("skala_nips1"),
                        rsdata.getString("skala_nips1_nilai"),rsdata.getString("skala_nips2"),rsdata.getString("skala_nips2_nilai"),rsdata.getString("skala_nips3"),rsdata.getString("skala_nips3_nilai"),
                        rsdata.getString("skala_nips4"),rsdata.getString("skala_nips4_nilai"),rsdata.getString("skala_nips5"),rsdata.getString("skala_nips5_nilai"),rsdata.getString("skala_nips_total"),
                        rsdata.getString("skala_nips_keterangan"),rsdata.getString("id_observation_nyeri"),rsdata.getString("informasi_perencanaan_pulang"),rsdata.getString("lama_ratarata"),
                        rsdata.getString("perencanaan_pulang"),rsdata.getString("kondisi_klinis_pulang"),rsdata.getString("perawatan_lanjutan_dirumah"),rsdata.getString("cara_transportasi_pulang"),
                        rsdata.getString("transportasi_digunakan"),rsdata.getString("id_observation_perencanaan_pulang"),rsdata.getString("rencana"),rsdata.getString("id_careplan_rencana"),
                        rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Keperawatan Rawat Inap Neonatus : "+e);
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
                if(baris[11].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asal Pasien : "+baris[9].toString()+"; Cara Masuk : "+baris[10].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[11]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                    }
                }

                //Informasi
                if(baris[14].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diperoleh Dari : "+baris[12].toString()+"; Hubungan Dengan Pasien : "+baris[13].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Keluhan Utama
                if(baris[16].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[15].toString().equals("")?"-":baris[15].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Prenatal
                if(baris[27].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[17].toString()+"; P : "+baris[18].toString()+"; A : "+baris[19].toString()+"; UK : "+baris[20].toString()+"; Riwayat Penyakit Ibu : "+baris[21].toString()+(baris[22].toString().equals("")?"":", "+baris[22].toString())+"; Riwayat Pengobatan Ibu Selama Hamil : "+baris[23].toString()+"; Pernah Dirawat : "+baris[24].toString()+(baris[25].toString().equals("")?"":", "+baris[25].toString())+"; Status Gizi Ibu : "+baris[26].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_prenatal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[27]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Prenatal : "+e);
                    }
                }

                //Riwayat Intranatal
                if(baris[37].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[28].toString()+"; P : "+baris[29].toString()+"; A : "+baris[30].toString()+"; Kondisi Saat Lahir : "+baris[31].toString()+"; Cara Persalinan : "+baris[32].toString()+(baris[33].toString().equals("")?"":", "+baris[33].toString())+"; Letak : "+baris[34].toString()+"; Tali Pusat : "+baris[35].toString()+"; Ketuban : "+baris[36].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_intranatal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[37]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Intranatal : "+e);
                    }
                }

                //APGAR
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[38].toString().equals("")?"-":baris[38].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_apgar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR : "+e);
                    }
                }

                //Berat Badan Lahir
                if(baris[41].toString().equals("")&&!SatuSehatNilai.ribuan(baris[40].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[40].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[41]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Lahir : "+e);
                    }
                }

                //Panjang Badan Lahir
                if(baris[43].toString().equals("")&&!SatuSehatNilai.angka(baris[42].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[42].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[43]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                    }
                }

                //Lingkar Kepala Lahir
                if(baris[45].toString().equals("")&&!SatuSehatNilai.angka(baris[44].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[44].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[45]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala Lahir : "+e);
                    }
                }

                //Lingkar Dada Lahir
                if(baris[47].toString().equals("")&&!SatuSehatNilai.angka(baris[46].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[46].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[47]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada Lahir : "+e);
                    }
                }

                //Lingkar Perut Lahir
                if(baris[49].toString().equals("")&&!SatuSehatNilai.angka(baris[48].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[48].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[49]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut Lahir : "+e);
                    }
                }

                //Faktor Risiko Infeksi
                if(baris[54].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(("Mayor : "+baris[50].toString()+(baris[51].toString().equals("")?"":", "+baris[51].toString())+"; Minor : "+baris[52].toString()+(baris[53].toString().equals("")?"":", "+baris[53].toString())).replace("°"," Derajat")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_risiko_infeksi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[54]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi : "+e);
                    }
                }

                //Kebutuhan Nutrisi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Nutrisi : "+baris[55].toString()+(baris[56].toString().equals("")?"":", "+baris[56].toString())+"; Frekuensi : "+baris[57].toString()+"; Kali : "+baris[58].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_nutrisi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[59]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Nutrisi : "+e);
                    }
                }

                //Eliminasi
                if(baris[64].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BAK : "+baris[60].toString()+(baris[61].toString().equals("")?"":", "+baris[61].toString())+"; BAB : "+baris[62].toString()+(baris[63].toString().equals("")?"":", "+baris[63].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_eliminasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[64]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Eliminasi : "+e);
                    }
                }

                //Alergi Orang Tua
                if(baris[74].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alergi Obat : "+baris[65].toString()+(baris[66].toString().equals("")?"":", "+baris[66].toString())+"; Reaksi : "+baris[67].toString()+"; Alergi Makanan : "+baris[68].toString()+(baris[69].toString().equals("")?"":", "+baris[69].toString())+"; Reaksi : "+baris[70].toString()+"; Alergi Lainnya : "+baris[71].toString()+(baris[72].toString().equals("")?"":", "+baris[72].toString())+"; Reaksi : "+baris[73].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[74]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi Orang Tua : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(baris[77].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Penyakit Keluarga : "+baris[75].toString()+(baris[76].toString().equals("")?"":", "+baris[76].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[77]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Riwayat Imunisasi
                if(baris[80].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Imunisasi : "+baris[78].toString()+(baris[79].toString().equals("")?"":", "+baris[79].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_imunisasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[80]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                    }
                }

                //Riwayat Tranfusi Darah
                if(baris[85].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Tranfusi Darah : "+baris[81].toString()+(baris[82].toString().equals("")?"":", "+baris[82].toString())+"; Reaksi : "+baris[83].toString()+(baris[84].toString().equals("")?"":", "+baris[84].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_riwayat_transfusi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[85]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Tranfusi Darah : "+e);
                    }
                }

                //Kebiasaan Ibu
                if(baris[94].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat-obatan Diminum : "+baris[86].toString()+(baris[87].toString().equals("")?"":", "+baris[87].toString())+"; Obat Tidur/Narkoba : "+baris[88].toString()+(baris[89].toString().equals("")?"":", "+baris[89].toString())+"; Merokok : "+baris[90].toString()+(baris[91].toString().equals("")?"":", "+baris[91].toString())+"; Alkohol : "+baris[92].toString()+(baris[93].toString().equals("")?"":", "+baris[93].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kebiasaan_ibu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[94]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                    }
                }

                //Kesadaran dan Keadaan Umum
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesadaran : "+baris[95].toString()+"; Keadaan Umum : "+baris[96].toString()+"; GCS(E,V,M) : "+baris[97].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kesadaran=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[98]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kesadaran dan Keadaan Umum : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[100].toString().equals("")&&SatuSehatNilai.tensi(baris[99].toString())){
                    arrSplit = baris[99].toString().split("/");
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
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_td=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[100]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Suhu
                if(baris[102].toString().equals("")&&!SatuSehatNilai.angka(baris[101].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[101].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[102]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Nadi
                if(baris[104].toString().equals("")&&!SatuSehatNilai.angka(baris[103].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[103].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[104]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(baris[106].toString().equals("")&&!SatuSehatNilai.angka(baris[105].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[105].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[106]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Saturasi Oksigen
                if(baris[108].toString().equals("")&&!SatuSehatNilai.angka(baris[107].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[107].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[108]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //Down Score
                if(baris[110].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[109].toString().equals("")?"-":baris[109].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_down_score=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[110]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Down Score : "+e);
                    }
                }

                //Berat Badan
                if(baris[112].toString().equals("")&&!SatuSehatNilai.angka(baris[111].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[111].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[112]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[113].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[114]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Lingkar Kepala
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[115].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[116]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Lingkar Dada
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[117].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[118]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada : "+e);
                    }
                }

                //Lingkar Perut
                if(baris[120].toString().equals("")&&!SatuSehatNilai.angka(baris[119].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[119].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[120]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut : "+e);
                    }
                }

                //Golongan Darah
                if(baris[124].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Golongan Darah Bayi : "+baris[121].toString()+"; Ibu : "+baris[122].toString()+"; Ayah : "+baris[123].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_golongan_darah=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[124]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah : "+e);
                    }
                }

                //Sistem Susunan Saraf Pusat
                if(baris[138].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gerak Bayi : "+baris[125].toString()+"; Kepala : "+baris[126].toString()+(baris[127].toString().equals("")?"":", "+baris[127].toString())+"; Ubun-ubun : "+baris[128].toString()+(baris[129].toString().equals("")?"":", "+baris[129].toString())+"; Wajah : "+baris[130].toString()+(baris[131].toString().equals("")?"":", "+baris[131].toString())+"; Kejang : "+baris[132].toString()+(baris[133].toString().equals("")?"":", "+baris[133].toString())+"; Refleks : "+baris[134].toString()+(baris[135].toString().equals("")?"":", "+baris[135].toString())+"; Tangis Bayi : "+baris[136].toString()+(baris[137].toString().equals("")?"":", "+baris[137].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_saraf_pusat=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[138]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Susunan Saraf Pusat : "+e);
                    }
                }

                //Kardiovaskuler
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Denyut Nadi : "+baris[139].toString()+"; Sirkulasi : "+baris[140].toString()+(baris[141].toString().equals("")?"":", "+baris[141].toString())+"; Pulsasi : "+baris[142].toString()+(baris[143].toString().equals("")?"":", "+baris[143].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kardiovaskuler=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[144]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskuler : "+e);
                    }
                }

                //Respirasi
                if(baris[152].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pola Napas : "+baris[145].toString()+"; Jenis Pernapasan : "+baris[146].toString()+(baris[147].toString().equals("")?"":", "+baris[147].toString())+"; Retraksi : "+baris[148].toString()+"; Air Entry : "+baris[149].toString()+"; Merintih : "+baris[150].toString()+"; Suara Napas : "+baris[151].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_respirasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[152]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Gastrointestinal
                if(baris[169].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mulut : "+baris[153].toString()+(baris[154].toString().equals("")?"":", "+baris[154].toString())+"; Lidah : "+baris[155].toString()+(baris[156].toString().equals("")?"":", "+baris[156].toString())+"; Tenggorokan : "+baris[157].toString()+(baris[158].toString().equals("")?"":", "+baris[158].toString())+"; Abdomen : "+baris[159].toString()+(baris[160].toString().equals("")?"":", "+baris[160].toString())+"; BAB : "+baris[161].toString()+(baris[162].toString().equals("")?"":", "+baris[162].toString())+"; Warna BAB : "+baris[163].toString()+(baris[164].toString().equals("")?"":", "+baris[164].toString())+"; BAK : "+baris[165].toString()+(baris[166].toString().equals("")?"":", "+baris[166].toString())+"; Warna BAK : "+baris[167].toString()+(baris[168].toString().equals("")?"":", "+baris[168].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_gastrointestinal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[169]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Gastrointestinal : "+e);
                    }
                }

                //Neurologi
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Posisi Mata : "+baris[170].toString()+"; Kelopak Mata : "+baris[171].toString()+(baris[172].toString().equals("")?"":", "+baris[172].toString())+"; Besar Pupil : "+baris[173].toString()+"; Konjungtiva : "+baris[174].toString()+(baris[175].toString().equals("")?"":", "+baris[175].toString())+"; Sklera : "+baris[176].toString()+(baris[177].toString().equals("")?"":", "+baris[177].toString())+"; Pendengaran : "+baris[178].toString()+(baris[179].toString().equals("")?"":", "+baris[179].toString())+"; Penciuman : "+baris[180].toString()+(baris[181].toString().equals("")?"":", "+baris[181].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_neurologi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[182]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi : "+e);
                    }
                }

                //Integument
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Warna Kulit : "+baris[183].toString()+(baris[184].toString().equals("")?"":", "+baris[184].toString())+"; Vernic Kaseosa : "+baris[185].toString()+(baris[186].toString().equals("")?"":", "+baris[186].toString())+"; Turgor : "+baris[187].toString()+"; Lanugo : "+baris[188].toString()+"; Kulit : "+baris[189].toString()+"; Kriteria Risiko Dekubitus : "+baris[190].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_integumen=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[191]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Integument : "+e);
                    }
                }

                //Reproduksi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Reproduksi : "+baris[192].toString()+(baris[193].toString().equals("")?"":", "+baris[193].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_reproduksi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[194]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Reproduksi : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(baris[202].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Rekoil Telinga : "+baris[195].toString()+(baris[196].toString().equals("")?"":", "+baris[196].toString())+"; Lengan : "+baris[197].toString()+(baris[198].toString().equals("")?"":", "+baris[198].toString())+"; Tungkai : "+baris[199].toString()+(baris[200].toString().equals("")?"":", "+baris[200].toString())+"; Garis Telapak Kaki : "+baris[201].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_muskuloskeletal=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[202]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Kondisi Psikologis Orang Tua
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi Psikologis : "+baris[203].toString()+"; Gangguan Jiwa : "+baris[204].toString()+"; Menerima Kondisi Bayi : "+baris[205].toString()+"; Respon Emosi : "+baris[206].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[207]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                    }
                }

                //Status Pernikahan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Status Menikah : "+baris[208].toString()+"; Masalah Pernikahan : "+baris[209].toString()+(baris[210].toString().equals("")?"":", "+baris[210].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_status_menikah=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[211]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Pernikahan : "+e);
                    }
                }

                //Pekerjaan Orang Tua
                if(baris[213].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[212].toString().equals("")?"-":baris[212].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pekerjaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[213]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pekerjaan Orang Tua : "+e);
                    }
                }

                //Agama dan Nilai Kepercayaan
                if(baris[218].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Agama : "+baris[214].toString()+"; Nilai Kepercayaan : "+baris[215].toString()+(baris[216].toString().equals("")?"":", "+baris[216].toString())+"; Suku : "+baris[217].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_kepercayaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[218]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Agama dan Nilai Kepercayaan : "+e);
                    }
                }

                //Pendidikan Orang Tua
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[219].toString().equals("")?"-":baris[219].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pendidikan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[220]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                    }
                }

                //Pembayaran
                if(baris[222].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[221].toString().equals("")?"-":baris[221].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_pembayaran=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[222]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pembayaran : "+e);
                    }
                }

                //Tinggal Bersama dan Hubungan Keluarga
                if(baris[226].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tinggal Bersama : "+baris[223].toString()+(baris[224].toString().equals("")?"":", "+baris[224].toString())+"; Hubungan Keluarga : "+baris[225].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_tinggal_bersama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[226]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggal Bersama dan Hubungan Keluarga : "+e);
                    }
                }

                //Bahasa dan Penterjemah
                if(baris[231].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bahasa Sehari-hari : "+baris[227].toString()+"; Kemampuan Baca Tulis : "+baris[228].toString()+"; Butuh Penterjemah : "+baris[229].toString()+(baris[230].toString().equals("")?"":", "+baris[230].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_bahasa=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[231]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Bahasa dan Penterjemah : "+e);
                    }
                }

                //Hambatan Belajar
                if(baris[237].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Terdapat Hambatan Belajar : "+baris[232].toString()+"; Hambatan : "+baris[233].toString()+(baris[234].toString().equals("")?"":", "+baris[234].toString())+"; Hambatan Cara Bicara : "+baris[235].toString()+"; Hambatan Bahasa Isyarat : "+baris[236].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_hambatan_belajar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[237]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan Belajar : "+e);
                    }
                }

                //Cara Belajar Disukai
                if(baris[239].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[238].toString().equals("")?"-":baris[238].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_cara_belajar=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[239]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Belajar Disukai : "+e);
                    }
                }

                //Edukasi
                if(baris[246].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesediaan Menerima Informasi : "+baris[240].toString()+(baris[241].toString().equals("")?"":", "+baris[241].toString())+"; Pemahaman Nutrisi : "+baris[242].toString()+"; Pemahaman Penyakit : "+baris[243].toString()+"; Pemahaman Pengobatan : "+baris[244].toString()+"; Pemahaman Perawatan : "+baris[245].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[246]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Skrining Gizi
                if(baris[255].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Masalah Minum (ASI/PASI) : "+baris[247].toString()+"; Nilai Masalah Minum (ASI/PASI) : "+baris[248].toString()+"; Penurunan Berat Badan > 10% Dari BBL : "+baris[249].toString()+"; Nilai Penurunan Berat Badan > 10% Dari BBL : "+baris[250].toString()+"; Penyakit/Kelainan Yang Menyertai : "+baris[251].toString()+"; Nilai Penyakit/Kelainan Yang Menyertai : "+baris[252].toString()+"; Total Skor : "+baris[253].toString()+"; Keterangan : "+baris[254].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[255]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Risiko Jatuh Humpty Dumpty
                if(baris[272].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Umur : "+baris[256].toString()+"; Nilai Umur : "+baris[257].toString()+"; Jenis Kelamin : "+baris[258].toString()+"; Nilai Jenis Kelamin : "+baris[259].toString()+"; Diagnosa : "+baris[260].toString()+"; Nilai Diagnosa : "+baris[261].toString()+"; Gangguan Kognitif : "+baris[262].toString()+"; Nilai Gangguan Kognitif : "+baris[263].toString()+"; Faktor Lingkungan : "+baris[264].toString()+"; Nilai Faktor Lingkungan : "+baris[265].toString()+"; Efek Obat Penenang/Operasi/Anastesi : "+baris[266].toString()+"; Nilai Efek Obat Penenang/Operasi/Anastesi : "+baris[267].toString()+"; Penggunaan Obat : "+baris[268].toString()+"; Nilai Penggunaan Obat : "+baris[269].toString()+"; Total Poin : "+baris[270].toString()+"; Keterangan : "+baris[271].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_risiko_jatuh=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[272]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                    }
                }

                //Tingkat Nyeri Skala NIPS
                if(baris[285].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Ekspresi Wajah : "+baris[273].toString()+"; Nilai Ekspresi Wajah : "+baris[274].toString()+"; Tangisan : "+baris[275].toString()+"; Nilai Tangisan : "+baris[276].toString()+"; Pola Napas : "+baris[277].toString()+"; Nilai Pola Napas : "+baris[278].toString()+"; Tungkai : "+baris[279].toString()+"; Nilai Tungkai : "+baris[280].toString()+"; Tingkat Kesadaran : "+baris[281].toString()+"; Nilai Tingkat Kesadaran : "+baris[282].toString()+"; Total Skor NIPS : "+baris[283].toString()+"; Keterangan : "+baris[284].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[285]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tingkat Nyeri Skala NIPS : "+e);
                    }
                }

                //Perencanaan Pulang
                if(baris[293].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diberikan Informasi Perencanaan Pulang : "+baris[286].toString()+"; Lama Rawat Rata-rata : "+baris[287].toString()+"; Perencanaan Pulang : "+baris[288].toString()+"; Kondisi Klinis Saat Pulang : "+baris[289].toString()+"; Perawatan Lanjutan Di Rumah : "+baris[290].toString()+"; Cara Transportasi Pulang : "+baris[291].toString()+"; Transportasi Digunakan : "+baris[292].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_observation_perencanaan_pulang=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[293]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Perencanaan Pulang : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if((baris[295].toString().equals("")||baris[295].toString().equals("-"))&&(!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[294].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            if(simpanID("penilaian_awal_keperawatan_ranap_neonatus","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[295]=response.asText();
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
                                    simpanID("penilaian_awal_keperawatan_ranap_neonatus_masalah","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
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
                            "select penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana,master_rencana_keperawatan_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_ranap_neonatus_rencana.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_ranap_neonatus_rencana inner join master_rencana_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana=master_rencana_keperawatan_neonatus.kode_rencana "+
                            "where master_rencana_keperawatan_neonatus.kode_masalah=? and penilaian_awal_keperawatan_ranap_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana"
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
                                            simpanID("penilaian_awal_keperawatan_ranap_neonatus_rencana","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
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

                //Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus
                if(!baris[11].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[27].toString().equals("")&&!baris[37].toString().equals("")&&!baris[39].toString().equals("")&&!baris[54].toString().equals("")&&!baris[59].toString().equals("")&&!baris[64].toString().equals("")&&!baris[74].toString().equals("")&&!baris[77].toString().equals("")&&!baris[80].toString().equals("")&&!baris[85].toString().equals("")&&!baris[94].toString().equals("")&&!baris[98].toString().equals("")&&!baris[110].toString().equals("")&&!baris[124].toString().equals("")&&!baris[138].toString().equals("")&&!baris[144].toString().equals("")&&!baris[152].toString().equals("")&&!baris[169].toString().equals("")&&!baris[182].toString().equals("")&&!baris[191].toString().equals("")&&!baris[194].toString().equals("")&&!baris[202].toString().equals("")&&!baris[207].toString().equals("")&&!baris[211].toString().equals("")&&!baris[213].toString().equals("")&&!baris[218].toString().equals("")&&!baris[220].toString().equals("")&&!baris[222].toString().equals("")&&!baris[226].toString().equals("")&&!baris[231].toString().equals("")&&!baris[237].toString().equals("")&&!baris[239].toString().equals("")&&!baris[246].toString().equals("")&&!baris[255].toString().equals("")&&!baris[272].toString().equals("")&&!baris[285].toString().equals("")&&!baris[293].toString().equals("")&&(!(!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))||(!baris[295].toString().equals("")&&!baris[295].toString().equals("-")))&&baris[296].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[41].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[41].toString()).append("\"},");
                        }
                        if(!baris[43].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[43].toString()).append("\"},");
                        }
                        if(!baris[45].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[45].toString()).append("\"},");
                        }
                        if(!baris[47].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[47].toString()).append("\"},");
                        }
                        if(!baris[49].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[49].toString()).append("\"},");
                        }
                        if(!baris[100].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[100].toString()).append("\"},");
                        }
                        if(!baris[102].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[102].toString()).append("\"},");
                        }
                        if(!baris[104].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[104].toString()).append("\"},");
                        }
                        if(!baris[106].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[106].toString()).append("\"},");
                        }
                        if(!baris[108].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[108].toString()).append("\"},");
                        }
                        if(!baris[112].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[112].toString()).append("\"},");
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
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))&&!baris[295].toString().equals("")&&!baris[295].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[295].toString()).append("\"},");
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[27].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[37].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[64].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[74].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[77].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[80].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[85].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[94].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[98].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[110].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[124].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[138].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[144].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[152].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[169].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[182].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[191].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[202].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Ekonomi, Budaya & Spiritual Orang Tua\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[207].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[211].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[213].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[218].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[220].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[222].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[226].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Komunikasi & Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[231].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[237].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[239].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[246].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[255].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[272].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pengkajian Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[285].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Perencanaan Pulang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[293].toString()+"\"}" +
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
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[296]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder rencanabuilder = new StringBuilder();

                //Asal Pasien dan Cara Masuk
                if(!baris[11].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[11].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Asal Pasien : "+baris[9].toString()+"; Cara Masuk : "+baris[10].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[11].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Asal Pasien dan Cara Masuk : "+e);
                    }
                }

                //Informasi
                if(!baris[14].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[14].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diperoleh Dari : "+baris[12].toString()+"; Hubungan Dengan Pasien : "+baris[13].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Keluhan Utama
                if(!baris[16].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[16].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[15].toString().equals("")?"-":baris[15].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Prenatal
                if(!baris[27].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[27].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[17].toString()+"; P : "+baris[18].toString()+"; A : "+baris[19].toString()+"; UK : "+baris[20].toString()+"; Riwayat Penyakit Ibu : "+baris[21].toString()+(baris[22].toString().equals("")?"":", "+baris[22].toString())+"; Riwayat Pengobatan Ibu Selama Hamil : "+baris[23].toString()+"; Pernah Dirawat : "+baris[24].toString()+(baris[25].toString().equals("")?"":", "+baris[25].toString())+"; Status Gizi Ibu : "+baris[26].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[27].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Prenatal : "+e);
                    }
                }

                //Riwayat Intranatal
                if(!baris[37].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[37].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("G : "+baris[28].toString()+"; P : "+baris[29].toString()+"; A : "+baris[30].toString()+"; Kondisi Saat Lahir : "+baris[31].toString()+"; Cara Persalinan : "+baris[32].toString()+(baris[33].toString().equals("")?"":", "+baris[33].toString())+"; Letak : "+baris[34].toString()+"; Tali Pusat : "+baris[35].toString()+"; Ketuban : "+baris[36].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[37].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Intranatal : "+e);
                    }
                }

                //APGAR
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[38].toString().equals("")?"-":baris[38].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi APGAR : "+e);
                    }
                }

                //Berat Badan Lahir
                if(!baris[41].toString().equals("")&&!SatuSehatNilai.ribuan(baris[40].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[41].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[40].toString()) + "," +
                                        "\"unit\": \"g\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"g\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[41].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan Lahir : "+e);
                    }
                }

                //Panjang Badan Lahir
                if(!baris[43].toString().equals("")&&!SatuSehatNilai.angka(baris[42].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[42].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[43].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Panjang Badan Lahir : "+e);
                    }
                }

                //Lingkar Kepala Lahir
                if(!baris[45].toString().equals("")&&!SatuSehatNilai.angka(baris[44].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[44].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[45].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala Lahir : "+e);
                    }
                }

                //Lingkar Dada Lahir
                if(!baris[47].toString().equals("")&&!SatuSehatNilai.angka(baris[46].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[47].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[46].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[47].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada Lahir : "+e);
                    }
                }

                //Lingkar Perut Lahir
                if(!baris[49].toString().equals("")&&!SatuSehatNilai.angka(baris[48].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[48].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[49].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut Lahir : "+e);
                    }
                }

                //Faktor Risiko Infeksi
                if(!baris[54].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[54].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(("Mayor : "+baris[50].toString()+(baris[51].toString().equals("")?"":", "+baris[51].toString())+"; Minor : "+baris[52].toString()+(baris[53].toString().equals("")?"":", "+baris[53].toString())).replace("°"," Derajat")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[54].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Faktor Risiko Infeksi : "+e);
                    }
                }

                //Kebutuhan Nutrisi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Nutrisi : "+baris[55].toString()+(baris[56].toString().equals("")?"":", "+baris[56].toString())+"; Frekuensi : "+baris[57].toString()+"; Kali : "+baris[58].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[59].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Nutrisi : "+e);
                    }
                }

                //Eliminasi
                if(!baris[64].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[64].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("BAK : "+baris[60].toString()+(baris[61].toString().equals("")?"":", "+baris[61].toString())+"; BAB : "+baris[62].toString()+(baris[63].toString().equals("")?"":", "+baris[63].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[64].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Eliminasi : "+e);
                    }
                }

                //Alergi Orang Tua
                if(!baris[74].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[74].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alergi Obat : "+baris[65].toString()+(baris[66].toString().equals("")?"":", "+baris[66].toString())+"; Reaksi : "+baris[67].toString()+"; Alergi Makanan : "+baris[68].toString()+(baris[69].toString().equals("")?"":", "+baris[69].toString())+"; Reaksi : "+baris[70].toString()+"; Alergi Lainnya : "+baris[71].toString()+(baris[72].toString().equals("")?"":", "+baris[72].toString())+"; Reaksi : "+baris[73].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[74].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi Orang Tua : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(!baris[77].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[77].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Penyakit Keluarga : "+baris[75].toString()+(baris[76].toString().equals("")?"":", "+baris[76].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[77].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Riwayat Imunisasi
                if(!baris[80].toString().equals("")){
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Imunisasi : "+baris[78].toString()+(baris[79].toString().equals("")?"":", "+baris[79].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[80].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Imunisasi : "+e);
                    }
                }

                //Riwayat Tranfusi Darah
                if(!baris[85].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[85].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Riwayat Tranfusi Darah : "+baris[81].toString()+(baris[82].toString().equals("")?"":", "+baris[82].toString())+"; Reaksi : "+baris[83].toString()+(baris[84].toString().equals("")?"":", "+baris[84].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[85].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Tranfusi Darah : "+e);
                    }
                }

                //Kebiasaan Ibu
                if(!baris[94].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Obat-obatan Diminum : "+baris[86].toString()+(baris[87].toString().equals("")?"":", "+baris[87].toString())+"; Obat Tidur/Narkoba : "+baris[88].toString()+(baris[89].toString().equals("")?"":", "+baris[89].toString())+"; Merokok : "+baris[90].toString()+(baris[91].toString().equals("")?"":", "+baris[91].toString())+"; Alkohol : "+baris[92].toString()+(baris[93].toString().equals("")?"":", "+baris[93].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[94].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebiasaan Ibu : "+e);
                    }
                }

                //Kesadaran dan Keadaan Umum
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesadaran : "+baris[95].toString()+"; Keadaan Umum : "+baris[96].toString()+"; GCS(E,V,M) : "+baris[97].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[98].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kesadaran dan Keadaan Umum : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[100].toString().equals("")&&SatuSehatNilai.tensi(baris[99].toString())){
                    arrSplit = baris[99].toString().split("/");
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
                                    "\"id\": \""+baris[100].toString()+"\"," +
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
                        json=kirimUbah("Observation",baris[100].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Suhu
                if(!baris[102].toString().equals("")&&!SatuSehatNilai.angka(baris[101].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[102].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[101].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[102].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Nadi
                if(!baris[104].toString().equals("")&&!SatuSehatNilai.angka(baris[103].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[104].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[103].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[104].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(!baris[106].toString().equals("")&&!SatuSehatNilai.angka(baris[105].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[106].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[105].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[106].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Saturasi Oksigen
                if(!baris[108].toString().equals("")&&!SatuSehatNilai.angka(baris[107].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[108].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[107].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[108].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //Down Score
                if(!baris[110].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[110].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[109].toString().equals("")?"-":baris[109].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[110].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Down Score : "+e);
                    }
                }

                //Berat Badan
                if(!baris[112].toString().equals("")&&!SatuSehatNilai.angka(baris[111].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[111].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[112].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[113].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[114].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Lingkar Kepala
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[115].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[116].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Kepala : "+e);
                    }
                }

                //Lingkar Dada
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[117].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[118].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Dada : "+e);
                    }
                }

                //Lingkar Perut
                if(!baris[120].toString().equals("")&&!SatuSehatNilai.angka(baris[119].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[119].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[120].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lingkar Perut : "+e);
                    }
                }

                //Golongan Darah
                if(!baris[124].toString().equals("")){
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Golongan Darah Bayi : "+baris[121].toString()+"; Ibu : "+baris[122].toString()+"; Ayah : "+baris[123].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[124].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Golongan Darah : "+e);
                    }
                }

                //Sistem Susunan Saraf Pusat
                if(!baris[138].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[138].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gerak Bayi : "+baris[125].toString()+"; Kepala : "+baris[126].toString()+(baris[127].toString().equals("")?"":", "+baris[127].toString())+"; Ubun-ubun : "+baris[128].toString()+(baris[129].toString().equals("")?"":", "+baris[129].toString())+"; Wajah : "+baris[130].toString()+(baris[131].toString().equals("")?"":", "+baris[131].toString())+"; Kejang : "+baris[132].toString()+(baris[133].toString().equals("")?"":", "+baris[133].toString())+"; Refleks : "+baris[134].toString()+(baris[135].toString().equals("")?"":", "+baris[135].toString())+"; Tangis Bayi : "+baris[136].toString()+(baris[137].toString().equals("")?"":", "+baris[137].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[138].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Susunan Saraf Pusat : "+e);
                    }
                }

                //Kardiovaskuler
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Denyut Nadi : "+baris[139].toString()+"; Sirkulasi : "+baris[140].toString()+(baris[141].toString().equals("")?"":", "+baris[141].toString())+"; Pulsasi : "+baris[142].toString()+(baris[143].toString().equals("")?"":", "+baris[143].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[144].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskuler : "+e);
                    }
                }

                //Respirasi
                if(!baris[152].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[152].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Pola Napas : "+baris[145].toString()+"; Jenis Pernapasan : "+baris[146].toString()+(baris[147].toString().equals("")?"":", "+baris[147].toString())+"; Retraksi : "+baris[148].toString()+"; Air Entry : "+baris[149].toString()+"; Merintih : "+baris[150].toString()+"; Suara Napas : "+baris[151].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[152].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Gastrointestinal
                if(!baris[169].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[169].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mulut : "+baris[153].toString()+(baris[154].toString().equals("")?"":", "+baris[154].toString())+"; Lidah : "+baris[155].toString()+(baris[156].toString().equals("")?"":", "+baris[156].toString())+"; Tenggorokan : "+baris[157].toString()+(baris[158].toString().equals("")?"":", "+baris[158].toString())+"; Abdomen : "+baris[159].toString()+(baris[160].toString().equals("")?"":", "+baris[160].toString())+"; BAB : "+baris[161].toString()+(baris[162].toString().equals("")?"":", "+baris[162].toString())+"; Warna BAB : "+baris[163].toString()+(baris[164].toString().equals("")?"":", "+baris[164].toString())+"; BAK : "+baris[165].toString()+(baris[166].toString().equals("")?"":", "+baris[166].toString())+"; Warna BAK : "+baris[167].toString()+(baris[168].toString().equals("")?"":", "+baris[168].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[169].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Gastrointestinal : "+e);
                    }
                }

                //Neurologi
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Posisi Mata : "+baris[170].toString()+"; Kelopak Mata : "+baris[171].toString()+(baris[172].toString().equals("")?"":", "+baris[172].toString())+"; Besar Pupil : "+baris[173].toString()+"; Konjungtiva : "+baris[174].toString()+(baris[175].toString().equals("")?"":", "+baris[175].toString())+"; Sklera : "+baris[176].toString()+(baris[177].toString().equals("")?"":", "+baris[177].toString())+"; Pendengaran : "+baris[178].toString()+(baris[179].toString().equals("")?"":", "+baris[179].toString())+"; Penciuman : "+baris[180].toString()+(baris[181].toString().equals("")?"":", "+baris[181].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[182].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi : "+e);
                    }
                }

                //Integument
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Warna Kulit : "+baris[183].toString()+(baris[184].toString().equals("")?"":", "+baris[184].toString())+"; Vernic Kaseosa : "+baris[185].toString()+(baris[186].toString().equals("")?"":", "+baris[186].toString())+"; Turgor : "+baris[187].toString()+"; Lanugo : "+baris[188].toString()+"; Kulit : "+baris[189].toString()+"; Kriteria Risiko Dekubitus : "+baris[190].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[191].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Integument : "+e);
                    }
                }

                //Reproduksi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Reproduksi : "+baris[192].toString()+(baris[193].toString().equals("")?"":", "+baris[193].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[194].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Reproduksi : "+e);
                    }
                }

                //Sistem Muskuloskeletal
                if(!baris[202].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[202].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Rekoil Telinga : "+baris[195].toString()+(baris[196].toString().equals("")?"":", "+baris[196].toString())+"; Lengan : "+baris[197].toString()+(baris[198].toString().equals("")?"":", "+baris[198].toString())+"; Tungkai : "+baris[199].toString()+(baris[200].toString().equals("")?"":", "+baris[200].toString())+"; Garis Telapak Kaki : "+baris[201].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[202].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sistem Muskuloskeletal : "+e);
                    }
                }

                //Kondisi Psikologis Orang Tua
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kondisi Psikologis : "+baris[203].toString()+"; Gangguan Jiwa : "+baris[204].toString()+"; Menerima Kondisi Bayi : "+baris[205].toString()+"; Respon Emosi : "+baris[206].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[207].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis Orang Tua : "+e);
                    }
                }

                //Status Pernikahan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Status Menikah : "+baris[208].toString()+"; Masalah Pernikahan : "+baris[209].toString()+(baris[210].toString().equals("")?"":", "+baris[210].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[211].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Pernikahan : "+e);
                    }
                }

                //Pekerjaan Orang Tua
                if(!baris[213].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[213].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[212].toString().equals("")?"-":baris[212].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[213].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pekerjaan Orang Tua : "+e);
                    }
                }

                //Agama dan Nilai Kepercayaan
                if(!baris[218].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[218].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Agama : "+baris[214].toString()+"; Nilai Kepercayaan : "+baris[215].toString()+(baris[216].toString().equals("")?"":", "+baris[216].toString())+"; Suku : "+baris[217].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[218].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Agama dan Nilai Kepercayaan : "+e);
                    }
                }

                //Pendidikan Orang Tua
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[219].toString().equals("")?"-":baris[219].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[220].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pendidikan Orang Tua : "+e);
                    }
                }

                //Pembayaran
                if(!baris[222].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[222].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[221].toString().equals("")?"-":baris[221].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[222].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pembayaran : "+e);
                    }
                }

                //Tinggal Bersama dan Hubungan Keluarga
                if(!baris[226].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[226].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tinggal Bersama : "+baris[223].toString()+(baris[224].toString().equals("")?"":", "+baris[224].toString())+"; Hubungan Keluarga : "+baris[225].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[226].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggal Bersama dan Hubungan Keluarga : "+e);
                    }
                }

                //Bahasa dan Penterjemah
                if(!baris[231].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[231].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Bahasa Sehari-hari : "+baris[227].toString()+"; Kemampuan Baca Tulis : "+baris[228].toString()+"; Butuh Penterjemah : "+baris[229].toString()+(baris[230].toString().equals("")?"":", "+baris[230].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[231].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Bahasa dan Penterjemah : "+e);
                    }
                }

                //Hambatan Belajar
                if(!baris[237].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[237].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Terdapat Hambatan Belajar : "+baris[232].toString()+"; Hambatan : "+baris[233].toString()+(baris[234].toString().equals("")?"":", "+baris[234].toString())+"; Hambatan Cara Bicara : "+baris[235].toString()+"; Hambatan Bahasa Isyarat : "+baris[236].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[237].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hambatan Belajar : "+e);
                    }
                }

                //Cara Belajar Disukai
                if(!baris[239].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[239].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[238].toString().equals("")?"-":baris[238].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[239].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Belajar Disukai : "+e);
                    }
                }

                //Edukasi
                if(!baris[246].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[246].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kesediaan Menerima Informasi : "+baris[240].toString()+(baris[241].toString().equals("")?"":", "+baris[241].toString())+"; Pemahaman Nutrisi : "+baris[242].toString()+"; Pemahaman Penyakit : "+baris[243].toString()+"; Pemahaman Pengobatan : "+baris[244].toString()+"; Pemahaman Perawatan : "+baris[245].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[246].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Skrining Gizi
                if(!baris[255].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[255].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Masalah Minum (ASI/PASI) : "+baris[247].toString()+"; Nilai Masalah Minum (ASI/PASI) : "+baris[248].toString()+"; Penurunan Berat Badan > 10% Dari BBL : "+baris[249].toString()+"; Nilai Penurunan Berat Badan > 10% Dari BBL : "+baris[250].toString()+"; Penyakit/Kelainan Yang Menyertai : "+baris[251].toString()+"; Nilai Penyakit/Kelainan Yang Menyertai : "+baris[252].toString()+"; Total Skor : "+baris[253].toString()+"; Keterangan : "+baris[254].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[255].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Risiko Jatuh Humpty Dumpty
                if(!baris[272].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[272].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Umur : "+baris[256].toString()+"; Nilai Umur : "+baris[257].toString()+"; Jenis Kelamin : "+baris[258].toString()+"; Nilai Jenis Kelamin : "+baris[259].toString()+"; Diagnosa : "+baris[260].toString()+"; Nilai Diagnosa : "+baris[261].toString()+"; Gangguan Kognitif : "+baris[262].toString()+"; Nilai Gangguan Kognitif : "+baris[263].toString()+"; Faktor Lingkungan : "+baris[264].toString()+"; Nilai Faktor Lingkungan : "+baris[265].toString()+"; Efek Obat Penenang/Operasi/Anastesi : "+baris[266].toString()+"; Nilai Efek Obat Penenang/Operasi/Anastesi : "+baris[267].toString()+"; Penggunaan Obat : "+baris[268].toString()+"; Nilai Penggunaan Obat : "+baris[269].toString()+"; Total Poin : "+baris[270].toString()+"; Keterangan : "+baris[271].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[272].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Risiko Jatuh Humpty Dumpty : "+e);
                    }
                }

                //Tingkat Nyeri Skala NIPS
                if(!baris[285].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[285].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Ekspresi Wajah : "+baris[273].toString()+"; Nilai Ekspresi Wajah : "+baris[274].toString()+"; Tangisan : "+baris[275].toString()+"; Nilai Tangisan : "+baris[276].toString()+"; Pola Napas : "+baris[277].toString()+"; Nilai Pola Napas : "+baris[278].toString()+"; Tungkai : "+baris[279].toString()+"; Nilai Tungkai : "+baris[280].toString()+"; Tingkat Kesadaran : "+baris[281].toString()+"; Nilai Tingkat Kesadaran : "+baris[282].toString()+"; Total Skor NIPS : "+baris[283].toString()+"; Keterangan : "+baris[284].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[285].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tingkat Nyeri Skala NIPS : "+e);
                    }
                }

                //Perencanaan Pulang
                if(!baris[293].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[293].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diberikan Informasi Perencanaan Pulang : "+baris[286].toString()+"; Lama Rawat Rata-rata : "+baris[287].toString()+"; Perencanaan Pulang : "+baris[288].toString()+"; Kondisi Klinis Saat Pulang : "+baris[289].toString()+"; Perawatan Lanjutan Di Rumah : "+baris[290].toString()+"; Cara Transportasi Pulang : "+baris[291].toString()+"; Transportasi Digunakan : "+baris[292].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[293].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Perencanaan Pulang : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if(!baris[295].toString().equals("")&&!baris[295].toString().equals("-")&&(!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[295].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[294].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                        json=kirimUbah("CarePlan",baris[295].toString());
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
                            "select penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana,master_rencana_keperawatan_neonatus.rencana_keperawatan,penilaian_awal_keperawatan_ranap_neonatus_rencana.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_ranap_neonatus_rencana inner join master_rencana_keperawatan_neonatus on penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana=master_rencana_keperawatan_neonatus.kode_rencana "+
                            "where master_rencana_keperawatan_neonatus.kode_masalah=? and penilaian_awal_keperawatan_ranap_neonatus_rencana.no_rawat=? order by penilaian_awal_keperawatan_ranap_neonatus_rencana.kode_rencana"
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

                //Composition Pengkajian Awal Keperawatan Rawat Inap Neonatus
                if(!baris[11].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[27].toString().equals("")&&!baris[37].toString().equals("")&&!baris[39].toString().equals("")&&!baris[54].toString().equals("")&&!baris[59].toString().equals("")&&!baris[64].toString().equals("")&&!baris[74].toString().equals("")&&!baris[77].toString().equals("")&&!baris[80].toString().equals("")&&!baris[85].toString().equals("")&&!baris[94].toString().equals("")&&!baris[98].toString().equals("")&&!baris[110].toString().equals("")&&!baris[124].toString().equals("")&&!baris[138].toString().equals("")&&!baris[144].toString().equals("")&&!baris[152].toString().equals("")&&!baris[169].toString().equals("")&&!baris[182].toString().equals("")&&!baris[191].toString().equals("")&&!baris[194].toString().equals("")&&!baris[202].toString().equals("")&&!baris[207].toString().equals("")&&!baris[211].toString().equals("")&&!baris[213].toString().equals("")&&!baris[218].toString().equals("")&&!baris[220].toString().equals("")&&!baris[222].toString().equals("")&&!baris[226].toString().equals("")&&!baris[231].toString().equals("")&&!baris[237].toString().equals("")&&!baris[239].toString().equals("")&&!baris[246].toString().equals("")&&!baris[255].toString().equals("")&&!baris[272].toString().equals("")&&!baris[285].toString().equals("")&&!baris[293].toString().equals("")&&(!(!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))||(!baris[295].toString().equals("")&&!baris[295].toString().equals("-")))&&!baris[296].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[41].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[41].toString()).append("\"},");
                        }
                        if(!baris[43].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[43].toString()).append("\"},");
                        }
                        if(!baris[45].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[45].toString()).append("\"},");
                        }
                        if(!baris[47].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[47].toString()).append("\"},");
                        }
                        if(!baris[49].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[49].toString()).append("\"},");
                        }
                        if(!baris[100].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[100].toString()).append("\"},");
                        }
                        if(!baris[102].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[102].toString()).append("\"},");
                        }
                        if(!baris[104].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[104].toString()).append("\"},");
                        }
                        if(!baris[106].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[106].toString()).append("\"},");
                        }
                        if(!baris[108].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[108].toString()).append("\"},");
                        }
                        if(!baris[112].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[112].toString()).append("\"},");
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
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[294].toString().equals("")&&!baris[294].toString().equals("-"))&&!baris[295].toString().equals("")&&!baris[295].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[295].toString()).append("\"},");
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
                                    "\"id\": \""+baris[296].toString()+"\"," +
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
                                    "\"title\": \"Pengkajian Awal Keperawatan Rawat Inap Neonatus\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[27].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[37].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[64].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[74].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[77].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[80].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[85].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[94].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[98].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[110].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[124].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[138].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[144].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[152].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[169].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[182].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[191].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[194].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[202].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial, Ekonomi, Budaya & Spiritual Orang Tua\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[207].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[211].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[213].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[218].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[220].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[222].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[226].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Komunikasi & Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[231].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[237].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[239].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[246].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[255].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[272].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pengkajian Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[285].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Perencanaan Pulang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[293].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                                "}";
                        json=kirimUbah("Composition",baris[296].toString());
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
