package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionChecklistKriteriaMasukNICU extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(checklist_kriteria_masuk_nicu.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "checklist_kriteria_masuk_nicu.respirasi1,checklist_kriteria_masuk_nicu.id_observation_resp_1,checklist_kriteria_masuk_nicu.respirasi2,checklist_kriteria_masuk_nicu.id_observation_resp_2,"+
               "checklist_kriteria_masuk_nicu.respirasi3,checklist_kriteria_masuk_nicu.id_observation_resp_3,checklist_kriteria_masuk_nicu.respirasi4,checklist_kriteria_masuk_nicu.id_observation_resp_4,"+
               "checklist_kriteria_masuk_nicu.prematur1,checklist_kriteria_masuk_nicu.id_observation_prem_1,checklist_kriteria_masuk_nicu.prematur2,checklist_kriteria_masuk_nicu.id_observation_prem_2,"+
               "checklist_kriteria_masuk_nicu.prematur3,checklist_kriteria_masuk_nicu.id_observation_prem_3,checklist_kriteria_masuk_nicu.kardio1,checklist_kriteria_masuk_nicu.id_observation_kardio_1,"+
               "checklist_kriteria_masuk_nicu.kardio2,checklist_kriteria_masuk_nicu.id_observation_kardio_2,checklist_kriteria_masuk_nicu.kardio3,checklist_kriteria_masuk_nicu.id_observation_kardio_3,"+
               "checklist_kriteria_masuk_nicu.neuro1,checklist_kriteria_masuk_nicu.id_observation_neuro_1,checklist_kriteria_masuk_nicu.neuro2,checklist_kriteria_masuk_nicu.id_observation_neuro_2,"+
               "checklist_kriteria_masuk_nicu.neuro3,checklist_kriteria_masuk_nicu.id_observation_neuro_3,checklist_kriteria_masuk_nicu.metabolik1,checklist_kriteria_masuk_nicu.id_observation_metab_1,"+
               "checklist_kriteria_masuk_nicu.metabolik2,checklist_kriteria_masuk_nicu.id_observation_metab_2,checklist_kriteria_masuk_nicu.metabolik3,checklist_kriteria_masuk_nicu.id_observation_metab_3,"+
               "checklist_kriteria_masuk_nicu.kondisilain1,checklist_kriteria_masuk_nicu.id_observation_lain_1,checklist_kriteria_masuk_nicu.kondisilain2,checklist_kriteria_masuk_nicu.id_observation_lain_2,"+
               "checklist_kriteria_masuk_nicu.kondisilain3,checklist_kriteria_masuk_nicu.id_observation_lain_3,checklist_kriteria_masuk_nicu.kondisilain4,checklist_kriteria_masuk_nicu.id_observation_lain_4,"+
               "checklist_kriteria_masuk_nicu.keputusan,checklist_kriteria_masuk_nicu.id_careplan_keputusan,checklist_kriteria_masuk_nicu.keterangan,checklist_kriteria_masuk_nicu.id_observation_keterangan,"+
               "checklist_kriteria_masuk_nicu.id_composition "+
               "from reg_periksa inner join checklist_kriteria_masuk_nicu on reg_periksa.no_rawat=checklist_kriteria_masuk_nicu.no_rawat inner join pegawai on checklist_kriteria_masuk_nicu.nik=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where checklist_kriteria_masuk_nicu.tanggal between ? and ? "+
               "and checklist_kriteria_masuk_nicu.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("respirasi1"),rsdata.getString("id_observation_resp_1"),rsdata.getString("respirasi2"),
                        rsdata.getString("id_observation_resp_2"),rsdata.getString("respirasi3"),rsdata.getString("id_observation_resp_3"),rsdata.getString("respirasi4"),rsdata.getString("id_observation_resp_4"),
                        rsdata.getString("prematur1"),rsdata.getString("id_observation_prem_1"),rsdata.getString("prematur2"),rsdata.getString("id_observation_prem_2"),rsdata.getString("prematur3"),
                        rsdata.getString("id_observation_prem_3"),rsdata.getString("kardio1"),rsdata.getString("id_observation_kardio_1"),rsdata.getString("kardio2"),rsdata.getString("id_observation_kardio_2"),
                        rsdata.getString("kardio3"),rsdata.getString("id_observation_kardio_3"),rsdata.getString("neuro1"),rsdata.getString("id_observation_neuro_1"),rsdata.getString("neuro2"),
                        rsdata.getString("id_observation_neuro_2"),rsdata.getString("neuro3"),rsdata.getString("id_observation_neuro_3"),rsdata.getString("metabolik1"),rsdata.getString("id_observation_metab_1"),
                        rsdata.getString("metabolik2"),rsdata.getString("id_observation_metab_2"),rsdata.getString("metabolik3"),rsdata.getString("id_observation_metab_3"),rsdata.getString("kondisilain1"),
                        rsdata.getString("id_observation_lain_1"),rsdata.getString("kondisilain2"),rsdata.getString("id_observation_lain_2"),rsdata.getString("kondisilain3"),rsdata.getString("id_observation_lain_3"),
                        rsdata.getString("kondisilain4"),rsdata.getString("id_observation_lain_4"),rsdata.getString("keputusan"),rsdata.getString("id_careplan_keputusan"),rsdata.getString("keterangan"),
                        rsdata.getString("id_observation_keterangan"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Check List Kriteria Masuk NICU : "+e);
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

                //Respirasi 1
                if(baris[10].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Distres napas berat (grunting, retraksi, takipnea > 70x/menit)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[9].toString().equals("")?"-":baris[9].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_resp_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 1 : "+e);
                    }
                }

                //Respirasi 2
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"1023001\"," +
                                                "\"display\": \"Apnea\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Apnea berulang / apnea dengan bradikardia\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[11].toString().equals("")?"-":baris[11].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_resp_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 2 : "+e);
                    }
                }

                //Respirasi 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"47545007\"," +
                                                "\"display\": \"Continuous positive airway pressure ventilation treatment\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Kebutuhan CPAP atau ventilasi mekanik\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[13].toString().equals("")?"-":baris[13].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_resp_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 3 : "+e);
                    }
                }

                //Respirasi 4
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
                                                "\"code\": \"59408-5\"," +
                                                "\"display\": \"Oxygen saturation in Arterial blood by Pulse oximetry\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Saturasi O2 < 90% dengan oksigen suplementasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_resp_4=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 4 : "+e);
                    }
                }

                //Prematuritas 1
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
                                                "\"code\": \"8339-4\"," +
                                                "\"display\": \"Birth weight Measured\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Berat lahir < 2000 g (khususnya < 1500 g : VLBW)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[17].toString().equals("")?"-":baris[17].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_prem_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 1 : "+e);
                    }
                }

                //Prematuritas 2
                if(baris[20].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Usia kehamilan < 35 minggu (khususnya < 32 minggu)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[19].toString().equals("")?"-":baris[19].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_prem_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 2 : "+e);
                    }
                }

                //Prematuritas 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"386689009\"," +
                                                "\"display\": \"Hypothermia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Hipotermia (< 36 C) yang tidak membaik dengan penghangatan biasa\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[21].toString().equals("")?"-":baris[21].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_prem_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 3 : "+e);
                    }
                }

                //Kardiovaskular 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"27942005\"," +
                                                "\"display\": \"Shock\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Syok refrakter resusitasi awal\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_kardio_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskular 1 : "+e);
                    }
                }

                //Kardiovaskular 2
                if(baris[26].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                                "\"code\": \"48867003\"," +
                                                "\"display\": \"Bradycardia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Bradikardia berat (< 80x/menit)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[25].toString().equals("")?"-":baris[25].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_kardio_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskular 2 : "+e);
                    }
                }

                //Kardiovaskular 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"3415004\"," +
                                                "\"display\": \"Cyanosis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Sianosis sentral menetap\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[27].toString().equals("")?"-":baris[27].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_kardio_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskular 3 : "+e);
                    }
                }

                //Neurologi 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"91175000\"," +
                                                "\"display\": \"Seizure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - Kejang\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[29].toString().equals("")?"-":baris[29].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_neuro_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 1 : "+e);
                    }
                }

                //Neurologi 2
                if(baris[32].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - GCS / kesadaran bayi sangat rendah\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[31].toString().equals("")?"-":baris[31].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_neuro_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 2 : "+e);
                    }
                }

                //Neurologi 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"1144223007\"," +
                                                "\"display\": \"Neonatal hypoxic ischemic encephalopathy\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - Ensefalopati hipoksik iskemik sedang - berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[33].toString().equals("")?"-":baris[33].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_neuro_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[34]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 3 : "+e);
                    }
                }

                //Metabolik dan Infeksi 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"302866003\"," +
                                                "\"display\": \"Hypoglycemia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Hipoglikemia (< 40 mg/dL) atau hiperglikemia berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[35].toString().equals("")?"-":baris[35].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_metab_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Metabolik dan Infeksi 1 : "+e);
                    }
                }

                //Metabolik dan Infeksi 2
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"206376005\"," +
                                                "\"display\": \"Neonatal sepsis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Dugaan atau terkonfirmasi sepsis neonatal\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_metab_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[38]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Metabolik dan Infeksi 2 : "+e);
                    }
                }

                //Metabolik dan Infeksi 3
                if(baris[40].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                                "\"code\": \"59455009\"," +
                                                "\"display\": \"Metabolic acidosis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Asidosis metabolik berat (pH < 7,2)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[39].toString().equals("")?"-":baris[39].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_metab_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[40]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Metabolik dan Infeksi 3 : "+e);
                    }
                }

                //Kondisi Lain 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"276654001\"," +
                                                "\"display\": \"Congenital malformation\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Kelainan kongenital berat memerlukan stabilisasi intensif\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[41].toString().equals("")?"-":baris[41].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_lain_1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[42]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 1 : "+e);
                    }
                }

                //Kondisi Lain 2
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Dari ibu dengan riwayat komplikasi perinatal berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_lain_2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[44]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 2 : "+e);
                    }
                }

                //Kondisi Lain 3
                if(baris[46].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                                "\"code\": \"133899007\"," +
                                                "\"display\": \"Postoperative care\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Pasca operasi besar neonatus\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[45].toString().equals("")?"-":baris[45].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_lain_3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[46]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 3 : "+e);
                    }
                }

                //Kondisi Lain 4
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"387712008\"," +
                                                "\"display\": \"Neonatal jaundice\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Ikterus berat memerlukan fototerapi intensif atau transfusi tukar\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[47].toString().equals("")?"-":baris[47].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_lain_4=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[48]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 4 : "+e);
                    }
                }

                //Keterangan
                if(baris[52].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Keterangan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[51].toString().equals("")?"-":baris[51].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_observation_keterangan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[52]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keterangan : "+e);
                    }
                }

                //Keputusan Masuk NICU
                if((baris[50].toString().equals("")||baris[50].toString().equals("-"))&&(!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Keputusan Masuk NICU\"," +
                                    "\"description\": \""+baris[49].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_careplan_keputusan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[50]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Composition Check List Kriteria Masuk NICU
                if(!baris[10].toString().equals("")&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&!baris[40].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[46].toString().equals("")&&!baris[48].toString().equals("")&&!baris[52].toString().equals("")&&(!(!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))||(!baris[50].toString().equals("")&&!baris[50].toString().equals("-")))&&baris[53].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))&&!baris[50].toString().equals("")&&!baris[50].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[50].toString()).append("\"},");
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Check List Kriteria Masuk NICU\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Respirasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Prematuritas dan Berat Badan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kondisi Kardiovaskular\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Neurologi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Metabolik dan Infeksi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[40].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kondisi Lain\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[46].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[48].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Keterangan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[52].toString()+"\"}" +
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
                            if(simpanID("checklist_kriteria_masuk_nicu","no_rawat=? and tanggal=?","id_composition=?",3,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString()
                            })==true){
                                baris[53]=response.asText();
                            }
                        }
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Check List Kriteria Masuk NICU : "+e);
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

                //Respirasi 1
                if(!baris[10].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[10].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Distres napas berat (grunting, retraksi, takipnea > 70x/menit)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[9].toString().equals("")?"-":baris[9].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 1 : "+e);
                    }
                }

                //Respirasi 2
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"1023001\"," +
                                                "\"display\": \"Apnea\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Apnea berulang / apnea dengan bradikardia\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[11].toString().equals("")?"-":baris[11].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 2 : "+e);
                    }
                }

                //Respirasi 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"47545007\"," +
                                                "\"display\": \"Continuous positive airway pressure ventilation treatment\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Kebutuhan CPAP atau ventilasi mekanik\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[13].toString().equals("")?"-":baris[13].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi 3 : "+e);
                    }
                }

                //Respirasi 4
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
                                                "\"code\": \"59408-5\"," +
                                                "\"display\": \"Oxygen saturation in Arterial blood by Pulse oximetry\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Respirasi - Saturasi O2 < 90% dengan oksigen suplementasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Respirasi 4 : "+e);
                    }
                }

                //Prematuritas 1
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
                                                "\"code\": \"8339-4\"," +
                                                "\"display\": \"Birth weight Measured\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Berat lahir < 2000 g (khususnya < 1500 g : VLBW)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[17].toString().equals("")?"-":baris[17].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 1 : "+e);
                    }
                }

                //Prematuritas 2
                if(!baris[20].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[20].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Usia kehamilan < 35 minggu (khususnya < 32 minggu)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[19].toString().equals("")?"-":baris[19].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 2 : "+e);
                    }
                }

                //Prematuritas 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"386689009\"," +
                                                "\"display\": \"Hypothermia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Prematuritas - Hipotermia (< 36 C) yang tidak membaik dengan penghangatan biasa\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[21].toString().equals("")?"-":baris[21].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Prematuritas 3 : "+e);
                    }
                }

                //Kardiovaskular 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"27942005\"," +
                                                "\"display\": \"Shock\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Syok refrakter resusitasi awal\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Kardiovaskular 1 : "+e);
                    }
                }

                //Kardiovaskular 2
                if(!baris[26].toString().equals("")){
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
                                                "\"code\": \"48867003\"," +
                                                "\"display\": \"Bradycardia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Bradikardia berat (< 80x/menit)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[25].toString().equals("")?"-":baris[25].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[26].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskular 2 : "+e);
                    }
                }

                //Kardiovaskular 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"3415004\"," +
                                                "\"display\": \"Cyanosis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kardiovaskular - Sianosis sentral menetap\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[27].toString().equals("")?"-":baris[27].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kardiovaskular 3 : "+e);
                    }
                }

                //Neurologi 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"91175000\"," +
                                                "\"display\": \"Seizure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - Kejang\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[29].toString().equals("")?"-":baris[29].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 1 : "+e);
                    }
                }

                //Neurologi 2
                if(!baris[32].toString().equals("")){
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
                                                    "\"code\": \"exam\"," +
                                                    "\"display\": \"Exam\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - GCS / kesadaran bayi sangat rendah\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[31].toString().equals("")?"-":baris[31].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[32].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 2 : "+e);
                    }
                }

                //Neurologi 3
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"1144223007\"," +
                                                "\"display\": \"Neonatal hypoxic ischemic encephalopathy\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Neurologi - Ensefalopati hipoksik iskemik sedang - berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[33].toString().equals("")?"-":baris[33].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[34].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Neurologi 3 : "+e);
                    }
                }

                //Metabolik dan Infeksi 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"302866003\"," +
                                                "\"display\": \"Hypoglycemia\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Hipoglikemia (< 40 mg/dL) atau hiperglikemia berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[35].toString().equals("")?"-":baris[35].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Metabolik dan Infeksi 1 : "+e);
                    }
                }

                //Metabolik dan Infeksi 2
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"206376005\"," +
                                                "\"display\": \"Neonatal sepsis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Dugaan atau terkonfirmasi sepsis neonatal\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Metabolik dan Infeksi 2 : "+e);
                    }
                }

                //Metabolik dan Infeksi 3
                if(!baris[40].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[40].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                                "\"code\": \"59455009\"," +
                                                "\"display\": \"Metabolic acidosis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Metabolik dan Infeksi - Asidosis metabolik berat (pH < 7,2)\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[39].toString().equals("")?"-":baris[39].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[40].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Metabolik dan Infeksi 3 : "+e);
                    }
                }

                //Kondisi Lain 1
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"276654001\"," +
                                                "\"display\": \"Congenital malformation\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Kelainan kongenital berat memerlukan stabilisasi intensif\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[41].toString().equals("")?"-":baris[41].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[42].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 1 : "+e);
                    }
                }

                //Kondisi Lain 2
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Dari ibu dengan riwayat komplikasi perinatal berat\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Kondisi Lain 2 : "+e);
                    }
                }

                //Kondisi Lain 3
                if(!baris[46].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[46].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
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
                                                "\"code\": \"133899007\"," +
                                                "\"display\": \"Postoperative care\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Pasca operasi besar neonatus\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[45].toString().equals("")?"-":baris[45].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[46].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 3 : "+e);
                    }
                }

                //Kondisi Lain 4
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"387712008\"," +
                                                "\"display\": \"Neonatal jaundice\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Check List Kriteria Masuk NICU - Kondisi Lain - Ikterus berat memerlukan fototerapi intensif atau transfusi tukar\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[47].toString().equals("")?"-":baris[47].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[48].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kondisi Lain 4 : "+e);
                    }
                }

                //Keterangan
                if(!baris[52].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[52].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"exam\"," +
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
                                        "\"text\": \"Check List Kriteria Masuk NICU - Keterangan\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[51].toString().equals("")?"-":baris[51].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[52].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keterangan : "+e);
                    }
                }

                //Keputusan Masuk NICU
                if(!baris[50].toString().equals("")&&!baris[50].toString().equals("-")&&(!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[50].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Keputusan Masuk NICU\"," +
                                    "\"description\": \""+baris[49].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                        json=kirimUbah("CarePlan",baris[50].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Composition Check List Kriteria Masuk NICU
                if(!baris[10].toString().equals("")&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&!baris[40].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[46].toString().equals("")&&!baris[48].toString().equals("")&&!baris[52].toString().equals("")&&(!(!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))||(!baris[50].toString().equals("")&&!baris[50].toString().equals("-")))&&!baris[53].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[49].toString().equals("")&&!baris[49].toString().equals("-"))&&!baris[50].toString().equals("")&&!baris[50].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[50].toString()).append("\"},");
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
                                    "\"id\": \""+baris[53].toString()+"\"," +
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
                                    "\"title\": \"Check List Kriteria Masuk NICU\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Respirasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Prematuritas dan Berat Badan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kondisi Kardiovaskular\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Neurologi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Metabolik dan Infeksi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[40].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kondisi Lain\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[46].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[48].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Keterangan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[52].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[53].toString());
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Check List Kriteria Masuk NICU : "+e);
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
