package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionCatatanADIMEGizi extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(catatan_adime_gizi.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "catatan_adime_gizi.diagnosis,catatan_adime_gizi.id_condition_diagnosis,catatan_adime_gizi.asesmen,catatan_adime_gizi.id_observation_asesmen,catatan_adime_gizi.monitoring,"+
               "catatan_adime_gizi.id_observation_monitoring,catatan_adime_gizi.evaluasi,catatan_adime_gizi.id_observation_evaluasi,ifnull((select petugas.nama from petugas where petugas.nip=catatan_adime_gizi.nip),'') as nip,catatan_adime_gizi.id_observation_petugas,"+
               "catatan_adime_gizi.intervensi,catatan_adime_gizi.instruksi,catatan_adime_gizi.id_nutritionorder,catatan_adime_gizi.id_composition "+
               "from reg_periksa inner join catatan_adime_gizi on reg_periksa.no_rawat=catatan_adime_gizi.no_rawat inner join pegawai on catatan_adime_gizi.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where catatan_adime_gizi.tanggal between ? and ? "+
               "and catatan_adime_gizi.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("diagnosis"),rsdata.getString("id_condition_diagnosis"),rsdata.getString("asesmen"),
                        rsdata.getString("id_observation_asesmen"),rsdata.getString("monitoring"),rsdata.getString("id_observation_monitoring"),rsdata.getString("evaluasi"),rsdata.getString("id_observation_evaluasi"),
                        rsdata.getString("nip"),rsdata.getString("id_observation_petugas"),rsdata.getString("intervensi"),rsdata.getString("instruksi"),rsdata.getString("id_nutritionorder"),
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
            System.out.println("Notifikasi Catatan ADIME Gizi : "+e);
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

                //Asesmen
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
                                                "\"code\": \"96135-9\"," +
                                                "\"display\": \"Nutrition and Dietetics Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Asesmen\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_observation_asesmen=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Asesmen : "+e);
                    }
                }

                //Monitoring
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Monitoring\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_observation_monitoring=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Monitoring : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Evaluasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_observation_evaluasi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Ahli Gizi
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"159033005\"," +
                                                "\"display\": \"Dietitian\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Ahli Gizi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_observation_petugas=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Ahli Gizi : "+e);
                    }
                }

                //Intervensi dan Instruksi Gizi
                if((baris[21].toString().equals("")||baris[21].toString().equals("-"))&&((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"NutritionOrder\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"proposal\"," +
                                    "\"patient\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"encounter\": {"+
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"dateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"orderer\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"oralDiet\": {"+
                                        "\"instruction\": \""+((baris[19].toString().equals("")?"":"Intervensi : "+baris[19].toString()+"; ")+(baris[20].toString().equals("")?"":"Instruksi : "+baris[20].toString()+"; ")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\""+
                                    "}" +
                               "}";
                        json=kirimBaru("NutritionOrder");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_nutritionorder=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Intervensi dan Instruksi Gizi : "+e);
                    }
                }

                //Diagnosis Gizi
                if((baris[10].toString().equals("")||baris[10].toString().equals("-"))&&(!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))){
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
                                        "\"text\": \""+baris[9].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_condition_diagnosis=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Gizi : "+e);
                    }
                }
                if((!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))&&!baris[10].toString().equals("")&&!baris[10].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[10].toString()).append("\"},");
                }

                //Composition Catatan ADIME Gizi
                if((!(!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))||(!baris[10].toString().equals("")&&!baris[10].toString().equals("-")))&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&(!((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))||(!baris[21].toString().equals("")&&!baris[21].toString().equals("-")))&&baris[22].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if(((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))&&!baris[21].toString().equals("")&&!baris[21].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"NutritionOrder/").append(baris[21].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Intervensi dan Instruksi Gizi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                                "\"code\": \"78481-9\"," +
                                                "\"display\": \"Nutrition and Dietetics Progress Note\"" +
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
                                    "\"title\": \"Catatan ADIME Gizi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Asesmen\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Monitoring dan Evaluasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Ahli Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}" +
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
                            if(simpanID("catatan_adime_gizi","no_rawat=? and tanggal=?","id_composition=?",3,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString()
                            })==true){
                                baris[22]=response.asText();
                            }
                        }
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan ADIME Gizi : "+e);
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

                //Asesmen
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
                                                "\"code\": \"96135-9\"," +
                                                "\"display\": \"Nutrition and Dietetics Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Asesmen\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Asesmen : "+e);
                    }
                }

                //Monitoring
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Monitoring\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Monitoring : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Evaluasi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Ahli Gizi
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"159033005\"," +
                                                "\"display\": \"Dietitian\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Catatan ADIME Gizi - Ahli Gizi\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"performer\": [" +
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
                        System.out.println("Notifikasi Ahli Gizi : "+e);
                    }
                }

                //Intervensi dan Instruksi Gizi
                if(!baris[21].toString().equals("")&&!baris[21].toString().equals("-")&&((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"NutritionOrder\"," +
                                    "\"id\": \""+baris[21].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"proposal\"," +
                                    "\"patient\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"encounter\": {"+
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"dateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"orderer\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"oralDiet\": {"+
                                        "\"instruction\": \""+((baris[19].toString().equals("")?"":"Intervensi : "+baris[19].toString()+"; ")+(baris[20].toString().equals("")?"":"Instruksi : "+baris[20].toString()+"; ")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\""+
                                    "}" +
                               "}";
                        json=kirimUbah("NutritionOrder",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Intervensi dan Instruksi Gizi : "+e);
                    }
                }

                //Diagnosis Gizi
                if(!baris[10].toString().equals("")&&!baris[10].toString().equals("-")&&(!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[10].toString()+"\"," +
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
                                        "\"text\": \""+baris[9].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                        json=kirimUbah("Condition",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Gizi : "+e);
                    }
                }
                if((!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))&&!baris[10].toString().equals("")&&!baris[10].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[10].toString()).append("\"},");
                }

                //Composition Catatan ADIME Gizi
                if((!(!baris[9].toString().equals("")&&!baris[9].toString().equals("-"))||(!baris[10].toString().equals("")&&!baris[10].toString().equals("-")))&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&(!((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))||(!baris[21].toString().equals("")&&!baris[21].toString().equals("-")))&&!baris[22].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if(((!baris[19].toString().equals("")&&!baris[19].toString().equals("-"))||(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")))&&!baris[21].toString().equals("")&&!baris[21].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"NutritionOrder/").append(baris[21].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Intervensi dan Instruksi Gizi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                    "\"id\": \""+baris[22].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"type\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"78481-9\"," +
                                                "\"display\": \"Nutrition and Dietetics Progress Note\"" +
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
                                    "\"title\": \"Catatan ADIME Gizi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Asesmen\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Monitoring dan Evaluasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Ahli Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[22].toString());
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan ADIME Gizi : "+e);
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
