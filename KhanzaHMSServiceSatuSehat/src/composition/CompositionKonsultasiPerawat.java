package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionKonsultasiPerawat extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,"+
               "date_format(konsultasi_perawat.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,konsultasi_perawat.no_permintaan,pegawai2.nama as nama_dikonsuli,pegawai2.no_ktp as ktp_dikonsuli,"+
               "konsultasi_perawat.situation,konsultasi_perawat.background,konsultasi_perawat.assessment,konsultasi_perawat.recomendation,"+
               "ifnull(date_format(jawaban_konsultasi_perawat.tanggal,'%Y-%m-%d %H:%i:%s'),'') as tanggal_jawaban,ifnull(jawaban_konsultasi_perawat.respon,'') as respon,"+
               "ifnull(jawaban_konsultasi_perawat.instruksi,'') as instruksi,ifnull(jawaban_konsultasi_perawat.rencana,'') as rencana,"+
               "konsultasi_perawat.id_procedure,konsultasi_perawat.id_composition,konsultasi_perawat.id_service_request,"+
               "ifnull(jawaban_konsultasi_perawat.id_careplan_instruksi,'') as id_careplan_instruksi,ifnull(jawaban_konsultasi_perawat.id_careplan_rencana,'') as id_careplan_rencana "+
               "from reg_periksa inner join konsultasi_perawat on reg_periksa.no_rawat=konsultasi_perawat.no_rawat inner join pegawai on konsultasi_perawat.nip=pegawai.nik "+
               "inner join pegawai as pegawai2 on konsultasi_perawat.kd_dokter_dikonsuli=pegawai2.nik inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
               "inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat left join jawaban_konsultasi_perawat on jawaban_konsultasi_perawat.no_permintaan=konsultasi_perawat.no_permintaan "+
               "where konsultasi_perawat.tanggal between ? and ? "+
               "and konsultasi_perawat.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),
                        rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),
                        rsdata.getString("no_permintaan"),rsdata.getString("nama_dikonsuli"),rsdata.getString("ktp_dikonsuli"),rsdata.getString("situation"),
                        rsdata.getString("background"),rsdata.getString("assessment"),rsdata.getString("recomendation"),rsdata.getString("tanggal_jawaban"),
                        rsdata.getString("respon"),rsdata.getString("instruksi"),rsdata.getString("rencana"),rsdata.getString("id_procedure"),rsdata.getString("id_composition"),rsdata.getString("id_service_request"),
                        rsdata.getString("id_careplan_instruksi"),rsdata.getString("id_careplan_rencana")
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
            System.out.println("Notifikasi Konsultasi Perawat : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[7].toString().equals(""))&&(!baris[11].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                iddikonsuli = cekViaSatuSehat.tampilIDParktisi(baris[11].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder entrybuilder = new StringBuilder();

                //Service Request Permintaan Konsultasi
                if(baris[22].toString().equals("")){
                    try{
                        if(!baris[12].toString().equals("")&&!baris[12].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Situation : ").append(baris[12].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[13].toString().equals("")&&!baris[13].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Background : ").append(baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[14].toString().equals("")&&!baris[14].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Assessment : ").append(baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[15].toString().equals("")&&!baris[15].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Recommendation : ").append(baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"ServiceRequest\"," +
                                "\"status\": \""+(baris[16].toString().equals("")?"active":"completed")+"\"," +
                                "\"intent\": \"order\"," +
                                "\"category\": [" +
                                    "{" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"11429006\"," +
                                                "\"display\": \"Consultation\"" +
                                            "}" +
                                        "]" +
                                    "}" +
                                "]," +
                                "\"code\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://hl7.org/fhir/sid/icd-9-cm\"," +
                                            "\"code\": \"89.07\"," +
                                            "\"display\": \"Consultation, described as comprehensive\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"authoredOn\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                "\"requester\": {" +
                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                "}," +
                                "\"performer\": [" +
                                    "{" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}" +
                                "]" +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimBaru("ServiceRequest");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_perawat","no_permintaan=?","id_service_request=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Service Request Konsultasi : "+e);
                    }
                }

                //Procedure Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&baris[20].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Procedure\"," +
                                "\"basedOn\": [" +
                                    "{" +
                                        "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                    "}" +
                                "]," +
                                "\"status\": \"completed\"," +
                                "\"category\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://snomed.info/sct\"," +
                                            "\"code\": \"103693007\"," +
                                            "\"display\": \"Diagnostic procedure\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"code\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://hl7.org/fhir/sid/icd-9-cm\"," +
                                            "\"code\": \"89.07\"," +
                                            "\"display\": \"Consultation, described as comprehensive\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"performedDateTime\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"," +
                                "\"recorder\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"performer\": [" +
                                    "{" +
                                        "\"actor\": {" +
                                            "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                        "}" +
                                    "}" +
                                "]" +
                                (baris[17].toString().equals("")?"":",\"outcome\": {\"text\": \""+(baris[17].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"}") +
                               "}";
                        json=kirimBaru("Procedure");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_perawat","no_permintaan=?","id_procedure=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                    }
                }

                                    //CarePlan Instruksi Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[18].toString().equals("")&&!baris[18].toString().equals("-")&&baris[23].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"CarePlan\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"plan\"," +
                                "\"title\": \"Instruksi Jawaban Konsultasi Perawat\"," +
                                "\"description\": \""+baris[18].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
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
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"author\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"period\": {" +
                                    "\"start\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"" +
                                "}" +
                               "}";
                        json=kirimBaru("CarePlan");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("jawaban_konsultasi_perawat","no_permintaan=?","id_careplan_instruksi=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi CarePlan Instruksi Jawaban Konsultasi : "+e);
                    }
                }

                //CarePlan Rencana Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[19].toString().equals("")&&!baris[19].toString().equals("-")&&baris[24].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"CarePlan\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"plan\"," +
                                "\"title\": \"Rencana Jawaban Konsultasi Perawat\"," +
                                "\"description\": \""+baris[19].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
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
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"author\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"period\": {" +
                                    "\"start\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"" +
                                "}" +
                               "}";
                        json=kirimBaru("CarePlan");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("jawaban_konsultasi_perawat","no_permintaan=?","id_careplan_rencana=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi CarePlan Rencana Jawaban Konsultasi : "+e);
                    }
                }

