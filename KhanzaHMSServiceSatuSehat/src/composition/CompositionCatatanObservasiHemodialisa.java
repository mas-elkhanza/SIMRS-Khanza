package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionCatatanObservasiHemodialisa extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,concat(catatan_observasi_hemodialisa.tgl_perawatan,' ',catatan_observasi_hemodialisa.jam_rawat) as tanggal,"+
               "catatan_observasi_hemodialisa.tensi,catatan_observasi_hemodialisa.id_observation_td,catatan_observasi_hemodialisa.nadi,catatan_observasi_hemodialisa.id_observation_nadi,"+
               "catatan_observasi_hemodialisa.suhu,catatan_observasi_hemodialisa.id_observation_suhu,catatan_observasi_hemodialisa.spo2,catatan_observasi_hemodialisa.id_observation_spo2,"+
               "catatan_observasi_hemodialisa.qb,catatan_observasi_hemodialisa.id_observation_qb,catatan_observasi_hemodialisa.qd,catatan_observasi_hemodialisa.id_observation_qd,"+
               "catatan_observasi_hemodialisa.tekanan_arteri,catatan_observasi_hemodialisa.id_observation_arteri,catatan_observasi_hemodialisa.tekanan_vena,catatan_observasi_hemodialisa.id_observation_vena,"+
               "catatan_observasi_hemodialisa.tmp,catatan_observasi_hemodialisa.id_observation_tmp,catatan_observasi_hemodialisa.ufr,catatan_observasi_hemodialisa.id_observation_ufr,"+
               "catatan_observasi_hemodialisa.ufg,catatan_observasi_hemodialisa.id_observation_ufg,catatan_observasi_hemodialisa.tindakan,catatan_observasi_hemodialisa.id_observation_tindakan,"+
               "catatan_observasi_hemodialisa.barcode_hf,catatan_observasi_hemodialisa.id_observation_barcode,catatan_observasi_hemodialisa.id_composition "+
               "from reg_periksa inner join catatan_observasi_hemodialisa on reg_periksa.no_rawat=catatan_observasi_hemodialisa.no_rawat inner join pegawai on catatan_observasi_hemodialisa.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where catatan_observasi_hemodialisa.tgl_perawatan between ? and ? "+
               "and catatan_observasi_hemodialisa.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1);
                psdata.setString(2,tanggal2);
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),
                        rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),
                        rsdata.getString("tensi"),rsdata.getString("id_observation_td"),rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),
                        rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("spo2"),rsdata.getString("id_observation_spo2"),
                        rsdata.getString("qb"),rsdata.getString("id_observation_qb"),rsdata.getString("qd"),rsdata.getString("id_observation_qd"),
                        rsdata.getString("tekanan_arteri"),rsdata.getString("id_observation_arteri"),rsdata.getString("tekanan_vena"),rsdata.getString("id_observation_vena"),
                        rsdata.getString("tmp"),rsdata.getString("id_observation_tmp"),rsdata.getString("ufr"),rsdata.getString("id_observation_ufr"),
                        rsdata.getString("ufg"),rsdata.getString("id_observation_ufg"),rsdata.getString("tindakan"),rsdata.getString("id_observation_tindakan"),
                        rsdata.getString("barcode_hf"),rsdata.getString("id_observation_barcode"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Catatan Observasi Hemodialisa : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //Tekanan Darah
                if(baris[10].toString().equals("")&&SatuSehatNilai.tensi(baris[9].toString())){
                    arrSplit = baris[9].toString().split("/");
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
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_td=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(baris[12].toString().equals("")&&!SatuSehatNilai.angka(baris[11].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[11].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_nadi=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Suhu
                if(baris[14].toString().equals("")&&!SatuSehatNilai.angka(baris[13].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_suhu=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Saturasi Oksigen
                if(baris[16].toString().equals("")&&!SatuSehatNilai.angka(baris[15].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_spo2=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //QB
                if(baris[18].toString().equals("")&&!SatuSehatNilai.angka(baris[17].toString()).equals("")){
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
                                                "\"code\": \"99711-4\"," +
                                                "\"display\": \"Blood flow rate Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Quick of Blood (QB)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"mL/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_qb=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi QB : "+e);
                    }
                }

                //QD
                if(baris[20].toString().equals("")&&!SatuSehatNilai.angka(baris[19].toString()).equals("")){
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
                                                "\"code\": \"99712-2\"," +
                                                "\"display\": \"Dialysate flow rate Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Quick of Dialysate (QD)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[19].toString()) + "," +
                                        "\"unit\": \"mL/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_qd=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi QD : "+e);
                    }
                }

                //Tekanan Arteri
                if(baris[22].toString().equals("")&&!SatuSehatNilai.angka(baris[21].toString()).equals("")){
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
                                                "\"code\": \"99717-1\"," +
                                                "\"display\": \"Access pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Arteri\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[21].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_arteri=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Arteri : "+e);
                    }
                }

                //Tekanan Vena
                if(baris[24].toString().equals("")&&!SatuSehatNilai.angka(baris[23].toString()).equals("")){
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
                                                "\"code\": \"99721-3\"," +
                                                "\"display\": \"Return pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Vena\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[23].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_vena=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Vena : "+e);
                    }
                }

                //TMP
                if(baris[26].toString().equals("")&&!SatuSehatNilai.angka(baris[25].toString()).equals("")){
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
                                                "\"code\": \"99720-5\"," +
                                                "\"display\": \"Transmembrane pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Transmembrane Pressure (TMP)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[25].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_tmp=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi TMP : "+e);
                    }
                }

                //UFR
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
                                                "\"code\": \"99735-3\"," +
                                                "\"display\": \"Ultrafiltrate volume removed 1 hour\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Ultrafiltration Rate (UFR)\"" +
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
                                        "\"unit\": \"mL/h\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/h\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_ufr=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi UFR : "+e);
                    }
                }

                //UFG
                if(baris[30].toString().equals("")&&!SatuSehatNilai.ribuan(baris[29].toString()).equals("")){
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
                                                "\"code\": \"99741-1\"," +
                                                "\"display\": \"Ultrafiltrate volume removed\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Ultrafiltration Goal (UFG)\"" +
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
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[29].toString()) + "," +
                                        "\"unit\": \"mL\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_ufg=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi UFG : "+e);
                    }
                }

                //Tindakan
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"302497006\"," +
                                                "\"display\": \"Hemodialysis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tindakan Hemodialisa\"" +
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
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_tindakan=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Barcode HF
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Barcode Hemofilter (HF)\"" +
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
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_barcode=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[34]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Barcode HF : "+e);
                    }
                }

                //Composition Catatan Observasi Hemodialisa
                if(!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&baris[35].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[10].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[10].toString()).append("\"},");
                        }
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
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
                                    "\"title\": \"Catatan Observasi Hemodialisa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Parameter Mesin Hemodialisa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Tindakan dan Hemofilter\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_hemodialisa","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_composition=?",4,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                            })==true){
                                baris[35]=response.asText();
                            }
                        }
                        iyembuilder=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan Observasi Hemodialisa : "+e);
                    }
                }
                masalahbuilder=null;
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

                //Tekanan Darah
                if(!baris[10].toString().equals("")&&SatuSehatNilai.tensi(baris[9].toString())){
                    arrSplit = baris[9].toString().split("/");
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
                                    "\"id\": \""+baris[10].toString()+"\"," +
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
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(!baris[12].toString().equals("")&&!SatuSehatNilai.angka(baris[11].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[11].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Suhu
                if(!baris[14].toString().equals("")&&!SatuSehatNilai.angka(baris[13].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Saturasi Oksigen
                if(!baris[16].toString().equals("")&&!SatuSehatNilai.angka(baris[15].toString()).equals("")){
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //QB
                if(!baris[18].toString().equals("")&&!SatuSehatNilai.angka(baris[17].toString()).equals("")){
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
                                                "\"code\": \"99711-4\"," +
                                                "\"display\": \"Blood flow rate Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Quick of Blood (QB)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"mL/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi QB : "+e);
                    }
                }

                //QD
                if(!baris[20].toString().equals("")&&!SatuSehatNilai.angka(baris[19].toString()).equals("")){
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
                                                "\"code\": \"99712-2\"," +
                                                "\"display\": \"Dialysate flow rate Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Quick of Dialysate (QD)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[19].toString()) + "," +
                                        "\"unit\": \"mL/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi QD : "+e);
                    }
                }

                //Tekanan Arteri
                if(!baris[22].toString().equals("")&&!SatuSehatNilai.angka(baris[21].toString()).equals("")){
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
                                                "\"code\": \"99717-1\"," +
                                                "\"display\": \"Access pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Arteri\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[21].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Arteri : "+e);
                    }
                }

                //Tekanan Vena
                if(!baris[24].toString().equals("")&&!SatuSehatNilai.angka(baris[23].toString()).equals("")){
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
                                                "\"code\": \"99721-3\"," +
                                                "\"display\": \"Return pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Vena\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[23].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[24].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Vena : "+e);
                    }
                }

                //TMP
                if(!baris[26].toString().equals("")&&!SatuSehatNilai.angka(baris[25].toString()).equals("")){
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"99720-5\"," +
                                                "\"display\": \"Transmembrane pressure Renal replacement therapy circuit\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Transmembrane Pressure (TMP)\"" +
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[25].toString()) + "," +
                                        "\"unit\": \"mmHg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mm[Hg]\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[26].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi TMP : "+e);
                    }
                }

                //UFR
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
                                                "\"code\": \"99735-3\"," +
                                                "\"display\": \"Ultrafiltrate volume removed 1 hour\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Ultrafiltration Rate (UFR)\"" +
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
                                        "\"unit\": \"mL/h\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL/h\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi UFR : "+e);
                    }
                }

                //UFG
                if(!baris[30].toString().equals("")&&!SatuSehatNilai.ribuan(baris[29].toString()).equals("")){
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"99741-1\"," +
                                                "\"display\": \"Ultrafiltrate volume removed\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Ultrafiltration Goal (UFG)\"" +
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
                                        "\"value\": " + SatuSehatNilai.ribuan(baris[29].toString()) + "," +
                                        "\"unit\": \"mL\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"mL\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi UFG : "+e);
                    }
                }

                //Tindakan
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"302497006\"," +
                                                "\"display\": \"Hemodialysis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tindakan Hemodialisa\"" +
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
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Barcode HF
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Barcode Hemofilter (HF)\"" +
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
                        System.out.println("Notifikasi Barcode HF : "+e);
                    }
                }

                //Composition Catatan Observasi Hemodialisa
                if(!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&!baris[35].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[10].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[10].toString()).append("\"},");
                        }
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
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
                                    "\"id\": \""+baris[35].toString()+"\"," +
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
                                    "\"title\": \"Catatan Observasi Hemodialisa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Parameter Mesin Hemodialisa\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Tindakan dan Hemofilter\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[35].toString());
                        iyembuilder=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan Observasi Hemodialisa : "+e);
                    }
                }
                masalahbuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
