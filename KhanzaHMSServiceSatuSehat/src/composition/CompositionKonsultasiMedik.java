package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionKonsultasiMedik extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,"+
               "date_format(konsultasi_medik.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,konsultasi_medik.no_permintaan,konsultasi_medik.jenis_permintaan,pegawai2.nama as nama_dikonsuli,"+
               "pegawai2.no_ktp as ktp_dikonsuli,konsultasi_medik.diagnosa_kerja,konsultasi_medik.id_condition_diagnosa_kerja,konsultasi_medik.uraian_konsultasi,konsultasi_medik.id_procedure,"+
               "ifnull(date_format(jawaban_konsultasi_medik.tanggal,'%Y-%m-%d %H:%i:%s'),'') as tanggal_jawaban,ifnull(jawaban_konsultasi_medik.diagnosa_kerja,'') as diagnosa_jawaban,"+
               "ifnull(jawaban_konsultasi_medik.id_condition_diagnosa_jawaban,'') as id_condition_diagnosa_jawaban,ifnull(jawaban_konsultasi_medik.uraian_jawaban,'') as uraian_jawaban,"+
               "konsultasi_medik.id_composition,konsultasi_medik.id_service_request "+
               "from reg_periksa inner join konsultasi_medik on reg_periksa.no_rawat=konsultasi_medik.no_rawat inner join pegawai on konsultasi_medik.kd_dokter=pegawai.nik "+
               "inner join pegawai as pegawai2 on konsultasi_medik.kd_dokter_dikonsuli=pegawai2.nik inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
               "inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat left join jawaban_konsultasi_medik on jawaban_konsultasi_medik.no_permintaan=konsultasi_medik.no_permintaan "+
               "where konsultasi_medik.tanggal between ? and ? "+
               "and konsultasi_medik.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),
                        rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),
                        rsdata.getString("no_permintaan"),rsdata.getString("jenis_permintaan"),rsdata.getString("nama_dikonsuli"),rsdata.getString("ktp_dikonsuli"),
                        rsdata.getString("diagnosa_kerja"),rsdata.getString("id_condition_diagnosa_kerja"),rsdata.getString("uraian_konsultasi"),rsdata.getString("id_procedure"),
                        rsdata.getString("tanggal_jawaban"),rsdata.getString("diagnosa_jawaban"),rsdata.getString("id_condition_diagnosa_jawaban"),rsdata.getString("uraian_jawaban"),rsdata.getString("id_composition"),rsdata.getString("id_service_request")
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
            System.out.println("Notifikasi Konsultasi Medik : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[7].toString().equals(""))&&(!baris[12].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                iddikonsuli = cekViaSatuSehat.tampilIDParktisi(baris[12].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder entrybuilder = new StringBuilder();

                //Diagnosa Kerja Konsul
                if(baris[14].toString().equals("")&&(!baris[13].toString().equals("")&&!baris[13].toString().equals("-"))){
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
                                    "\"text\": \""+(baris[13].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Diagnosa kerja permintaan konsultasi\"" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimBaru("Condition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_medik","no_permintaan=?","id_condition_diagnosa_kerja=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Kerja Konsul : "+e);
                    }
                }

                //Service Request Permintaan Konsultasi
                if(baris[22].toString().equals("")&&(!(!baris[13].toString().equals("")&&!baris[13].toString().equals("-"))||!baris[14].toString().equals(""))){
                    try{
                        if(!baris[10].toString().equals("")&&!baris[10].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Jenis Permintaan : ").append(baris[10].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[13].toString().equals("")&&!baris[13].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Kerja : ").append(baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[15].toString().equals("")&&!baris[15].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Konsultasi : ").append(baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"ServiceRequest\"," +
                                "\"status\": \""+(baris[17].toString().equals("")?"active":"completed")+"\"," +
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
                                (baris[14].toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+baris[14].toString()+"\"}]") +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimBaru("ServiceRequest");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_medik","no_permintaan=?","id_service_request=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Service Request Konsultasi : "+e);
                    }
                }

                //Diagnosa Kerja Jawaban
                if(!baris[17].toString().equals("")&&baris[19].toString().equals("")&&(!baris[18].toString().equals("")&&!baris[18].toString().equals("-"))){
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
                                    "\"text\": \""+(baris[18].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"recordedDate\": \""+baris[17].toString().replace(" ", "T")+"+07:00\"," +
                                "\"recorder\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Diagnosa jawaban konsultasi\"" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimBaru("Condition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("jawaban_konsultasi_medik","no_permintaan=?","id_condition_diagnosa_jawaban=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Kerja Jawaban : "+e);
                    }
                }

                //Procedure Jawaban Konsultasi
                if(!baris[17].toString().equals("")&&!baris[22].toString().equals("")&&baris[16].toString().equals("")&&(!(!baris[18].toString().equals("")&&!baris[18].toString().equals("-"))||!baris[19].toString().equals(""))){
                    try{
                        if(!baris[18].toString().equals("")&&!baris[18].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(baris[17].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Jawaban : ").append(baris[18].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(baris[17].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Jawaban : ").append(baris[20].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                        }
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
                                "\"performedDateTime\": \""+baris[17].toString().replace(" ", "T")+"+07:00\"," +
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
                                (baris[19].toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+baris[19].toString()+"\"}]") +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimBaru("Procedure");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_medik","no_permintaan=?","id_procedure=?",2,new String[]{
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                    }
                }

                //Composition Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&baris[21].toString().equals("")){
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
                                "\"title\": \"Konsultasi Medik\"," +
                                "\"section\": [" +
                                    "{" +
                                        "\"title\": \"Permintaan Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Jenis Permintaan : "+baris[10].toString()+", Diagnosa Kerja : "+baris[13].toString()+", Uraian Konsultasi : "+baris[15].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            (baris[14].toString().equals("")?"":"{\"reference\": \"Condition/"+baris[14].toString()+"\"},") +
                                            "{" +
                                                "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "{" +
                                        "\"title\": \"Jawaban Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Diagnosa Jawaban : "+baris[18].toString()+", Uraian Jawaban : "+baris[20].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            (baris[19].toString().equals("")?"":"{\"reference\": \"Condition/"+baris[19].toString()+"\"},") +
                                            "{" +
                                                "\"reference\": \"Procedure/"+baris[16].toString()+"\"" +
                                            "}" +
                                        "]" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("konsultasi_medik","no_permintaan=?","id_composition=?",2,new String[]{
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
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[7].toString().equals(""))&&(!baris[12].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                iddikonsuli = cekViaSatuSehat.tampilIDParktisi(baris[12].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder entrybuilder = new StringBuilder();

                //Diagnosa Kerja Konsul
                if(!baris[14].toString().equals("")&&(!baris[13].toString().equals("")&&!baris[13].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Condition\"," +
                                "\"id\": \""+baris[14].toString()+"\"," +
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
                                    "\"text\": \""+(baris[13].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Diagnosa kerja permintaan konsultasi\"" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimUbah("Condition",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Kerja Konsul : "+e);
                    }
                }

                //Service Request Permintaan Konsultasi
                if(!baris[22].toString().equals("")&&(!(!baris[13].toString().equals("")&&!baris[13].toString().equals("-"))||!baris[14].toString().equals(""))){
                    try{
                        if(!baris[10].toString().equals("")&&!baris[10].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Jenis Permintaan : ").append(baris[10].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[13].toString().equals("")&&!baris[13].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Kerja : ").append(baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[15].toString().equals("")&&!baris[15].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(baris[8].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Konsultasi : ").append(baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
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
                                "\"status\": \""+(baris[17].toString().equals("")?"active":"completed")+"\"," +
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
                                (baris[14].toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+baris[14].toString()+"\"}]") +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimUbah("ServiceRequest",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Service Request Konsultasi : "+e);
                    }
                }

                //Diagnosa Kerja Jawaban
                if(!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&(!baris[18].toString().equals("")&&!baris[18].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Condition\"," +
                                "\"id\": \""+baris[19].toString()+"\"," +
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
                                    "\"text\": \""+(baris[18].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                "}," +
                                "\"subject\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                "}," +
                                "\"recordedDate\": \""+baris[17].toString().replace(" ", "T")+"+07:00\"," +
                                "\"recorder\": {" +
                                    "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Diagnosa jawaban konsultasi\"" +
                                    "}" +
                                "]" +
                               "}";
                        json=kirimUbah("Condition",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa Kerja Jawaban : "+e);
                    }
                }

                //Procedure Jawaban Konsultasi
                if(!baris[17].toString().equals("")&&!baris[22].toString().equals("")&&!baris[16].toString().equals("")&&(!(!baris[18].toString().equals("")&&!baris[18].toString().equals("-"))||!baris[19].toString().equals(""))){
                    try{
                        if(!baris[18].toString().equals("")&&!baris[18].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(baris[17].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Jawaban : ").append(baris[18].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(!baris[20].toString().equals("")&&!baris[20].toString().equals("-")){
                            entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(baris[17].toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Jawaban : ").append(baris[20].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                "\"resourceType\": \"Procedure\"," +
                                "\"id\": \""+baris[16].toString()+"\"," +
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
                                "\"performedDateTime\": \""+baris[17].toString().replace(" ", "T")+"+07:00\"," +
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
                                (baris[19].toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+baris[19].toString()+"\"}]") +
                                (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                               "}";
                        entrybuilder.setLength(0);
                        json=kirimUbah("Procedure",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                    }
                }

                //Composition Konsultasi
                if(!baris[16].toString().equals("")&&!baris[22].toString().equals("")&&!baris[21].toString().equals("")){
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
                                "\"title\": \"Konsultasi Medik\"," +
                                "\"section\": [" +
                                    "{" +
                                        "\"title\": \"Permintaan Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Jenis Permintaan : "+baris[10].toString()+", Diagnosa Kerja : "+baris[13].toString()+", Uraian Konsultasi : "+baris[15].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            (baris[14].toString().equals("")?"":"{\"reference\": \"Condition/"+baris[14].toString()+"\"},") +
                                            "{" +
                                                "\"reference\": \"ServiceRequest/"+baris[22].toString()+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "{" +
                                        "\"title\": \"Jawaban Konsultasi\"," +
                                        "\"text\": {" +
                                            "\"status\": \"additional\"," +
                                            "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Diagnosa Jawaban : "+baris[18].toString()+", Uraian Jawaban : "+baris[20].toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                        "}," +
                                        "\"entry\": [" +
                                            (baris[19].toString().equals("")?"":"{\"reference\": \"Condition/"+baris[19].toString()+"\"},") +
                                            "{" +
                                                "\"reference\": \"Procedure/"+baris[16].toString()+"\"" +
                                            "}" +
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
