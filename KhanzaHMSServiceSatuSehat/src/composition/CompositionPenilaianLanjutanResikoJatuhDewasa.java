package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPenilaianLanjutanResikoJatuhDewasa extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(penilaian_lanjutan_resiko_jatuh_dewasa.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala1,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai1,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse1,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala2,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai2,penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse2,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala3,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai3,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse3,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala4,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai4,penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse4,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala5,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai5,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse5,penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_skala6,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_nilai6,penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_morse6,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.penilaian_jatuhmorse_totalnilai,penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_total,penilaian_lanjutan_resiko_jatuh_dewasa.hasil_skrining,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.id_observation_hasil_skrining,penilaian_lanjutan_resiko_jatuh_dewasa.saran,penilaian_lanjutan_resiko_jatuh_dewasa.id_careplan_saran,"+
               "penilaian_lanjutan_resiko_jatuh_dewasa.id_composition "+
               "from reg_periksa inner join penilaian_lanjutan_resiko_jatuh_dewasa on reg_periksa.no_rawat=penilaian_lanjutan_resiko_jatuh_dewasa.no_rawat inner join pegawai on penilaian_lanjutan_resiko_jatuh_dewasa.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_lanjutan_resiko_jatuh_dewasa.tanggal between ? and ? "+
               "and penilaian_lanjutan_resiko_jatuh_dewasa.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("penilaian_jatuhmorse_skala1"),rsdata.getString("penilaian_jatuhmorse_nilai1"),
                        rsdata.getString("id_observation_morse1"),rsdata.getString("penilaian_jatuhmorse_skala2"),rsdata.getString("penilaian_jatuhmorse_nilai2"),rsdata.getString("id_observation_morse2"),
                        rsdata.getString("penilaian_jatuhmorse_skala3"),rsdata.getString("penilaian_jatuhmorse_nilai3"),rsdata.getString("id_observation_morse3"),rsdata.getString("penilaian_jatuhmorse_skala4"),
                        rsdata.getString("penilaian_jatuhmorse_nilai4"),rsdata.getString("id_observation_morse4"),rsdata.getString("penilaian_jatuhmorse_skala5"),rsdata.getString("penilaian_jatuhmorse_nilai5"),
                        rsdata.getString("id_observation_morse5"),rsdata.getString("penilaian_jatuhmorse_skala6"),rsdata.getString("penilaian_jatuhmorse_nilai6"),rsdata.getString("id_observation_morse6"),
                        rsdata.getString("penilaian_jatuhmorse_totalnilai"),rsdata.getString("id_observation_total"),rsdata.getString("hasil_skrining"),rsdata.getString("id_observation_hasil_skrining"),
                        rsdata.getString("saran"),rsdata.getString("id_careplan_saran"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Lanjutan Risiko Jatuh Dewasa : "+e);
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

                //Riwayat Jatuh
                if(baris[11].toString().equals("")){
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
                                                "\"code\": \"59454-9\"," +
                                                "\"display\": \"History of falling; immediate or within 3 months [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Riwayat Jatuh\"" +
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
                                    "\"valueString\": \""+(baris[9].toString()+" (Nilai : "+baris[10].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse1=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[11]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Jatuh : "+e);
                    }
                }

                //Diagnosis Sekunder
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
                                                "\"code\": \"59455-6\"," +
                                                "\"display\": \"Secondary diagnosis is present\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Diagnosis Sekunder\"" +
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
                                    "\"valueString\": \""+(baris[12].toString()+" (Nilai : "+baris[13].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse2=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Sekunder : "+e);
                    }
                }

                //Alat Bantu Jalan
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
                                                "\"code\": \"59456-4\"," +
                                                "\"display\": \"Ambulatory aid [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Alat Bantu Jalan\"" +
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
                                    "\"valueString\": \""+(baris[15].toString()+" (Nilai : "+baris[16].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse3=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Bantu Jalan : "+e);
                    }
                }

                //Terapi Intravena
                if(baris[20].toString().equals("")){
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
                                                "\"code\": \"59457-2\"," +
                                                "\"display\": \"Intravenous apparatus [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Terapi Intravena\"" +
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
                                    "\"valueString\": \""+(baris[18].toString()+" (Nilai : "+baris[19].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse4=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Terapi Intravena : "+e);
                    }
                }

                //Cara Berjalan
                if(baris[23].toString().equals("")){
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
                                                "\"code\": \"59458-0\"," +
                                                "\"display\": \"Gait [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Cara Berjalan\"" +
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
                                    "\"valueString\": \""+(baris[21].toString()+" (Nilai : "+baris[22].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse5=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Berjalan : "+e);
                    }
                }

                //Status Mental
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"59459-8\"," +
                                                "\"display\": \"Mental status [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Status Mental\"" +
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
                                    "\"valueString\": \""+(baris[24].toString()+" (Nilai : "+baris[25].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_morse6=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Mental : "+e);
                    }
                }

                //Total Nilai Morse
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
                                                "\"code\": \"59460-6\"," +
                                                "\"display\": \"Fall risk total [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Total Nilai\"" +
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
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[27].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_total=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Total Nilai Morse : "+e);
                    }
                }

                //Hasil Skrining
                if(baris[30].toString().equals("")){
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
                                                "\"code\": \"59461-4\"," +
                                                "\"display\": \"Fall risk level [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Hasil Skrining\"" +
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
                                    "\"valueString\": \""+((baris[29].toString().equals("")?"-":baris[29].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_observation_hasil_skrining=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hasil Skrining : "+e);
                    }
                }

                //Saran Risiko Jatuh Dewasa
                if((baris[32].toString().equals("")||baris[32].toString().equals("-"))&&(!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Saran Risiko Jatuh Dewasa\"," +
                                    "\"description\": \""+baris[31].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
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
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_careplan_saran=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Composition Pengkajian Lanjutan Risiko Jatuh Dewasa
                if(!baris[11].toString().equals("")&&!baris[14].toString().equals("")&&!baris[17].toString().equals("")&&!baris[20].toString().equals("")&&!baris[23].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&(!(!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))||(!baris[32].toString().equals("")&&!baris[32].toString().equals("-")))&&baris[33].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))&&!baris[32].toString().equals("")&&!baris[32].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[32].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                    "\"title\": \"Pengkajian Lanjutan Risiko Jatuh Dewasa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Skala Morse\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Hasil Penilaian\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}" +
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
                            if(simpanID("penilaian_lanjutan_resiko_jatuh_dewasa","no_rawat=? and tanggal=?","id_composition=?",3,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString()
                            })==true){
                                baris[33]=response.asText();
                            }
                        }
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Lanjutan Risiko Jatuh Dewasa : "+e);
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

                //Riwayat Jatuh
                if(!baris[11].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[11].toString()+"\"," +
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
                                                "\"code\": \"59454-9\"," +
                                                "\"display\": \"History of falling; immediate or within 3 months [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Riwayat Jatuh\"" +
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
                                    "\"valueString\": \""+(baris[9].toString()+" (Nilai : "+baris[10].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[11].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Jatuh : "+e);
                    }
                }

                //Diagnosis Sekunder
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
                                                "\"code\": \"59455-6\"," +
                                                "\"display\": \"Secondary diagnosis is present\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Diagnosis Sekunder\"" +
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
                                    "\"valueString\": \""+(baris[12].toString()+" (Nilai : "+baris[13].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosis Sekunder : "+e);
                    }
                }

                //Alat Bantu Jalan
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
                                                "\"code\": \"59456-4\"," +
                                                "\"display\": \"Ambulatory aid [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Alat Bantu Jalan\"" +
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
                                    "\"valueString\": \""+(baris[15].toString()+" (Nilai : "+baris[16].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Bantu Jalan : "+e);
                    }
                }

                //Terapi Intravena
                if(!baris[20].toString().equals("")){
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
                                                "\"code\": \"59457-2\"," +
                                                "\"display\": \"Intravenous apparatus [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Terapi Intravena\"" +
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
                                    "\"valueString\": \""+(baris[18].toString()+" (Nilai : "+baris[19].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Terapi Intravena : "+e);
                    }
                }

                //Cara Berjalan
                if(!baris[23].toString().equals("")){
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
                                                "\"code\": \"59458-0\"," +
                                                "\"display\": \"Gait [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Cara Berjalan\"" +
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
                                    "\"valueString\": \""+(baris[21].toString()+" (Nilai : "+baris[22].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Cara Berjalan : "+e);
                    }
                }

                //Status Mental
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"59459-8\"," +
                                                "\"display\": \"Mental status [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skala Morse - Status Mental\"" +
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
                                    "\"valueString\": \""+(baris[24].toString()+" (Nilai : "+baris[25].toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[26].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Mental : "+e);
                    }
                }

                //Total Nilai Morse
                if(!baris[28].toString().equals("")&&!SatuSehatNilai.bulat(baris[27].toString()).equals("")){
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
                                                "\"code\": \"59460-6\"," +
                                                "\"display\": \"Fall risk total [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Total Nilai\"" +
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
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[27].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Total Nilai Morse : "+e);
                    }
                }

                //Hasil Skrining
                if(!baris[30].toString().equals("")){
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
                                                "\"code\": \"59461-4\"," +
                                                "\"display\": \"Fall risk level [Morse Fall Scale]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Hasil Skrining\"" +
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
                                    "\"valueString\": \""+((baris[29].toString().equals("")?"-":baris[29].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hasil Skrining : "+e);
                    }
                }

                //Saran Risiko Jatuh Dewasa
                if(!baris[32].toString().equals("")&&!baris[32].toString().equals("-")&&(!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[32].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Saran Risiko Jatuh Dewasa\"," +
                                    "\"description\": \""+baris[31].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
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
                        json=kirimUbah("CarePlan",baris[32].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Composition Pengkajian Lanjutan Risiko Jatuh Dewasa
                if(!baris[11].toString().equals("")&&!baris[14].toString().equals("")&&!baris[17].toString().equals("")&&!baris[20].toString().equals("")&&!baris[23].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&(!(!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))||(!baris[32].toString().equals("")&&!baris[32].toString().equals("-")))&&!baris[33].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[31].toString().equals("")&&!baris[31].toString().equals("-"))&&!baris[32].toString().equals("")&&!baris[32].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[32].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                    "\"id\": \""+baris[33].toString()+"\"," +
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
                                    "\"title\": \"Pengkajian Lanjutan Risiko Jatuh Dewasa\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Skala Morse\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Hasil Penilaian\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[33].toString());
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Lanjutan Risiko Jatuh Dewasa : "+e);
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
