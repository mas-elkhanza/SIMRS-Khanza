package composition;

import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionKonsultasiMedik extends Composition {
    public CompositionKonsultasiMedik() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Dokter Peminta","No.KTP Peminta","Tanggal Konsultasi","No.Permintaan","Jenis Permintaan","Dokter Dikonsuli","No.KTP Dikonsuli","Diagnosa Kerja","ID Condition Diagnosa Kerja",
                "Uraian Konsultasi","ID Procedure","Tanggal Jawaban","Diagnosa Kerja Jawaban","ID Condition Diagnosa Jawaban","Uraian Jawaban","ID Composition","ID Service Request"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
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
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),
                        rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("tanggal"),
                        rs.getString("no_permintaan"),rs.getString("jenis_permintaan"),rs.getString("nama_dikonsuli"),rs.getString("ktp_dikonsuli"),
                        rs.getString("diagnosa_kerja"),rs.getString("id_condition_diagnosa_kerja"),rs.getString("uraian_konsultasi"),rs.getString("id_procedure"),
                        rs.getString("tanggal_jawaban"),rs.getString("diagnosa_jawaban"),rs.getString("id_condition_diagnosa_jawaban"),rs.getString("uraian_jawaban"),rs.getString("id_composition"),rs.getString("id_service_request")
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
            System.out.println("Notifikasi Konsultasi Medik : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))&&(!tabMode.getValueAt(i,12).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    iddikonsuli = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,12).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder entrybuilder = new StringBuilder();

                    //Diagnosa Kerja Konsul
                    if(tabMode.getValueAt(i,14).toString().equals("")&&(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-"))){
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
                                        "\"text\": \""+(tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,14);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Kerja Konsul : "+e);
                        }
                    }

                    //Service Request Permintaan Konsultasi
                    if(tabMode.getValueAt(i,22).toString().equals("")&&(!(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-"))||!tabMode.getValueAt(i,14).toString().equals(""))){
                        try{
                            if(!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,10).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Jenis Permintaan : ").append(tabMode.getValueAt(i,10).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Kerja : ").append(tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Konsultasi : ").append(tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"ServiceRequest\"," +
                                    "\"status\": \""+(tabMode.getValueAt(i,17).toString().equals("")?"active":"completed")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"authoredOn\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                    "\"requester\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                        "}" +
                                    "]" +
                                    (tabMode.getValueAt(i,14).toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+tabMode.getValueAt(i,14).toString()+"\"}]") +
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimBaru("ServiceRequest");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("konsultasi_medik","no_permintaan=?","id_service_request=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,22);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Service Request Konsultasi : "+e);
                        }
                    }

                    //Diagnosa Kerja Jawaban
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&tabMode.getValueAt(i,19).toString().equals("")&&(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-"))){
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
                                        "\"text\": \""+(tabMode.getValueAt(i,18).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"recordedDate\": \""+tabMode.getValueAt(i,17).toString().replace(" ", "T")+"+07:00\"," +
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
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Kerja Jawaban : "+e);
                        }
                    }

                    //Procedure Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&tabMode.getValueAt(i,16).toString().equals("")&&(!(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-"))||!tabMode.getValueAt(i,19).toString().equals(""))){
                        try{
                            if(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(tabMode.getValueAt(i,17).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Jawaban : ").append(tabMode.getValueAt(i,18).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(tabMode.getValueAt(i,17).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Jawaban : ").append(tabMode.getValueAt(i,20).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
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
                                            "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"performedDateTime\": \""+tabMode.getValueAt(i,17).toString().replace(" ", "T")+"+07:00\"," +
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
                                    (tabMode.getValueAt(i,19).toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+tabMode.getValueAt(i,19).toString()+"\"}]") +
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimBaru("Procedure");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("konsultasi_medik","no_permintaan=?","id_procedure=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,16);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                        }
                    }

                    //Composition Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&tabMode.getValueAt(i,21).toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Konsultasi Medik\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Jenis Permintaan : "+tabMode.getValueAt(i,10).toString()+", Diagnosa Kerja : "+tabMode.getValueAt(i,13).toString()+", Uraian Konsultasi : "+tabMode.getValueAt(i,15).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                (tabMode.getValueAt(i,14).toString().equals("")?"":"{\"reference\": \"Condition/"+tabMode.getValueAt(i,14).toString()+"\"},") +
                                                "{" +
                                                    "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Jawaban Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Diagnosa Jawaban : "+tabMode.getValueAt(i,18).toString()+", Uraian Jawaban : "+tabMode.getValueAt(i,20).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                (tabMode.getValueAt(i,19).toString().equals("")?"":"{\"reference\": \"Condition/"+tabMode.getValueAt(i,19).toString()+"\"},") +
                                                "{" +
                                                    "\"reference\": \"Procedure/"+tabMode.getValueAt(i,16).toString()+"\"" +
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
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,21);
                                }
                            }
                            tabMode.setValueAt(false,i,0);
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

    @Override
    protected void ubah() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))&&(!tabMode.getValueAt(i,12).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    iddikonsuli = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,12).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder entrybuilder = new StringBuilder();

                    //Diagnosa Kerja Konsul
                    if(!tabMode.getValueAt(i,14).toString().equals("")&&(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,14).toString()+"\"," +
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
                                        "\"text\": \""+(tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                    "}," +
                                    "\"note\": [" +
                                        "{" +
                                            "\"text\": \"Diagnosa kerja permintaan konsultasi\"" +
                                        "}" +
                                    "]" +
                                   "}";
                            json=kirimUbah("Condition",tabMode.getValueAt(i,14).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Kerja Konsul : "+e);
                        }
                    }

                    //Service Request Permintaan Konsultasi
                    if(!tabMode.getValueAt(i,22).toString().equals("")&&(!(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-"))||!tabMode.getValueAt(i,14).toString().equals(""))){
                        try{
                            if(!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,10).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Jenis Permintaan : ").append(tabMode.getValueAt(i,10).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Kerja : ").append(tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Konsultasi : ").append(tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"ServiceRequest\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,22).toString()+"\"," +
                                    "\"status\": \""+(tabMode.getValueAt(i,17).toString().equals("")?"active":"completed")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"authoredOn\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                    "\"requester\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"performer\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                        "}" +
                                    "]" +
                                    (tabMode.getValueAt(i,14).toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+tabMode.getValueAt(i,14).toString()+"\"}]") +
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimUbah("ServiceRequest",tabMode.getValueAt(i,22).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Service Request Konsultasi : "+e);
                        }
                    }

                    //Diagnosa Kerja Jawaban
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,19).toString()+"\"," +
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
                                        "\"text\": \""+(tabMode.getValueAt(i,18).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"recordedDate\": \""+tabMode.getValueAt(i,17).toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recorder\": {" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}," +
                                    "\"note\": [" +
                                        "{" +
                                            "\"text\": \"Diagnosa jawaban konsultasi\"" +
                                        "}" +
                                    "]" +
                                   "}";
                            json=kirimUbah("Condition",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa Kerja Jawaban : "+e);
                        }
                    }

                    //Procedure Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("")&&(!(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-"))||!tabMode.getValueAt(i,19).toString().equals(""))){
                        try{
                            if(!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(tabMode.getValueAt(i,17).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Diagnosa Jawaban : ").append(tabMode.getValueAt(i,18).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddikonsuli).append("\"},\"time\": \"").append(tabMode.getValueAt(i,17).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Uraian Jawaban : ").append(tabMode.getValueAt(i,20).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"Procedure\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,16).toString()+"\"," +
                                    "\"basedOn\": [" +
                                        "{" +
                                            "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"performedDateTime\": \""+tabMode.getValueAt(i,17).toString().replace(" ", "T")+"+07:00\"," +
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
                                    (tabMode.getValueAt(i,19).toString().equals("")?"":",\"reasonReference\": [{\"reference\": \"Condition/"+tabMode.getValueAt(i,19).toString()+"\"}]") +
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimUbah("Procedure",tabMode.getValueAt(i,16).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                        }
                    }

                    //Composition Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"Composition\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,21).toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Konsultasi Medik\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Jenis Permintaan : "+tabMode.getValueAt(i,10).toString()+", Diagnosa Kerja : "+tabMode.getValueAt(i,13).toString()+", Uraian Konsultasi : "+tabMode.getValueAt(i,15).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                (tabMode.getValueAt(i,14).toString().equals("")?"":"{\"reference\": \"Condition/"+tabMode.getValueAt(i,14).toString()+"\"},") +
                                                "{" +
                                                    "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Jawaban Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Diagnosa Jawaban : "+tabMode.getValueAt(i,18).toString()+", Uraian Jawaban : "+tabMode.getValueAt(i,20).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                (tabMode.getValueAt(i,19).toString().equals("")?"":"{\"reference\": \"Condition/"+tabMode.getValueAt(i,19).toString()+"\"},") +
                                                "{" +
                                                    "\"reference\": \"Procedure/"+tabMode.getValueAt(i,16).toString()+"\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,21).toString());
                            tabMode.setValueAt(false,i,0);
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
}