//Composition Konsultasi
                if((baris[18].toString().equals("")||baris[18].toString().equals("-")||!baris[23].toString().equals(""))&&(baris[19].toString().equals("")||baris[19].toString().equals("-")||!baris[24].toString().equals(""))&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&baris[21].toString().equals("")){
                    try{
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
                                            "\"code\": \"11488-4\"," +
                                            "\"display\": \"Consult Note\"" +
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
                                "\"title\": \"Konsultasi Perawat\"," +
                                "\"section\": [" +
                                    "{" +
                                        "\"title\": \"Permintaan Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Situation : "+baris[12].toString()+", Background : "+baris[13].toString()+", Assessment : "+baris[14].toString()+", Recommendation : "+baris[15].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            "{" +
                                                "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "{" +
                                        "\"title\": \"Jawaban Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Respon : "+baris[17].toString()+", Instruksi : "+baris[18].toString()+", Rencana : "+baris[19].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            "{" +
                                                "\"reference\": \"Procedure/"+baris[20].toString()+"\"" +
                                            "}" +
                                            (baris[23].toString().equals("")?"":",{\"reference\": \"CarePlan/"+baris[23].toString()+"\"}") +
                                            (baris[24].toString().equals("")?"":",{\"reference\": \"CarePlan/"+baris[24].toString()+"\"}") +
                                        "]" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_perawat","no_permintaan=?","id_composition=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Konsultasi : "+e);
                    }
                }

                entrybuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[7].toString().equals(""))&&(!baris[11].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                iddikonsuli = cekViaSatuSehat.tampilIDParktisi(baris[11].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder entrybuilder = new StringBuilder();

                //Service Request Permintaan Konsultasi
                if(!baris[22].toString().equals("")){
                    try{
                        if(!baris[12].toString().equals("")&&!baris[12].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Situation : ").append(baris[12].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[13].toString().equals("")&&!baris[13].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Background : ").append(baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[14].toString().equals("")&&!baris[14].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Assessment : ").append(baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[15].toString().equals("")&&!baris[15].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Recommendation : ").append(baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"ServiceRequest\"," +
                                "\"id\": \""+baris[22].toString()+"\"," +
                                "\"status\": \""+(baris[16].toString().equals("")?"active":"completed")+"\"," +
                                "\"intent\": \"order\"," +
                                "\"category\": [" +
                                    "{" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"11429006\"," +
                                                "\"display\": \"Consultation\"" +
                                            "}" +
                                        "]" +
                                    "}" +
                                "]," +
                                "\"code\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://hl7.org/fhir/sid/icd-9-cm\"," +
                                            "\"code\": \"89.07\"," +
                                            "\"display\": \"Consultation, described as comprehensive\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"authoredOn\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                "\"requester\": {" +
                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                "}," +
                                "\"performer\": [" +
                                    "{" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}" +
                                "]" +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimUbah("ServiceRequest",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Service Request Konsultasi : "+e);
                    }
                }

                //Procedure Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[20].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Procedure\"," +
                                "\"id\": \""+baris[20].toString()+"\"," +
                                "\"basedOn\": [" +
                                    "{" +
                                        "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                    "}" +
                                "]," +
                                "\"status\": \"completed\"," +
                                "\"category\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://snomed.info/sct\"," +
                                            "\"code\": \"103693007\"," +
                                            "\"display\": \"Diagnostic procedure\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"code\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://hl7.org/fhir/sid/icd-9-cm\"," +
                                            "\"code\": \"89.07\"," +
                                            "\"display\": \"Consultation, described as comprehensive\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"performedDateTime\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"," +
                                "\"recorder\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"performer\": [" +
                                    "{" +
                                        "\"actor\": {" +
                                            "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                        "}" +
                                    "}" +
                                "]" +
                                (baris[17].toString().equals("")?"":",\"outcome\": {\"text\": \""+(baris[17].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"}") +
                               "}";
                        json=kirimUbah("Procedure",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                    }
                }

                                    //CarePlan Instruksi Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[18].toString().equals("")&&!baris[18].toString().equals("-")&&!baris[23].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"CarePlan\"," +
                                "\"id\": \""+baris[23].toString()+"\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"plan\"," +
                                "\"title\": \"Instruksi Jawaban Konsultasi Perawat\"," +
                                "\"description\": \""+baris[18].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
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
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"author\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"period\": {" +
                                    "\"start\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"" +
                                "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi CarePlan Instruksi Jawaban Konsultasi : "+e);
                    }
                }

                //CarePlan Rencana Jawaban Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[19].toString().equals("")&&!baris[19].toString().equals("-")&&!baris[24].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"CarePlan\"," +
                                "\"id\": \""+baris[24].toString()+"\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"plan\"," +
                                "\"title\": \"Rencana Jawaban Konsultasi Perawat\"," +
                                "\"description\": \""+baris[19].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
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
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"author\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"period\": {" +
                                    "\"start\": \""+baris[16].toString().replace(" ", "T")+"+07:00\"" +
                                "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[24].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi CarePlan Rencana Jawaban Konsultasi : "+e);
                    }
                }

