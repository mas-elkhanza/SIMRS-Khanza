package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPemeriksaanRanap extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,concat(pemeriksaan_ranap.tgl_perawatan,' ',pemeriksaan_ranap.jam_rawat) as tanggal,"+
               "pemeriksaan_ranap.suhu_tubuh,ifnull(satu_sehat_observationttvsuhu.id_observation,'') as id_observation_suhu,pemeriksaan_ranap.tensi,"+
               "ifnull(satu_sehat_observationttvtensi.id_observation,'') as id_observation_td,pemeriksaan_ranap.nadi,ifnull(satu_sehat_observationttvnadi.id_observation,'') as id_observation_nadi,"+
               "pemeriksaan_ranap.respirasi,ifnull(satu_sehat_observationttvrespirasi.id_observation,'') as id_observation_rr,pemeriksaan_ranap.tinggi,"+
               "ifnull(satu_sehat_observationttvtb.id_observation,'') as id_observation_tb,pemeriksaan_ranap.berat,ifnull(satu_sehat_observationttvbb.id_observation,'') as id_observation_bb,pemeriksaan_ranap.spo2,"+
               "ifnull(satu_sehat_observationttvspo2.id_observation,'') as id_observation_spo2,pemeriksaan_ranap.gcs,ifnull(satu_sehat_observationttvgcs.id_observation,'') as id_observation_gcs,"+
               "pemeriksaan_ranap.kesadaran,ifnull(satu_sehat_observationttvkesadaran.id_observation,'') as id_observation_kesadaran,pemeriksaan_ranap.keluhan,pemeriksaan_ranap.pemeriksaan,"+
               "pemeriksaan_ranap.penilaian,ifnull(satu_sehat_clinicalimpression.id_clinicalimpression,'') as id_clinicalimpression,pemeriksaan_ranap.alergi,"+
               "ifnull(satu_sehat_allergy_intolerance.id_allergy_intolerance,'') as id_allergy_intolerance,"+
               "pemeriksaan_ranap.rtl,ifnull(satu_sehat_careplan.id_careplan,'') as id_careplan_rtl,pemeriksaan_ranap.instruksi,"+
               "pemeriksaan_ranap.id_careplan_instruksi,pemeriksaan_ranap.evaluasi,pemeriksaan_ranap.id_observation_evaluasi,pemeriksaan_ranap.id_composition "+
               "from reg_periksa inner join pemeriksaan_ranap on reg_periksa.no_rawat=pemeriksaan_ranap.no_rawat inner join pegawai on pemeriksaan_ranap.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat "+
               "left join satu_sehat_observationttvsuhu on satu_sehat_observationttvsuhu.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvsuhu.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvsuhu.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvsuhu.status='Ranap' "+
               "left join satu_sehat_observationttvtensi on satu_sehat_observationttvtensi.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvtensi.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvtensi.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvtensi.status='Ranap' "+
               "left join satu_sehat_observationttvnadi on satu_sehat_observationttvnadi.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvnadi.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvnadi.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvnadi.status='Ranap' "+
               "left join satu_sehat_observationttvrespirasi on satu_sehat_observationttvrespirasi.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvrespirasi.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvrespirasi.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvrespirasi.status='Ranap' "+
               "left join satu_sehat_observationttvtb on satu_sehat_observationttvtb.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvtb.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvtb.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvtb.status='Ranap' "+
               "left join satu_sehat_observationttvbb on satu_sehat_observationttvbb.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvbb.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvbb.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvbb.status='Ranap' "+
               "left join satu_sehat_observationttvspo2 on satu_sehat_observationttvspo2.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvspo2.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvspo2.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvspo2.status='Ranap' "+
               "left join satu_sehat_observationttvgcs on satu_sehat_observationttvgcs.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvgcs.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvgcs.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvgcs.status='Ranap' "+
               "left join satu_sehat_observationttvkesadaran on satu_sehat_observationttvkesadaran.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_observationttvkesadaran.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_observationttvkesadaran.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_observationttvkesadaran.status='Ranap' "+
               "left join satu_sehat_clinicalimpression on satu_sehat_clinicalimpression.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_clinicalimpression.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_clinicalimpression.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_clinicalimpression.status='Ranap' "+
               "left join satu_sehat_allergy_intolerance on satu_sehat_allergy_intolerance.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_allergy_intolerance.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_allergy_intolerance.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_allergy_intolerance.status='Ranap' "+
               "left join satu_sehat_careplan on satu_sehat_careplan.no_rawat=pemeriksaan_ranap.no_rawat and satu_sehat_careplan.tgl_perawatan=pemeriksaan_ranap.tgl_perawatan "+
               "and satu_sehat_careplan.jam_rawat=pemeriksaan_ranap.jam_rawat and satu_sehat_careplan.status='Ranap' "+
               "where pemeriksaan_ranap.tgl_perawatan between ? and ? "+
               "and pemeriksaan_ranap.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1);
                psdata.setString(2,tanggal2);
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("suhu_tubuh"),rsdata.getString("id_observation_suhu"),rsdata.getString("tensi"),rsdata.getString("id_observation_td"),
                        rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),rsdata.getString("respirasi"),rsdata.getString("id_observation_rr"),rsdata.getString("tinggi"),rsdata.getString("id_observation_tb"),
                        rsdata.getString("berat"),rsdata.getString("id_observation_bb"),rsdata.getString("spo2"),rsdata.getString("id_observation_spo2"),rsdata.getString("gcs"),rsdata.getString("id_observation_gcs"),
                        rsdata.getString("kesadaran"),rsdata.getString("id_observation_kesadaran"),rsdata.getString("keluhan"),rsdata.getString("pemeriksaan"),rsdata.getString("penilaian"),
                        rsdata.getString("id_clinicalimpression"),rsdata.getString("alergi"),rsdata.getString("id_allergy_intolerance"),
                        rsdata.getString("rtl"),rsdata.getString("id_careplan_rtl"),rsdata.getString("instruksi"),rsdata.getString("id_careplan_instruksi"),rsdata.getString("evaluasi"),
                        rsdata.getString("id_observation_evaluasi"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pemeriksaan Rawat Inap : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());

                //Instruksi
                if(baris[36].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Instruksi Medik dan Keperawatan\"," +
                                    "\"description\": \""+(baris[35].toString().equals("")?"-":baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("CarePlan");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("pemeriksaan_ranap","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_careplan_instruksi=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11,19)
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Instruksi : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Evaluasi\"" +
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
                            if(simpanID("pemeriksaan_ranap","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_evaluasi=?",4,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11,19)
                                })==true){
                                baris[38]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Composition Pemeriksaan Rawat Inap
                if((baris[9].toString().equals("")||!baris[10].toString().equals(""))&&(baris[11].toString().equals("")||!baris[12].toString().equals(""))&&(baris[13].toString().equals("")||!baris[14].toString().equals(""))&&(baris[15].toString().equals("")||!baris[16].toString().equals(""))&&(baris[17].toString().equals("")||!baris[18].toString().equals(""))&&(baris[19].toString().equals("")||!baris[20].toString().equals(""))&&(baris[21].toString().equals("")||!baris[22].toString().equals(""))&&(baris[23].toString().equals("")||!baris[24].toString().equals(""))&&(baris[25].toString().equals("")||!baris[26].toString().equals(""))&&(baris[29].toString().equals("")||!baris[30].toString().equals(""))&&(baris[31].toString().equals("")||!baris[32].toString().equals(""))&&(baris[33].toString().equals("")||!baris[34].toString().equals(""))&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&baris[39].toString().equals("")){
                    try{
                        StringBuilder entrybuilder = new StringBuilder();
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[10].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[10].toString()).append("\"},");
                        }
                        if(!baris[12].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                        }
                        if(!baris[22].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[22].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[24].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[24].toString()).append("\"},");
                        }
                        if(!baris[26].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Pemeriksaan\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[32].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"AllergyIntolerance/").append(baris[32].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Alergi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[30].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"ClinicalImpression/").append(baris[30].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Penilaian Klinis\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[34].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"CarePlan/").append(baris[34].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[36].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"CarePlan/").append(baris[36].toString()).append("\"},");
                        }
                        if(!baris[38].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[38].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Instruksi dan Evaluasi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        iyembuilder.setLength(iyembuilder.length()-1);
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
                                                "\"code\": \"11506-3\"," +
                                                "\"display\": \"Progress Note\"" +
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
                                    "\"title\": \"SOAPIE Pemeriksaan Rawat Inap\"," +
                                    "\"section\": [" +
                                        iyembuilder.toString() +
                                    "]" +
                               "}";
                        json=kirimBaru("Composition");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("pemeriksaan_ranap","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_composition=?",4,new String[]{
                                response.asText(),baris[1].toString(),baris[8].toString().substring(0,10),baris[8].toString().substring(11,19)
                            })==true){
                                baris[39]=response.asText();
                            }
                        }
                        entrybuilder=null;
                        iyembuilder=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pemeriksaan Rawat Inap : "+e);
                    }
                }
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

                //Instruksi
                if(!baris[36].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[36].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Instruksi Medik dan Keperawatan\"," +
                                    "\"description\": \""+(baris[35].toString().equals("")?"-":baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"period\": {" +
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Instruksi : "+e);
                    }
                }

                //Evaluasi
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
                                                "\"code\": \"51848-0\"," +
                                                "\"display\": \"Evaluation Note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Evaluasi\"" +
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
                        System.out.println("Notifikasi Evaluasi : "+e);
                    }
                }

                //Composition Pemeriksaan Rawat Inap
                if((baris[9].toString().equals("")||!baris[10].toString().equals(""))&&(baris[11].toString().equals("")||!baris[12].toString().equals(""))&&(baris[13].toString().equals("")||!baris[14].toString().equals(""))&&(baris[15].toString().equals("")||!baris[16].toString().equals(""))&&(baris[17].toString().equals("")||!baris[18].toString().equals(""))&&(baris[19].toString().equals("")||!baris[20].toString().equals(""))&&(baris[21].toString().equals("")||!baris[22].toString().equals(""))&&(baris[23].toString().equals("")||!baris[24].toString().equals(""))&&(baris[25].toString().equals("")||!baris[26].toString().equals(""))&&(baris[29].toString().equals("")||!baris[30].toString().equals(""))&&(baris[31].toString().equals("")||!baris[32].toString().equals(""))&&(baris[33].toString().equals("")||!baris[34].toString().equals(""))&&!baris[36].toString().equals("")&&!baris[38].toString().equals("")&&!baris[39].toString().equals("")){
                    try{
                        StringBuilder entrybuilder = new StringBuilder();
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[10].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[10].toString()).append("\"},");
                        }
                        if(!baris[12].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                        }
                        if(!baris[22].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[22].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[24].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[24].toString()).append("\"},");
                        }
                        if(!baris[26].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Pemeriksaan\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[32].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"AllergyIntolerance/").append(baris[32].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Alergi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[30].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"ClinicalImpression/").append(baris[30].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Penilaian Klinis\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[34].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"CarePlan/").append(baris[34].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        if(!baris[36].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"CarePlan/").append(baris[36].toString()).append("\"},");
                        }
                        if(!baris[38].toString().equals("")){
                            entrybuilder.append("{\"reference\": \"Observation/").append(baris[38].toString()).append("\"},");
                        }
                        if(entrybuilder.length()>0){
                            entrybuilder.setLength(entrybuilder.length()-1);
                            iyembuilder.append("{\"title\": \"Instruksi dan Evaluasi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                            entrybuilder.setLength(0);
                        }
                        iyembuilder.setLength(iyembuilder.length()-1);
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
                                                "\"code\": \"11506-3\"," +
                                                "\"display\": \"Progress Note\"" +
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
                                    "\"title\": \"SOAPIE Pemeriksaan Rawat Inap\"," +
                                    "\"section\": [" +
                                        iyembuilder.toString() +
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[39].toString());
                        entrybuilder=null;
                        iyembuilder=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Pemeriksaan Rawat Inap : "+e);
                    }
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
