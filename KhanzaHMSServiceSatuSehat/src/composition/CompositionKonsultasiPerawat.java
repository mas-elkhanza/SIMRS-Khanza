package composition;

import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionKonsultasiPerawat extends Composition {
    public CompositionKonsultasiPerawat() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Perawat Peminta","No.KTP Perawat","Tanggal Konsultasi","No.Permintaan","Dokter Dikonsuli","No.KTP Dikonsuli","Situation","Background","Assessment","Recommendation","Tanggal Jawaban","Respon",
                "Instruksi","Rencana","ID Procedure","ID Composition","ID Service Request","ID CarePlan Instruksi","ID CarePlan Rencana"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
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
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),
                        rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("tanggal"),
                        rs.getString("no_permintaan"),rs.getString("nama_dikonsuli"),rs.getString("ktp_dikonsuli"),rs.getString("situation"),
                        rs.getString("background"),rs.getString("assessment"),rs.getString("recomendation"),rs.getString("tanggal_jawaban"),
                        rs.getString("respon"),rs.getString("instruksi"),rs.getString("rencana"),rs.getString("id_procedure"),rs.getString("id_composition"),rs.getString("id_service_request"),
                        rs.getString("id_careplan_instruksi"),rs.getString("id_careplan_rencana")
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
            System.out.println("Notifikasi Konsultasi Perawat : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))&&(!tabMode.getValueAt(i,11).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    iddikonsuli = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,11).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder entrybuilder = new StringBuilder();

                    //Service Request Permintaan Konsultasi
                    if(tabMode.getValueAt(i,22).toString().equals("")){
                        try{
                            if(!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Situation : ").append(tabMode.getValueAt(i,12).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Background : ").append(tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Assessment : ").append(tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Recommendation : ").append(tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"ServiceRequest\"," +
                                    "\"status\": \""+(tabMode.getValueAt(i,16).toString().equals("")?"active":"completed")+"\"," +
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
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimBaru("ServiceRequest");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("konsultasi_perawat","no_permintaan=?","id_service_request=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,22);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Service Request Konsultasi : "+e);
                        }
                    }

                    //Procedure Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&tabMode.getValueAt(i,20).toString().equals("")){
                        try{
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
                                    "\"performedDateTime\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"," +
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
                                    (tabMode.getValueAt(i,17).toString().equals("")?"":",\"outcome\": {\"text\": \""+(tabMode.getValueAt(i,17).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"}") +
                                   "}";
                            json=kirimBaru("Procedure");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("konsultasi_perawat","no_permintaan=?","id_procedure=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,20);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                        }
                    }

                                        //CarePlan Instruksi Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-")&&tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Instruksi Jawaban Konsultasi Perawat\"," +
                                    "\"description\": \""+tabMode.getValueAt(i,18).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                                   "}";
                            json=kirimBaru("CarePlan");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("jawaban_konsultasi_perawat","no_permintaan=?","id_careplan_instruksi=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,23);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi CarePlan Instruksi Jawaban Konsultasi : "+e);
                        }
                    }

                    //CarePlan Rencana Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-")&&tabMode.getValueAt(i,24).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Jawaban Konsultasi Perawat\"," +
                                    "\"description\": \""+tabMode.getValueAt(i,19).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                                   "}";
                            json=kirimBaru("CarePlan");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("jawaban_konsultasi_perawat","no_permintaan=?","id_careplan_rencana=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,24);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi CarePlan Rencana Jawaban Konsultasi : "+e);
                        }
                    }

