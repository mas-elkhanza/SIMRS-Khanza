package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionIGDSekunder extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,data_triase_igdsekunder.tanggaltriase,data_triase_igd.cara_masuk,data_triase_igd.id_observation_cara_masuk,"+
               "data_triase_igd.alat_transportasi,data_triase_igd.id_observation_alat_transportasi,data_triase_igd.alasan_kedatangan,data_triase_igd.keterangan_kedatangan,data_triase_igd.id_observation_alasan_kedatangan,master_triase_macam_kasus.macam_kasus,data_triase_igd.id_observation_macam_kasus,"+
               "data_triase_igd.tekanan_darah,data_triase_igd.id_observation_tekanan_darah,data_triase_igd.nadi,data_triase_igd.id_observation_nadi,data_triase_igd.pernapasan,data_triase_igd.id_observation_pernapasan,data_triase_igd.suhu,data_triase_igd.id_observation_suhu,data_triase_igd.saturasi_o2,"+
               "data_triase_igd.id_observation_saturasi_o2,data_triase_igd.nyeri,data_triase_igd.id_observation_nyeri,data_triase_igdsekunder.anamnesa_singkat,data_triase_igdsekunder.id_clinicalimpression_anamnesa,data_triase_igdsekunder.catatan,data_triase_igdsekunder.id_observation_catatan,"+
               "data_triase_igdsekunder.plan,data_triase_igdsekunder.id_careplan_keputusan,data_triase_igdsekunder.id_observation_skala,data_triase_igd.id_composition from reg_periksa inner join data_triase_igd on reg_periksa.no_rawat=data_triase_igd.no_rawat "+
               "inner join data_triase_igdsekunder on data_triase_igd.no_rawat=data_triase_igdsekunder.no_rawat inner join pegawai on data_triase_igdsekunder.nik=pegawai.nik inner join master_triase_macam_kasus on data_triase_igd.kode_kasus=master_triase_macam_kasus.kode_kasus  "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where data_triase_igdsekunder.tanggaltriase between ? and ? "+"and data_triase_igd.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggaltriase"),rsdata.getString("cara_masuk"),rsdata.getString("id_observation_cara_masuk"),
                        rsdata.getString("alat_transportasi"),rsdata.getString("id_observation_alat_transportasi"),rsdata.getString("alasan_kedatangan"),rsdata.getString("keterangan_kedatangan"),rsdata.getString("id_observation_alasan_kedatangan"),rsdata.getString("macam_kasus"),rsdata.getString("id_observation_macam_kasus"),
                        rsdata.getString("tekanan_darah"),rsdata.getString("id_observation_tekanan_darah"),rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),rsdata.getString("pernapasan"),rsdata.getString("id_observation_pernapasan"),rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("saturasi_o2"),
                        rsdata.getString("id_observation_saturasi_o2"),rsdata.getString("nyeri"),rsdata.getString("id_observation_nyeri"),rsdata.getString("anamnesa_singkat"),rsdata.getString("id_clinicalimpression_anamnesa"),rsdata.getString("catatan"),rsdata.getString("id_observation_catatan"),rsdata.getString("plan"),
                        rsdata.getString("id_careplan_keputusan"),rsdata.getString("id_observation_skala"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi IGD Sekunder : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                //Cara Masuk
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[9].toString()+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_observation_cara_masuk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Masuk IGD : "+e);
                    }
                }

                //Transportasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[11].toString()+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_observation_alat_transportasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Transportasi : "+e);
                    }
                }

                //Alasan Kedatangan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[13].toString()+(baris[14].toString().equals("")?"":", Keterangan : "+baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " "))+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_observation_alasan_kedatangan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alasan Kedatangan : "+e);
                    }
                }

                //Macam Kasus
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_observation_macam_kasus=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Macam Kasus : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[19].toString().equals("")&&SatuSehatNilai.tensi(baris[18].toString())){
                    arrSplit = baris[18].toString().split("/");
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(baris[21].toString().equals("")&&!SatuSehatNilai.angka(baris[20].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[20].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(baris[23].toString().equals("")&&!SatuSehatNilai.angka(baris[22].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[22].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu Tubuh
                if(baris[25].toString().equals("")&&!SatuSehatNilai.angka(baris[24].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[24].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[25]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu Tubuh : "+e);
                    }
                }

                //Saturasi Oksigen
                if(baris[27].toString().equals("")&&!SatuSehatNilai.angka(baris[26].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[26].toString()) + "," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[27]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi O²(%) : "+e);
                    }
                }

                //Nyeri
                if(baris[29].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    nilaiNyeri(baris[28].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[29]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nyeri : "+e);
                    }
                }

                //Anamnesa Singkat
                if(baris[31].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"ClinicalImpression\"," +
                                    "\"status\": \"completed\","+
                                    "\"description\" : \""+baris[30].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") +"\"," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"assessor\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[31]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesa Singkat : "+e);
                    }
                }

                //Catatan
                if((!baris[32].toString().equals("")) && baris[33].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \"" +baris[32].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igdsekunder","no_rawat=?","id_observation_catatan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[33]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Catatan : "+e);
                    }
                }

                //Keputusan
                if(baris[35].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                    "\"description\": \"" + baris[34].toString()+"\"," +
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
                            if(simpanID("data_triase_igdsekunder","no_rawat=?","id_careplan_keputusan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[35]=response.asText();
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
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                            response.asText(),baris[1].toString()
                                        })==true){
                                        baris[36]=response.asText();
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
                                ps2.setString(2,baris[1].toString());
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
                                                            "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                        "}," +
                                                        "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                        "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                        "\"valueString\": \"" + rs2.getString("pengkajian_skala3").replace("\"", "'") + "\"" +
                                                   "}";
                                            json=kirimBaru("Observation");
                                            root = mapper.readTree(json);
                                            response = root.path("id");
                                            if(!response.asText().equals("")){
                                                simpanID("data_triase_igddetail_skala3","no_rawat=? AND kode_skala3=?","id_observation_skala3=?",3,new String[]{
                                                    response.asText(),baris[1].toString(),rs2.getString("kode_skala3")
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
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                                "}," +
                                                "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                                response.asText(),baris[1].toString()
                                            })==true){
                                            baris[36]=response.asText();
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
                                    ps2.setString(2,baris[1].toString());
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
                                                                "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala4").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimBaru("Observation");
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    simpanID("data_triase_igddetail_skala4","no_rawat=? AND kode_skala4=?","id_observation_skala4=?",3,new String[]{
                                                        response.asText(),baris[1].toString(),rs2.getString("kode_skala4")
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
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                                "}," +
                                                "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                                response.asText(),baris[1].toString()
                                            })==true){
                                            baris[36]=response.asText();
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
                                    ps2.setString(2,baris[1].toString());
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
                                                                "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala5").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimBaru("Observation");
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    simpanID("data_triase_igddetail_skala5","no_rawat=? AND kode_skala5=?","id_observation_skala5=?",3,new String[]{
                                                        response.asText(),baris[1].toString(),rs2.getString("kode_skala5")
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
                if((!baris[10].toString().equals(""))&&(!baris[12].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[17].toString().equals(""))&&
                        (!baris[19].toString().equals(""))&&(!baris[21].toString().equals(""))&&(!baris[23].toString().equals(""))&&(!baris[25].toString().equals(""))&&
                        (!baris[27].toString().equals(""))&&(!baris[29].toString().equals(""))&&(!baris[31].toString().equals(""))&&(!baris[33].toString().equals(""))&&
                        (!baris[35].toString().equals(""))&&(!baris[36].toString().equals(""))&&baris[37].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Anamnesa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"ClinicalImpression/"+baris[31].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[25].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[27].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[29].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Catatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Plan/Keputusan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"CarePlan/"+baris[35].toString()+"\"}," +
                                                "{\"reference\": \"Encounter/"+baris[5].toString()+"\"}" +
                                            "]" +
                                        "}" +
                                    "]" +
                                "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igd","no_rawat=?","id_composition=?",2,new String[]{
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[37]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                //Cara Masuk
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[9].toString()+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Masuk IGD : "+e);
                    }
                }

                //Transportasi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[11].toString()+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Transportasi : "+e);
                    }
                }

                //Alasan Kedatangan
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[13].toString()+(baris[14].toString().equals("")?"":", Keterangan : "+baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " "))+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alasan Kedatangan : "+e);
                    }
                }

                //Macam Kasus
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Macam Kasus : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[19].toString().equals("")&&SatuSehatNilai.tensi(baris[18].toString())){
                    arrSplit = baris[18].toString().split("/");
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
                                    "\"id\": \""+baris[19].toString()+"\"," +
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
                        json=kirimUbah("Observation",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(!baris[21].toString().equals("")&&!SatuSehatNilai.angka(baris[20].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[21].toString()+"\"," +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[20].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(!baris[23].toString().equals("")&&!SatuSehatNilai.angka(baris[22].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[22].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu Tubuh
                if(!baris[25].toString().equals("")&&!SatuSehatNilai.angka(baris[24].toString()).equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[24].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[25].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu Tubuh : "+e);
                    }
                }

                //Saturasi Oksigen
                if(!baris[27].toString().equals("")&&!SatuSehatNilai.angka(baris[26].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[27].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[26].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[27].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi O²(%) : "+e);
                    }
                }

                //Nyeri
                if(!baris[29].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[29].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    nilaiNyeri(baris[28].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[29].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nyeri : "+e);
                    }
                }

                //Anamnesa Singkat
                if(!baris[31].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"ClinicalImpression\"," +
                                    "\"id\": \""+baris[31].toString()+"\"," +
                                    "\"status\": \"completed\","+
                                    "\"description\" : \""+baris[30].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") +"\"," +
                                    "\"subject\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"assessor\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                        json=kirimUbah("ClinicalImpression",baris[31].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesa Singkat : "+e);
                    }
                }

                //Catatan
                if((!baris[32].toString().equals("")) && (!baris[33].toString().equals(""))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[33].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \"" +baris[32].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                               "}";
                        json=kirimUbah("Observation",baris[33].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Catatan : "+e);
                    }
                }

                //Keputusan
                if(!baris[35].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[35].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                    "\"description\": \"" + baris[34].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"author\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"period\": {"+
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                    "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[35].toString());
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
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                json=kirimUbah("Observation",baris[36].toString());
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
                                ps2.setString(2,baris[1].toString());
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
                                                            "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                        "}," +
                                                        "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                        "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                                "}," +
                                                "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                    json=kirimUbah("Observation",baris[36].toString());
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
                                    ps2.setString(2,baris[1].toString());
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
                                                                "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                    "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                                "}," +
                                                "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                    json=kirimUbah("Observation",baris[36].toString());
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
                                    ps2.setString(2,baris[1].toString());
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
                                                                "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                            "}," +
                                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                if((!baris[10].toString().equals(""))&&(!baris[12].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[17].toString().equals(""))&&
                        (!baris[19].toString().equals(""))&&(!baris[21].toString().equals(""))&&(!baris[23].toString().equals(""))&&(!baris[25].toString().equals(""))&&
                        (!baris[27].toString().equals(""))&&(!baris[29].toString().equals(""))&&(!baris[31].toString().equals(""))&&(!baris[33].toString().equals(""))&&
                        (!baris[35].toString().equals(""))&&(!baris[36].toString().equals(""))&&(!baris[37].toString().equals(""))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Composition\"," +
                                    "\"id\": \""+baris[37].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Anamnesa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"ClinicalImpression/"+baris[31].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[25].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[27].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[29].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Catatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Plan/Keputusan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"CarePlan/"+baris[35].toString()+"\"}," +
                                                "{\"reference\": \"Encounter/"+baris[5].toString()+"\"}" +
                                            "]" +
                                        "}" +
                                    "]" +
                                "}";
                        json=kirimUbah("Composition",baris[37].toString());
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
