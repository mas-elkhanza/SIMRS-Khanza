package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionIGDSekunder extends Composition {
    public CompositionIGDSekunder() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas/Dokter/Praktisi","No.KTP Praktisi","Tanggal","Cara Masuk","ID Observation Cara Masuk",
                "Alat Transportasi","ID Observation Alat Transportasi","Alasan Kedatangan","Keterangan Kedatangan","ID Observation Alasan Kedatangan",
                "Macam Kasus","ID Observation Macam Kasus","TD","ID Observation TD","Nadi","ID Observation Nadi","RR","ID Observation RR","Suhu","ID Observation Suhu",
                "Saturasi O²","ID Observation Saturasi O²","Nyeri","ID Observation Nyeri","Anamnesa Singkat","ID Clinicalimpression Anamnesa","Catatan","ID Observation Catatan",
                "Plan/Keputusan","ID Careplan Keputusan","ID Observation Skala","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,data_triase_igdsekunder.tanggaltriase,data_triase_igd.cara_masuk,data_triase_igd.id_observation_cara_masuk,"+
               "data_triase_igd.alat_transportasi,data_triase_igd.id_observation_alat_transportasi,data_triase_igd.alasan_kedatangan,data_triase_igd.keterangan_kedatangan,data_triase_igd.id_observation_alasan_kedatangan,master_triase_macam_kasus.macam_kasus,data_triase_igd.id_observation_macam_kasus,"+
               "data_triase_igd.tekanan_darah,data_triase_igd.id_observation_tekanan_darah,data_triase_igd.nadi,data_triase_igd.id_observation_nadi,data_triase_igd.pernapasan,data_triase_igd.id_observation_pernapasan,data_triase_igd.suhu,data_triase_igd.id_observation_suhu,data_triase_igd.saturasi_o2,"+
               "data_triase_igd.id_observation_saturasi_o2,data_triase_igd.nyeri,data_triase_igd.id_observation_nyeri,data_triase_igdsekunder.anamnesa_singkat,data_triase_igdsekunder.id_clinicalimpression_anamnesa,data_triase_igdsekunder.catatan,data_triase_igdsekunder.id_observation_catatan,"+
               "data_triase_igdsekunder.plan,data_triase_igdsekunder.id_careplan_keputusan,data_triase_igdsekunder.id_observation_skala,data_triase_igd.id_composition from reg_periksa inner join data_triase_igd on reg_periksa.no_rawat=data_triase_igd.no_rawat "+
               "inner join data_triase_igdsekunder on data_triase_igd.no_rawat=data_triase_igdsekunder.no_rawat inner join pegawai on data_triase_igdsekunder.nik=pegawai.nik inner join master_triase_macam_kasus on data_triase_igd.kode_kasus=master_triase_macam_kasus.kode_kasus  "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where data_triase_igdsekunder.tanggaltriase between ? and ? "+"and data_triase_igd.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("tanggaltriase"),rs.getString("cara_masuk"),rs.getString("id_observation_cara_masuk"),
                        rs.getString("alat_transportasi"),rs.getString("id_observation_alat_transportasi"),rs.getString("alasan_kedatangan"),rs.getString("keterangan_kedatangan"),rs.getString("id_observation_alasan_kedatangan"),rs.getString("macam_kasus"),rs.getString("id_observation_macam_kasus"),
                        rs.getString("tekanan_darah"),rs.getString("id_observation_tekanan_darah"),rs.getString("nadi"),rs.getString("id_observation_nadi"),rs.getString("pernapasan"),rs.getString("id_observation_pernapasan"),rs.getString("suhu"),rs.getString("id_observation_suhu"),rs.getString("saturasi_o2"),
                        rs.getString("id_observation_saturasi_o2"),rs.getString("nyeri"),rs.getString("id_observation_nyeri"),rs.getString("anamnesa_singkat"),rs.getString("id_clinicalimpression_anamnesa"),rs.getString("catatan"),rs.getString("id_observation_catatan"),rs.getString("plan"),
                        rs.getString("id_careplan_keputusan"),rs.getString("id_observation_skala"),rs.getString("id_composition")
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
            System.out.println("Notifikasi IGD Sekunder : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,4).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    //Cara Masuk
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"301998005\"," +
                                                    "\"display\": \"Ability to move\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Cara masuk IGD\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,9).toString()+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,10);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk IGD : "+e);
                        }
                    }

                    //Transportasi
                    if(tabMode.getValueAt(i,12).toString().equals("")){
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
                                            "\"text\": \"Alat transportasi kedatangan\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,11).toString()+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_alat_transportasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,12);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alat Transportasi : "+e);
                        }
                    }

                    //Alasan Kedatangan
                    if(tabMode.getValueAt(i,15).toString().equals("")){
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
                                                    "\"code\": \"11293-8\"," +
                                                    "\"display\": \"Type of Referral source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Alasan Kedatangan/Alasan Rujukan\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,13).toString()+(tabMode.getValueAt(i,14).toString().equals("")?"":", Keterangan : "+tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " "))+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_alasan_kedatangan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,15);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alasan Kedatangan : "+e);
                        }
                    }

                    //Macam Kasus
                    if(tabMode.getValueAt(i,17).toString().equals("")){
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
                                                    "\"code\": \"29298-7\"," +
                                                    "\"display\": \"Reason for visit\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Macam Kasus\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_macam_kasus=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Macam Kasus : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,19).toString().equals("")){
                        arrSplit = tabMode.getValueAt(i,18).toString().split("/");
                        sistole="0";
                        try {
                            if(!arrSplit[0].equals("")){
                                sistole=arrSplit[0];
                            }
                        } catch (Exception e) {
                            sistole="0";
                        }
                        diastole="0";
                        try {
                            if(!arrSplit[1].equals("")){
                                diastole=arrSplit[1];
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
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+sistole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}," +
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
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_tekanan_darah=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 20).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,21);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,23).toString().equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 22).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_pernapasan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,23);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu Tubuh
                    if(tabMode.getValueAt(i,25).toString().equals("")){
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
                                            "\"text\": \"Suhu Tubuh\"" +
                                        "}," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 24).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,25);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu Tubuh : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,27).toString().equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 26).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_saturasi_o2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,27);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi O²(%) : "+e);
                        }
                    }

                    //Nyeri
                    if(tabMode.getValueAt(i,29).toString().equals("")){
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        nilaiNyeri(tabMode.getValueAt(i, 28).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,29);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nyeri : "+e);
                        }
                    }

                    //Anamnesa Singkat
                    if(tabMode.getValueAt(i,31).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"ClinicalImpression\"," +
                                        "\"status\": \"completed\","+
                                        "\"description\" : \""+tabMode.getValueAt(i,30).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") +"\"," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"assessor\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"prognosisCodeableConcept\": ["+
                                            "{"+
                                                "\"coding\": ["+
                                                    "{"+
                                                        "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-term\","+
                                                        "\"code\": \"PR000001\","+
                                                        "\"display\": \"Prognosis\""+
                                                    "}"+
                                                "]"+
                                            "}"+
                                        "]"+
                                   "}";
                            json=kirimBaru("ClinicalImpression");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igdsekunder","no_rawat=?","id_clinicalimpression_anamnesa=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,31);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Anamnesa Singkat : "+e);
                        }
                    }

                    //Catatan
                    if((!tabMode.getValueAt(i, 32).toString().equals("")) && tabMode.getValueAt(i, 33).toString().equals("")){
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
                                                    "\"code\": \"48767-8\"," +
                                                    "\"display\": \"Annotation comment [Interpretation] Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Catatan\"" +
                                        "}," +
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
                                        "\"valueString\": \"" +tabMode.getValueAt(i, 32).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igdsekunder","no_rawat=?","id_observation_catatan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,33);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Catatan : "+e);
                        }
                    }

                    //Keputusan
                    if(tabMode.getValueAt(i, 35).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                        "\"description\": \"" + tabMode.getValueAt(i, 34).toString()+"\"," +
                                        "\"category\": ["+
                                            "{"+
                                                "\"coding\": ["+
                                                    "{"+
                                                        "\"system\": \"http://snomed.info/sct\","+
                                                        "\"code\": \"771082000\","+
                                                        "\"display\": \"Acute medicine care plan\""+
                                                    "}"+
                                                "]"+
                                            "}"+
                                        "]," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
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
                                if(simpanID("data_triase_igdsekunder","no_rawat=?","id_careplan_keputusan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,35);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keputusan : "+e);
                        }
                    }

                    //Triase Skala 3
                    cekada=0;
                    StringBuilder iyembuilder = new StringBuilder();
                    ps=koneksi.prepareStatement(
                        "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                        "inner join master_triase_skala3 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala3.kode_pemeriksaan "+
                        "inner join data_triase_igddetail_skala3 on master_triase_skala3.kode_skala3=data_triase_igddetail_skala3.kode_skala3 "+
                        "where data_triase_igddetail_skala3.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                    );
                    try {
                        ps.setString(1,tabMode.getValueAt(i,1).toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            if(tabMode.getValueAt(i, 36).toString().equals("")){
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
                                                            "\"code\": \"75910-0\"," +
                                                            "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"Skala Triase\"" +
                                                "}," +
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
                                                "\"valueCodeableConcept\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"LA6114-8\"," +
                                                            "\"display\": \"3. Urgent\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"3. Urgent\"" +
                                                "}" +
                                           "}";
                                    json=kirimBaru("Observation");
                                    root = mapper.readTree(json);
                                    response = root.path("id");
                                    if(!response.asText().equals("")){
                                        if(simpanID("data_triase_igdsekunder","no_rawat=?","id_observation_skala=?",2,new String[]{
                                                response.asText(),tabMode.getValueAt(i,1).toString()
                                            })==true){
                                            tabMode.setValueAt(response.asText(), i,36);
                                        }
                                    }
                                }catch(Exception e){
                                    System.out.println("Notifikasi Triase Skala 3 : "+e);
                                }
                            }

                            rs.beforeFirst();
                            while(rs.next()){
                                ps2=koneksi.prepareStatement(
                                    "select data_triase_igddetail_skala3.kode_skala3,master_triase_skala3.pengkajian_skala3,data_triase_igddetail_skala3.id_observation_skala3 from master_triase_skala3 "+
                                    "inner join data_triase_igddetail_skala3 on master_triase_skala3.kode_skala3=data_triase_igddetail_skala3.kode_skala3 where master_triase_skala3.kode_pemeriksaan=? and "+
                                    "data_triase_igddetail_skala3.no_rawat=?"
                                );
                                try {
                                    ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                    ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        if(rs2.getString("id_observation_skala3").equals("")){
                                            try{
                                                headers = new HttpHeaders();
                                                headers.setContentType(MediaType.APPLICATION_JSON);
                                                headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                json = "{" +
                                                            "\"resourceType\": \"Observation\"," +
                                                            "\"status\": \"final\"," +
                                                            "\"category\": ["+
                                                                "{"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                            "\"code\": \"exam\","+
                                                                            "\"display\": \"Exam\""+
                                                                        "}"+
                                                                    "]"+
                                                                "}"+
                                                            "]," +
                                                            "\"code\": {"+
                                                                "\"coding\": ["+
                                                                    "{"+
                                                                        "\"system\": \"http://loinc.org\","+
                                                                        "\"code\": \"75321-0\","+
                                                                        "\"display\": \"Clinical finding\""+
                                                                    "}"+
                                                                "],"+
                                                                "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                            "}," +
                                                            "\"subject\": {"+
                                                                "\"reference\": \"Patient/" + idpasien + "\""+
                                                            "}," +
                                                            "\"performer\": ["+
                                                                "{"+
                                                                    "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                "}"+
                                                            "]," +
                                                            "\"encounter\": {"+
                                                                "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala3").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimBaru("Observation");
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    simpanID("data_triase_igddetail_skala3","no_rawat=? AND kode_skala3=?","id_observation_skala3=?",3,new String[]{
                                                        response.asText(),tabMode.getValueAt(i,1).toString(),rs2.getString("kode_skala3")
                                                    });
                                                    iyembuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                                }
                                            }catch(Exception e){
                                                System.out.println("Notifikasi Triase Skala 3 : "+e);
                                            }
                                        }else{
                                            iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala3")).append("\"},");
                                        }

                                        cekada++;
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
                        }
                    }catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs!=null){
                            rs.close();
                        }
                        if(ps!=null){
                            ps.close();
                        }
                    }

                    //Triase Skala 4
                    if(cekada==0){
                        ps=koneksi.prepareStatement(
                            "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                            "inner join master_triase_skala4 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala4.kode_pemeriksaan "+
                            "inner join data_triase_igddetail_skala4 on master_triase_skala4.kode_skala4=data_triase_igddetail_skala4.kode_skala4 "+
                            "where data_triase_igddetail_skala4.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                        );
                        try {
                            ps.setString(1,tabMode.getValueAt(i,1).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(tabMode.getValueAt(i, 36).toString().equals("")){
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
                                                                "\"code\": \"75910-0\"," +
                                                                "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"Skala Triase\"" +
                                                    "}," +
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
                                                    "\"valueCodeableConcept\": {" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://loinc.org\"," +
                                                                "\"code\": \"LA6115-5\"," +
                                                                "\"display\": \"4. Less Urgent\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"4. Less Urgent\"" +
                                                    "}" +
                                               "}";
                                        json=kirimBaru("Observation");
                                        root = mapper.readTree(json);
                                        response = root.path("id");
                                        if(!response.asText().equals("")){
                                            if(simpanID("data_triase_igdsekunder","no_rawat=?","id_observation_skala=?",2,new String[]{
                                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                                })==true){
                                                tabMode.setValueAt(response.asText(), i,36);
                                            }
                                        }
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Triase Skala 4 : "+e);
                                    }
                                }

                                rs.beforeFirst();
                                while(rs.next()){
                                    ps2=koneksi.prepareStatement(
                                        "select data_triase_igddetail_skala4.kode_skala4,master_triase_skala4.pengkajian_skala4,data_triase_igddetail_skala4.id_observation_skala4 from master_triase_skala4 "+
                                        "inner join data_triase_igddetail_skala4 on master_triase_skala4.kode_skala4=data_triase_igddetail_skala4.kode_skala4 where master_triase_skala4.kode_pemeriksaan=? and "+
                                        "data_triase_igddetail_skala4.no_rawat=?"
                                    );
                                    try {
                                        ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                        ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            if(rs2.getString("id_observation_skala4").equals("")){
                                                try{
                                                    headers = new HttpHeaders();
                                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                    json = "{" +
                                                                "\"resourceType\": \"Observation\"," +
                                                                "\"status\": \"final\"," +
                                                                "\"category\": ["+
                                                                    "{"+
                                                                        "\"coding\": ["+
                                                                            "{"+
                                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                                "\"code\": \"exam\","+
                                                                                "\"display\": \"Exam\""+
                                                                            "}"+
                                                                        "]"+
                                                                    "}"+
                                                                "]," +
                                                                "\"code\": {"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://loinc.org\","+
                                                                            "\"code\": \"75321-0\","+
                                                                            "\"display\": \"Clinical finding\""+
                                                                        "}"+
                                                                    "],"+
                                                                    "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                                "}," +
                                                                "\"subject\": {"+
                                                                    "\"reference\": \"Patient/" + idpasien + "\""+
                                                                "}," +
                                                                "\"performer\": ["+
                                                                    "{"+
                                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                    "}"+
                                                                "]," +
                                                                "\"encounter\": {"+
                                                                    "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                                "}," +
                                                                "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"valueString\": \"" + rs2.getString("pengkajian_skala4").replace("\"", "'") + "\"" +
                                                           "}";
                                                    json=kirimBaru("Observation");
                                                    root = mapper.readTree(json);
                                                    response = root.path("id");
                                                    if(!response.asText().equals("")){
                                                        simpanID("data_triase_igddetail_skala4","no_rawat=? AND kode_skala4=?","id_observation_skala4=?",3,new String[]{
                                                            response.asText(),tabMode.getValueAt(i,1).toString(),rs2.getString("kode_skala4")
                                                        });
                                                        iyembuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                                    }
                                                }catch(Exception e){
                                                    System.out.println("Notifikasi Triase Skala 4 : "+e);
                                                }
                                            }else{
                                                iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala4")).append("\"},");
                                            }

                                            cekada++;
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
                            }
                        }catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }
                    }

                    //Triase Skala 5
                    if(cekada==0){
                        ps=koneksi.prepareStatement(
                            "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                            "inner join master_triase_skala5 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala5.kode_pemeriksaan "+
                            "inner join data_triase_igddetail_skala5 on master_triase_skala5.kode_skala5=data_triase_igddetail_skala5.kode_skala5 "+
                            "where data_triase_igddetail_skala5.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                        );
                        try {
                            ps.setString(1,tabMode.getValueAt(i,1).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(tabMode.getValueAt(i, 36).toString().equals("")){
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
                                                                "\"code\": \"75910-0\"," +
                                                                "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"Skala Triase\"" +
                                                    "}," +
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
                                                    "\"valueCodeableConcept\": {" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://loinc.org\"," +
                                                                "\"code\": \"LA10137-0\"," +
                                                                "\"display\": \"5. Non Urgent\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"5. Non Urgent\"" +
                                                    "}" +
                                               "}";
                                        json=kirimBaru("Observation");
                                        root = mapper.readTree(json);
                                        response = root.path("id");
                                        if(!response.asText().equals("")){
                                            if(simpanID("data_triase_igdsekunder","no_rawat=?","id_observation_skala=?",2,new String[]{
                                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                                })==true){
                                                tabMode.setValueAt(response.asText(), i,36);
                                            }
                                        }
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Triase Skala 5 : "+e);
                                    }
                                }

                                rs.beforeFirst();
                                while(rs.next()){
                                    ps2=koneksi.prepareStatement(
                                        "select data_triase_igddetail_skala5.kode_skala5,master_triase_skala5.pengkajian_skala5,data_triase_igddetail_skala5.id_observation_skala5 from master_triase_skala5 "+
                                        "inner join data_triase_igddetail_skala5 on master_triase_skala5.kode_skala5=data_triase_igddetail_skala5.kode_skala5 where master_triase_skala5.kode_pemeriksaan=? and "+
                                        "data_triase_igddetail_skala5.no_rawat=?"
                                    );
                                    try {
                                        ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                        ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            if(rs2.getString("id_observation_skala5").equals("")){
                                                try{
                                                    headers = new HttpHeaders();
                                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                    json = "{" +
                                                                "\"resourceType\": \"Observation\"," +
                                                                "\"status\": \"final\"," +
                                                                "\"category\": ["+
                                                                    "{"+
                                                                        "\"coding\": ["+
                                                                            "{"+
                                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                                "\"code\": \"exam\","+
                                                                                "\"display\": \"Exam\""+
                                                                            "}"+
                                                                        "]"+
                                                                    "}"+
                                                                "]," +
                                                                "\"code\": {"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://loinc.org\","+
                                                                            "\"code\": \"75321-0\","+
                                                                            "\"display\": \"Clinical finding\""+
                                                                        "}"+
                                                                    "],"+
                                                                    "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                                "}," +
                                                                "\"subject\": {"+
                                                                    "\"reference\": \"Patient/" + idpasien + "\""+
                                                                "}," +
                                                                "\"performer\": ["+
                                                                    "{"+
                                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                    "}"+
                                                                "]," +
                                                                "\"encounter\": {"+
                                                                    "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                                "}," +
                                                                "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"valueString\": \"" + rs2.getString("pengkajian_skala5").replace("\"", "'") + "\"" +
                                                           "}";
                                                    json=kirimBaru("Observation");
                                                    root = mapper.readTree(json);
                                                    response = root.path("id");
                                                    if(!response.asText().equals("")){
                                                        simpanID("data_triase_igddetail_skala5","no_rawat=? AND kode_skala5=?","id_observation_skala5=?",3,new String[]{
                                                            response.asText(),tabMode.getValueAt(i,1).toString(),rs2.getString("kode_skala5")
                                                        });
                                                        iyembuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                                    }
                                                }catch(Exception e){
                                                    System.out.println("Notifikasi Triase Skala 5 : "+e);
                                                }
                                            }else{
                                                iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala5")).append("\"},");
                                            }

                                            cekada++;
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
                            }
                        }catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }
                    }

                    //Composition IGD Sekunder
                    if((!tabMode.getValueAt(i,10).toString().equals(""))&&(!tabMode.getValueAt(i,12).toString().equals(""))&&(!tabMode.getValueAt(i,15).toString().equals(""))&&(!tabMode.getValueAt(i,17).toString().equals(""))&&
                            (!tabMode.getValueAt(i,19).toString().equals(""))&&(!tabMode.getValueAt(i,21).toString().equals(""))&&(!tabMode.getValueAt(i,23).toString().equals(""))&&(!tabMode.getValueAt(i,25).toString().equals(""))&&
                            (!tabMode.getValueAt(i,27).toString().equals(""))&&(!tabMode.getValueAt(i,29).toString().equals(""))&&(!tabMode.getValueAt(i,31).toString().equals(""))&&(!tabMode.getValueAt(i,33).toString().equals(""))&&
                            (!tabMode.getValueAt(i,35).toString().equals(""))&&(!tabMode.getValueAt(i,36).toString().equals(""))&&tabMode.getValueAt(i,37).toString().equals("")){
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
                                                    "\"code\": \"75500-9\"," +
                                                    "\"display\": \"Triage note\"" +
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
                                        "\"title\": \"Data Triase IGD Sekunder\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Identitas & Kedatangan\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"11459-5\"," +
                                                            "\"display\": \"Transport mode EMS system\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Anamnesa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"ClinicalImpression/"+tabMode.getValueAt(i,31).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Tanda Vital\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"8716-3\"," +
                                                            "\"display\": \"Vital signs note\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Pengkajian & Skala/Kategori Triase\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"11283-9\"," +
                                                            "\"display\": \"Acuity assessment [Function] at First encounter\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    iyembuilder.toString()+
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Catatan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,33).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Plan/Keputusan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,35).toString()+"\"}," +
                                                    "{\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"}" +
                                                "]" +
                                            "}" +
                                        "]" +
                                    "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("data_triase_igd","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,37);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Triase IGD Sekunder : "+e);
                        }
                    }
                    iyembuilder=null;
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
                    //Cara Masuk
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"301998005\"," +
                                                    "\"display\": \"Ability to move\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Cara masuk IGD\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,9).toString()+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,10).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Cara Masuk IGD : "+e);
                        }
                    }

                    //Transportasi
                    if(!tabMode.getValueAt(i,12).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,12).toString()+"\"," +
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
                                            "\"text\": \"Alat transportasi kedatangan\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,11).toString()+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,12).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alat Transportasi : "+e);
                        }
                    }

                    //Alasan Kedatangan
                    if(!tabMode.getValueAt(i,15).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,15).toString()+"\"," +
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
                                                    "\"code\": \"11293-8\"," +
                                                    "\"display\": \"Type of Referral source\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Alasan Kedatangan/Alasan Rujukan\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,13).toString()+(tabMode.getValueAt(i,14).toString().equals("")?"":", Keterangan : "+tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " "))+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,15).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alasan Kedatangan : "+e);
                        }
                    }

                    //Macam Kasus
                    if(!tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,17).toString()+"\"," +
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
                                                    "\"code\": \"29298-7\"," +
                                                    "\"display\": \"Reason for visit\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Macam Kasus\"" +
                                        "}," +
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
                                        "\"valueString\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Macam Kasus : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,19).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,18).toString())){
                        arrSplit = tabMode.getValueAt(i,18).toString().split("/");
                        sistole="0";
                        try {
                            if(!arrSplit[0].equals("")){
                                sistole=arrSplit[0];
                            }
                        } catch (Exception e) {
                            sistole="0";
                        }
                        diastole="0";
                        try {
                            if(!arrSplit[1].equals("")){
                                diastole=arrSplit[1];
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
                                        "\"id\": \""+tabMode.getValueAt(i,19).toString()+"\"," +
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
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"valueQuantity\" : {" +
                                                    "\"value\" : "+sistole+"," +
                                                    "\"unit\" : \"mmHg\"," +
                                                    "\"system\" : \"http://unitsofmeasure.org\"," +
                                                    "\"code\" : \"mm[Hg]\"" +
                                                "}" +
                                            "}," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 20).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,21).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,23).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 22).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,23).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu Tubuh
                    if(!tabMode.getValueAt(i,25).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,25).toString()+"\"," +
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
                                            "\"text\": \"Suhu Tubuh\"" +
                                        "}," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 24).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,25).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu Tubuh : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,27).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,27).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i, 26).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,27).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi O²(%) : "+e);
                        }
                    }

                    //Nyeri
                    if(!tabMode.getValueAt(i,29).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,29).toString()+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        nilaiNyeri(tabMode.getValueAt(i, 28).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,29).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nyeri : "+e);
                        }
                    }

                    //Anamnesa Singkat
                    if(!tabMode.getValueAt(i,31).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"ClinicalImpression\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,31).toString()+"\"," +
                                        "\"status\": \"completed\","+
                                        "\"description\" : \""+tabMode.getValueAt(i,30).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") +"\"," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"assessor\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"prognosisCodeableConcept\": ["+
                                            "{"+
                                                "\"coding\": ["+
                                                    "{"+
                                                        "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-term\","+
                                                        "\"code\": \"PR000001\","+
                                                        "\"display\": \"Prognosis\""+
                                                    "}"+
                                                "]"+
                                            "}"+
                                        "]"+
                                   "}";
                            json=kirimUbah("ClinicalImpression",tabMode.getValueAt(i,31).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Anamnesa Singkat : "+e);
                        }
                    }

                    //Catatan
                    if((!tabMode.getValueAt(i, 32).toString().equals("")) && (!tabMode.getValueAt(i, 33).toString().equals(""))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,33).toString()+"\"," +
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
                                                    "\"code\": \"48767-8\"," +
                                                    "\"display\": \"Annotation comment [Interpretation] Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Catatan\"" +
                                        "}," +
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
                                        "\"valueString\": \"" +tabMode.getValueAt(i, 32).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,33).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Catatan : "+e);
                        }
                    }

                    //Keputusan
                    if(!tabMode.getValueAt(i, 35).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,35).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                        "\"description\": \"" + tabMode.getValueAt(i, 34).toString()+"\"," +
                                        "\"category\": ["+
                                            "{"+
                                                "\"coding\": ["+
                                                    "{"+
                                                        "\"system\": \"http://snomed.info/sct\","+
                                                        "\"code\": \"771082000\","+
                                                        "\"display\": \"Acute medicine care plan\""+
                                                    "}"+
                                                "]"+
                                            "}"+
                                        "]," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                        "}," +
                                        "\"author\": {"+
                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                        "}," +
                                        "\"period\": {"+
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                        "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,35).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keputusan : "+e);
                        }
                    }

                    //Triase Skala 3
                    cekada=0;
                    StringBuilder iyembuilder = new StringBuilder();
                    ps=koneksi.prepareStatement(
                        "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                        "inner join master_triase_skala3 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala3.kode_pemeriksaan "+
                        "inner join data_triase_igddetail_skala3 on master_triase_skala3.kode_skala3=data_triase_igddetail_skala3.kode_skala3 "+
                        "where data_triase_igddetail_skala3.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                    );
                    try {
                        ps.setString(1,tabMode.getValueAt(i,1).toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            if(!tabMode.getValueAt(i, 36).toString().equals("")){
                                try{
                                    headers = new HttpHeaders();
                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                    json = "{" +
                                                "\"resourceType\": \"Observation\"," +
                                                "\"id\": \""+tabMode.getValueAt(i,36).toString()+"\"," +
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
                                                            "\"code\": \"75910-0\"," +
                                                            "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"Skala Triase\"" +
                                                "}," +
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
                                                "\"valueCodeableConcept\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"LA6114-8\"," +
                                                            "\"display\": \"3. Urgent\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"3. Urgent\"" +
                                                "}" +
                                           "}";
                                    json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                                }catch(Exception e){
                                    System.out.println("Notifikasi Triase Skala 3 : "+e);
                                }
                            }

                            rs.beforeFirst();
                            while(rs.next()){
                                ps2=koneksi.prepareStatement(
                                    "select data_triase_igddetail_skala3.kode_skala3,master_triase_skala3.pengkajian_skala3,data_triase_igddetail_skala3.id_observation_skala3 from master_triase_skala3 "+
                                    "inner join data_triase_igddetail_skala3 on master_triase_skala3.kode_skala3=data_triase_igddetail_skala3.kode_skala3 where master_triase_skala3.kode_pemeriksaan=? and "+
                                    "data_triase_igddetail_skala3.no_rawat=?"
                                );
                                try {
                                    ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                    ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        if(!rs2.getString("id_observation_skala3").equals("")){
                                            try{
                                                headers = new HttpHeaders();
                                                headers.setContentType(MediaType.APPLICATION_JSON);
                                                headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                json = "{" +
                                                            "\"resourceType\": \"Observation\"," +
                                                            "\"id\": \""+rs2.getString("id_observation_skala3")+"\"," +
                                                            "\"status\": \"final\"," +
                                                            "\"category\": ["+
                                                                "{"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                            "\"code\": \"exam\","+
                                                                            "\"display\": \"Exam\""+
                                                                        "}"+
                                                                    "]"+
                                                                "}"+
                                                            "]," +
                                                            "\"code\": {"+
                                                                "\"coding\": ["+
                                                                    "{"+
                                                                        "\"system\": \"http://loinc.org\","+
                                                                        "\"code\": \"75321-0\","+
                                                                        "\"display\": \"Clinical finding\""+
                                                                    "}"+
                                                                "],"+
                                                                "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                            "}," +
                                                            "\"subject\": {"+
                                                                "\"reference\": \"Patient/" + idpasien + "\""+
                                                            "}," +
                                                            "\"performer\": ["+
                                                                "{"+
                                                                    "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                "}"+
                                                            "]," +
                                                            "\"encounter\": {"+
                                                                "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala3").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimUbah("Observation",rs2.getString("id_observation_skala3"));
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala3")).append("\"},");
                                                }
                                            }catch(Exception e){
                                                System.out.println("Notifikasi Triase Skala 3 : "+e);
                                            }
                                        }

                                        cekada++;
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
                        }
                    }catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs!=null){
                            rs.close();
                        }
                        if(ps!=null){
                            ps.close();
                        }
                    }

                    //Triase Skala 4
                    if(cekada==0){
                        ps=koneksi.prepareStatement(
                            "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                            "inner join master_triase_skala4 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala4.kode_pemeriksaan "+
                            "inner join data_triase_igddetail_skala4 on master_triase_skala4.kode_skala4=data_triase_igddetail_skala4.kode_skala4 "+
                            "where data_triase_igddetail_skala4.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                        );
                        try {
                            ps.setString(1,tabMode.getValueAt(i,1).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(!tabMode.getValueAt(i, 36).toString().equals("")){
                                    try{
                                        headers = new HttpHeaders();
                                        headers.setContentType(MediaType.APPLICATION_JSON);
                                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                        json = "{" +
                                                    "\"resourceType\": \"Observation\"," +
                                                    "\"id\": \""+tabMode.getValueAt(i,36).toString()+"\"," +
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
                                                                "\"code\": \"75910-0\"," +
                                                                "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"Skala Triase\"" +
                                                    "}," +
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
                                                    "\"valueCodeableConcept\": {" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://loinc.org\"," +
                                                                "\"code\": \"LA6115-5\"," +
                                                                "\"display\": \"4. Less Urgent\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"4. Less Urgent\"" +
                                                    "}" +
                                               "}";
                                        json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Triase Skala 4 : "+e);
                                    }
                                }

                                rs.beforeFirst();
                                while(rs.next()){
                                    ps2=koneksi.prepareStatement(
                                        "select data_triase_igddetail_skala4.kode_skala4,master_triase_skala4.pengkajian_skala4,data_triase_igddetail_skala4.id_observation_skala4 from master_triase_skala4 "+
                                        "inner join data_triase_igddetail_skala4 on master_triase_skala4.kode_skala4=data_triase_igddetail_skala4.kode_skala4 where master_triase_skala4.kode_pemeriksaan=? and "+
                                        "data_triase_igddetail_skala4.no_rawat=?"
                                    );
                                    try {
                                        ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                        ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            if(!rs2.getString("id_observation_skala4").equals("")){
                                                try{
                                                    headers = new HttpHeaders();
                                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                    json = "{" +
                                                                "\"resourceType\": \"Observation\"," +
                                                                "\"id\": \""+rs2.getString("id_observation_skala4")+"\"," +
                                                                "\"status\": \"final\"," +
                                                                "\"category\": ["+
                                                                    "{"+
                                                                        "\"coding\": ["+
                                                                            "{"+
                                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                                "\"code\": \"exam\","+
                                                                                "\"display\": \"Exam\""+
                                                                            "}"+
                                                                        "]"+
                                                                    "}"+
                                                                "]," +
                                                                "\"code\": {"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://loinc.org\","+
                                                                            "\"code\": \"75321-0\","+
                                                                            "\"display\": \"Clinical finding\""+
                                                                        "}"+
                                                                    "],"+
                                                                    "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                                "}," +
                                                                "\"subject\": {"+
                                                                    "\"reference\": \"Patient/" + idpasien + "\""+
                                                                "}," +
                                                                "\"performer\": ["+
                                                                    "{"+
                                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                    "}"+
                                                                "]," +
                                                                "\"encounter\": {"+
                                                                    "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                                "}," +
                                                                "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"valueString\": \"" + rs2.getString("pengkajian_skala4").replace("\"", "'") + "\"" +
                                                           "}";
                                                    json=kirimUbah("Observation",rs2.getString("id_observation_skala4"));
                                                    root = mapper.readTree(json);
                                                    response = root.path("id");
                                                    if(!response.asText().equals("")){
                                                        iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala4")).append("\"},");
                                                    }
                                                }catch(Exception e){
                                                    System.out.println("Notifikasi Triase Skala 4 : "+e);
                                                }
                                            }

                                            cekada++;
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
                            }
                        }catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }
                    }

                    //Triase Skala 5
                    if(cekada==0){
                        ps=koneksi.prepareStatement(
                            "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                            "inner join master_triase_skala5 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala5.kode_pemeriksaan "+
                            "inner join data_triase_igddetail_skala5 on master_triase_skala5.kode_skala5=data_triase_igddetail_skala5.kode_skala5 "+
                            "where data_triase_igddetail_skala5.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                        );
                        try {
                            ps.setString(1,tabMode.getValueAt(i,1).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(!tabMode.getValueAt(i, 36).toString().equals("")){
                                    try{
                                        headers = new HttpHeaders();
                                        headers.setContentType(MediaType.APPLICATION_JSON);
                                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                        json = "{" +
                                                    "\"resourceType\": \"Observation\"," +
                                                    "\"id\": \""+tabMode.getValueAt(i,36).toString()+"\"," +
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
                                                                "\"code\": \"75910-0\"," +
                                                                "\"display\": \"Canadian triage and acuity scale [CTAS]\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"Skala Triase\"" +
                                                    "}," +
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
                                                    "\"valueCodeableConcept\": {" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \"http://loinc.org\"," +
                                                                "\"code\": \"LA10137-0\"," +
                                                                "\"display\": \"5. Non Urgent\"" +
                                                            "}" +
                                                        "]," +
                                                        "\"text\": \"5. Non Urgent\"" +
                                                    "}" +
                                               "}";
                                        json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Triase Skala 5 : "+e);
                                    }
                                }

                                rs.beforeFirst();
                                while(rs.next()){
                                    ps2=koneksi.prepareStatement(
                                        "select data_triase_igddetail_skala5.kode_skala5,master_triase_skala5.pengkajian_skala5,data_triase_igddetail_skala5.id_observation_skala5 from master_triase_skala5 "+
                                        "inner join data_triase_igddetail_skala5 on master_triase_skala5.kode_skala5=data_triase_igddetail_skala5.kode_skala5 where master_triase_skala5.kode_pemeriksaan=? and "+
                                        "data_triase_igddetail_skala5.no_rawat=?"
                                    );
                                    try {
                                        ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                        ps2.setString(2,tabMode.getValueAt(i,1).toString());
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            if(!rs2.getString("id_observation_skala5").equals("")){
                                                try{
                                                    headers = new HttpHeaders();
                                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                    json = "{" +
                                                                "\"resourceType\": \"Observation\"," +
                                                                "\"id\": \""+rs2.getString("id_observation_skala5")+"\"," +
                                                                "\"status\": \"final\"," +
                                                                "\"category\": ["+
                                                                    "{"+
                                                                        "\"coding\": ["+
                                                                            "{"+
                                                                                "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\","+
                                                                                "\"code\": \"exam\","+
                                                                                "\"display\": \"Exam\""+
                                                                            "}"+
                                                                        "]"+
                                                                    "}"+
                                                                "]," +
                                                                "\"code\": {"+
                                                                    "\"coding\": ["+
                                                                        "{"+
                                                                            "\"system\": \"http://loinc.org\","+
                                                                            "\"code\": \"75321-0\","+
                                                                            "\"display\": \"Clinical finding\""+
                                                                        "}"+
                                                                    "],"+
                                                                    "\"text\": \"" + rs.getString("nama_pemeriksaan").replace("\\", "/").replace("\"", "'") + "\""+
                                                                "}," +
                                                                "\"subject\": {"+
                                                                    "\"reference\": \"Patient/" + idpasien + "\""+
                                                                "}," +
                                                                "\"performer\": ["+
                                                                    "{"+
                                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                                    "}"+
                                                                "]," +
                                                                "\"encounter\": {"+
                                                                    "\"reference\": \"Encounter/" + tabMode.getValueAt(i, 5).toString() + "\""+
                                                                "}," +
                                                                "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                                                "\"valueString\": \"" + rs2.getString("pengkajian_skala5").replace("\"", "'") + "\"" +
                                                           "}";
                                                    json=kirimUbah("Observation",rs2.getString("id_observation_skala5"));
                                                    root = mapper.readTree(json);
                                                    response = root.path("id");
                                                    if(!response.asText().equals("")){
                                                        iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala5")).append("\"},");
                                                    }
                                                }catch(Exception e){
                                                    System.out.println("Notifikasi Triase Skala 5 : "+e);
                                                }
                                            }

                                            cekada++;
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
                            }
                        }catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }
                    }

                    //Composition IGD Sekunder
                    if((!tabMode.getValueAt(i,10).toString().equals(""))&&(!tabMode.getValueAt(i,12).toString().equals(""))&&(!tabMode.getValueAt(i,15).toString().equals(""))&&(!tabMode.getValueAt(i,17).toString().equals(""))&&
                            (!tabMode.getValueAt(i,19).toString().equals(""))&&(!tabMode.getValueAt(i,21).toString().equals(""))&&(!tabMode.getValueAt(i,23).toString().equals(""))&&(!tabMode.getValueAt(i,25).toString().equals(""))&&
                            (!tabMode.getValueAt(i,27).toString().equals(""))&&(!tabMode.getValueAt(i,29).toString().equals(""))&&(!tabMode.getValueAt(i,31).toString().equals(""))&&(!tabMode.getValueAt(i,33).toString().equals(""))&&
                            (!tabMode.getValueAt(i,35).toString().equals(""))&&(!tabMode.getValueAt(i,36).toString().equals(""))&&(!tabMode.getValueAt(i,37).toString().equals(""))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,37).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"75500-9\"," +
                                                    "\"display\": \"Triage note\"" +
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
                                        "\"title\": \"Data Triase IGD Sekunder\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Identitas & Kedatangan\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"11459-5\"," +
                                                            "\"display\": \"Transport mode EMS system\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Anamnesa\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"ClinicalImpression/"+tabMode.getValueAt(i,31).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Tanda Vital\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"8716-3\"," +
                                                            "\"display\": \"Vital signs note\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,27).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Pengkajian & Skala/Kategori Triase\"," +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \"http://loinc.org\"," +
                                                            "\"code\": \"11283-9\"," +
                                                            "\"display\": \"Acuity assessment [Function] at First encounter\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"entry\": [" +
                                                    iyembuilder.toString()+
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Catatan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,33).toString()+"\"}" +
                                                "]" +
                                            "}," +
                                            "{" +
                                                "\"title\": \"Plan/Keputusan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"CarePlan/"+tabMode.getValueAt(i,35).toString()+"\"}," +
                                                    "{\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"}" +
                                                "]" +
                                            "}" +
                                        "]" +
                                    "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,37).toString());
                            tabMode.setValueAt(false,i,0);
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Triase IGD Sekunder : "+e);
                        }
                    }
                    iyembuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