//Composition Konsultasi
                    if((tabMode.getValueAt(i,18).toString().equals("")||tabMode.getValueAt(i,18).toString().equals("-")||!tabMode.getValueAt(i,23).toString().equals(""))&&(tabMode.getValueAt(i,19).toString().equals("")||tabMode.getValueAt(i,19).toString().equals("-")||!tabMode.getValueAt(i,24).toString().equals(""))&&!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&tabMode.getValueAt(i,21).toString().equals("")){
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
                                    "\"title\": \"Konsultasi Perawat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Situation : "+tabMode.getValueAt(i,12).toString()+", Background : "+tabMode.getValueAt(i,13).toString()+", Assessment : "+tabMode.getValueAt(i,14).toString()+", Recommendation : "+tabMode.getValueAt(i,15).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{" +
                                                    "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Jawaban Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Respon : "+tabMode.getValueAt(i,17).toString()+", Instruksi : "+tabMode.getValueAt(i,18).toString()+", Rencana : "+tabMode.getValueAt(i,19).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{" +
                                                    "\"reference\": \"Procedure/"+tabMode.getValueAt(i,20).toString()+"\"" +
                                                "}" +
                                                (tabMode.getValueAt(i,23).toString().equals("")?"":",{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,23).toString()+"\"}") +
                                                (tabMode.getValueAt(i,24).toString().equals("")?"":",{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,24).toString()+"\"}") +
                                            "]" +
                                        "}" +
                                    "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("konsultasi_perawat","no_permintaan=?","id_composition=?",2,new String[]{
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
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))&&(!tabMode.getValueAt(i,11).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    iddikonsuli = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,11).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder entrybuilder = new StringBuilder();

                    //Service Request Permintaan Konsultasi
                    if(!tabMode.getValueAt(i,22).toString().equals("")){
                        try{
                            if(!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,12).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Situation : ").append(tabMode.getValueAt(i,12).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Background : ").append(tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Assessment : ").append(tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("-")){
                                entrybuilder.append("{\"authorReference\": {\"reference\": \"Practitioner/").append(iddokter).append("\"},\"time\": \"").append(tabMode.getValueAt(i,8).toString().replace(" ", "T")).append("+07:00\",\"text\": \"Recommendation : ").append(tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")).append("\"},");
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
                                    "\"status\": \""+(tabMode.getValueAt(i,16).toString().equals("")?"active":"completed")+"\"," +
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
                                    (entrybuilder.length()>0?",\"note\": ["+entrybuilder.toString()+"]":"") +
                                   "}";
                            entrybuilder.setLength(0);
                            json=kirimUbah("ServiceRequest",tabMode.getValueAt(i,22).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Service Request Konsultasi : "+e);
                        }
                    }

                    //Procedure Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"Procedure\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,20).toString()+"\"," +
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
                                    "\"performedDateTime\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"," +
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
                                    (tabMode.getValueAt(i,17).toString().equals("")?"":",\"outcome\": {\"text\": \""+(tabMode.getValueAt(i,17).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"}") +
                                   "}";
                            json=kirimUbah("Procedure",tabMode.getValueAt(i,20).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Procedure Jawaban Konsultasi : "+e);
                        }
                    }

                                        //CarePlan Instruksi Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("-")&&!tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,23).toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Instruksi Jawaban Konsultasi Perawat\"," +
                                    "\"description\": \""+tabMode.getValueAt(i,18).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,23).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi CarePlan Instruksi Jawaban Konsultasi : "+e);
                        }
                    }

                    //CarePlan Rencana Jawaban Konsultasi
                    if(!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("-")&&!tabMode.getValueAt(i,24).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,24).toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Jawaban Konsultasi Perawat\"," +
                                    "\"description\": \""+tabMode.getValueAt(i,19).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddikonsuli+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+tabMode.getValueAt(i,16).toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,24).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi CarePlan Rencana Jawaban Konsultasi : "+e);
                        }
                    }

//Composition Konsultasi
                    if(!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")){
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
                                    "\"title\": \"Konsultasi Perawat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Situation : "+tabMode.getValueAt(i,12).toString()+", Background : "+tabMode.getValueAt(i,13).toString()+", Assessment : "+tabMode.getValueAt(i,14).toString()+", Recommendation : "+tabMode.getValueAt(i,15).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{" +
                                                    "\"reference\": \"ServiceRequest/"+tabMode.getValueAt(i,22).toString()+"\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Jawaban Konsultasi\"," +
                                            "\"text\": {" +
                                                "\"status\": \"additional\"," +
                                                "\"div\": \"<div xmlns=\\\"http://www.w3.org/1999/xhtml\\\">"+("Respon : "+tabMode.getValueAt(i,17).toString()+", Instruksi : "+tabMode.getValueAt(i,18).toString()+", Rencana : "+tabMode.getValueAt(i,19).toString()).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"</div>\"" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{" +
                                                    "\"reference\": \"Procedure/"+tabMode.getValueAt(i,20).toString()+"\"" +
                                                "}" +
                                                (tabMode.getValueAt(i,23).toString().equals("")?"":",{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,23).toString()+"\"}") +
                                                (tabMode.getValueAt(i,24).toString().equals("")?"":",{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,24).toString()+"\"}") +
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
