package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPsikologiKlinis extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_psikologi_klinis.tanggal,"+
               "penilaian_psikologi_klinis.anamnesis,penilaian_psikologi_klinis.dikirim_dari,penilaian_psikologi_klinis.tujuan_pemeriksaan,penilaian_psikologi_klinis.ket_anamnesis,"+
               "penilaian_psikologi_klinis.id_observation_anamnesis,penilaian_psikologi_klinis.keluhan_utama,penilaian_psikologi_klinis.id_observation_keluhan_utama,penilaian_psikologi_klinis.riwayat_penyakit,"+
               "penilaian_psikologi_klinis.id_observation_riwayat_penyakit,penilaian_psikologi_klinis.riwayat_keluhan,penilaian_psikologi_klinis.id_observation_riwayat_keluhan,penilaian_psikologi_klinis.permasalahan_saat_ini,"+
               "penilaian_psikologi_klinis.permasalahan_alasan,penilaian_psikologi_klinis.permasalahan_ekspektasi,penilaian_psikologi_klinis.id_observation_permasalahan,penilaian_psikologi_klinis.riwayat_hidup_singkat,"+
               "penilaian_psikologi_klinis.id_observation_riwayat_hidup,penilaian_psikologi_klinis.kondisi_psikologis_penampilan,penilaian_psikologi_klinis.kondisi_psikologis_ekspresi_wajah,penilaian_psikologi_klinis.kondisi_psikologis_suasana_hati,"+
               "penilaian_psikologi_klinis.kondisi_psikologis_tingkah_laku,penilaian_psikologi_klinis.kondisi_psikologis_fungsi_umum,penilaian_psikologi_klinis.kondisi_psikologis_fungsi_intelektual,penilaian_psikologi_klinis.kondisi_psikologis_pengalaman,"+
               "penilaian_psikologi_klinis.kondisi_psikologis_lainnya,penilaian_psikologi_klinis.id_observation_kondisi_psikologis,penilaian_psikologi_klinis.kondisi_patologis_delusi,penilaian_psikologi_klinis.kondisi_patologis_proses_pikiran,"+
               "penilaian_psikologi_klinis.kondisi_patologis_halusinasi,penilaian_psikologi_klinis.kondisi_patologis_afek,penilaian_psikologi_klinis.kondisi_patologis_insight,penilaian_psikologi_klinis.kondisi_patologis_kesadaran,"+
               "penilaian_psikologi_klinis.kondisi_patologis_orientasi,penilaian_psikologi_klinis.kondisi_patologis_atensi,penilaian_psikologi_klinis.kondisi_patologis_kontrol_impuls,penilaian_psikologi_klinis.id_observation_kondisi_patologis,"+
               "penilaian_psikologi_klinis.psikotes_tanggal_pelaksanaan,penilaian_psikologi_klinis.psikotes_nama_tes,penilaian_psikologi_klinis.psikotes_hasil,penilaian_psikologi_klinis.id_observation_psikotes,"+
               "penilaian_psikologi_klinis.dinamika_psikologis,penilaian_psikologi_klinis.id_observation_dinamika,penilaian_psikologi_klinis.diagnosa_psikologis,penilaian_psikologi_klinis.id_condition_diagnosa,"+
               "penilaian_psikologi_klinis.manifestasi_fungsi_psikologis,penilaian_psikologi_klinis.id_observation_manifestasi,penilaian_psikologi_klinis.rencana_intervensi,penilaian_psikologi_klinis.id_careplan_rencana_intervensi,"+
               "penilaian_psikologi_klinis.tahapan_intervensi1,penilaian_psikologi_klinis.target_terapi1,penilaian_psikologi_klinis.tahapan_intervensi2,penilaian_psikologi_klinis.target_terapi2,"+
               "penilaian_psikologi_klinis.tahapan_intervensi3,penilaian_psikologi_klinis.target_terapi3,penilaian_psikologi_klinis.tahapan_intervensi4,penilaian_psikologi_klinis.target_terapi4,"+
               "penilaian_psikologi_klinis.tahapan_intervensi5,penilaian_psikologi_klinis.target_terapi5,penilaian_psikologi_klinis.tahapan_intervensi6,penilaian_psikologi_klinis.target_terapi6,"+
               "penilaian_psikologi_klinis.tahapan_intervensi7,penilaian_psikologi_klinis.target_terapi7,penilaian_psikologi_klinis.id_observation_pelaksanaan,penilaian_psikologi_klinis.evaluasi,"+
               "penilaian_psikologi_klinis.id_observation_evaluasi,penilaian_psikologi_klinis.id_composition "+
               "from reg_periksa inner join penilaian_psikologi_klinis on reg_periksa.no_rawat=penilaian_psikologi_klinis.no_rawat inner join pegawai on penilaian_psikologi_klinis.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_psikologi_klinis.tanggal between ? and ? "+
               "and penilaian_psikologi_klinis.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("anamnesis"),rsdata.getString("dikirim_dari"),rsdata.getString("tujuan_pemeriksaan"),rsdata.getString("ket_anamnesis"),
                        rsdata.getString("id_observation_anamnesis"),rsdata.getString("keluhan_utama"),rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("riwayat_penyakit"),
                        rsdata.getString("id_observation_riwayat_penyakit"),rsdata.getString("riwayat_keluhan"),rsdata.getString("id_observation_riwayat_keluhan"),rsdata.getString("permasalahan_saat_ini"),
                        rsdata.getString("permasalahan_alasan"),rsdata.getString("permasalahan_ekspektasi"),rsdata.getString("id_observation_permasalahan"),rsdata.getString("riwayat_hidup_singkat"),
                        rsdata.getString("id_observation_riwayat_hidup"),rsdata.getString("kondisi_psikologis_penampilan"),rsdata.getString("kondisi_psikologis_ekspresi_wajah"),rsdata.getString("kondisi_psikologis_suasana_hati"),
                        rsdata.getString("kondisi_psikologis_tingkah_laku"),rsdata.getString("kondisi_psikologis_fungsi_umum"),rsdata.getString("kondisi_psikologis_fungsi_intelektual"),rsdata.getString("kondisi_psikologis_pengalaman"),
                        rsdata.getString("kondisi_psikologis_lainnya"),rsdata.getString("id_observation_kondisi_psikologis"),rsdata.getString("kondisi_patologis_delusi"),rsdata.getString("kondisi_patologis_proses_pikiran"),
                        rsdata.getString("kondisi_patologis_halusinasi"),rsdata.getString("kondisi_patologis_afek"),rsdata.getString("kondisi_patologis_insight"),rsdata.getString("kondisi_patologis_kesadaran"),
                        rsdata.getString("kondisi_patologis_orientasi"),rsdata.getString("kondisi_patologis_atensi"),rsdata.getString("kondisi_patologis_kontrol_impuls"),rsdata.getString("id_observation_kondisi_patologis"),
                        rsdata.getString("psikotes_tanggal_pelaksanaan"),rsdata.getString("psikotes_nama_tes"),rsdata.getString("psikotes_hasil"),rsdata.getString("id_observation_psikotes"),
                        rsdata.getString("dinamika_psikologis"),rsdata.getString("id_observation_dinamika"),rsdata.getString("diagnosa_psikologis"),rsdata.getString("id_condition_diagnosa"),
                        rsdata.getString("manifestasi_fungsi_psikologis"),rsdata.getString("id_observation_manifestasi"),rsdata.getString("rencana_intervensi"),rsdata.getString("id_careplan_rencana_intervensi"),
                        rsdata.getString("tahapan_intervensi1"),rsdata.getString("target_terapi1"),rsdata.getString("tahapan_intervensi2"),rsdata.getString("target_terapi2"),
                        rsdata.getString("tahapan_intervensi3"),rsdata.getString("target_terapi3"),rsdata.getString("tahapan_intervensi4"),rsdata.getString("target_terapi4"),
                        rsdata.getString("tahapan_intervensi5"),rsdata.getString("target_terapi5"),rsdata.getString("tahapan_intervensi6"),rsdata.getString("target_terapi6"),
                        rsdata.getString("tahapan_intervensi7"),rsdata.getString("target_terapi7"),rsdata.getString("id_observation_pelaksanaan"),rsdata.getString("evaluasi"),
                        rsdata.getString("id_observation_evaluasi"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Psikologi Klinis : "+e);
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

                //Anamnesis
                if(baris[13].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Anamnesis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+", Dikirim Dari : "+baris[10].toString()+", Tujuan Pemeriksaan : "+baris[11].toString()+(baris[12].toString().equals("")?"":", Keterangan : "+baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_anamnesis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[13]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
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
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Keluhan Utama\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[14].toString().equals("")?"-":baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit
                if(baris[17].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Riwayat Penyakit\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[16].toString().equals("")?"-":baris[16].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_riwayat_penyakit=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit : "+e);
                    }
                }

                //Riwayat Keluhan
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
                                                "\"code\": \"10164-2\"," +
                                                "\"display\": \"History of Present illness Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Keluhan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[18].toString().equals("")?"-":baris[18].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_riwayat_keluhan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Keluhan : "+e);
                    }
                }

                //Permasalahan
                if(baris[23].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"29299-5\"," +
                                                "\"display\": \"Reason for visit Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Permasalahan Saat Ini\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Permasalahan Saat Ini : "+baris[20].toString()+", "+"Alasan : "+baris[21].toString()+", "+"Ekspektasi : "+baris[22].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_permasalahan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Permasalahan : "+e);
                    }
                }

                //Riwayat Hidup Singkat
                if(baris[25].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Riwayat Hidup Singkat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[24].toString().equals("")?"-":baris[24].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_riwayat_hidup=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[25]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Hidup Singkat : "+e);
                    }
                }

                //Kondisi Psikologis
                if(baris[34].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Penampilan : "+baris[26].toString()+", "+"Ekspresi Wajah : "+baris[27].toString()+", "+"Suasana Hati : "+baris[28].toString()+", "+"Tingkah Laku : "+baris[29].toString()+", "+"Fungsi Umum : "+baris[30].toString()+", "+"Fungsi Intelektual : "+baris[31].toString()+", "+"Pengalaman : "+baris[32].toString()+", "+"Lainnya : "+baris[33].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_kondisi_psikologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[34]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis : "+e);
                    }
                }

                //Kondisi Patologis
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
                                                "\"code\": \"10190-7\"," +
                                                "\"display\": \"Mental status Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kondisi Patologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Delusi/Waham : "+baris[35].toString()+", "+"Proses Pikiran : "+baris[36].toString()+", "+"Halusinasi : "+baris[37].toString()+", "+"Afek : "+baris[38].toString()+", "+"Insight : "+baris[39].toString()+", "+"Kesadaran : "+baris[40].toString()+", "+"Orientasi Ruang/Waktu/Tempat : "+baris[41].toString()+", "+"Atensi : "+baris[42].toString()+", "+"Kontrol Impuls : "+baris[43].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_kondisi_patologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[44]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Patologis : "+e);
                    }
                }

                //Psikotes
                if(baris[48].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"93968-6\"," +
                                                "\"display\": \"Psychology Diagnostic Study Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Psikotes\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tanggal Pelaksanaan : "+baris[45].toString()+", "+"Nama Tes : "+baris[46].toString()+", "+"Hasil : "+baris[47].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_psikotes=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[48]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Psikotes : "+e);
                    }
                }

                //Dinamika Psikologis
                if(baris[50].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Dinamika Psikologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[49].toString().equals("")?"-":baris[49].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_dinamika=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[50]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Dinamika Psikologis : "+e);
                    }
                }

                //Manifestasi Fungsi Psikologis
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"10190-7\"," +
                                                "\"display\": \"Mental status Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Manifestasi Fungsi Psikologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[53].toString().equals("")?"-":baris[53].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_manifestasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[54]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Manifestasi Fungsi Psikologis : "+e);
                    }
                }

                //Pelaksanaan Intervensi
                if(baris[71].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                                "\"code\": \"80770-1\"," +
                                                "\"display\": \"Psychology Plan of Care Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pelaksanaan Intervensi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sesi 1 Tahapan : "+baris[57].toString()+", "+"Sesi 1 Target : "+baris[58].toString()+", "+"Sesi 2 Tahapan : "+baris[59].toString()+", "+"Sesi 2 Target : "+baris[60].toString()+", "+"Sesi 3 Tahapan : "+baris[61].toString()+", "+"Sesi 3 Target : "+baris[62].toString()+", "+"Sesi 4 Tahapan : "+baris[63].toString()+", "+"Sesi 4 Target : "+baris[64].toString()+", "+"Sesi 5 Tahapan : "+baris[65].toString()+", "+"Sesi 5 Target : "+baris[66].toString()+", "+"Sesi 6 Tahapan : "+baris[67].toString()+", "+"Sesi 6 Target : "+baris[68].toString()+", "+"Sesi 7 Tahapan : "+baris[69].toString()+", "+"Sesi 7 Target : "+baris[70].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_pelaksanaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[71]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pelaksanaan Intervensi : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Evaluasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[72].toString().equals("")?"-":baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_observation_evaluasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[73]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Rencana Intervensi Psikologi Klinis
                if((baris[56].toString().equals("")||baris[56].toString().equals("-"))&&(!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Intervensi Psikologi Klinis\"," +
                                    "\"description\": \""+baris[55].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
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
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_careplan_rencana_intervensi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[56]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosa Psikologis
                if((baris[52].toString().equals("")||baris[52].toString().equals("-"))&&(!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))){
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
                                        "\"text\": \""+baris[51].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_condition_diagnosa=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[52]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Psikologis : "+e);
                    }
                }
                if((!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))&&!baris[52].toString().equals("")&&!baris[52].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[52].toString()).append("\"},");
                }

                //Composition Pengkajian Psikologi Klinis
                if((!(!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))||(!baris[52].toString().equals("")&&!baris[52].toString().equals("-")))&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[23].toString().equals("")&&!baris[25].toString().equals("")&&!baris[34].toString().equals("")&&!baris[44].toString().equals("")&&!baris[48].toString().equals("")&&!baris[50].toString().equals("")&&!baris[54].toString().equals("")&&!baris[71].toString().equals("")&&!baris[73].toString().equals("")&&(!(!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))||(!baris[56].toString().equals("")&&!baris[56].toString().equals("-")))&&baris[74].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))&&!baris[56].toString().equals("")&&!baris[56].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[56].toString()).append("\"},");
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
                                                "\"code\": \"96180-5\"," +
                                                "\"display\": \"Psychology Evaluation Note\"" +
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
                                    "\"title\": \"Pengkajian Psikologi Klinis\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesis & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[25].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Psikologis\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[48].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Dinamika & Manifestasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[50].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pelaksanaan & Evaluasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[71].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}" +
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
                            if(simpanID("penilaian_psikologi_klinis","no_rawat=?","id_composition=?",2,new String[]{
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[74]=response.asText();
                            }
                        }
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Psikologi Klinis : "+e);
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

                //Anamnesis
                if(!baris[13].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[13].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Anamnesis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+", Dikirim Dari : "+baris[10].toString()+", Tujuan Pemeriksaan : "+baris[11].toString()+(baris[12].toString().equals("")?"":", Keterangan : "+baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[13].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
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
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Keluhan Utama\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[14].toString().equals("")?"-":baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit
                if(!baris[17].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[17].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Riwayat Penyakit\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[16].toString().equals("")?"-":baris[16].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit : "+e);
                    }
                }

                //Riwayat Keluhan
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
                                                "\"code\": \"10164-2\"," +
                                                "\"display\": \"History of Present illness Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Keluhan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[18].toString().equals("")?"-":baris[18].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Keluhan : "+e);
                    }
                }

                //Permasalahan
                if(!baris[23].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[23].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"29299-5\"," +
                                                "\"display\": \"Reason for visit Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Permasalahan Saat Ini\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Permasalahan Saat Ini : "+baris[20].toString()+", "+"Alasan : "+baris[21].toString()+", "+"Ekspektasi : "+baris[22].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Permasalahan : "+e);
                    }
                }

                //Riwayat Hidup Singkat
                if(!baris[25].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[25].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Riwayat Hidup Singkat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[24].toString().equals("")?"-":baris[24].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[25].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Hidup Singkat : "+e);
                    }
                }

                //Kondisi Psikologis
                if(!baris[34].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[34].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Penampilan : "+baris[26].toString()+", "+"Ekspresi Wajah : "+baris[27].toString()+", "+"Suasana Hati : "+baris[28].toString()+", "+"Tingkah Laku : "+baris[29].toString()+", "+"Fungsi Umum : "+baris[30].toString()+", "+"Fungsi Intelektual : "+baris[31].toString()+", "+"Pengalaman : "+baris[32].toString()+", "+"Lainnya : "+baris[33].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[34].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Psikologis : "+e);
                    }
                }

                //Kondisi Patologis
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
                                                "\"code\": \"10190-7\"," +
                                                "\"display\": \"Mental status Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kondisi Patologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Delusi/Waham : "+baris[35].toString()+", "+"Proses Pikiran : "+baris[36].toString()+", "+"Halusinasi : "+baris[37].toString()+", "+"Afek : "+baris[38].toString()+", "+"Insight : "+baris[39].toString()+", "+"Kesadaran : "+baris[40].toString()+", "+"Orientasi Ruang/Waktu/Tempat : "+baris[41].toString()+", "+"Atensi : "+baris[42].toString()+", "+"Kontrol Impuls : "+baris[43].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[44].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Patologis : "+e);
                    }
                }

                //Psikotes
                if(!baris[48].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[48].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"93968-6\"," +
                                                "\"display\": \"Psychology Diagnostic Study Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Psikotes\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tanggal Pelaksanaan : "+baris[45].toString()+", "+"Nama Tes : "+baris[46].toString()+", "+"Hasil : "+baris[47].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[48].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Psikotes : "+e);
                    }
                }

                //Dinamika Psikologis
                if(!baris[50].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[50].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Dinamika Psikologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[49].toString().equals("")?"-":baris[49].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[50].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Dinamika Psikologis : "+e);
                    }
                }

                //Manifestasi Fungsi Psikologis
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"10190-7\"," +
                                                "\"display\": \"Mental status Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Manifestasi Fungsi Psikologis\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[53].toString().equals("")?"-":baris[53].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[54].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Manifestasi Fungsi Psikologis : "+e);
                    }
                }

                //Pelaksanaan Intervensi
                if(!baris[71].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[71].toString()+"\"," +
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
                                                "\"code\": \"80770-1\"," +
                                                "\"display\": \"Psychology Plan of Care Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pelaksanaan Intervensi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sesi 1 Tahapan : "+baris[57].toString()+", "+"Sesi 1 Target : "+baris[58].toString()+", "+"Sesi 2 Tahapan : "+baris[59].toString()+", "+"Sesi 2 Target : "+baris[60].toString()+", "+"Sesi 3 Tahapan : "+baris[61].toString()+", "+"Sesi 3 Target : "+baris[62].toString()+", "+"Sesi 4 Tahapan : "+baris[63].toString()+", "+"Sesi 4 Target : "+baris[64].toString()+", "+"Sesi 5 Tahapan : "+baris[65].toString()+", "+"Sesi 5 Target : "+baris[66].toString()+", "+"Sesi 6 Tahapan : "+baris[67].toString()+", "+"Sesi 6 Target : "+baris[68].toString()+", "+"Sesi 7 Tahapan : "+baris[69].toString()+", "+"Sesi 7 Target : "+baris[70].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[71].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pelaksanaan Intervensi : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Evaluasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[72].toString().equals("")?"-":baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[73].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Rencana Intervensi Psikologi Klinis
                if(!baris[56].toString().equals("")&&!baris[56].toString().equals("-")&&(!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[56].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Intervensi Psikologi Klinis\"," +
                                    "\"description\": \""+baris[55].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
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
                        json=kirimUbah("CarePlan",baris[56].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosa Psikologis
                if(!baris[52].toString().equals("")&&!baris[52].toString().equals("-")&&(!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[52].toString()+"\"," +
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
                                        "\"text\": \""+baris[51].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                        json=kirimUbah("Condition",baris[52].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Psikologis : "+e);
                    }
                }
                if((!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))&&!baris[52].toString().equals("")&&!baris[52].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[52].toString()).append("\"},");
                }

                //Composition Pengkajian Psikologi Klinis
                if((!(!baris[51].toString().equals("")&&!baris[51].toString().equals("-"))||(!baris[52].toString().equals("")&&!baris[52].toString().equals("-")))&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[23].toString().equals("")&&!baris[25].toString().equals("")&&!baris[34].toString().equals("")&&!baris[44].toString().equals("")&&!baris[48].toString().equals("")&&!baris[50].toString().equals("")&&!baris[54].toString().equals("")&&!baris[71].toString().equals("")&&!baris[73].toString().equals("")&&(!(!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))||(!baris[56].toString().equals("")&&!baris[56].toString().equals("-")))&&!baris[74].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[55].toString().equals("")&&!baris[55].toString().equals("-"))&&!baris[56].toString().equals("")&&!baris[56].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[56].toString()).append("\"},");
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
                                    "\"id\": \""+baris[74].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"type\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"96180-5\"," +
                                                "\"display\": \"Psychology Evaluation Note\"" +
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
                                    "\"title\": \"Pengkajian Psikologi Klinis\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesis & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[25].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Psikologis\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[48].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Dinamika & Manifestasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[50].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pelaksanaan & Evaluasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[71].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[74].toString());
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Psikologi Klinis : "+e);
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
