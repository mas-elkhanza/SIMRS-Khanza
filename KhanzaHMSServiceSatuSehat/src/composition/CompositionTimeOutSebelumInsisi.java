package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionTimeOutSebelumInsisi extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(timeout_sebelum_insisi.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "timeout_sebelum_insisi.sncn,timeout_sebelum_insisi.id_observation_sncn,timeout_sebelum_insisi.tindakan,timeout_sebelum_insisi.id_observation_tindakan,ifnull((select dokter.nm_dokter from dokter where dokter.kd_dokter=timeout_sebelum_insisi.kd_dokter_bedah),'') as kd_dokter_bedah,"+
               "timeout_sebelum_insisi.id_observation_dokter_bedah,ifnull((select dokter.nm_dokter from dokter where dokter.kd_dokter=timeout_sebelum_insisi.kd_dokter_anestesi),'') as kd_dokter_anestesi,timeout_sebelum_insisi.id_observation_dokter_anestesi,timeout_sebelum_insisi.verbal_identitas,"+
               "timeout_sebelum_insisi.id_observation_verbal_identitas,timeout_sebelum_insisi.verbal_tindakan,timeout_sebelum_insisi.id_observation_verbal_tindakan,timeout_sebelum_insisi.verbal_area_insisi,"+
               "timeout_sebelum_insisi.id_observation_verbal_area_insisi,timeout_sebelum_insisi.penandaan_area_operasi,timeout_sebelum_insisi.id_observation_penandaan,timeout_sebelum_insisi.lama_operasi,"+
               "timeout_sebelum_insisi.id_observation_lama_operasi,timeout_sebelum_insisi.penayangan_radiologi,timeout_sebelum_insisi.id_observation_radiologi,timeout_sebelum_insisi.penayangan_ctscan,"+
               "timeout_sebelum_insisi.id_observation_ctscan,timeout_sebelum_insisi.penayangan_mri,timeout_sebelum_insisi.id_observation_mri,timeout_sebelum_insisi.antibiotik_profilaks,"+
               "timeout_sebelum_insisi.nama_antibiotik,timeout_sebelum_insisi.jam_pemberian,timeout_sebelum_insisi.id_observation_antibiotik,timeout_sebelum_insisi.antisipasi_kehilangan_darah,"+
               "timeout_sebelum_insisi.id_observation_kehilangan_darah,timeout_sebelum_insisi.hal_khusus,timeout_sebelum_insisi.hal_khusus_diperhatikan,timeout_sebelum_insisi.id_observation_hal_khusus,"+
               "timeout_sebelum_insisi.tanggal_steril,timeout_sebelum_insisi.petujuk_sterilisasi,timeout_sebelum_insisi.id_observation_sterilitas,timeout_sebelum_insisi.verifikasi_preoperatif,"+
               "timeout_sebelum_insisi.id_observation_verifikasi,timeout_sebelum_insisi.id_composition "+
               "from reg_periksa inner join timeout_sebelum_insisi on reg_periksa.no_rawat=timeout_sebelum_insisi.no_rawat inner join pegawai on timeout_sebelum_insisi.nip_perawat_ok=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where timeout_sebelum_insisi.tanggal between ? and ? "+
               "and timeout_sebelum_insisi.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("sncn"),rsdata.getString("id_observation_sncn"),rsdata.getString("tindakan"),rsdata.getString("id_observation_tindakan"),
                        rsdata.getString("kd_dokter_bedah"),rsdata.getString("id_observation_dokter_bedah"),rsdata.getString("kd_dokter_anestesi"),rsdata.getString("id_observation_dokter_anestesi"),
                        rsdata.getString("verbal_identitas"),rsdata.getString("id_observation_verbal_identitas"),rsdata.getString("verbal_tindakan"),rsdata.getString("id_observation_verbal_tindakan"),
                        rsdata.getString("verbal_area_insisi"),rsdata.getString("id_observation_verbal_area_insisi"),rsdata.getString("penandaan_area_operasi"),rsdata.getString("id_observation_penandaan"),
                        rsdata.getString("lama_operasi"),rsdata.getString("id_observation_lama_operasi"),rsdata.getString("penayangan_radiologi"),rsdata.getString("id_observation_radiologi"),
                        rsdata.getString("penayangan_ctscan"),rsdata.getString("id_observation_ctscan"),rsdata.getString("penayangan_mri"),rsdata.getString("id_observation_mri"),rsdata.getString("antibiotik_profilaks"),
                        rsdata.getString("nama_antibiotik"),rsdata.getString("jam_pemberian"),rsdata.getString("id_observation_antibiotik"),rsdata.getString("antisipasi_kehilangan_darah"),
                        rsdata.getString("id_observation_kehilangan_darah"),rsdata.getString("hal_khusus"),rsdata.getString("hal_khusus_diperhatikan"),rsdata.getString("id_observation_hal_khusus"),
                        rsdata.getString("tanggal_steril"),rsdata.getString("petujuk_sterilisasi"),rsdata.getString("id_observation_sterilitas"),rsdata.getString("verifikasi_preoperatif"),
                        rsdata.getString("id_observation_verifikasi"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Time-Out Sebelum Tindakan Insisi : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //SN/CN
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - SN/CN\"" +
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
                                    "\"valueString\": \""+((baris[9].toString().equals("")?"-":baris[9].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_sncn=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi SN/CN : "+e);
                    }
                }

                //Tindakan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"71388002\"," +
                                                "\"display\": \"Procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Tindakan\"" +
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
                                    "\"valueString\": \""+((baris[11].toString().equals("")?"-":baris[11].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_tindakan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Dokter Bedah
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"304292004\"," +
                                                "\"display\": \"Surgeon\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Dokter Bedah\"" +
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
                                    "\"valueString\": \""+((baris[13].toString().equals("")?"-":baris[13].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_dokter_bedah=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Dokter Bedah : "+e);
                    }
                }

                //Dokter Anestesi
                if(baris[16].toString().equals("")){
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
                                                "\"code\": \"88189002\"," +
                                                "\"display\": \"Anesthesiologist\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Dokter Anestesi\"" +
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
                                    "\"valueString\": \""+((baris[15].toString().equals("")?"-":baris[15].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_dokter_anestesi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Dokter Anestesi : "+e);
                    }
                }

                //Konfirmasi Verbal Identitas
                if(baris[18].toString().equals("")){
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
                                                "\"code\": \"405683004\"," +
                                                "\"display\": \"Method of patient identification\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Identitas\"" +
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
                                    "\"valueString\": \""+((baris[17].toString().equals("")?"-":baris[17].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_verbal_identitas=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Verbal Identitas : "+e);
                    }
                }

                //Konfirmasi Verbal Tindakan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"71388002\"," +
                                                "\"display\": \"Procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Tindakan\"" +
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
                                    "\"valueString\": \""+((baris[19].toString().equals("")?"-":baris[19].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_verbal_tindakan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Verbal Tindakan : "+e);
                    }
                }

                //Konfirmasi Verbal Area Insisi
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Area Insisi\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_verbal_area_insisi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Verbal Area Insisi : "+e);
                    }
                }

                //Penandaan Area Operasi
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penandaan Area Operasi\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_penandaan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Penandaan Area Operasi : "+e);
                    }
                }

                //Lama Operasi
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
                                                "\"code\": \"8725-4\"," +
                                                "\"display\": \"Surgical operation note open closing duration\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Lama Operasi\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_lama_operasi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lama Operasi : "+e);
                    }
                }

                //Penayangan Radiologi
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"363680008\"," +
                                                "\"display\": \"Radiographic imaging procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan Radiologi\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_radiologi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Penayangan Radiologi : "+e);
                    }
                }

                //Penayangan CT Scan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"77477000\"," +
                                                "\"display\": \"Computed tomography\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan CT Scan\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_ctscan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Penayangan CT Scan : "+e);
                    }
                }

                //Penayangan MRI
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
                                                "\"code\": \"113091000\"," +
                                                "\"display\": \"Magnetic resonance imaging\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan MRI\"" +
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
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_mri=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Penayangan MRI : "+e);
                    }
                }

                //Antibiotik Profilaks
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"422181004\"," +
                                                "\"display\": \"Administration of prophylactic antibiotic\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Antibiotik Profilaks\"" +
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
                                    "\"valueString\": \""+("Antibiotik Profilaks : "+baris[33].toString()+", "+"Nama Antibiotik : "+baris[34].toString()+", "+"Jam Pemberian : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_antibiotik=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Antibiotik Profilaks : "+e);
                    }
                }

                //Antisipasi Kehilangan Darah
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"698868004\"," +
                                                "\"display\": \"At increased risk for surgical blood loss\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Antisipasi Kehilangan Darah\"" +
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
                                    "\"valueString\": \""+((baris[37].toString().equals("")?"-":baris[37].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_kehilangan_darah=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[38]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Antisipasi Kehilangan Darah : "+e);
                    }
                }

                //Hal Khusus Yang Perlu Diperhatikan
                if(baris[41].toString().equals("")){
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
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Hal Khusus\"" +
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
                                    "\"valueString\": \""+("Hal Khusus : "+baris[39].toString()+", "+"Diperhatikan : "+baris[40].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_hal_khusus=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[41]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hal Khusus Yang Perlu Diperhatikan : "+e);
                    }
                }

                //Sterilitas Alat
                if(baris[44].toString().equals("")){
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
                                                "\"code\": \"705582005\"," +
                                                "\"display\": \"Sterilization process indicator\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Sterilitas Alat\"" +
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
                                    "\"valueString\": \""+("Tanggal Steril : "+baris[42].toString()+", "+"Petunjuk Sterilisasi : "+baris[43].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_sterilitas=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[44]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Sterilitas Alat : "+e);
                    }
                }

                //Verifikasi Preoperatif
                if(baris[46].toString().equals("")){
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
                                                "\"code\": \"415682000\"," +
                                                "\"display\": \"Surgical time out\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Verifikasi Preoperatif\"" +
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
                                    "\"valueString\": \""+((baris[45].toString().equals("")?"-":baris[45].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_observation_verifikasi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[46]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Verifikasi Preoperatif : "+e);
                    }
                }

                //Composition Time-Out Sebelum Tindakan Insisi
                if(!baris[10].toString().equals("")&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&!baris[41].toString().equals("")&&!baris[44].toString().equals("")&&!baris[46].toString().equals("")&&baris[47].toString().equals("")){
                    try{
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
                                    "\"title\": \"Time-Out Sebelum Tindakan Insisi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Data Operasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Konfirmasi Verbal & Penandaan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Lama Operasi & Penayangan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Antibiotik, Darah & Hal Khusus\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[41].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Sterilitas & Verifikasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[46].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("timeout_sebelum_insisi","no_rawat=? and tanggal=?","id_composition=?",3,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString()
                            })==true){
                                baris[47]=response.asText();
                            }
                        }
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Time-Out Sebelum Tindakan Insisi : "+e);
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

                //SN/CN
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - SN/CN\"" +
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
                                    "\"valueString\": \""+((baris[9].toString().equals("")?"-":baris[9].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi SN/CN : "+e);
                    }
                }

                //Tindakan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"71388002\"," +
                                                "\"display\": \"Procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Tindakan\"" +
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
                                    "\"valueString\": \""+((baris[11].toString().equals("")?"-":baris[11].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tindakan : "+e);
                    }
                }

                //Dokter Bedah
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"304292004\"," +
                                                "\"display\": \"Surgeon\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Dokter Bedah\"" +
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
                                    "\"valueString\": \""+((baris[13].toString().equals("")?"-":baris[13].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Dokter Bedah : "+e);
                    }
                }

                //Dokter Anestesi
                if(!baris[16].toString().equals("")){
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
                                                "\"code\": \"88189002\"," +
                                                "\"display\": \"Anesthesiologist\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Dokter Anestesi\"" +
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
                                    "\"valueString\": \""+((baris[15].toString().equals("")?"-":baris[15].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Dokter Anestesi : "+e);
                    }
                }

                //Konfirmasi Verbal Identitas
                if(!baris[18].toString().equals("")){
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"405683004\"," +
                                                "\"display\": \"Method of patient identification\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Identitas\"" +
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
                                    "\"valueString\": \""+((baris[17].toString().equals("")?"-":baris[17].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Verbal Identitas : "+e);
                    }
                }

                //Konfirmasi Verbal Tindakan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"71388002\"," +
                                                "\"display\": \"Procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Tindakan\"" +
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
                                    "\"valueString\": \""+((baris[19].toString().equals("")?"-":baris[19].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Verbal Tindakan : "+e);
                    }
                }

                //Konfirmasi Verbal Area Insisi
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Konfirmasi Verbal - Area Insisi\"" +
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
                        System.out.println("Notifikasi Konfirmasi Verbal Area Insisi : "+e);
                    }
                }

                //Penandaan Area Operasi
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
                                                "\"code\": \"34109-9\"," +
                                                "\"display\": \"Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penandaan Area Operasi\"" +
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
                        System.out.println("Notifikasi Penandaan Area Operasi : "+e);
                    }
                }

                //Lama Operasi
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
                                                "\"code\": \"8725-4\"," +
                                                "\"display\": \"Surgical operation note open closing duration\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Lama Operasi\"" +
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
                        System.out.println("Notifikasi Lama Operasi : "+e);
                    }
                }

                //Penayangan Radiologi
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"363680008\"," +
                                                "\"display\": \"Radiographic imaging procedure\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan Radiologi\"" +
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
                        System.out.println("Notifikasi Penayangan Radiologi : "+e);
                    }
                }

                //Penayangan CT Scan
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"77477000\"," +
                                                "\"display\": \"Computed tomography\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan CT Scan\"" +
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
                        System.out.println("Notifikasi Penayangan CT Scan : "+e);
                    }
                }

                //Penayangan MRI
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
                                                "\"code\": \"113091000\"," +
                                                "\"display\": \"Magnetic resonance imaging\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Penayangan MRI\"" +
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
                        System.out.println("Notifikasi Penayangan MRI : "+e);
                    }
                }

                //Antibiotik Profilaks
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"422181004\"," +
                                                "\"display\": \"Administration of prophylactic antibiotic\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Antibiotik Profilaks\"" +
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
                                    "\"valueString\": \""+("Antibiotik Profilaks : "+baris[33].toString()+", "+"Nama Antibiotik : "+baris[34].toString()+", "+"Jam Pemberian : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Antibiotik Profilaks : "+e);
                    }
                }

                //Antisipasi Kehilangan Darah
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
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"698868004\"," +
                                                "\"display\": \"At increased risk for surgical blood loss\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Antisipasi Kehilangan Darah\"" +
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
                                    "\"valueString\": \""+((baris[37].toString().equals("")?"-":baris[37].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[38].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Antisipasi Kehilangan Darah : "+e);
                    }
                }

                //Hal Khusus Yang Perlu Diperhatikan
                if(!baris[41].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[41].toString()+"\"," +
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
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Hal Khusus\"" +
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
                                    "\"valueString\": \""+("Hal Khusus : "+baris[39].toString()+", "+"Diperhatikan : "+baris[40].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[41].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hal Khusus Yang Perlu Diperhatikan : "+e);
                    }
                }

                //Sterilitas Alat
                if(!baris[44].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[44].toString()+"\"," +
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
                                                "\"code\": \"705582005\"," +
                                                "\"display\": \"Sterilization process indicator\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Sterilitas Alat\"" +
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
                                    "\"valueString\": \""+("Tanggal Steril : "+baris[42].toString()+", "+"Petunjuk Sterilisasi : "+baris[43].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[44].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Sterilitas Alat : "+e);
                    }
                }

                //Verifikasi Preoperatif
                if(!baris[46].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[46].toString()+"\"," +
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
                                                "\"code\": \"415682000\"," +
                                                "\"display\": \"Surgical time out\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Time-Out Sebelum Tindakan Insisi - Verifikasi Preoperatif\"" +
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
                                    "\"valueString\": \""+((baris[45].toString().equals("")?"-":baris[45].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[46].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Verifikasi Preoperatif : "+e);
                    }
                }

                //Composition Time-Out Sebelum Tindakan Insisi
                if(!baris[10].toString().equals("")&&!baris[12].toString().equals("")&&!baris[14].toString().equals("")&&!baris[16].toString().equals("")&&!baris[18].toString().equals("")&&!baris[20].toString().equals("")&&!baris[22].toString().equals("")&&!baris[24].toString().equals("")&&!baris[26].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&!baris[41].toString().equals("")&&!baris[44].toString().equals("")&&!baris[46].toString().equals("")&&!baris[47].toString().equals("")){
                    try{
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
                                    "\"id\": \""+baris[47].toString()+"\"," +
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
                                    "\"title\": \"Time-Out Sebelum Tindakan Insisi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Data Operasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[12].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[14].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[16].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Konfirmasi Verbal & Penandaan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[18].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[20].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[22].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[24].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Lama Operasi & Penayangan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[26].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Antibiotik, Darah & Hal Khusus\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[38].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[41].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Sterilitas & Verifikasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[46].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[47].toString());
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Time-Out Sebelum Tindakan Insisi : "+e);
                    }
                }
                masalahbuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
