package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionIGDPrimer extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,data_triase_igdprimer.tanggaltriase,data_triase_igd.cara_masuk,data_triase_igd.id_observation_cara_masuk,"+
               "data_triase_igd.alat_transportasi,data_triase_igd.id_observation_alat_transportasi,data_triase_igd.alasan_kedatangan,data_triase_igd.keterangan_kedatangan,data_triase_igd.id_observation_alasan_kedatangan,master_triase_macam_kasus.macam_kasus,data_triase_igd.id_observation_macam_kasus,"+
               "data_triase_igd.tekanan_darah,data_triase_igd.id_observation_tekanan_darah,data_triase_igd.nadi,data_triase_igd.id_observation_nadi,data_triase_igd.pernapasan,data_triase_igd.id_observation_pernapasan,data_triase_igd.suhu,data_triase_igd.id_observation_suhu,data_triase_igd.saturasi_o2,"+
               "data_triase_igd.id_observation_saturasi_o2,data_triase_igd.nyeri,data_triase_igd.id_observation_nyeri,data_triase_igdprimer.keluhan_utama,data_triase_igdprimer.id_observation_keluhan_utama,data_triase_igdprimer.kebutuhan_khusus,data_triase_igdprimer.id_observation_kebutuhan_khusus,"+
               "data_triase_igdprimer.catatan,data_triase_igdprimer.id_observation_catatan,data_triase_igdprimer.plan,data_triase_igdprimer.id_careplan_keputusan,data_triase_igdprimer.id_observation_skala,data_triase_igd.id_composition from reg_periksa inner join data_triase_igd on reg_periksa.no_rawat=data_triase_igd.no_rawat "+
               "inner join data_triase_igdprimer on data_triase_igd.no_rawat=data_triase_igdprimer.no_rawat inner join pegawai on data_triase_igdprimer.nik=pegawai.nik inner join master_triase_macam_kasus on data_triase_igd.kode_kasus=master_triase_macam_kasus.kode_kasus  "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where data_triase_igdprimer.tanggaltriase between ? and ? "+"and data_triase_igd.id_composition"+saring+" "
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
                        rsdata.getString("id_observation_saturasi_o2"),rsdata.getString("nyeri"),rsdata.getString("id_observation_nyeri"),rsdata.getString("keluhan_utama"),rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("kebutuhan_khusus"),rsdata.getString("id_observation_kebutuhan_khusus"),rsdata.getString("catatan"),
                        rsdata.getString("id_observation_catatan"),rsdata.getString("plan"),rsdata.getString("id_careplan_keputusan"),rsdata.getString("id_observation_skala"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi IGD Primer : "+e);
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

                //Keluhan Utama
                if(baris[31].toString().equals("")){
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
                                                "\"code\": \"8661-1\"," +
                                                "\"display\": \"Chief complaint - Reported\"" +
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
                                    "\"valueString\": \"" + baris[30].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") + "\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igdprimer","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[31]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Kebutuhan Khusus
                if((!baris[32].toString().equals("-"))&&baris[33].toString().equals("")){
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
                                                "\"code\": \"74018-3\"," +
                                                "\"display\": \"Alert category\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kebutuhan Khusus\"" +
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
                                    "\"valueString\": \"" + baris[32].toString() + "\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igdprimer","no_rawat=?","id_observation_kebutuhan_khusus=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[33]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Khusus : "+e);
                    }
                }

                //Catatan
                if((!baris[34].toString().equals("")) && baris[35].toString().equals("")){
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
                                    "\"valueString\": \"" +baris[34].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("data_triase_igdprimer","no_rawat=?","id_observation_catatan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[35]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Catatan : "+e);
                    }
                }

                //Keputusan
                if(baris[37].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                    "\"description\": \"Zona Merah " + baris[36].toString()+"\"," +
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
                            if(simpanID("data_triase_igdprimer","no_rawat=?","id_careplan_keputusan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[37]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keputusan : "+e);
                    }
                }

                //Triase Skala 1
                cekada=0;
                StringBuilder iyembuilder = new StringBuilder();
                ps=koneksi.prepareStatement(
                    "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                    "inner join master_triase_skala1 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala1.kode_pemeriksaan "+
                    "inner join data_triase_igddetail_skala1 on master_triase_skala1.kode_skala1=data_triase_igddetail_skala1.kode_skala1 "+
                    "where data_triase_igddetail_skala1.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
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
                                                        "\"code\": \"LA6112-2\"," +
                                                        "\"display\": \"1. Resusitasi\"" +
                                                    "}" +
                                                "]," +
                                                "\"text\": \"1. Resusitasi\"" +
                                            "}" +
                                       "}";
                                json=kirimBaru("Observation");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    if(simpanID("data_triase_igdprimer","no_rawat=?","id_observation_skala=?",2,new String[]{
                                            response.asText(),baris[1].toString()
                                        })==true){
                                        baris[38]=response.asText();
                                    }
                                }
                            }catch(Exception e){
                                System.out.println("Notifikasi Triase Skala 1 : "+e);
                            }
                        }

                        rs.beforeFirst();
                        while(rs.next()){
                            ps2=koneksi.prepareStatement(
                                "select data_triase_igddetail_skala1.kode_skala1,master_triase_skala1.pengkajian_skala1,data_triase_igddetail_skala1.id_observation_skala1 from master_triase_skala1 "+
                                "inner join data_triase_igddetail_skala1 on master_triase_skala1.kode_skala1=data_triase_igddetail_skala1.kode_skala1 where master_triase_skala1.kode_pemeriksaan=? and "+
                                "data_triase_igddetail_skala1.no_rawat=?"
                            );
                            try {
                                ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                ps2.setString(2,baris[1].toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    if(rs2.getString("id_observation_skala1").equals("")){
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
                                                        "\"valueString\": \"" + rs2.getString("pengkajian_skala1").replace("\"", "'") + "\"" +
                                                   "}";
                                            json=kirimBaru("Observation");
                                            root = mapper.readTree(json);
                                            response = root.path("id");
                                            if(!response.asText().equals("")){
                                                simpanID("data_triase_igddetail_skala1","no_rawat=? AND kode_skala1=?","id_observation_skala1=?",3,new String[]{
                                                    response.asText(),baris[1].toString(),rs2.getString("kode_skala1")
                                                });
                                                iyembuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                            }
                                        }catch(Exception e){
                                            System.out.println("Notifikasi Triase Skala 1 : "+e);
                                        }
                                    }else{
                                        iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala1")).append("\"},");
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

                //Triase Skala 2
                if(cekada==0){
                    ps=koneksi.prepareStatement(
                        "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                        "inner join master_triase_skala2 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala2.kode_pemeriksaan "+
                        "inner join data_triase_igddetail_skala2 on master_triase_skala2.kode_skala2=data_triase_igddetail_skala2.kode_skala2 "+
                        "where data_triase_igddetail_skala2.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                    );
                    try {
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                            "\"code\": \"LA6113-0\"," +
                                                            "\"display\": \"2. Emergensi\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"2. Emergensi\"" +
                                                "}" +
                                           "}";
                                    json=kirimBaru("Observation");
                                    root = mapper.readTree(json);
                                    response = root.path("id");
                                    if(!response.asText().equals("")){
                                        if(simpanID("data_triase_igdprimer","no_rawat=?","id_observation_skala=?",2,new String[]{
                                                response.asText(),baris[1].toString()
                                            })==true){
                                            baris[38]=response.asText();
                                        }
                                    }
                                }catch(Exception e){
                                    System.out.println("Notifikasi Triase Skala 2 : "+e);
                                }
                            }

                            rs.beforeFirst();
                            while(rs.next()){
                                ps2=koneksi.prepareStatement(
                                    "select data_triase_igddetail_skala2.kode_skala2,master_triase_skala2.pengkajian_skala2,data_triase_igddetail_skala2.id_observation_skala2 from master_triase_skala2 "+
                                    "inner join data_triase_igddetail_skala2 on master_triase_skala2.kode_skala2=data_triase_igddetail_skala2.kode_skala2 where master_triase_skala2.kode_pemeriksaan=? and "+
                                    "data_triase_igddetail_skala2.no_rawat=?"
                                );
                                try {
                                    ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                    ps2.setString(2,baris[1].toString());
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        if(rs2.getString("id_observation_skala2").equals("")){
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
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala2").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimBaru("Observation");
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    simpanID("data_triase_igddetail_skala2","no_rawat=? AND kode_skala2=?","id_observation_skala2=?",3,new String[]{
                                                        response.asText(),baris[1].toString(),rs2.getString("kode_skala2")
                                                    });
                                                    iyembuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                                }
                                            }catch(Exception e){
                                                System.out.println("Notifikasi Triase Skala 2 : "+e);
                                            }
                                        }else{
                                            iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala2")).append("\"},");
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

                //Composition IGD
                if((!baris[10].toString().equals(""))&&(!baris[12].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[17].toString().equals(""))&&
                        (!baris[19].toString().equals(""))&&(!baris[21].toString().equals(""))&&(!baris[23].toString().equals(""))&&(!baris[25].toString().equals(""))&&
                        (!baris[27].toString().equals(""))&&(!baris[29].toString().equals(""))&&(!baris[31].toString().equals(""))&&(!baris[33].toString().equals(""))&&
                        (!baris[35].toString().equals(""))&&(!baris[37].toString().equals(""))&&(!baris[38].toString().equals(""))&&baris[39].toString().equals("")){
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
                                    "\"title\": \"Data Triase IGD\"," +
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
                                            "\"title\": \"Keluhan Utama\"," +
                                            "\"code\": {" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://loinc.org\"," +
                                                        "\"code\": \"10154-3\"," +
                                                        "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                    "}" +
                                                "]" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[31].toString()+"\"}" +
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
                                            "\"title\": \"Kebutuhan Khusus\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Catatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[35].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Plan/Keputusan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"CarePlan/"+baris[37].toString()+"\"}," +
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
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Triase IGD : "+e);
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

                //Keluhan Utama
                if(!baris[31].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[31].toString()+"\"," +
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
                                                "\"code\": \"8661-1\"," +
                                                "\"display\": \"Chief complaint - Reported\"" +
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
                                    "\"valueString\": \"" + baris[30].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ") + "\"" +
                               "}";
                        json=kirimUbah("Observation",baris[31].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Kebutuhan Khusus
                if((!baris[32].toString().equals("-"))&&(!baris[33].toString().equals(""))){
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
                                                "\"code\": \"74018-3\"," +
                                                "\"display\": \"Alert category\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kebutuhan Khusus\"" +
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
                                    "\"valueString\": \"" + baris[32].toString() + "\"" +
                               "}";
                        json=kirimUbah("Observation",baris[33].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Khusus : "+e);
                    }
                }

                //Catatan
                if((!baris[34].toString().equals("")) && (!baris[35].toString().equals(""))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[35].toString()+"\"," +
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
                                    "\"valueString\": \"" +baris[34].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+ "\"" +
                               "}";
                        json=kirimUbah("Observation",baris[35].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Catatan : "+e);
                    }
                }

                //Keputusan
                if(!baris[37].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[37].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Penempatan Pasien IGD\"," +
                                    "\"description\": \"Zona Merah " + baris[36].toString()+"\"," +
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
                        json=kirimUbah("CarePlan",baris[37].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keputusan : "+e);
                    }
                }

                //Triase Skala 1
                cekada=0;
                StringBuilder iyembuilder = new StringBuilder();
                ps=koneksi.prepareStatement(
                    "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                    "inner join master_triase_skala1 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala1.kode_pemeriksaan "+
                    "inner join data_triase_igddetail_skala1 on master_triase_skala1.kode_skala1=data_triase_igddetail_skala1.kode_skala1 "+
                    "where data_triase_igddetail_skala1.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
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
                                                        "\"code\": \"LA6112-2\"," +
                                                        "\"display\": \"1. Resusitasi\"" +
                                                    "}" +
                                                "]," +
                                                "\"text\": \"1. Resusitasi\"" +
                                            "}" +
                                       "}";
                                json=kirimUbah("Observation",baris[38].toString());
                            }catch(Exception e){
                                System.out.println("Notifikasi Triase Skala 1 : "+e);
                            }
                        }

                        rs.beforeFirst();
                        while(rs.next()){
                            ps2=koneksi.prepareStatement(
                                "select data_triase_igddetail_skala1.kode_skala1,master_triase_skala1.pengkajian_skala1,data_triase_igddetail_skala1.id_observation_skala1 from master_triase_skala1 "+
                                "inner join data_triase_igddetail_skala1 on master_triase_skala1.kode_skala1=data_triase_igddetail_skala1.kode_skala1 where master_triase_skala1.kode_pemeriksaan=? and "+
                                "data_triase_igddetail_skala1.no_rawat=?"
                            );
                            try {
                                ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                ps2.setString(2,baris[1].toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    if(!rs2.getString("id_observation_skala1").equals("")){
                                        try{
                                            headers = new HttpHeaders();
                                            headers.setContentType(MediaType.APPLICATION_JSON);
                                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                            json = "{" +
                                                        "\"resourceType\": \"Observation\"," +
                                                        "\"id\": \""+rs2.getString("id_observation_skala1")+"\"," +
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
                                                        "\"valueString\": \"" + rs2.getString("pengkajian_skala1").replace("\"", "'") + "\"" +
                                                   "}";
                                            json=kirimUbah("Observation",rs2.getString("id_observation_skala1"));
                                            root = mapper.readTree(json);
                                            response = root.path("id");
                                            if(!response.asText().equals("")){
                                                iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala1")).append("\"},");
                                            }
                                        }catch(Exception e){
                                            System.out.println("Notifikasi Triase Skala 1 : "+e);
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

                //Triase Skala 2
                if(cekada==0){
                    ps=koneksi.prepareStatement(
                        "select master_triase_pemeriksaan.kode_pemeriksaan,master_triase_pemeriksaan.nama_pemeriksaan from master_triase_pemeriksaan "+
                        "inner join master_triase_skala2 on master_triase_pemeriksaan.kode_pemeriksaan=master_triase_skala2.kode_pemeriksaan "+
                        "inner join data_triase_igddetail_skala2 on master_triase_skala2.kode_skala2=data_triase_igddetail_skala2.kode_skala2 "+
                        "where data_triase_igddetail_skala2.no_rawat=? group by master_triase_pemeriksaan.kode_pemeriksaan"
                    );
                    try {
                        ps.setString(1,baris[1].toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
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
                                                            "\"code\": \"LA6113-0\"," +
                                                            "\"display\": \"2. Emergensi\"" +
                                                        "}" +
                                                    "]," +
                                                    "\"text\": \"2. Emergensi\"" +
                                                "}" +
                                           "}";
                                    json=kirimUbah("Observation",baris[38].toString());
                                }catch(Exception e){
                                    System.out.println("Notifikasi Triase Skala 2 : "+e);
                                }
                            }

                            rs.beforeFirst();
                            while(rs.next()){
                                ps2=koneksi.prepareStatement(
                                    "select data_triase_igddetail_skala2.kode_skala2,master_triase_skala2.pengkajian_skala2,data_triase_igddetail_skala2.id_observation_skala2 from master_triase_skala2 "+
                                    "inner join data_triase_igddetail_skala2 on master_triase_skala2.kode_skala2=data_triase_igddetail_skala2.kode_skala2 where master_triase_skala2.kode_pemeriksaan=? and "+
                                    "data_triase_igddetail_skala2.no_rawat=?"
                                );
                                try {
                                    ps2.setString(1,rs.getString("kode_pemeriksaan"));
                                    ps2.setString(2,baris[1].toString());
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        if(!rs2.getString("id_observation_skala2").equals("")){
                                            try{
                                                headers = new HttpHeaders();
                                                headers.setContentType(MediaType.APPLICATION_JSON);
                                                headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                                json = "{" +
                                                            "\"resourceType\": \"Observation\"," +
                                                            "\"id\": \""+rs2.getString("id_observation_skala2")+"\"," +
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
                                                            "\"valueString\": \"" + rs2.getString("pengkajian_skala2").replace("\"", "'") + "\"" +
                                                       "}";
                                                json=kirimUbah("Observation",rs2.getString("id_observation_skala2"));
                                                root = mapper.readTree(json);
                                                response = root.path("id");
                                                if(!response.asText().equals("")){
                                                    iyembuilder.append("{\"reference\": \"Observation/").append(rs2.getString("id_observation_skala2")).append("\"},");
                                                }
                                            }catch(Exception e){
                                                System.out.println("Notifikasi Triase Skala 2 : "+e);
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

                //Composition IGD
                if((!baris[10].toString().equals(""))&&(!baris[12].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[17].toString().equals(""))&&
                        (!baris[19].toString().equals(""))&&(!baris[21].toString().equals(""))&&(!baris[23].toString().equals(""))&&(!baris[25].toString().equals(""))&&
                        (!baris[27].toString().equals(""))&&(!baris[29].toString().equals(""))&&(!baris[31].toString().equals(""))&&(!baris[33].toString().equals(""))&&
                        (!baris[35].toString().equals(""))&&(!baris[37].toString().equals(""))&&(!baris[38].toString().equals(""))&&(!baris[39].toString().equals(""))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Composition\"," +
                                    "\"id\": \""+baris[39].toString()+"\"," +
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
                                    "\"title\": \"Data Triase IGD\"," +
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
                                            "\"title\": \"Keluhan Utama\"," +
                                            "\"code\": {" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://loinc.org\"," +
                                                        "\"code\": \"10154-3\"," +
                                                        "\"display\": \"Chief complaint Narrative - Reported\"" +
                                                    "}" +
                                                "]" +
                                            "}," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[31].toString()+"\"}" +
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
                                            "\"title\": \"Kebutuhan Khusus\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}" +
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
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Catatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[35].toString()+"\"}" +
                                            "]" +
                                        "}," +
                                        "{" +
                                            "\"title\": \"Plan/Keputusan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"CarePlan/"+baris[37].toString()+"\"}," +
                                                "{\"reference\": \"Encounter/"+baris[5].toString()+"\"}" +
                                            "]" +
                                        "}" +
                                    "]" +
                                "}";
                        json=kirimUbah("Composition",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Triase IGD : "+e);
                    }
                }
                iyembuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
