package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanInvasifNonBedah extends Composition {
    public CompositionAwalKeperawatanInvasifNonBedah() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Informasi","ID Observation Informasi","Diagnosis Medis","ID Condition Diagnosis Medis","Tujuan Angiografi","Tujuan Phlebectomy",
                "Tujuan DSE TEE Endoskopi","Tujuan PTCA Cath Standby PCI","Tujuan Endovenous Laser","Tujuan Lainnya","ID Observation Tujuan","Keluhan Utama","ID Observation Keluhan","Riwayat Hipertensi","Riwayat Asma","Riwayat Diabetes Melitus",
                "Riwayat Penyakit Jantung Bawaan","Riwayat Penyakit Ginjal","Riwayat Kanker","Riwayat Operasi","Riwayat Tuberkulosis","ID Observation Riwayat","Double Antiplatelet","Lama Double Antiplatelet","Beta Bloker","Lama Beta Bloker","Pengobatan BAB",
                "Lama Pengobatan BAB","ID Observation Obat","Alergi","ID Observation Alergi","Status Fungsional","ID Observation Status Fungsional","Status Psikologis","Keterangan Status Psikologis","ID Observation Psikologis","TD","ID Observation TD","Nadi",
                "ID Observation Nadi","Saturasi","ID Observation SpO2","RR","ID Observation RR","Suhu","ID Observation Suhu","BB","ID Observation BB","TB","ID Observation TB","Warna Sputum","Konsistensi Sputum","Jumlah Sputum","Pernafasan Lainnya","ID Observation Respirasi",
                "Muntah Darah","BAB","ID Observation Gastro","Urin 24 Jam","ID Observation Urin","Allen Radialis Kanan","Allen Radialis Kiri","Dorsalis Pedis Kanan","Dorsalis Pedis Kiri","ID Observation Pulsasi","Nyeri","Lokasi Nyeri","Pencetus Nyeri","Skala Nyeri",
                "Kualitas Nyeri","Lama Nyeri","Penjalaran Nyeri","Penjalaran Nyeri Ke","ID Observation Nyeri","Edukasi Obat","Edukasi Diet Nutrisi","Edukasi Diagnosa Manajemen","Edukasi Perawatan Luka","Edukasi Rehabilitasi","Edukasi Manajemen Nyeri",
                "Edukasi Diagnostik Non Invasif","Edukasi Intervensi Non Bedah","Edukasi Lainnya","ID Observation Edukasi","Lab Hb","Lab Ht","Lab Leukosit","Lab Natrium","Lab Ureum","Lab Kreatinin","Lab Hbsag","Lab Kalium","Lab Anti Hcv","Lab Pt Inr","Lab Pt Aptt","Lab Gds",
                "ID Observation Lab","Hasil Echo","Kesan Echo","ID Observation Echo","Skor Risiko Jatuh","Risiko Jatuh","ID Observation Jatuh","Masalah Penurunan Curah Jantung","Masalah Penurunan Perfusi Jantung","Masalah Nyeri","Masalah Risiko Tinggi Infeksi",
                "Masalah Risiko Perdarahan","Masalah Risiko Jatuh","ID Observation Masalah","Rencana Manajemen Nyeri","Rencana Monitoring Perdarahan","Rencana Monitoring TTV","Rencana Monitoring Kesadaran","Rencana Lainnya","ID Careplan Rencana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_invasif_non_bedah.tanggal,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.informasi,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_informasi,penilaian_awal_keperawatan_invasif_non_bedah.diagnosis_medis,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_condition_diagnosis_medis,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_angiografi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_phlebectomy,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_dse_tee_endoskopi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_ptca_cath_standby_pci,penilaian_awal_keperawatan_invasif_non_bedah.tujuan_endovenous_laser,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.tujuan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_tujuan,penilaian_awal_keperawatan_invasif_non_bedah.keluhan_utama,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_keluhan,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_hipertensi,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_asma,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_diabetes_melitus,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_jantung_bawaan,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_penyakit_ginjal,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_kanker,penilaian_awal_keperawatan_invasif_non_bedah.riwayat_operasi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.riwayat_tuberkulosis,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_riwayat,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.lama_double_antiplatelet,penilaian_awal_keperawatan_invasif_non_bedah.beta_bloker,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lama_beta_bloker,penilaian_awal_keperawatan_invasif_non_bedah.pengobatan_bab,penilaian_awal_keperawatan_invasif_non_bedah.lama_pengobatan_bab,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_obat,penilaian_awal_keperawatan_invasif_non_bedah.alergi,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_alergi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.status_fungsional,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_status_fungsional,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.status_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.keterangan_status_psikologis,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_psikologis,penilaian_awal_keperawatan_invasif_non_bedah.td,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_td,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.nadi,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_nadi,penilaian_awal_keperawatan_invasif_non_bedah.saturasi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_spo2,penilaian_awal_keperawatan_invasif_non_bedah.rr,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_rr,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.suhu,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_suhu,penilaian_awal_keperawatan_invasif_non_bedah.bb,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_bb,penilaian_awal_keperawatan_invasif_non_bedah.tb,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_tb,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.warna_sputum,penilaian_awal_keperawatan_invasif_non_bedah.konsistensi_sputum,penilaian_awal_keperawatan_invasif_non_bedah.jumlah_sputum,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.pernafasan_lainnya,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_respirasi,penilaian_awal_keperawatan_invasif_non_bedah.muntah_darah,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.bab,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_gastro,penilaian_awal_keperawatan_invasif_non_bedah.urin_24_jam,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_urin,penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kanan,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.allen_radialis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kanan,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.dorsalis_pedis_kiri,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_pulsasi,penilaian_awal_keperawatan_invasif_non_bedah.nyeri,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lokasi_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.pencetus_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.skala_nyeri,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.kualitas_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.lama_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.penjalaran_nyeri_ke,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_obat,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diet_nutrisi,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnosa_manajemen,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_perawatan_luka,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_rehabilitasi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_manajemen_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_diagnostik_non_invasif,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.edukasi_intervensi_non_bedah,penilaian_awal_keperawatan_invasif_non_bedah.edukasi_lainnya,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_edukasi,penilaian_awal_keperawatan_invasif_non_bedah.lab_hb,penilaian_awal_keperawatan_invasif_non_bedah.lab_ht,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lab_leukosit,penilaian_awal_keperawatan_invasif_non_bedah.lab_natrium,penilaian_awal_keperawatan_invasif_non_bedah.lab_ureum,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lab_kreatinin,penilaian_awal_keperawatan_invasif_non_bedah.lab_hbsag,penilaian_awal_keperawatan_invasif_non_bedah.lab_kalium,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lab_anti_hcv,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_inr,penilaian_awal_keperawatan_invasif_non_bedah.lab_pt_aptt,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.lab_gds,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_lab,penilaian_awal_keperawatan_invasif_non_bedah.hasil_echo,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.kesan_echo,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_echo,penilaian_awal_keperawatan_invasif_non_bedah.skor_risiko_jatuh,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.risiko_jatuh,penilaian_awal_keperawatan_invasif_non_bedah.id_observation_jatuh,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_curah_jantung,penilaian_awal_keperawatan_invasif_non_bedah.masalah_penurunan_perfusi_jantung,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.masalah_nyeri,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_tinggi_infeksi,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.masalah_risiko_jatuh,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_observation_masalah,penilaian_awal_keperawatan_invasif_non_bedah.rencana_manajemen_nyeri,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_perdarahan,penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_ttv,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.rencana_monitoring_kesadaran,penilaian_awal_keperawatan_invasif_non_bedah.rencana_lainnya,"+
               "penilaian_awal_keperawatan_invasif_non_bedah.id_careplan_rencana,penilaian_awal_keperawatan_invasif_non_bedah.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_invasif_non_bedah on reg_periksa.no_rawat=penilaian_awal_keperawatan_invasif_non_bedah.no_rawat inner join pegawai on penilaian_awal_keperawatan_invasif_non_bedah.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_invasif_non_bedah.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_invasif_non_bedah.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("informasi"),rs.getString("id_observation_informasi"),rs.getString("diagnosis_medis"),
                        rs.getString("id_condition_diagnosis_medis"),rs.getString("tujuan_angiografi"),rs.getString("tujuan_phlebectomy"),rs.getString("tujuan_dse_tee_endoskopi"),
                        rs.getString("tujuan_ptca_cath_standby_pci"),rs.getString("tujuan_endovenous_laser"),rs.getString("tujuan_lainnya"),rs.getString("id_observation_tujuan"),
                        rs.getString("keluhan_utama"),rs.getString("id_observation_keluhan"),rs.getString("riwayat_hipertensi"),rs.getString("riwayat_asma"),rs.getString("riwayat_diabetes_melitus"),
                        rs.getString("riwayat_penyakit_jantung_bawaan"),rs.getString("riwayat_penyakit_ginjal"),rs.getString("riwayat_kanker"),rs.getString("riwayat_operasi"),
                        rs.getString("riwayat_tuberkulosis"),rs.getString("id_observation_riwayat"),rs.getString("double_antiplatelet"),rs.getString("lama_double_antiplatelet"),
                        rs.getString("beta_bloker"),rs.getString("lama_beta_bloker"),rs.getString("pengobatan_bab"),rs.getString("lama_pengobatan_bab"),rs.getString("id_observation_obat"),
                        rs.getString("alergi"),rs.getString("id_observation_alergi"),rs.getString("status_fungsional"),rs.getString("id_observation_status_fungsional"),
                        rs.getString("status_psikologis"),rs.getString("keterangan_status_psikologis"),rs.getString("id_observation_psikologis"),rs.getString("td"),rs.getString("id_observation_td"),
                        rs.getString("nadi"),rs.getString("id_observation_nadi"),rs.getString("saturasi"),rs.getString("id_observation_spo2"),rs.getString("rr"),rs.getString("id_observation_rr"),
                        rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("bb"),rs.getString("id_observation_bb"),rs.getString("tb"),rs.getString("id_observation_tb"),
                        rs.getString("warna_sputum"),rs.getString("konsistensi_sputum"),rs.getString("jumlah_sputum"),rs.getString("pernafasan_lainnya"),rs.getString("id_observation_respirasi"),
                        rs.getString("muntah_darah"),rs.getString("bab"),rs.getString("id_observation_gastro"),rs.getString("urin_24_jam"),rs.getString("id_observation_urin"),
                        rs.getString("allen_radialis_kanan"),rs.getString("allen_radialis_kiri"),rs.getString("dorsalis_pedis_kanan"),rs.getString("dorsalis_pedis_kiri"),
                        rs.getString("id_observation_pulsasi"),rs.getString("nyeri"),rs.getString("lokasi_nyeri"),rs.getString("pencetus_nyeri"),rs.getString("skala_nyeri"),
                        rs.getString("kualitas_nyeri"),rs.getString("lama_nyeri"),rs.getString("penjalaran_nyeri"),rs.getString("penjalaran_nyeri_ke"),rs.getString("id_observation_nyeri"),
                        rs.getString("edukasi_obat"),rs.getString("edukasi_diet_nutrisi"),rs.getString("edukasi_diagnosa_manajemen"),rs.getString("edukasi_perawatan_luka"),
                        rs.getString("edukasi_rehabilitasi"),rs.getString("edukasi_manajemen_nyeri"),rs.getString("edukasi_diagnostik_non_invasif"),rs.getString("edukasi_intervensi_non_bedah"),
                        rs.getString("edukasi_lainnya"),rs.getString("id_observation_edukasi"),rs.getString("lab_hb"),rs.getString("lab_ht"),rs.getString("lab_leukosit"),rs.getString("lab_natrium"),
                        rs.getString("lab_ureum"),rs.getString("lab_kreatinin"),rs.getString("lab_hbsag"),rs.getString("lab_kalium"),rs.getString("lab_anti_hcv"),rs.getString("lab_pt_inr"),
                        rs.getString("lab_pt_aptt"),rs.getString("lab_gds"),rs.getString("id_observation_lab"),rs.getString("hasil_echo"),rs.getString("kesan_echo"),
                        rs.getString("id_observation_echo"),rs.getString("skor_risiko_jatuh"),rs.getString("risiko_jatuh"),rs.getString("id_observation_jatuh"),
                        rs.getString("masalah_penurunan_curah_jantung"),rs.getString("masalah_penurunan_perfusi_jantung"),rs.getString("masalah_nyeri"),rs.getString("masalah_risiko_tinggi_infeksi"),
                        rs.getString("masalah_risiko_perdarahan"),rs.getString("masalah_risiko_jatuh"),rs.getString("id_observation_masalah"),rs.getString("rencana_manajemen_nyeri"),
                        rs.getString("rencana_monitoring_perdarahan"),rs.getString("rencana_monitoring_ttv"),rs.getString("rencana_monitoring_kesadaran"),rs.getString("rencana_lainnya"),
                        rs.getString("id_careplan_rencana"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Medis Rawat Inap Umum : "+e);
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
                    if(tabMode.getValueAt(i,10).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,9).toString().equals("")?"-":tabMode.getValueAt(i,9).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,10);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Tujuan Tindakan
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
                                                    "\"code\": \"34109-9\"," +
                                                    "\"display\": \"Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Tujuan Tindakan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Angiografi : "+tabMode.getValueAt(i,13).toString()+"; "+"Phlebectomy : "+tabMode.getValueAt(i,14).toString()+"; "+"DSE/TEE/Endoskopi : "+tabMode.getValueAt(i,15).toString()+"; "+"PTCA/Cath Standby PCI : "+tabMode.getValueAt(i,16).toString()+"; "+"Endovenous Laser : "+tabMode.getValueAt(i,17).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,18).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_tujuan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tujuan Tindakan : "+e);
                        }
                    }

                    //Keluhan Utama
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
                                                    "\"code\": \"10154-3\"," +
                                                    "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Keluhan Utama\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_keluhan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,21);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Penyakit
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Riwayat Penyakit\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hipertensi : "+tabMode.getValueAt(i,22).toString()+"; "+"Asma : "+tabMode.getValueAt(i,23).toString()+"; "+"Diabetes Melitus : "+tabMode.getValueAt(i,24).toString()+"; "+"Penyakit Jantung Bawaan : "+tabMode.getValueAt(i,25).toString()+"; "+"Penyakit Ginjal : "+tabMode.getValueAt(i,26).toString()+"; "+"Kanker : "+tabMode.getValueAt(i,27).toString()+"; "+"Operasi : "+tabMode.getValueAt(i,28).toString()+"; "+"Tuberkulosis : "+tabMode.getValueAt(i,29).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_riwayat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,30);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Riwayat Pengobatan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Double Antiplatelet : "+tabMode.getValueAt(i,31).toString()+"; "+"Lama Double Antiplatelet : "+tabMode.getValueAt(i,32).toString()+"; "+"Beta Bloker : "+tabMode.getValueAt(i,33).toString()+"; "+"Lama Beta Bloker : "+tabMode.getValueAt(i,34).toString()+"; "+"Pengobatan BAB : "+tabMode.getValueAt(i,35).toString()+"; "+"Lama Pengobatan BAB : "+tabMode.getValueAt(i,36).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_obat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,37);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,39);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Status Fungsional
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
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Status Fungsional\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_status_fungsional=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,41);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Status Psikologis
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
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Status Psikologis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Status Psikologis : "+tabMode.getValueAt(i,42).toString()+"; "+"Keterangan : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,46).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,45).toString())){
                        arrSplit = tabMode.getValueAt(i,45).toString().split("/");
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,46);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(tabMode.getValueAt(i,48).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,47).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,47).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,48);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,50).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,49).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,49).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,50);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,52).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,51).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,51).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,52);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,54);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Berat Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,56);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,58);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Respirasi (Sputum)
                    if(tabMode.getValueAt(i,63).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Sputum dan Pernafasan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Sputum : "+tabMode.getValueAt(i,59).toString()+"; "+"Konsistensi Sputum : "+tabMode.getValueAt(i,60).toString()+"; "+"Jumlah Sputum : "+tabMode.getValueAt(i,61).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,62).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_respirasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,63);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi (Sputum) : "+e);
                        }
                    }

                    //Gastrointestinal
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
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Muntah Darah dan BAB\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Muntah Darah : "+tabMode.getValueAt(i,64).toString()+"; "+"BAB : "+tabMode.getValueAt(i,65).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_gastro=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,66);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Gastrointestinal : "+e);
                        }
                    }

                    //Urin 24 Jam
                    if(tabMode.getValueAt(i,68).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                                    "\"code\": \"9187-6\"," +
                                                    "\"display\": \"Urine output\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Urin 24 Jam\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,67).toString().equals("")?"-":tabMode.getValueAt(i,67).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_urin=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,68);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Urin 24 Jam : "+e);
                        }
                    }

                    //Pulsasi Perifer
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
                                                    "\"code\": \"10196-4\"," +
                                                    "\"display\": \"Physical findings of Extremities Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Allen Test dan Dorsalis Pedis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Allen Radialis Kanan : "+tabMode.getValueAt(i,69).toString()+"; "+"Allen Radialis Kiri : "+tabMode.getValueAt(i,70).toString()+"; "+"Dorsalis Pedis Kanan : "+tabMode.getValueAt(i,71).toString()+"; "+"Dorsalis Pedis Kiri : "+tabMode.getValueAt(i,72).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_pulsasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,73);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pulsasi Perifer : "+e);
                        }
                    }

                    //Pengkajian Nyeri
                    if(tabMode.getValueAt(i,82).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Pengkajian Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nyeri : "+tabMode.getValueAt(i,74).toString()+"; "+"Lokasi : "+tabMode.getValueAt(i,75).toString()+"; "+"Pencetus : "+tabMode.getValueAt(i,76).toString()+"; "+"Skala : "+tabMode.getValueAt(i,77).toString()+"; "+"Kualitas : "+tabMode.getValueAt(i,78).toString()+"; "+"Lama : "+tabMode.getValueAt(i,79).toString()+"; "+"Penjalaran : "+tabMode.getValueAt(i,80).toString()+"; "+"Penjalaran Ke : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,82);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                        }
                    }

                    //Edukasi
                    if(tabMode.getValueAt(i,92).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat : "+tabMode.getValueAt(i,83).toString()+"; "+"Diet dan Nutrisi : "+tabMode.getValueAt(i,84).toString()+"; "+"Diagnosa dan Manajemen : "+tabMode.getValueAt(i,85).toString()+"; "+"Perawatan Luka : "+tabMode.getValueAt(i,86).toString()+"; "+"Rehabilitasi : "+tabMode.getValueAt(i,87).toString()+"; "+"Manajemen Nyeri : "+tabMode.getValueAt(i,88).toString()+"; "+"Diagnostik Non Invasif : "+tabMode.getValueAt(i,89).toString()+"; "+"Intervensi Non Bedah : "+tabMode.getValueAt(i,90).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,91).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,92);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi : "+e);
                        }
                    }

                    //Laboratorium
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
                                                    "\"code\": \"26436-6\"," +
                                                    "\"display\": \"Laboratory studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Laboratorium\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hb : "+tabMode.getValueAt(i,93).toString()+"; "+"Ht : "+tabMode.getValueAt(i,94).toString()+"; "+"Leukosit : "+tabMode.getValueAt(i,95).toString()+"; "+"Natrium : "+tabMode.getValueAt(i,96).toString()+"; "+"Ureum : "+tabMode.getValueAt(i,97).toString()+"; "+"Kreatinin : "+tabMode.getValueAt(i,98).toString()+"; "+"HBsAg : "+tabMode.getValueAt(i,99).toString()+"; "+"Kalium : "+tabMode.getValueAt(i,100).toString()+"; "+"Anti HCV : "+tabMode.getValueAt(i,101).toString()+"; "+"PT INR : "+tabMode.getValueAt(i,102).toString()+"; "+"PT APTT : "+tabMode.getValueAt(i,103).toString()+"; "+"GDS : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_lab=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,105);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Hasil Echo
                    if(tabMode.getValueAt(i,108).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                                    "\"code\": \"30954-2\"," +
                                                    "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Hasil Echo\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hasil Echo : "+tabMode.getValueAt(i,106).toString()+"; "+"Kesan : "+tabMode.getValueAt(i,107).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_echo=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,108);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Echo : "+e);
                        }
                    }

                    //Risiko Jatuh
                    if(tabMode.getValueAt(i,111).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Risiko Jatuh\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Skor : "+tabMode.getValueAt(i,109).toString()+"; "+"Risiko : "+tabMode.getValueAt(i,110).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_jatuh=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,111);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh : "+e);
                        }
                    }

                    //Diagnosa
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
                                                    "\"code\": \"11450-4\"," +
                                                    "\"display\": \"Problem list - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Diagnosa\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Penurunan Curah Jantung : "+tabMode.getValueAt(i,112).toString()+"; "+"Penurunan Perfusi Jantung : "+tabMode.getValueAt(i,113).toString()+"; "+"Nyeri : "+tabMode.getValueAt(i,114).toString()+"; "+"Risiko Tinggi Infeksi : "+tabMode.getValueAt(i,115).toString()+"; "+"Risiko Perdarahan : "+tabMode.getValueAt(i,116).toString()+"; "+"Risiko Jatuh : "+tabMode.getValueAt(i,117).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_observation_masalah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,118);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa : "+e);
                        }
                    }

                    //Rencana Intervensi Invasif Non Bedah
                    if((tabMode.getValueAt(i,124).toString().equals("")||tabMode.getValueAt(i,124).toString().equals("-"))&&((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Intervensi Invasif Non Bedah\"," +
                                        "\"description\": \""+((tabMode.getValueAt(i,119).toString().equals("")?"":"Manajemen Nyeri : "+tabMode.getValueAt(i,119).toString()+"; ")+(tabMode.getValueAt(i,120).toString().equals("")?"":"Monitoring Perdarahan : "+tabMode.getValueAt(i,120).toString()+"; ")+(tabMode.getValueAt(i,121).toString().equals("")?"":"Monitoring Tanda-tanda Vital : "+tabMode.getValueAt(i,121).toString()+"; ")+(tabMode.getValueAt(i,122).toString().equals("")?"":"Monitoring Perubahan Kesadaran : "+tabMode.getValueAt(i,122).toString()+"; ")+(tabMode.getValueAt(i,123).toString().equals("")?"":"Rencana Lainnya : "+tabMode.getValueAt(i,123).toString()+"; ")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,124);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Intervensi : "+e);
                        }
                    }

                    //Diagnosa Medis
                    if((tabMode.getValueAt(i,12).toString().equals("")||tabMode.getValueAt(i,12).toString().equals("-"))&&(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))){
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
                                            "\"text\": \""+tabMode.getValueAt(i,11).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_condition_diagnosis_medis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,12);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,12).toString()).append("\"},");
                    }

                    //Composition Pengkajian Awal Keperawatan Invasif Non Bedah
                    if((!(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))||(!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")))&&!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,63).toString().equals("")&&!tabMode.getValueAt(i,66).toString().equals("")&&!tabMode.getValueAt(i,68).toString().equals("")&&!tabMode.getValueAt(i,73).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,92).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,108).toString().equals("")&&!tabMode.getValueAt(i,111).toString().equals("")&&!tabMode.getValueAt(i,118).toString().equals("")&&(!((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))||(!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("-")))&&tabMode.getValueAt(i,125).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,46).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,46).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,48).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,48).toString()).append("\"},");
                            }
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
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if(((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))&&!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,124).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosa\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Invasif Non Bedah\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Status Fungsional dan Psikologis\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,63).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,66).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,68).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,73).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,92).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,108).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,111).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Diagnosa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,118).toString()+"\"}" +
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
                                if(simpanID("penilaian_awal_keperawatan_invasif_non_bedah","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,125);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Invasif Non Bedah : "+e);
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
                    if(!tabMode.getValueAt(i,10).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,10).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Informasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,9).toString().equals("")?"-":tabMode.getValueAt(i,9).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,10).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Informasi : "+e);
                        }
                    }

                    //Tujuan Tindakan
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
                                                    "\"code\": \"34109-9\"," +
                                                    "\"display\": \"Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Tujuan Tindakan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Angiografi : "+tabMode.getValueAt(i,13).toString()+"; "+"Phlebectomy : "+tabMode.getValueAt(i,14).toString()+"; "+"DSE/TEE/Endoskopi : "+tabMode.getValueAt(i,15).toString()+"; "+"PTCA/Cath Standby PCI : "+tabMode.getValueAt(i,16).toString()+"; "+"Endovenous Laser : "+tabMode.getValueAt(i,17).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,18).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tujuan Tindakan : "+e);
                        }
                    }

                    //Keluhan Utama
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
                                                    "\"code\": \"10154-3\"," +
                                                    "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Keluhan Utama\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Keluhan Utama : "+e);
                        }
                    }

                    //Riwayat Penyakit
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Riwayat Penyakit\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hipertensi : "+tabMode.getValueAt(i,22).toString()+"; "+"Asma : "+tabMode.getValueAt(i,23).toString()+"; "+"Diabetes Melitus : "+tabMode.getValueAt(i,24).toString()+"; "+"Penyakit Jantung Bawaan : "+tabMode.getValueAt(i,25).toString()+"; "+"Penyakit Ginjal : "+tabMode.getValueAt(i,26).toString()+"; "+"Kanker : "+tabMode.getValueAt(i,27).toString()+"; "+"Operasi : "+tabMode.getValueAt(i,28).toString()+"; "+"Tuberkulosis : "+tabMode.getValueAt(i,29).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,30).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Penyakit : "+e);
                        }
                    }

                    //Riwayat Pengobatan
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
                                                    "\"code\": \"10160-0\"," +
                                                    "\"display\": \"History of Medication use Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Riwayat Pengobatan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Double Antiplatelet : "+tabMode.getValueAt(i,31).toString()+"; "+"Lama Double Antiplatelet : "+tabMode.getValueAt(i,32).toString()+"; "+"Beta Bloker : "+tabMode.getValueAt(i,33).toString()+"; "+"Lama Beta Bloker : "+tabMode.getValueAt(i,34).toString()+"; "+"Pengobatan BAB : "+tabMode.getValueAt(i,35).toString()+"; "+"Lama Pengobatan BAB : "+tabMode.getValueAt(i,36).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,37).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Pengobatan : "+e);
                        }
                    }

                    //Alergi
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
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Alergi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Status Fungsional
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
                                                    "\"code\": \"75276-6\"," +
                                                    "\"display\": \"Functional status [Interpretation]\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Status Fungsional\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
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
                            System.out.println("Notifikasi Status Fungsional : "+e);
                        }
                    }

                    //Status Psikologis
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
                                                    "\"code\": \"80296-7\"," +
                                                    "\"display\": \"Patient Mood\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Status Psikologis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Status Psikologis : "+tabMode.getValueAt(i,42).toString()+"; "+"Keterangan : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,44).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Status Psikologis : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,46).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,45).toString())){
                        arrSplit = tabMode.getValueAt(i,45).toString().split("/");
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
                                        "\"id\": \""+tabMode.getValueAt(i,46).toString()+"\"," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,46).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(!tabMode.getValueAt(i,48).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,47).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,47).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,48).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,50).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,49).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,49).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,50).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,52).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,51).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,51).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,52).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,53).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,54).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Berat Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,55).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,56).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,57).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,58).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Respirasi (Sputum)
                    if(!tabMode.getValueAt(i,63).toString().equals("")){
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
                                                    "\"code\": \"11412-4\"," +
                                                    "\"display\": \"Physical findings of Respiratory system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Sputum dan Pernafasan\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Warna Sputum : "+tabMode.getValueAt(i,59).toString()+"; "+"Konsistensi Sputum : "+tabMode.getValueAt(i,60).toString()+"; "+"Jumlah Sputum : "+tabMode.getValueAt(i,61).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,62).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,63).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi (Sputum) : "+e);
                        }
                    }

                    //Gastrointestinal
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
                                                    "\"code\": \"11399-3\"," +
                                                    "\"display\": \"Physical findings of Gastrointestinal system Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Muntah Darah dan BAB\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Muntah Darah : "+tabMode.getValueAt(i,64).toString()+"; "+"BAB : "+tabMode.getValueAt(i,65).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,66).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Gastrointestinal : "+e);
                        }
                    }

                    //Urin 24 Jam
                    if(!tabMode.getValueAt(i,68).toString().equals("")){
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
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"9187-6\"," +
                                                    "\"display\": \"Urine output\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Urin 24 Jam\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,67).toString().equals("")?"-":tabMode.getValueAt(i,67).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,68).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Urin 24 Jam : "+e);
                        }
                    }

                    //Pulsasi Perifer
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
                                                    "\"code\": \"10196-4\"," +
                                                    "\"display\": \"Physical findings of Extremities Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Allen Test dan Dorsalis Pedis\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Allen Radialis Kanan : "+tabMode.getValueAt(i,69).toString()+"; "+"Allen Radialis Kiri : "+tabMode.getValueAt(i,70).toString()+"; "+"Dorsalis Pedis Kanan : "+tabMode.getValueAt(i,71).toString()+"; "+"Dorsalis Pedis Kiri : "+tabMode.getValueAt(i,72).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,73).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pulsasi Perifer : "+e);
                        }
                    }

                    //Pengkajian Nyeri
                    if(!tabMode.getValueAt(i,82).toString().equals("")){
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
                                                        "\"code\": \"exam\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Pengkajian Nyeri\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Nyeri : "+tabMode.getValueAt(i,74).toString()+"; "+"Lokasi : "+tabMode.getValueAt(i,75).toString()+"; "+"Pencetus : "+tabMode.getValueAt(i,76).toString()+"; "+"Skala : "+tabMode.getValueAt(i,77).toString()+"; "+"Kualitas : "+tabMode.getValueAt(i,78).toString()+"; "+"Lama : "+tabMode.getValueAt(i,79).toString()+"; "+"Penjalaran : "+tabMode.getValueAt(i,80).toString()+"; "+"Penjalaran Ke : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,82).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                        }
                    }

                    //Edukasi
                    if(!tabMode.getValueAt(i,92).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Edukasi\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Obat : "+tabMode.getValueAt(i,83).toString()+"; "+"Diet dan Nutrisi : "+tabMode.getValueAt(i,84).toString()+"; "+"Diagnosa dan Manajemen : "+tabMode.getValueAt(i,85).toString()+"; "+"Perawatan Luka : "+tabMode.getValueAt(i,86).toString()+"; "+"Rehabilitasi : "+tabMode.getValueAt(i,87).toString()+"; "+"Manajemen Nyeri : "+tabMode.getValueAt(i,88).toString()+"; "+"Diagnostik Non Invasif : "+tabMode.getValueAt(i,89).toString()+"; "+"Intervensi Non Bedah : "+tabMode.getValueAt(i,90).toString()+"; "+"Lainnya : "+tabMode.getValueAt(i,91).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,92).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Edukasi : "+e);
                        }
                    }

                    //Laboratorium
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
                                                    "\"code\": \"26436-6\"," +
                                                    "\"display\": \"Laboratory studies (set)\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Laboratorium\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hb : "+tabMode.getValueAt(i,93).toString()+"; "+"Ht : "+tabMode.getValueAt(i,94).toString()+"; "+"Leukosit : "+tabMode.getValueAt(i,95).toString()+"; "+"Natrium : "+tabMode.getValueAt(i,96).toString()+"; "+"Ureum : "+tabMode.getValueAt(i,97).toString()+"; "+"Kreatinin : "+tabMode.getValueAt(i,98).toString()+"; "+"HBsAg : "+tabMode.getValueAt(i,99).toString()+"; "+"Kalium : "+tabMode.getValueAt(i,100).toString()+"; "+"Anti HCV : "+tabMode.getValueAt(i,101).toString()+"; "+"PT INR : "+tabMode.getValueAt(i,102).toString()+"; "+"PT APTT : "+tabMode.getValueAt(i,103).toString()+"; "+"GDS : "+tabMode.getValueAt(i,104).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,105).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Laboratorium : "+e);
                        }
                    }

                    //Hasil Echo
                    if(!tabMode.getValueAt(i,108).toString().equals("")){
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
                                                        "\"code\": \"exam\"," +
                                                        "\"display\": \"Exam\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"30954-2\"," +
                                                    "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Hasil Echo\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Hasil Echo : "+tabMode.getValueAt(i,106).toString()+"; "+"Kesan : "+tabMode.getValueAt(i,107).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,108).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Echo : "+e);
                        }
                    }

                    //Risiko Jatuh
                    if(!tabMode.getValueAt(i,111).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,111).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                        "\"code\": \"exam\"," +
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
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Risiko Jatuh\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Skor : "+tabMode.getValueAt(i,109).toString()+"; "+"Risiko : "+tabMode.getValueAt(i,110).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,111).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Risiko Jatuh : "+e);
                        }
                    }

                    //Diagnosa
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
                                                    "\"code\": \"11450-4\"," +
                                                    "\"display\": \"Problem list - Reported\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Awal Keperawatan Invasif Non Bedah - Diagnosa\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"performer\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Penurunan Curah Jantung : "+tabMode.getValueAt(i,112).toString()+"; "+"Penurunan Perfusi Jantung : "+tabMode.getValueAt(i,113).toString()+"; "+"Nyeri : "+tabMode.getValueAt(i,114).toString()+"; "+"Risiko Tinggi Infeksi : "+tabMode.getValueAt(i,115).toString()+"; "+"Risiko Perdarahan : "+tabMode.getValueAt(i,116).toString()+"; "+"Risiko Jatuh : "+tabMode.getValueAt(i,117).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,118).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa : "+e);
                        }
                    }

                    //Rencana Intervensi Invasif Non Bedah
                    if(!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("-")&&((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,124).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Intervensi Invasif Non Bedah\"," +
                                        "\"description\": \""+((tabMode.getValueAt(i,119).toString().equals("")?"":"Manajemen Nyeri : "+tabMode.getValueAt(i,119).toString()+"; ")+(tabMode.getValueAt(i,120).toString().equals("")?"":"Monitoring Perdarahan : "+tabMode.getValueAt(i,120).toString()+"; ")+(tabMode.getValueAt(i,121).toString().equals("")?"":"Monitoring Tanda-tanda Vital : "+tabMode.getValueAt(i,121).toString()+"; ")+(tabMode.getValueAt(i,122).toString().equals("")?"":"Monitoring Perubahan Kesadaran : "+tabMode.getValueAt(i,122).toString()+"; ")+(tabMode.getValueAt(i,123).toString().equals("")?"":"Rencana Lainnya : "+tabMode.getValueAt(i,123).toString()+"; ")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,124).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Intervensi : "+e);
                        }
                    }

                    //Diagnosa Medis
                    if(!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")&&(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Condition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,12).toString()+"\"," +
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
                                            "\"text\": \""+tabMode.getValueAt(i,11).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            json=kirimUbah("Condition",tabMode.getValueAt(i,12).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Medis : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,12).toString()).append("\"},");
                    }

                    //Composition Pengkajian Awal Keperawatan Invasif Non Bedah
                    if((!(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,11).toString().equals("-"))||(!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")))&&!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,37).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,63).toString().equals("")&&!tabMode.getValueAt(i,66).toString().equals("")&&!tabMode.getValueAt(i,68).toString().equals("")&&!tabMode.getValueAt(i,73).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,92).toString().equals("")&&!tabMode.getValueAt(i,105).toString().equals("")&&!tabMode.getValueAt(i,108).toString().equals("")&&!tabMode.getValueAt(i,111).toString().equals("")&&!tabMode.getValueAt(i,118).toString().equals("")&&(!((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))||(!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("-")))&&!tabMode.getValueAt(i,125).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,46).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,46).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,48).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,48).toString()).append("\"},");
                            }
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
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if(((!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("-"))||(!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("-"))||(!tabMode.getValueAt(i,121).toString().equals("")&&!tabMode.getValueAt(i,121).toString().equals("-"))||(!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("-"))||(!tabMode.getValueAt(i,123).toString().equals("")&&!tabMode.getValueAt(i,123).toString().equals("-")))&&!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,124).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosa\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,125).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Awal Keperawatan Invasif Non Bedah\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Anamnesa & Riwayat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,37).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Status Fungsional dan Psikologis\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,63).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,66).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,68).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,73).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pengkajian Nyeri\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Edukasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,92).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,105).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,108).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Risiko Jatuh\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,111).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Diagnosa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,118).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,125).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Awal Keperawatan Invasif Non Bedah : "+e);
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