//Composition Konsultasi
                if(!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[21].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Composition\"," +
                                "\"id\": \""+baris[21].toString()+"\"," +
                                "\"status\": \"final\"," +
                                "\"type\": {" +
                                    "\"coding\": [" +
                                        "{" +
                                            "\"system\": \"http://loinc.org\"," +
                                            "\"code\": \"11488-4\"," +
                                            "\"display\": \"Consult Note\"" +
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
                                "\"title\": \"Konsultasi Perawat\"," +
                                "\"section\": [" +
                                    "{" +
                                        "\"title\": \"Permintaan Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Situation : "+baris[12].toString()+", Background : "+baris[13].toString()+", Assessment : "+baris[14].toString()+", Recommendation : "+baris[15].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            "{" +
                                                "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "{" +
                                        "\"title\": \"Jawaban Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Respon : "+baris[17].toString()+", Instruksi : "+baris[18].toString()+", Rencana : "+baris[19].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            "{" +
                                                "\"reference\": \"Procedure/"+baris[20].toString()+"\"" +
                                            "}" +
                                            (baris[23].toString().equals("")?"":",{\"reference\": \"CarePlan/"+baris[23].toString()+"\"}") +
                                            (baris[24].toString().equals("")?"":",{\"reference\": \"CarePlan/"+baris[24].toString()+"\"}") +
                                        "]" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimUbah("Composition",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Konsultasi : "+e);
                    }
                }

                entrybuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
