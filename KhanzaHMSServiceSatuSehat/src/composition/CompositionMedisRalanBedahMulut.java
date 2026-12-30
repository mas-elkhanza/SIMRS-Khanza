package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionMedisRalanBedahMulut extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_medis_ralan_bedah_mulut.tanggal,"+
               "penilaian_medis_ralan_bedah_mulut.anamnesis,penilaian_medis_ralan_bedah_mulut.hubungan,penilaian_medis_ralan_bedah_mulut.id_observation_anamnesis,"+
               "penilaian_medis_ralan_bedah_mulut.keluhan_utama,penilaian_medis_ralan_bedah_mulut.id_observation_keluhan_utama,penilaian_medis_ralan_bedah_mulut.rps,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_rps,penilaian_medis_ralan_bedah_mulut.rpk,penilaian_medis_ralan_bedah_mulut.id_observation_rpk,penilaian_medis_ralan_bedah_mulut.alergi,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_alergi,penilaian_medis_ralan_bedah_mulut.keadaan,penilaian_medis_ralan_bedah_mulut.kesadaran,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_keadaan,penilaian_medis_ralan_bedah_mulut.nyeri,penilaian_medis_ralan_bedah_mulut.id_observation_nyeri,penilaian_medis_ralan_bedah_mulut.td,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_td,penilaian_medis_ralan_bedah_mulut.nadi,penilaian_medis_ralan_bedah_mulut.id_observation_nadi,penilaian_medis_ralan_bedah_mulut.rr,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_rr,penilaian_medis_ralan_bedah_mulut.suhu,penilaian_medis_ralan_bedah_mulut.id_observation_suhu,penilaian_medis_ralan_bedah_mulut.bb,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_bb,penilaian_medis_ralan_bedah_mulut.tb,penilaian_medis_ralan_bedah_mulut.id_observation_tb,penilaian_medis_ralan_bedah_mulut.status_nutrisi,"+
               "penilaian_medis_ralan_bedah_mulut.id_observation_status_nutrisi,penilaian_medis_ralan_bedah_mulut.kulit,penilaian_medis_ralan_bedah_mulut.keterangan_kulit,"+
               "penilaian_medis_ralan_bedah_mulut.kepala,penilaian_medis_ralan_bedah_mulut.keterangan_kepala,penilaian_medis_ralan_bedah_mulut.mata,penilaian_medis_ralan_bedah_mulut.keterangan_mata,"+
               "penilaian_medis_ralan_bedah_mulut.leher,penilaian_medis_ralan_bedah_mulut.keterangan_leher,penilaian_medis_ralan_bedah_mulut.kelenjar,penilaian_medis_ralan_bedah_mulut.keterangan_kelenjar,"+
               "penilaian_medis_ralan_bedah_mulut.dada,penilaian_medis_ralan_bedah_mulut.keterangan_dada,penilaian_medis_ralan_bedah_mulut.perut,penilaian_medis_ralan_bedah_mulut.keterangan_perut,"+
               "penilaian_medis_ralan_bedah_mulut.ekstremitas,penilaian_medis_ralan_bedah_mulut.keterangan_ekstremitas,penilaian_medis_ralan_bedah_mulut.id_observation_fisik,"+
               "penilaian_medis_ralan_bedah_mulut.wajah,penilaian_medis_ralan_bedah_mulut.id_observation_wajah,penilaian_medis_ralan_bedah_mulut.intra,penilaian_medis_ralan_bedah_mulut.id_observation_intra,"+
               "penilaian_medis_ralan_bedah_mulut.gigigeligi,penilaian_medis_ralan_bedah_mulut.id_observation_gigigeligi,penilaian_medis_ralan_bedah_mulut.lab,penilaian_medis_ralan_bedah_mulut.rad,"+
               "penilaian_medis_ralan_bedah_mulut.penunjang,penilaian_medis_ralan_bedah_mulut.id_observation_penunjang,penilaian_medis_ralan_bedah_mulut.diagnosis,"+
               "penilaian_medis_ralan_bedah_mulut.id_condition_diagnosis,penilaian_medis_ralan_bedah_mulut.diagnosis2,penilaian_medis_ralan_bedah_mulut.id_condition_diagnosis2,"+
               "penilaian_medis_ralan_bedah_mulut.permasalahan,penilaian_medis_ralan_bedah_mulut.id_observation_permasalahan,penilaian_medis_ralan_bedah_mulut.terapi,"+
               "penilaian_medis_ralan_bedah_mulut.id_careplan_terapi,penilaian_medis_ralan_bedah_mulut.tindakan,penilaian_medis_ralan_bedah_mulut.id_observation_tindakan,"+
               "penilaian_medis_ralan_bedah_mulut.edukasi,penilaian_medis_ralan_bedah_mulut.id_communication_edukasi,penilaian_medis_ralan_bedah_mulut.id_composition "+
               "from reg_periksa inner join penilaian_medis_ralan_bedah_mulut on reg_periksa.no_rawat=penilaian_medis_ralan_bedah_mulut.no_rawat inner join pegawai on penilaian_medis_ralan_bedah_mulut.kd_dokter=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_medis_ralan_bedah_mulut.tanggal between ? and ? "+
               "and penilaian_medis_ralan_bedah_mulut.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("anamnesis"),rsdata.getString("hubungan"),rsdata.getString("id_observation_anamnesis"),rsdata.getString("keluhan_utama"),
                        rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("rps"),rsdata.getString("id_observation_rps"),rsdata.getString("rpk"),rsdata.getString("id_observation_rpk"),
                        rsdata.getString("alergi"),rsdata.getString("id_observation_alergi"),rsdata.getString("keadaan"),rsdata.getString("kesadaran"),rsdata.getString("id_observation_keadaan"),rsdata.getString("nyeri"),
                        rsdata.getString("id_observation_nyeri"),rsdata.getString("td"),rsdata.getString("id_observation_td"),rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),rsdata.getString("rr"),
                        rsdata.getString("id_observation_rr"),rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("bb"),rsdata.getString("id_observation_bb"),rsdata.getString("tb"),
                        rsdata.getString("id_observation_tb"),rsdata.getString("status_nutrisi"),rsdata.getString("id_observation_status_nutrisi"),rsdata.getString("kulit"),rsdata.getString("keterangan_kulit"),
                        rsdata.getString("kepala"),rsdata.getString("keterangan_kepala"),rsdata.getString("mata"),rsdata.getString("keterangan_mata"),rsdata.getString("leher"),rsdata.getString("keterangan_leher"),
                        rsdata.getString("kelenjar"),rsdata.getString("keterangan_kelenjar"),rsdata.getString("dada"),rsdata.getString("keterangan_dada"),rsdata.getString("perut"),rsdata.getString("keterangan_perut"),
                        rsdata.getString("ekstremitas"),rsdata.getString("keterangan_ekstremitas"),rsdata.getString("id_observation_fisik"),rsdata.getString("wajah"),rsdata.getString("id_observation_wajah"),
                        rsdata.getString("intra"),rsdata.getString("id_observation_intra"),rsdata.getString("gigigeligi"),rsdata.getString("id_observation_gigigeligi"),rsdata.getString("lab"),rsdata.getString("rad"),
                        rsdata.getString("penunjang"),rsdata.getString("id_observation_penunjang"),rsdata.getString("diagnosis"),rsdata.getString("id_condition_diagnosis"),rsdata.getString("diagnosis2"),
                        rsdata.getString("id_condition_diagnosis2"),rsdata.getString("permasalahan"),rsdata.getString("id_observation_permasalahan"),rsdata.getString("terapi"),rsdata.getString("id_careplan_terapi"),
                        rsdata.getString("tindakan"),rsdata.getString("id_observation_tindakan"),rsdata.getString("edukasi"),rsdata.getString("id_communication_edukasi"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Awal Medis Rawat Jalan Bedah Mulut : "+e);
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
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
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+(baris[10].toString().equals("")?"":", Hubungan : "+baris[10].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_anamnesis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[11]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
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
                                    "\"valueString\": \""+((baris[12].toString().equals("")?"-":baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[13]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Sekarang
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[14].toString().equals("")?"-":baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_rps=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[16].toString().equals("")?"-":baris[16].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Alergi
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Keadaan Umum
                if(baris[22].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Keadaan Umum dan Kesadaran\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keadaan Umum : "+baris[20].toString()+", "+"Kesadaran : "+baris[21].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_keadaan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keadaan Umum : "+e);
                    }
                }

                //Nyeri
                if(baris[24].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"72514-3\"," +
                                                "\"display\": \"Pain severity - 0-10 verbal numeric rating [Score] - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Nyeri\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[23].toString().equals("")?"-":baris[23].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nyeri : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[26].toString().equals("")&&SatuSehatNilai.tensi(baris[25].toString())){
                    arrSplit = baris[25].toString().split("/");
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_td=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(baris[28].toString().equals("")&&!SatuSehatNilai.angka(baris[27].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[27].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(baris[30].toString().equals("")&&!SatuSehatNilai.angka(baris[29].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[29].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_rr=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
                if(baris[32].toString().equals("")&&!SatuSehatNilai.angka(baris[31].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[31].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Berat Badan
                if(baris[34].toString().equals("")&&!SatuSehatNilai.angka(baris[33].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[33].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_bb=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[34]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(baris[36].toString().equals("")&&!SatuSehatNilai.angka(baris[35].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[35].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_tb=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Status Nutrisi
                if(baris[38].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Status Nutrisi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[37].toString().equals("")?"-":baris[37].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_status_nutrisi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[38]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Nutrisi : "+e);
                    }
                }

                //Pemeriksaan Fisik
                if(baris[55].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Pemeriksaan Fisik\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kulit : "+baris[39].toString()+(baris[40].toString().equals("")?"":", "+baris[40].toString())+", "+"Kepala : "+baris[41].toString()+(baris[42].toString().equals("")?"":", "+baris[42].toString())+", "+"Mata : "+baris[43].toString()+(baris[44].toString().equals("")?"":", "+baris[44].toString())+", "+"Leher : "+baris[45].toString()+(baris[46].toString().equals("")?"":", "+baris[46].toString())+", "+"Kelenjar Limfe : "+baris[47].toString()+(baris[48].toString().equals("")?"":", "+baris[48].toString())+", "+"Dada : "+baris[49].toString()+(baris[50].toString().equals("")?"":", "+baris[50].toString())+", "+"Perut : "+baris[51].toString()+(baris[52].toString().equals("")?"":", "+baris[52].toString())+", "+"Ekstremitas : "+baris[53].toString()+(baris[54].toString().equals("")?"":", "+baris[54].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_fisik=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[55]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Fisik : "+e);
                    }
                }

                //Wajah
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Wajah\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[56].toString().equals("")?"-":baris[56].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_wajah=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[57]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Wajah : "+e);
                    }
                }

                //Intra Oral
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Intra Oral\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_intra=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[59]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Intra Oral : "+e);
                    }
                }

                //Gigi Geligi
                if(baris[61].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Gigi Geligi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[60].toString().equals("")?"-":baris[60].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_gigigeligi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[61]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Gigi Geligi : "+e);
                    }
                }

                //Pemeriksaan Penunjang
                if(baris[65].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Pemeriksaan Penunjang\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Laborat : "+baris[62].toString()+", "+"Radiologi : "+baris[63].toString()+", "+"Penunjang Lainnya : "+baris[64].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_penunjang=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[65]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Penunjang : "+e);
                    }
                }

                //Permasalahan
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Permasalahan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[70].toString().equals("")?"-":baris[70].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_permasalahan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[71]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Permasalahan : "+e);
                    }
                }

                //Tindakan
                if(baris[75].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"18776-5\"," +
                                                "\"display\": \"Plan of Care Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tindakan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[74].toString().equals("")?"-":baris[74].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_observation_tindakan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[75]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Edukasi
                if(baris[77].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Communication\"," +
                                    "\"status\": \"completed\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/communication-category\"," +
                                                    "\"code\": \"instruction\"," +
                                                    "\"display\": \"Instruction\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recipient\": [" +
                                        "{" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}" +
                                    "]," +
                                    "\"sender\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"payload\": [" +
                                        "{" +
                                            "\"contentString\": \""+((baris[76].toString().equals("")?"-":baris[76].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimBaru("Communication");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_communication_edukasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[77]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Terapi Rawat Jalan Bedah Mulut
                if((baris[73].toString().equals("")||baris[73].toString().equals("-"))&&(!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Terapi Rawat Jalan Bedah Mulut\"," +
                                    "\"description\": \""+baris[72].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_careplan_terapi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[73]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosis
                if((baris[67].toString().equals("")||baris[67].toString().equals("-"))&&(!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))){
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
                                        "\"text\": \""+baris[66].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_condition_diagnosis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[67]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis : "+e);
                    }
                }
                if((!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))&&!baris[67].toString().equals("")&&!baris[67].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[67].toString()).append("\"},");
                }

                //Diagnosis Sekunder
                if((baris[69].toString().equals("")||baris[69].toString().equals("-"))&&(!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))){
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
                                        "\"text\": \""+baris[68].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_condition_diagnosis2=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[69]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Sekunder : "+e);
                    }
                }
                if((!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))&&!baris[69].toString().equals("")&&!baris[69].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[69].toString()).append("\"},");
                }

                //Composition Pengkajian Awal Medis Rawat Jalan Bedah Mulut
                if((!(!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))||(!baris[67].toString().equals("")&&!baris[67].toString().equals("-")))&&(!(!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))||(!baris[69].toString().equals("")&&!baris[69].toString().equals("-")))&&!baris[11].toString().equals("")&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[38].toString().equals("")&&!baris[55].toString().equals("")&&!baris[57].toString().equals("")&&!baris[59].toString().equals("")&&!baris[61].toString().equals("")&&!baris[65].toString().equals("")&&!baris[71].toString().equals("")&&!baris[75].toString().equals("")&&!baris[77].toString().equals("")&&(!(!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))||(!baris[73].toString().equals("")&&!baris[73].toString().equals("-")))&&baris[78].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[26].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(!baris[28].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[28].toString()).append("\"},");
                        }
                        if(!baris[30].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[30].toString()).append("\"},");
                        }
                        if(!baris[32].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[32].toString()).append("\"},");
                        }
                        if(!baris[34].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[34].toString()).append("\"},");
                        }
                        if(!baris[36].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[36].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))&&!baris[73].toString().equals("")&&!baris[73].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[73].toString()).append("\"},");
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
                                                "\"code\": \"34108-1\"," +
                                                "\"display\": \"Outpatient Note\"" +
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
                                    "\"title\": \"Pengkajian Awal Medis Rawat Jalan Bedah Mulut\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[55].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[61].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[65].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Permasalahan, Tindakan dan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[71].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[75].toString()+"\"}," +
                                                "{\"reference\": \"Communication/"+baris[77].toString()+"\"}" +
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
                            if(simpanID("penilaian_medis_ralan_bedah_mulut","no_rawat=?","id_composition=?",2,new String[]{
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[78]=response.asText();
                            }
                        }
                        iyembuilder=null;
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Awal Medis Rawat Jalan Bedah Mulut : "+e);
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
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
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+(baris[10].toString().equals("")?"":", Hubungan : "+baris[10].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[11].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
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
                                    "\"valueString\": \""+((baris[12].toString().equals("")?"-":baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[13].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Sekarang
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[14].toString().equals("")?"-":baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[16].toString().equals("")?"-":baris[16].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Alergi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[18].toString().equals("")?"-":baris[18].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Keadaan Umum
                if(!baris[22].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[22].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Keadaan Umum dan Kesadaran\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Keadaan Umum : "+baris[20].toString()+", "+"Kesadaran : "+baris[21].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keadaan Umum : "+e);
                    }
                }

                //Nyeri
                if(!baris[24].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[24].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"72514-3\"," +
                                                "\"display\": \"Pain severity - 0-10 verbal numeric rating [Score] - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Nyeri\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[23].toString().equals("")?"-":baris[23].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[24].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nyeri : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[26].toString().equals("")&&SatuSehatNilai.tensi(baris[25].toString())){
                    arrSplit = baris[25].toString().split("/");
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
                                    "\"id\": \""+baris[26].toString()+"\"," +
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
                        json=kirimUbah("Observation",baris[26].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(!baris[28].toString().equals("")&&!SatuSehatNilai.angka(baris[27].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[27].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(!baris[30].toString().equals("")&&!SatuSehatNilai.angka(baris[29].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[29].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
                if(!baris[32].toString().equals("")&&!SatuSehatNilai.angka(baris[31].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[32].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[31].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[32].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Berat Badan
                if(!baris[34].toString().equals("")&&!SatuSehatNilai.angka(baris[33].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[33].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[34].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(!baris[36].toString().equals("")&&!SatuSehatNilai.angka(baris[35].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[35].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //Status Nutrisi
                if(!baris[38].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[38].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Status Nutrisi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[37].toString().equals("")?"-":baris[37].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[38].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Nutrisi : "+e);
                    }
                }

                //Pemeriksaan Fisik
                if(!baris[55].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[55].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Pemeriksaan Fisik\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Kulit : "+baris[39].toString()+(baris[40].toString().equals("")?"":", "+baris[40].toString())+", "+"Kepala : "+baris[41].toString()+(baris[42].toString().equals("")?"":", "+baris[42].toString())+", "+"Mata : "+baris[43].toString()+(baris[44].toString().equals("")?"":", "+baris[44].toString())+", "+"Leher : "+baris[45].toString()+(baris[46].toString().equals("")?"":", "+baris[46].toString())+", "+"Kelenjar Limfe : "+baris[47].toString()+(baris[48].toString().equals("")?"":", "+baris[48].toString())+", "+"Dada : "+baris[49].toString()+(baris[50].toString().equals("")?"":", "+baris[50].toString())+", "+"Perut : "+baris[51].toString()+(baris[52].toString().equals("")?"":", "+baris[52].toString())+", "+"Ekstremitas : "+baris[53].toString()+(baris[54].toString().equals("")?"":", "+baris[54].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[55].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Fisik : "+e);
                    }
                }

                //Wajah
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Wajah\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[56].toString().equals("")?"-":baris[56].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[57].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Wajah : "+e);
                    }
                }

                //Intra Oral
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Intra Oral\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Intra Oral : "+e);
                    }
                }

                //Gigi Geligi
                if(!baris[61].toString().equals("")){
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Gigi Geligi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[60].toString().equals("")?"-":baris[60].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[61].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Gigi Geligi : "+e);
                    }
                }

                //Pemeriksaan Penunjang
                if(!baris[65].toString().equals("")){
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
                                                "\"code\": \"30954-2\"," +
                                                "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Penunjang\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Laborat : "+baris[62].toString()+", "+"Radiologi : "+baris[63].toString()+", "+"Penunjang Lainnya : "+baris[64].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[65].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Penunjang : "+e);
                    }
                }

                //Permasalahan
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
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Permasalahan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[70].toString().equals("")?"-":baris[70].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[71].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Permasalahan : "+e);
                    }
                }

                //Tindakan
                if(!baris[75].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[75].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"18776-5\"," +
                                                "\"display\": \"Plan of Care Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tindakan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[74].toString().equals("")?"-":baris[74].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[75].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Edukasi
                if(!baris[77].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Communication\"," +
                                    "\"id\": \""+baris[77].toString()+"\"," +
                                    "\"status\": \"completed\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/communication-category\"," +
                                                    "\"code\": \"instruction\"," +
                                                    "\"display\": \"Instruction\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recipient\": [" +
                                        "{" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}" +
                                    "]," +
                                    "\"sender\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"payload\": [" +
                                        "{" +
                                            "\"contentString\": \""+((baris[76].toString().equals("")?"-":baris[76].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimUbah("Communication",baris[77].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Terapi Rawat Jalan Bedah Mulut
                if(!baris[73].toString().equals("")&&!baris[73].toString().equals("-")&&(!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[73].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Terapi Rawat Jalan Bedah Mulut\"," +
                                    "\"description\": \""+baris[72].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                        json=kirimUbah("CarePlan",baris[73].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosis
                if(!baris[67].toString().equals("")&&!baris[67].toString().equals("-")&&(!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[67].toString()+"\"," +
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
                                        "\"text\": \""+baris[66].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                        json=kirimUbah("Condition",baris[67].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis : "+e);
                    }
                }
                if((!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))&&!baris[67].toString().equals("")&&!baris[67].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[67].toString()).append("\"},");
                }

                //Diagnosis Sekunder
                if(!baris[69].toString().equals("")&&!baris[69].toString().equals("-")&&(!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[69].toString()+"\"," +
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
                                        "\"text\": \""+baris[68].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                        json=kirimUbah("Condition",baris[69].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Sekunder : "+e);
                    }
                }
                if((!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))&&!baris[69].toString().equals("")&&!baris[69].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[69].toString()).append("\"},");
                }

                //Composition Pengkajian Awal Medis Rawat Jalan Bedah Mulut
                if((!(!baris[66].toString().equals("")&&!baris[66].toString().equals("-"))||(!baris[67].toString().equals("")&&!baris[67].toString().equals("-")))&&(!(!baris[68].toString().equals("")&&!baris[68].toString().equals("-"))||(!baris[69].toString().equals("")&&!baris[69].toString().equals("-")))&&!baris[11].toString().equals("")&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[38].toString().equals("")&&!baris[55].toString().equals("")&&!baris[57].toString().equals("")&&!baris[59].toString().equals("")&&!baris[61].toString().equals("")&&!baris[65].toString().equals("")&&!baris[71].toString().equals("")&&!baris[75].toString().equals("")&&!baris[77].toString().equals("")&&(!(!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))||(!baris[73].toString().equals("")&&!baris[73].toString().equals("-")))&&!baris[78].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[26].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(!baris[28].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[28].toString()).append("\"},");
                        }
                        if(!baris[30].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[30].toString()).append("\"},");
                        }
                        if(!baris[32].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[32].toString()).append("\"},");
                        }
                        if(!baris[34].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[34].toString()).append("\"},");
                        }
                        if(!baris[36].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[36].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[72].toString().equals("")&&!baris[72].toString().equals("-"))&&!baris[73].toString().equals("")&&!baris[73].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[73].toString()).append("\"},");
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
                                    "\"id\": \""+baris[78].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"type\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34108-1\"," +
                                                "\"display\": \"Outpatient Note\"" +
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
                                    "\"title\": \"Pengkajian Awal Medis Rawat Jalan Bedah Mulut\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemeriksaan Fisik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[55].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[59].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[61].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[65].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Permasalahan, Tindakan dan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[71].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[75].toString()+"\"}," +
                                                "{\"reference\": \"Communication/"+baris[77].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[78].toString());
                        iyembuilder=null;
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Awal Medis Rawat Jalan Bedah Mulut : "+e);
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
