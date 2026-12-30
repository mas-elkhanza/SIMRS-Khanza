package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionMedisRalanGigi extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_medis_gigi_mulut.tanggal,"+
               "penilaian_awal_medis_gigi_mulut.anamnesis,penilaian_awal_medis_gigi_mulut.hubungan,penilaian_awal_medis_gigi_mulut.id_observation_anamnesis,penilaian_awal_medis_gigi_mulut.keluhan_utama,"+
               "penilaian_awal_medis_gigi_mulut.id_observation_keluhan_utama,penilaian_awal_medis_gigi_mulut.rps,penilaian_awal_medis_gigi_mulut.id_observation_rps,penilaian_awal_medis_gigi_mulut.rpd,"+
               "penilaian_awal_medis_gigi_mulut.id_observation_rpd,penilaian_awal_medis_gigi_mulut.rpo,penilaian_awal_medis_gigi_mulut.id_observation_rpo,penilaian_awal_medis_gigi_mulut.alergi,"+
               "penilaian_awal_medis_gigi_mulut.id_observation_alergi,penilaian_awal_medis_gigi_mulut.riwayat_keluarga,penilaian_awal_medis_gigi_mulut.id_observation_rpk,"+
               "penilaian_awal_medis_gigi_mulut.occlusi,penilaian_awal_medis_gigi_mulut.torus_palatinus,penilaian_awal_medis_gigi_mulut.torus_mandibularis,penilaian_awal_medis_gigi_mulut.supernumerary,"+
               "penilaian_awal_medis_gigi_mulut.ket_supernumerary,penilaian_awal_medis_gigi_mulut.gigi_anomali,penilaian_awal_medis_gigi_mulut.ket_gigi_anomali,penilaian_awal_medis_gigi_mulut.diastema,"+
               "penilaian_awal_medis_gigi_mulut.ket_diastema,penilaian_awal_medis_gigi_mulut.id_observation_gigi_mulut,penilaian_awal_medis_gigi_mulut.lain_lain,"+
               "penilaian_awal_medis_gigi_mulut.id_observation_lain_lain,penilaian_awal_medis_gigi_mulut.data_penunjang,penilaian_awal_medis_gigi_mulut.id_observation_penunjang,"+
               "penilaian_awal_medis_gigi_mulut.diagnosa,penilaian_awal_medis_gigi_mulut.id_condition_diagnosa,penilaian_awal_medis_gigi_mulut.masalah_keperawatan,"+
               "penilaian_awal_medis_gigi_mulut.id_observation_masalah,penilaian_awal_medis_gigi_mulut.terapi,penilaian_awal_medis_gigi_mulut.id_careplan_terapi,penilaian_awal_medis_gigi_mulut.id_composition "+
               "from reg_periksa inner join penilaian_awal_medis_gigi_mulut on reg_periksa.no_rawat=penilaian_awal_medis_gigi_mulut.no_rawat inner join pegawai on penilaian_awal_medis_gigi_mulut.kd_dokter=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_medis_gigi_mulut.tanggal between ? and ? "+
               "and penilaian_awal_medis_gigi_mulut.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("anamnesis"),rsdata.getString("hubungan"),rsdata.getString("id_observation_anamnesis"),rsdata.getString("keluhan_utama"),
                        rsdata.getString("id_observation_keluhan_utama"),rsdata.getString("rps"),rsdata.getString("id_observation_rps"),rsdata.getString("rpd"),rsdata.getString("id_observation_rpd"),rsdata.getString("rpo"),
                        rsdata.getString("id_observation_rpo"),rsdata.getString("alergi"),rsdata.getString("id_observation_alergi"),rsdata.getString("riwayat_keluarga"),rsdata.getString("id_observation_rpk"),
                        rsdata.getString("occlusi"),rsdata.getString("torus_palatinus"),rsdata.getString("torus_mandibularis"),rsdata.getString("supernumerary"),rsdata.getString("ket_supernumerary"),
                        rsdata.getString("gigi_anomali"),rsdata.getString("ket_gigi_anomali"),rsdata.getString("diastema"),rsdata.getString("ket_diastema"),rsdata.getString("id_observation_gigi_mulut"),
                        rsdata.getString("lain_lain"),rsdata.getString("id_observation_lain_lain"),rsdata.getString("data_penunjang"),rsdata.getString("id_observation_penunjang"),rsdata.getString("diagnosa"),
                        rsdata.getString("id_condition_diagnosa"),rsdata.getString("masalah_keperawatan"),rsdata.getString("id_observation_masalah"),rsdata.getString("terapi"),rsdata.getString("id_careplan_terapi"),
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
            System.out.println("Notifikasi Pengkajian Awal Medis Rawat Jalan Gigi : "+e);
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
                StringBuilder odontogrambuilder = new StringBuilder();

                //Anamnesis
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Anamnesis\"" +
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
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+(baris[10].toString().equals("")?"":", Hubungan : "+baris[10].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_anamnesis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[11]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
                if(baris[13].toString().equals("")){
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
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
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
                                    "\"valueString\": \""+((baris[12].toString().equals("")?"-":baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[13]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Sekarang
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
                                                "\"code\": \"10164-2\"," +
                                                "\"display\": \"History of Present illness Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Sekarang\"" +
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
                                    "\"valueString\": \""+((baris[14].toString().equals("")?"-":baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_rps=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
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
                                                "\"code\": \"11348-0\"," +
                                                "\"display\": \"History of Past illness note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Dahulu\"" +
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
                                    "\"valueString\": \""+((baris[16].toString().equals("")?"-":baris[16].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Penggunaan Obat
                if(baris[19].toString().equals("")){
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
                                                "\"code\": \"10160-0\"," +
                                                "\"display\": \"History of Medication use Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penggunaan Obat\"" +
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
                                    "\"valueString\": \""+((baris[18].toString().equals("")?"-":baris[18].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_rpo=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[19]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                    }
                }

                //Alergi
                if(baris[21].toString().equals("")){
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
                                                "\"code\": \"48765-2\"," +
                                                "\"display\": \"Allergies and adverse reactions Document\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Alergi\"" +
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
                                    "\"valueString\": \""+((baris[20].toString().equals("")?"-":baris[20].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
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
                                                "\"code\": \"10157-6\"," +
                                                "\"display\": \"History of family member diseases note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Keluarga\"" +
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
                                    "\"valueString\": \""+((baris[22].toString().equals("")?"-":baris[22].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Pemeriksaan Gigi dan Mulut
                if(baris[33].toString().equals("")){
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Gigi dan Mulut\"" +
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
                                    "\"valueString\": \""+("Occlusi : "+baris[24].toString()+", "+"Torus Palatinus : "+baris[25].toString()+", "+"Torus Mandibularis : "+baris[26].toString()+", "+"Supernumerary Teeth : "+baris[27].toString()+(baris[28].toString().equals("")?"":", "+baris[28].toString())+", "+"Gigi Anomali : "+baris[29].toString()+(baris[30].toString().equals("")?"":", "+baris[30].toString())+", "+"Diastema : "+baris[31].toString()+(baris[32].toString().equals("")?"":", "+baris[32].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_gigi_mulut=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[33]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Gigi dan Mulut : "+e);
                    }
                }

                //Lain-lain
                if(baris[35].toString().equals("")){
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Gigi dan Mulut Lain-lain\"" +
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
                                    "\"valueString\": \""+((baris[34].toString().equals("")?"-":baris[34].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_lain_lain=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[35]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Lain-lain : "+e);
                    }
                }

                //Data Penunjang
                if(baris[37].toString().equals("")){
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
                                                "\"code\": \"30954-2\"," +
                                                "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Penunjang\"" +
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
                                    "\"valueString\": \""+((baris[36].toString().equals("")?"-":baris[36].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_penunjang=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[37]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Data Penunjang : "+e);
                    }
                }

                //Masalah Gigi dan Mulut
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
                                                "\"code\": \"11450-4\"," +
                                                "\"display\": \"Problem list - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Masalah Gigi dan Mulut\"" +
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
                                    "\"valueString\": \""+((baris[40].toString().equals("")?"-":baris[40].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_observation_masalah=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[41]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Masalah Gigi dan Mulut : "+e);
                    }
                }

                //Terapi Rawat Jalan Gigi
                if((baris[43].toString().equals("")||baris[43].toString().equals("-"))&&(!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Terapi Rawat Jalan Gigi\"," +
                                    "\"description\": \""+baris[42].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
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
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_careplan_terapi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[43]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosa
                if((baris[39].toString().equals("")||baris[39].toString().equals("-"))&&(!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))){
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
                                        "\"text\": \""+baris[38].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                    "}" +
                               "}";
                        json=kirimBaru("Condition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_condition_diagnosa=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa : "+e);
                    }
                }
                if((!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))&&!baris[39].toString().equals("")&&!baris[39].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[39].toString()).append("\"},");
                }

                //Pemeriksaan Odontogram
                ps=koneksi.prepareStatement(
                    "select penilaian_awal_medis_gigi_odontogram.no_gigi,penilaian_awal_medis_gigi_odontogram.kondisi,penilaian_awal_medis_gigi_odontogram.keterangan,penilaian_awal_medis_gigi_odontogram.id_observation_odontogram from penilaian_awal_medis_gigi_odontogram where penilaian_awal_medis_gigi_odontogram.no_rawat=? order by penilaian_awal_medis_gigi_odontogram.no_gigi"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        if(rs.getString("id_observation_odontogram").equals("")){
                            try{
                                String kodegigi="",namagigi="",kondisi=rs.getString("kondisi"),kodekondisi="",namakondisi="",syskondisi="",syskomponen="http://snomed.info/sct",kodekomponen="278544002",namakomponen="Tooth finding",valuekondisi="";
                                if(kondisi.length()>3){
                                    kondisi=kondisi.substring(0,3);
                                }
                                switch(rs.getString("no_gigi")){
                                    case "11":kodegigi="422653006";namagigi="Structure of permanent maxillary right central incisor tooth";break;
                                    case "12":kodegigi="424877001";namagigi="Structure of permanent maxillary right lateral incisor tooth";break;
                                    case "13":kodegigi="860767006";namagigi="Structure of permanent maxillary right canine tooth";break;
                                    case "14":kodegigi="57826002";namagigi="Structure of permanent maxillary right first premolar tooth";break;
                                    case "15":kodegigi="36492000";namagigi="Structure of permanent maxillary right second premolar tooth";break;
                                    case "16":kodegigi="865995000";namagigi="Structure of permanent maxillary right first molar tooth";break;
                                    case "17":kodegigi="863902006";namagigi="Structure of permanent maxillary right second molar tooth";break;
                                    case "18":kodegigi="68085002";namagigi="Structure of permanent maxillary right third molar tooth";break;
                                    case "21":kodegigi="424399000";namagigi="Structure of permanent maxillary left central incisor tooth";break;
                                    case "22":kodegigi="423185002";namagigi="Structure of permanent maxillary left lateral incisor tooth";break;
                                    case "23":kodegigi="860780009";namagigi="Structure of permanent maxillary left canine tooth";break;
                                    case "24":kodegigi="61897005";namagigi="Structure of permanent maxillary left first premolar tooth";break;
                                    case "25":kodegigi="23226009";namagigi="Structure of permanent maxillary left second premolar tooth";break;
                                    case "26":kodegigi="865988009";namagigi="Structure of permanent maxillary left first molar tooth";break;
                                    case "27":kodegigi="863901004";namagigi="Structure of permanent maxillary left second molar tooth";break;
                                    case "28":kodegigi="87704003";namagigi="Structure of permanent maxillary left third molar tooth";break;
                                    case "31":kodegigi="425106001";namagigi="Structure of permanent mandibular left central incisor tooth";break;
                                    case "32":kodegigi="423331005";namagigi="Structure of permanent mandibular left lateral incisor tooth";break;
                                    case "33":kodegigi="860782001";namagigi="Structure of permanent mandibular left canine tooth";break;
                                    case "34":kodegigi="2400006";namagigi="Structure of permanent mandibular left first premolar tooth";break;
                                    case "35":kodegigi="24573005";namagigi="Structure of permanent mandibular left second premolar tooth";break;
                                    case "36":kodegigi="866006002";namagigi="Structure of permanent mandibular left first molar tooth";break;
                                    case "37":kodegigi="863898000";namagigi="Structure of permanent mandibular left second molar tooth";break;
                                    case "38":kodegigi="74344005";namagigi="Structure of permanent mandibular left third molar tooth";break;
                                    case "41":kodegigi="424575004";namagigi="Structure of permanent mandibular right central incisor tooth";break;
                                    case "42":kodegigi="423937004";namagigi="Structure of permanent mandibular right lateral incisor tooth";break;
                                    case "43":kodegigi="860785004";namagigi="Structure of permanent mandibular right canine tooth";break;
                                    case "44":kodegigi="80140008";namagigi="Structure of permanent mandibular right first premolar tooth";break;
                                    case "45":kodegigi="8873007";namagigi="Structure of permanent mandibular right second premolar tooth";break;
                                    case "46":kodegigi="866005003";namagigi="Structure of permanent mandibular right first molar tooth";break;
                                    case "47":kodegigi="863899008";namagigi="Structure of permanent mandibular right second molar tooth";break;
                                    case "48":kodegigi="38994002";namagigi="Structure of permanent mandibular right third molar tooth";break;
                                    case "51":kodegigi="88824007";namagigi="Structure of deciduous maxillary right central incisor tooth";break;
                                    case "52":kodegigi="65624003";namagigi="Structure of deciduous maxillary right lateral incisor tooth";break;
                                    case "53":kodegigi="30618001";namagigi="Structure of deciduous maxillary right canine tooth";break;
                                    case "54":kodegigi="17505006";namagigi="Structure of deciduous maxillary right first molar tooth";break;
                                    case "55":kodegigi="27855007";namagigi="Structure of deciduous maxillary right second molar tooth";break;
                                    case "61":kodegigi="51678005";namagigi="Structure of deciduous maxillary left central incisor tooth";break;
                                    case "62":kodegigi="43622005";namagigi="Structure of deciduous maxillary left lateral incisor tooth";break;
                                    case "63":kodegigi="73937000";namagigi="Structure of deciduous maxillary left canine tooth";break;
                                    case "64":kodegigi="45234009";namagigi="Structure of deciduous maxillary left first molar tooth";break;
                                    case "65":kodegigi="51943008";namagigi="Structure of deciduous maxillary left second molar tooth";break;
                                    case "71":kodegigi="89552004";namagigi="Structure of deciduous mandibular left central incisor tooth";break;
                                    case "72":kodegigi="14770005";namagigi="Structure of deciduous mandibular left lateral incisor tooth";break;
                                    case "73":kodegigi="43281008";namagigi="Structure of deciduous mandibular left canine tooth";break;
                                    case "74":kodegigi="38896004";namagigi="Structure of deciduous mandibular left first molar tooth";break;
                                    case "75":kodegigi="49330006";namagigi="Structure of deciduous mandibular left second molar tooth";break;
                                    case "81":kodegigi="67834006";namagigi="Structure of deciduous mandibular right central incisor tooth";break;
                                    case "82":kodegigi="22445006";namagigi="Structure of deciduous mandibular right lateral incisor tooth";break;
                                    case "83":kodegigi="6062009";namagigi="Structure of deciduous mandibular right canine tooth";break;
                                    case "84":kodegigi="58646007";namagigi="Structure of deciduous mandibular right first molar tooth";break;
                                    case "85":kodegigi="61868007";namagigi="Structure of deciduous mandibular right second molar tooth";break;
                                }
                                switch(kondisi){
                                    case "sou":kodekondisi="162005007";namakondisi="No tooth problem";break;
                                    case "car":kodekondisi="80967001";namakondisi="Dental caries";break;
                                    case "non":kodekondisi="OV000092";namakondisi="Gigi Non-Vital";break;
                                    case "une":kodekondisi="278658009";namakondisi="Tooth Unerupted";break;
                                    case "pre":kodekondisi="278660006";namakondisi="Tooth partially erupted";break;
                                    case "ano":kodekondisi="OV000091";namakondisi="Anomali";break;
                                    case "mis":kodekondisi="234948008";namakondisi="Tooth absent";break;
                                    case "rrx":kodekondisi="OV000093";namakondisi="Sisa Akar";break;
                                    case "cfr":kodekondisi="278590005";namakondisi="Fractured dental crown";break;
                                    case "amf":kodekondisi="256447001";namakondisi="Amalgam (silver) dental filling material";break;
                                    case "cof":kodekondisi="256452006";namakondisi="Composite dental filling material";break;
                                    case "gic":kodekondisi="256454007";namakondisi="Glass-ionomer dental material";break;
                                    case "fmc":kodekondisi="468240009";namakondisi="Dental crown, metal";break;
                                    case "poc":kodekondisi="468254001";namakondisi="Dental crown, ceramic";break;
                                    case "mpc":kodekondisi="468778007";namakondisi="Metal dental crown with ceramic coating";break;
                                    case "rct":kodekondisi="706370006";namakondisi="Root canal post";break;
                                    case "ipx":kodekondisi="468993001";namakondisi="Dental implant system";break;
                                    case "meb":kodekondisi="OV000094";namakondisi="Metal Bridge";break;
                                    case "pob":kodekondisi="OV000095";namakondisi="Porcelain Bridge";break;
                                    case "gtl":kodekondisi="272256008";namakondisi="Partial denture";break;
                                    case "gtp":kodekondisi="272253000";namakondisi="Full/full dentures";break;
                                }
                                if(kodekondisi.startsWith("OV")){
                                    syskondisi="http://terminology.kemkes.go.id/CodeSystem/clinical-term";
                                }else{
                                    syskondisi="http://snomed.info/sct";
                                }
                                if("amf,cof,gic".contains(kondisi)){
                                    kodekomponen="432680005";
                                    namakomponen="Dental filling material";
                                }else if("fmc,poc,mpc,rct,ipx,meb,pob".contains(kondisi)){
                                    kodekomponen="251335007";
                                    namakomponen="Dental restoration or prosthesis shade";
                                }else if("gtl,gtp".contains(kondisi)){
                                    syskomponen="http://loinc.org";
                                    kodekomponen="34026-5";
                                    namakomponen="Dental prosthesis";
                                }
                                if(kodekondisi.equals("")){
                                    valuekondisi="\"text\": \""+rs.getString("keterangan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
                                }else{
                                    valuekondisi="\"coding\": [{\"system\": \""+syskondisi+"\",\"code\": \""+kodekondisi+"\",\"display\": \""+namakondisi+"\"}],\"text\": \""+rs.getString("keterangan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
                                }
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
                                                        "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-term\"," +
                                                        "\"code\": \"OC000061\"," +
                                                        "\"display\": \"Pemeriksaan Odontogram\"" +
                                                    "}" +
                                                "]" +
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
                                            "\"bodySite\": {" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                        "\"code\": \""+kodegigi+"\"," +
                                                        "\"display\": \""+namagigi+"\"" +
                                                    "}" +
                                                "]" +
                                            "}," +
                                            "\"valueBoolean\": true," +
                                            "\"component\": [" +
                                                "{" +
                                                    "\"code\": {" +
                                                        "\"coding\": [" +
                                                            "{" +
                                                                "\"system\": \""+syskomponen+"\"," +
                                                                "\"code\": \""+kodekomponen+"\"," +
                                                                "\"display\": \""+namakomponen+"\"" +
                                                            "}" +
                                                        "]" +
                                                    "}," +
                                                    "\"valueCodeableConcept\": {"+valuekondisi+"}" +
                                                "}" +
                                            "]" +
                                       "}";
                                json=kirimBaru("Observation");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    simpanID("penilaian_awal_medis_gigi_odontogram","no_rawat=? AND no_gigi=?","id_observation_odontogram=?",3,new String[]{
                                        response.asText(),baris[1].toString(),rs.getString("no_gigi")
                                    });
                                    odontogrambuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                }
                            }catch(Exception e){
                                System.out.println("Notifikasi Pemeriksaan Odontogram : "+e);
                            }
                        }else{
                            odontogrambuilder.append("{\"reference\": \"Observation/").append(rs.getString("id_observation_odontogram")).append("\"},");
                        }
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

                //Composition Pengkajian Awal Medis Rawat Jalan Gigi
                if((!(!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))||(!baris[39].toString().equals("")&&!baris[39].toString().equals("-")))&&!baris[11].toString().equals("")&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[21].toString().equals("")&&!baris[23].toString().equals("")&&!baris[33].toString().equals("")&&!baris[35].toString().equals("")&&!baris[37].toString().equals("")&&!baris[41].toString().equals("")&&(!(!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))||(!baris[43].toString().equals("")&&!baris[43].toString().equals("-")))&&baris[44].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))&&!baris[43].toString().equals("")&&!baris[43].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[43].toString()).append("\"},");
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
                        StringBuilder iyembuilder4 = new StringBuilder();
                        if(odontogrambuilder.length()>0){
                            odontogrambuilder.setLength(odontogrambuilder.length()-1);
                            iyembuilder4.append("{\"title\": \"Status Odontogram\",\"entry\": [").append(odontogrambuilder.toString()).append("]}");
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
                                                "\"code\": \"34108-1\"," +
                                                "\"display\": \"Outpatient Note\"" +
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
                                    "\"title\": \"Pengkajian Awal Medis Rawat Jalan Gigi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Gigi dan Mulut\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[35].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[37].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Masalah\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[41].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder4.length()>0?","+iyembuilder4.toString():"")+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_medis_gigi_mulut","no_rawat=?","id_composition=?",2,new String[]{
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[44]=response.asText();
                            }
                        }
                        iyembuilder2=null;
                        iyembuilder3=null;
                        iyembuilder4=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Awal Medis Rawat Jalan Gigi : "+e);
                    }
                }
                masalahbuilder=null;
                odontogrambuilder=null;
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
                StringBuilder odontogrambuilder = new StringBuilder();

                //Anamnesis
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Anamnesis\"" +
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
                                    "\"valueString\": \""+("Anamnesis : "+baris[9].toString()+(baris[10].toString().equals("")?"":", Hubungan : "+baris[10].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[11].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Anamnesis : "+e);
                    }
                }

                //Keluhan Utama
                if(!baris[13].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[13].toString()+"\"," +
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
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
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
                                    "\"valueString\": \""+((baris[12].toString().equals("")?"-":baris[12].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[13].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Sekarang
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
                                                "\"code\": \"10164-2\"," +
                                                "\"display\": \"History of Present illness Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Sekarang\"" +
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
                                    "\"valueString\": \""+((baris[14].toString().equals("")?"-":baris[14].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Sekarang : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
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
                                                "\"code\": \"11348-0\"," +
                                                "\"display\": \"History of Past illness note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Dahulu\"" +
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
                                    "\"valueString\": \""+((baris[16].toString().equals("")?"-":baris[16].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Penggunaan Obat
                if(!baris[19].toString().equals("")){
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
                                                "\"code\": \"10160-0\"," +
                                                "\"display\": \"History of Medication use Narrative\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penggunaan Obat\"" +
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
                                    "\"valueString\": \""+((baris[18].toString().equals("")?"-":baris[18].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[19].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                    }
                }

                //Alergi
                if(!baris[21].toString().equals("")){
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
                                                "\"code\": \"48765-2\"," +
                                                "\"display\": \"Allergies and adverse reactions Document\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Alergi\"" +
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
                                    "\"valueString\": \""+((baris[20].toString().equals("")?"-":baris[20].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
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
                                                "\"code\": \"10157-6\"," +
                                                "\"display\": \"History of family member diseases note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Keluarga\"" +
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
                                    "\"valueString\": \""+((baris[22].toString().equals("")?"-":baris[22].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Pemeriksaan Gigi dan Mulut
                if(!baris[33].toString().equals("")){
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Gigi dan Mulut\"" +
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
                                    "\"valueString\": \""+("Occlusi : "+baris[24].toString()+", "+"Torus Palatinus : "+baris[25].toString()+", "+"Torus Mandibularis : "+baris[26].toString()+", "+"Supernumerary Teeth : "+baris[27].toString()+(baris[28].toString().equals("")?"":", "+baris[28].toString())+", "+"Gigi Anomali : "+baris[29].toString()+(baris[30].toString().equals("")?"":", "+baris[30].toString())+", "+"Diastema : "+baris[31].toString()+(baris[32].toString().equals("")?"":", "+baris[32].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[33].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pemeriksaan Gigi dan Mulut : "+e);
                    }
                }

                //Lain-lain
                if(!baris[35].toString().equals("")){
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
                                                "\"code\": \"29545-1\"," +
                                                "\"display\": \"Physical findings note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Gigi dan Mulut Lain-lain\"" +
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
                                    "\"valueString\": \""+((baris[34].toString().equals("")?"-":baris[34].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[35].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Lain-lain : "+e);
                    }
                }

                //Data Penunjang
                if(!baris[37].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[37].toString()+"\"," +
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
                                                "\"code\": \"30954-2\"," +
                                                "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pemeriksaan Penunjang\"" +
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
                                    "\"valueString\": \""+((baris[36].toString().equals("")?"-":baris[36].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[37].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Data Penunjang : "+e);
                    }
                }

                //Masalah Gigi dan Mulut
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
                                                "\"code\": \"11450-4\"," +
                                                "\"display\": \"Problem list - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Masalah Gigi dan Mulut\"" +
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
                                    "\"valueString\": \""+((baris[40].toString().equals("")?"-":baris[40].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[41].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Masalah Gigi dan Mulut : "+e);
                    }
                }

                //Terapi Rawat Jalan Gigi
                if(!baris[43].toString().equals("")&&!baris[43].toString().equals("-")&&(!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[43].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Terapi Rawat Jalan Gigi\"," +
                                    "\"description\": \""+baris[42].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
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
                        json=kirimUbah("CarePlan",baris[43].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Intervensi : "+e);
                    }
                }

                //Diagnosa
                if(!baris[39].toString().equals("")&&!baris[39].toString().equals("-")&&(!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Condition\"," +
                                    "\"id\": \""+baris[39].toString()+"\"," +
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
                                        "\"text\": \""+baris[38].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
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
                                    "}" +
                               "}";
                        json=kirimUbah("Condition",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Diagnosa : "+e);
                    }
                }
                if((!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))&&!baris[39].toString().equals("")&&!baris[39].toString().equals("-")){
                    masalahbuilder.append("{\"reference\": \"Condition/").append(baris[39].toString()).append("\"},");
                }

                //Pemeriksaan Odontogram
                ps=koneksi.prepareStatement(
                    "select penilaian_awal_medis_gigi_odontogram.no_gigi,penilaian_awal_medis_gigi_odontogram.kondisi,penilaian_awal_medis_gigi_odontogram.keterangan,penilaian_awal_medis_gigi_odontogram.id_observation_odontogram from penilaian_awal_medis_gigi_odontogram where penilaian_awal_medis_gigi_odontogram.no_rawat=? order by penilaian_awal_medis_gigi_odontogram.no_gigi"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        try{
                            String kodegigi="",namagigi="",kondisi=rs.getString("kondisi"),kodekondisi="",namakondisi="",syskondisi="",syskomponen="http://snomed.info/sct",kodekomponen="278544002",namakomponen="Tooth finding",valuekondisi="";
                            if(kondisi.length()>3){
                                kondisi=kondisi.substring(0,3);
                            }
                            switch(rs.getString("no_gigi")){
                                case "11":kodegigi="422653006";namagigi="Structure of permanent maxillary right central incisor tooth";break;
                                case "12":kodegigi="424877001";namagigi="Structure of permanent maxillary right lateral incisor tooth";break;
                                case "13":kodegigi="860767006";namagigi="Structure of permanent maxillary right canine tooth";break;
                                case "14":kodegigi="57826002";namagigi="Structure of permanent maxillary right first premolar tooth";break;
                                case "15":kodegigi="36492000";namagigi="Structure of permanent maxillary right second premolar tooth";break;
                                case "16":kodegigi="865995000";namagigi="Structure of permanent maxillary right first molar tooth";break;
                                case "17":kodegigi="863902006";namagigi="Structure of permanent maxillary right second molar tooth";break;
                                case "18":kodegigi="68085002";namagigi="Structure of permanent maxillary right third molar tooth";break;
                                case "21":kodegigi="424399000";namagigi="Structure of permanent maxillary left central incisor tooth";break;
                                case "22":kodegigi="423185002";namagigi="Structure of permanent maxillary left lateral incisor tooth";break;
                                case "23":kodegigi="860780009";namagigi="Structure of permanent maxillary left canine tooth";break;
                                case "24":kodegigi="61897005";namagigi="Structure of permanent maxillary left first premolar tooth";break;
                                case "25":kodegigi="23226009";namagigi="Structure of permanent maxillary left second premolar tooth";break;
                                case "26":kodegigi="865988009";namagigi="Structure of permanent maxillary left first molar tooth";break;
                                case "27":kodegigi="863901004";namagigi="Structure of permanent maxillary left second molar tooth";break;
                                case "28":kodegigi="87704003";namagigi="Structure of permanent maxillary left third molar tooth";break;
                                case "31":kodegigi="425106001";namagigi="Structure of permanent mandibular left central incisor tooth";break;
                                case "32":kodegigi="423331005";namagigi="Structure of permanent mandibular left lateral incisor tooth";break;
                                case "33":kodegigi="860782001";namagigi="Structure of permanent mandibular left canine tooth";break;
                                case "34":kodegigi="2400006";namagigi="Structure of permanent mandibular left first premolar tooth";break;
                                case "35":kodegigi="24573005";namagigi="Structure of permanent mandibular left second premolar tooth";break;
                                case "36":kodegigi="866006002";namagigi="Structure of permanent mandibular left first molar tooth";break;
                                case "37":kodegigi="863898000";namagigi="Structure of permanent mandibular left second molar tooth";break;
                                case "38":kodegigi="74344005";namagigi="Structure of permanent mandibular left third molar tooth";break;
                                case "41":kodegigi="424575004";namagigi="Structure of permanent mandibular right central incisor tooth";break;
                                case "42":kodegigi="423937004";namagigi="Structure of permanent mandibular right lateral incisor tooth";break;
                                case "43":kodegigi="860785004";namagigi="Structure of permanent mandibular right canine tooth";break;
                                case "44":kodegigi="80140008";namagigi="Structure of permanent mandibular right first premolar tooth";break;
                                case "45":kodegigi="8873007";namagigi="Structure of permanent mandibular right second premolar tooth";break;
                                case "46":kodegigi="866005003";namagigi="Structure of permanent mandibular right first molar tooth";break;
                                case "47":kodegigi="863899008";namagigi="Structure of permanent mandibular right second molar tooth";break;
                                case "48":kodegigi="38994002";namagigi="Structure of permanent mandibular right third molar tooth";break;
                                case "51":kodegigi="88824007";namagigi="Structure of deciduous maxillary right central incisor tooth";break;
                                case "52":kodegigi="65624003";namagigi="Structure of deciduous maxillary right lateral incisor tooth";break;
                                case "53":kodegigi="30618001";namagigi="Structure of deciduous maxillary right canine tooth";break;
                                case "54":kodegigi="17505006";namagigi="Structure of deciduous maxillary right first molar tooth";break;
                                case "55":kodegigi="27855007";namagigi="Structure of deciduous maxillary right second molar tooth";break;
                                case "61":kodegigi="51678005";namagigi="Structure of deciduous maxillary left central incisor tooth";break;
                                case "62":kodegigi="43622005";namagigi="Structure of deciduous maxillary left lateral incisor tooth";break;
                                case "63":kodegigi="73937000";namagigi="Structure of deciduous maxillary left canine tooth";break;
                                case "64":kodegigi="45234009";namagigi="Structure of deciduous maxillary left first molar tooth";break;
                                case "65":kodegigi="51943008";namagigi="Structure of deciduous maxillary left second molar tooth";break;
                                case "71":kodegigi="89552004";namagigi="Structure of deciduous mandibular left central incisor tooth";break;
                                case "72":kodegigi="14770005";namagigi="Structure of deciduous mandibular left lateral incisor tooth";break;
                                case "73":kodegigi="43281008";namagigi="Structure of deciduous mandibular left canine tooth";break;
                                case "74":kodegigi="38896004";namagigi="Structure of deciduous mandibular left first molar tooth";break;
                                case "75":kodegigi="49330006";namagigi="Structure of deciduous mandibular left second molar tooth";break;
                                case "81":kodegigi="67834006";namagigi="Structure of deciduous mandibular right central incisor tooth";break;
                                case "82":kodegigi="22445006";namagigi="Structure of deciduous mandibular right lateral incisor tooth";break;
                                case "83":kodegigi="6062009";namagigi="Structure of deciduous mandibular right canine tooth";break;
                                case "84":kodegigi="58646007";namagigi="Structure of deciduous mandibular right first molar tooth";break;
                                case "85":kodegigi="61868007";namagigi="Structure of deciduous mandibular right second molar tooth";break;
                            }
                            switch(kondisi){
                                case "sou":kodekondisi="162005007";namakondisi="No tooth problem";break;
                                case "car":kodekondisi="80967001";namakondisi="Dental caries";break;
                                case "non":kodekondisi="OV000092";namakondisi="Gigi Non-Vital";break;
                                case "une":kodekondisi="278658009";namakondisi="Tooth Unerupted";break;
                                case "pre":kodekondisi="278660006";namakondisi="Tooth partially erupted";break;
                                case "ano":kodekondisi="OV000091";namakondisi="Anomali";break;
                                case "mis":kodekondisi="234948008";namakondisi="Tooth absent";break;
                                case "rrx":kodekondisi="OV000093";namakondisi="Sisa Akar";break;
                                case "cfr":kodekondisi="278590005";namakondisi="Fractured dental crown";break;
                                case "amf":kodekondisi="256447001";namakondisi="Amalgam (silver) dental filling material";break;
                                case "cof":kodekondisi="256452006";namakondisi="Composite dental filling material";break;
                                case "gic":kodekondisi="256454007";namakondisi="Glass-ionomer dental material";break;
                                case "fmc":kodekondisi="468240009";namakondisi="Dental crown, metal";break;
                                case "poc":kodekondisi="468254001";namakondisi="Dental crown, ceramic";break;
                                case "mpc":kodekondisi="468778007";namakondisi="Metal dental crown with ceramic coating";break;
                                case "rct":kodekondisi="706370006";namakondisi="Root canal post";break;
                                case "ipx":kodekondisi="468993001";namakondisi="Dental implant system";break;
                                case "meb":kodekondisi="OV000094";namakondisi="Metal Bridge";break;
                                case "pob":kodekondisi="OV000095";namakondisi="Porcelain Bridge";break;
                                case "gtl":kodekondisi="272256008";namakondisi="Partial denture";break;
                                case "gtp":kodekondisi="272253000";namakondisi="Full/full dentures";break;
                            }
                            if(kodekondisi.startsWith("OV")){
                                syskondisi="http://terminology.kemkes.go.id/CodeSystem/clinical-term";
                            }else{
                                syskondisi="http://snomed.info/sct";
                            }
                            if("amf,cof,gic".contains(kondisi)){
                                kodekomponen="432680005";
                                namakomponen="Dental filling material";
                            }else if("fmc,poc,mpc,rct,ipx,meb,pob".contains(kondisi)){
                                kodekomponen="251335007";
                                namakomponen="Dental restoration or prosthesis shade";
                            }else if("gtl,gtp".contains(kondisi)){
                                syskomponen="http://loinc.org";
                                kodekomponen="34026-5";
                                namakomponen="Dental prosthesis";
                            }
                            if(kodekondisi.equals("")){
                                valuekondisi="\"text\": \""+rs.getString("keterangan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
                            }else{
                                valuekondisi="\"coding\": [{\"system\": \""+syskondisi+"\",\"code\": \""+kodekondisi+"\",\"display\": \""+namakondisi+"\"}],\"text\": \""+rs.getString("keterangan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"";
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+rs.getString("id_observation_odontogram")+"\"," +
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
                                                    "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-term\"," +
                                                    "\"code\": \"OC000061\"," +
                                                    "\"display\": \"Pemeriksaan Odontogram\"" +
                                                "}" +
                                            "]" +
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
                                        "\"bodySite\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \""+kodegigi+"\"," +
                                                    "\"display\": \""+namagigi+"\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "\"valueBoolean\": true," +
                                        "\"component\": [" +
                                            "{" +
                                                "\"code\": {" +
                                                    "\"coding\": [" +
                                                        "{" +
                                                            "\"system\": \""+syskomponen+"\"," +
                                                            "\"code\": \""+kodekomponen+"\"," +
                                                            "\"display\": \""+namakomponen+"\"" +
                                                        "}" +
                                                    "]" +
                                                "}," +
                                                "\"valueCodeableConcept\": {"+valuekondisi+"}" +
                                            "}" +
                                        "]" +
                                   "}";
                            if(rs.getString("id_observation_odontogram").equals("")){
                                json=kirimBaru("Observation");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    simpanID("penilaian_awal_medis_gigi_odontogram","no_rawat=? AND no_gigi=?","id_observation_odontogram=?",3,new String[]{
                                        response.asText(),baris[1].toString(),rs.getString("no_gigi")
                                    });
                                    odontogrambuilder.append("{\"reference\": \"Observation/").append(response.asText()).append("\"},");
                                }
                            }else{
                                json=kirimUbah("Observation",rs.getString("id_observation_odontogram"));
                                odontogrambuilder.append("{\"reference\": \"Observation/").append(rs.getString("id_observation_odontogram")).append("\"},");
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Odontogram : "+e);
                        }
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

                //Composition Pengkajian Awal Medis Rawat Jalan Gigi
                if((!(!baris[38].toString().equals("")&&!baris[38].toString().equals("-"))||(!baris[39].toString().equals("")&&!baris[39].toString().equals("-")))&&!baris[11].toString().equals("")&&!baris[13].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[19].toString().equals("")&&!baris[21].toString().equals("")&&!baris[23].toString().equals("")&&!baris[33].toString().equals("")&&!baris[35].toString().equals("")&&!baris[37].toString().equals("")&&!baris[41].toString().equals("")&&(!(!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))||(!baris[43].toString().equals("")&&!baris[43].toString().equals("-")))&&!baris[44].toString().equals("")){
                    try{
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[42].toString().equals("")&&!baris[42].toString().equals("-"))&&!baris[43].toString().equals("")&&!baris[43].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[43].toString()).append("\"},");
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
                        StringBuilder iyembuilder4 = new StringBuilder();
                        if(odontogrambuilder.length()>0){
                            odontogrambuilder.setLength(odontogrambuilder.length()-1);
                            iyembuilder4.append("{\"title\": \"Status Odontogram\",\"entry\": [").append(odontogrambuilder.toString()).append("]}");
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Composition\"," +
                                    "\"id\": \""+baris[44].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"type\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"34108-1\"," +
                                                "\"display\": \"Outpatient Note\"" +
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
                                    "\"title\": \"Pengkajian Awal Medis Rawat Jalan Gigi\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Riwayat Kesehatan\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[19].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[23].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Gigi dan Mulut\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[33].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[35].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pemeriksaan Penunjang\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[37].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Masalah\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[41].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder4.length()>0?","+iyembuilder4.toString():"")+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[44].toString());
                        iyembuilder2=null;
                        iyembuilder3=null;
                        iyembuilder4=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pengkajian Awal Medis Rawat Jalan Gigi : "+e);
                    }
                }
                masalahbuilder=null;
                odontogrambuilder=null;
                rencanabuilder=null;
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
