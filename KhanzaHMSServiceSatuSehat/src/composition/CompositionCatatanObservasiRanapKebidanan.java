package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionCatatanObservasiRanapKebidanan extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,concat(catatan_observasi_ranap_kebidanan.tgl_perawatan,' ',catatan_observasi_ranap_kebidanan.jam_rawat) as tanggal,"+
               "catatan_observasi_ranap_kebidanan.gcs,catatan_observasi_ranap_kebidanan.id_observation_gcs,catatan_observasi_ranap_kebidanan.td,catatan_observasi_ranap_kebidanan.id_observation_td,"+
               "catatan_observasi_ranap_kebidanan.hr,catatan_observasi_ranap_kebidanan.id_observation_nadi,catatan_observasi_ranap_kebidanan.rr,catatan_observasi_ranap_kebidanan.id_observation_rr,"+
               "catatan_observasi_ranap_kebidanan.suhu,catatan_observasi_ranap_kebidanan.id_observation_suhu,catatan_observasi_ranap_kebidanan.spo2,catatan_observasi_ranap_kebidanan.id_observation_spo2,"+
               "catatan_observasi_ranap_kebidanan.kontraksi,catatan_observasi_ranap_kebidanan.id_observation_his,catatan_observasi_ranap_kebidanan.bjj,catatan_observasi_ranap_kebidanan.id_observation_djj,"+
               "catatan_observasi_ranap_kebidanan.ppv,catatan_observasi_ranap_kebidanan.id_observation_ppv,catatan_observasi_ranap_kebidanan.vt,catatan_observasi_ranap_kebidanan.id_observation_vt,"+
               "catatan_observasi_ranap_kebidanan.id_composition "+
               "from reg_periksa inner join catatan_observasi_ranap_kebidanan on reg_periksa.no_rawat=catatan_observasi_ranap_kebidanan.no_rawat inner join pegawai on catatan_observasi_ranap_kebidanan.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where catatan_observasi_ranap_kebidanan.tgl_perawatan between ? and ? "+
               "and catatan_observasi_ranap_kebidanan.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1);
                psdata.setString(2,tanggal2);
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),
                        rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),
                        rsdata.getString("gcs"),rsdata.getString("id_observation_gcs"),rsdata.getString("td"),rsdata.getString("id_observation_td"),
                        rsdata.getString("hr"),rsdata.getString("id_observation_nadi"),rsdata.getString("rr"),rsdata.getString("id_observation_rr"),
                        rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("spo2"),rsdata.getString("id_observation_spo2"),
                        rsdata.getString("kontraksi"),rsdata.getString("id_observation_his"),rsdata.getString("bjj"),rsdata.getString("id_observation_djj"),
                        rsdata.getString("ppv"),rsdata.getString("id_observation_ppv"),rsdata.getString("vt"),rsdata.getString("id_observation_vt"),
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
            System.out.println("Notifikasi Catatan Observasi Rawat Inap Kebidanan : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //GCS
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"GCS (E,V,M)\"" +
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
                                    "\"valueString\": \""+("GCS(E,V,M) : "+baris[9].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_gcs=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi GCS : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[12].toString().equals("")&&SatuSehatNilai.tensi(baris[11].toString())){
                    arrSplit = baris[11].toString().split("/");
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
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_td=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_nadi=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_rr=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_suhu=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Saturasi Oksigen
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[19].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_spo2=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //HIS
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
                                                "\"code\": \"70514001\"," +
                                                "\"display\": \"Uterine contraction\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"His (Kontraksi Uterus)\"" +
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
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_his=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi HIS : "+e);
                    }
                }

                //DJJ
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"55283-6\"," +
                                                "\"display\": \"Fetal Heart rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Denyut Jantung Janin (DJJ)\"" +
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
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_djj=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi DJJ : "+e);
                    }
                }

                //PPV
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
                                                "\"code\": \"289530006\"," +
                                                "\"display\": \"Vaginal bleeding\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Perdarahan Per Vaginam (PPV)\"" +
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
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_ppv=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi PPV : "+e);
                    }
                }

                //Vaginal Toucher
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"8707-2\"," +
                                                "\"display\": \"Physical findings of Pelvis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Vaginal Toucher (VT)\"" +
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
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_vt=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Vaginal Toucher : "+e);
                    }
                }

                //Composition Catatan Observasi Rawat Inap Kebidanan
                if(!baris[10].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&baris[29].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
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
                                    "\"title\": \"Catatan Observasi Rawat Inap Kebidanan\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Kesadaran\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemantauan Ibu dan Janin\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("catatan_observasi_ranap_kebidanan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_composition=?",4,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11)
                            })==true){
                                baris[29]=response.asText();
                            }
                        }
                        iyembuilder=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan Observasi Rawat Inap Kebidanan : "+e);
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

                //GCS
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"GCS (E,V,M)\"" +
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
                                    "\"valueString\": \""+("GCS(E,V,M) : "+baris[9].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi GCS : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[12].toString().equals("")&&SatuSehatNilai.tensi(baris[11].toString())){
                    arrSplit = baris[11].toString().split("/");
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
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //Saturasi Oksigen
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
                                        "\"value\": " + SatuSehatNilai.angka(baris[19].toString()) + "," +
                                        "\"unit\": \"%\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"%\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Saturasi Oksigen : "+e);
                    }
                }

                //HIS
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
                                                "\"code\": \"70514001\"," +
                                                "\"display\": \"Uterine contraction\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"His (Kontraksi Uterus)\"" +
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
                        System.out.println("Notifikasi HIS : "+e);
                    }
                }

                //DJJ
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"55283-6\"," +
                                                "\"display\": \"Fetal Heart rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Denyut Jantung Janin (DJJ)\"" +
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
                        System.out.println("Notifikasi DJJ : "+e);
                    }
                }

                //PPV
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
                                                "\"code\": \"289530006\"," +
                                                "\"display\": \"Vaginal bleeding\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Perdarahan Per Vaginam (PPV)\"" +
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
                        System.out.println("Notifikasi PPV : "+e);
                    }
                }

                //Vaginal Toucher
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"8707-2\"," +
                                                "\"display\": \"Physical findings of Pelvis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Vaginal Toucher (VT)\"" +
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
                        System.out.println("Notifikasi Vaginal Toucher : "+e);
                    }
                }

                //Composition Catatan Observasi Rawat Inap Kebidanan
                if(!baris[10].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[29].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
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
                                    "\"id\": \""+baris[29].toString()+"\"," +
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
                                    "\"title\": \"Catatan Observasi Rawat Inap Kebidanan\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Kesadaran\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Pemantauan Ibu dan Janin\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[29].toString());
                        iyembuilder=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Catatan Observasi Rawat Inap Kebidanan : "+e);
                    }
                }
                masalahbuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
