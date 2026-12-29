package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionSkriningNutrisiLansia extends Composition {
    public CompositionSkriningNutrisiLansia() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Alergi","ID Observation Alergi","Sg1","Nilai1","ID Observation MNA A. Asupan Makan Selama 3 Bulan Terakhir","Sg2","Nilai2",
                "ID Observation MNA B. Penurunan Berat Badan Selama 3 Bulan Terakhir","Sg3","Nilai3","ID Observation MNA C. Mobilitas","Sg4","Nilai4","ID Observation MNA D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir","Sg5","Nilai5",
                "ID Observation MNA E. Gangguan Neuropsikologis","Sg6","Nilai6","ID Observation MNA F. Indeks Masa Tubuh / Lingkar Betis","Total Hasil","ID Observation Total Skor","Skor Nutrisi","ID Observation Hasil Skrining","Td","ID Observation TD","Hr",
                "ID Observation NADI","Rr","ID Observation RR","Suhu","ID Observation SUHU","Spo2","ID Observation SPO2","Bb","ID Observation BB","Tbpb","ID Observation TB","Nip","ID Observation Petugas","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(skrining_nutrisi_lansia.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "skrining_nutrisi_lansia.alergi,skrining_nutrisi_lansia.id_observation_alergi,skrining_nutrisi_lansia.sg1,skrining_nutrisi_lansia.nilai1,skrining_nutrisi_lansia.id_observation_mna_asupan,"+
               "skrining_nutrisi_lansia.sg2,skrining_nutrisi_lansia.nilai2,skrining_nutrisi_lansia.id_observation_mna_penurunan_bb,skrining_nutrisi_lansia.sg3,skrining_nutrisi_lansia.nilai3,"+
               "skrining_nutrisi_lansia.id_observation_mna_mobilitas,skrining_nutrisi_lansia.sg4,skrining_nutrisi_lansia.nilai4,skrining_nutrisi_lansia.id_observation_mna_psikologis,"+
               "skrining_nutrisi_lansia.sg5,skrining_nutrisi_lansia.nilai5,skrining_nutrisi_lansia.id_observation_mna_neuropsikologis,skrining_nutrisi_lansia.sg6,skrining_nutrisi_lansia.nilai6,"+
               "skrining_nutrisi_lansia.id_observation_mna_imt,skrining_nutrisi_lansia.total_hasil,skrining_nutrisi_lansia.id_observation_total,skrining_nutrisi_lansia.skor_nutrisi,"+
               "skrining_nutrisi_lansia.id_observation_hasil,skrining_nutrisi_lansia.td,skrining_nutrisi_lansia.id_observation_td,skrining_nutrisi_lansia.hr,skrining_nutrisi_lansia.id_observation_nadi,"+
               "skrining_nutrisi_lansia.rr,skrining_nutrisi_lansia.id_observation_rr,skrining_nutrisi_lansia.suhu,skrining_nutrisi_lansia.id_observation_suhu,skrining_nutrisi_lansia.spo2,"+
               "skrining_nutrisi_lansia.id_observation_spo2,skrining_nutrisi_lansia.bb,skrining_nutrisi_lansia.id_observation_bb,skrining_nutrisi_lansia.tbpb,skrining_nutrisi_lansia.id_observation_tb,"+
               "ifnull((select petugas.nama from petugas where petugas.nip=skrining_nutrisi_lansia.nip),'') as nip,skrining_nutrisi_lansia.id_observation_petugas,skrining_nutrisi_lansia.id_composition "+
               "from reg_periksa inner join skrining_nutrisi_lansia on reg_periksa.no_rawat=skrining_nutrisi_lansia.no_rawat inner join pegawai on skrining_nutrisi_lansia.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where skrining_nutrisi_lansia.tanggal between ? and ? "+
               "and skrining_nutrisi_lansia.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("alergi"),rs.getString("id_observation_alergi"),rs.getString("sg1"),rs.getString("nilai1"),
                        rs.getString("id_observation_mna_asupan"),rs.getString("sg2"),rs.getString("nilai2"),rs.getString("id_observation_mna_penurunan_bb"),rs.getString("sg3"),rs.getString("nilai3"),
                        rs.getString("id_observation_mna_mobilitas"),rs.getString("sg4"),rs.getString("nilai4"),rs.getString("id_observation_mna_psikologis"),rs.getString("sg5"),
                        rs.getString("nilai5"),rs.getString("id_observation_mna_neuropsikologis"),rs.getString("sg6"),rs.getString("nilai6"),rs.getString("id_observation_mna_imt"),
                        rs.getString("total_hasil"),rs.getString("id_observation_total"),rs.getString("skor_nutrisi"),rs.getString("id_observation_hasil"),rs.getString("td"),
                        rs.getString("id_observation_td"),rs.getString("hr"),rs.getString("id_observation_nadi"),rs.getString("rr"),rs.getString("id_observation_rr"),rs.getString("suhu"),
                        rs.getString("id_observation_suhu"),rs.getString("spo2"),rs.getString("id_observation_spo2"),rs.getString("bb"),rs.getString("id_observation_bb"),rs.getString("tbpb"),
                        rs.getString("id_observation_tb"),rs.getString("nip"),rs.getString("id_observation_petugas"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Skrining Nutrisi Pasien Lansia : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,4).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());
                    StringBuilder masalahbuilder = new StringBuilder();

                    //Riwayat Alergi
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Riwayat Alergi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,9).toString().equals("")?"-":tabMode.getValueAt(i,9).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,10);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alergi : "+e);
                        }
                    }

                    //A. Asupan Makan Selama 3 Bulan Terakhir
                    if(tabMode.getValueAt(i,13).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - A. Asupan Makan Selama 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,11).toString()+" (Skor : "+tabMode.getValueAt(i,12).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_asupan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,13);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi A. Asupan Makan Selama 3 Bulan Terakhir : "+e);
                        }
                    }

                    //B. Penurunan Berat Badan Selama 3 Bulan Terakhir
                    if(tabMode.getValueAt(i,16).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - B. Penurunan Berat Badan Selama 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,14).toString()+" (Skor : "+tabMode.getValueAt(i,15).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_penurunan_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,16);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi B. Penurunan Berat Badan Selama 3 Bulan Terakhir : "+e);
                        }
                    }

                    //C. Mobilitas
                    if(tabMode.getValueAt(i,19).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - C. Mobilitas\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,17).toString()+" (Skor : "+tabMode.getValueAt(i,18).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_mobilitas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi C. Mobilitas : "+e);
                        }
                    }

                    //D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir
                    if(tabMode.getValueAt(i,22).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,20).toString()+" (Skor : "+tabMode.getValueAt(i,21).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_psikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,22);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir : "+e);
                        }
                    }

                    //E. Gangguan Neuropsikologis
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - E. Gangguan Neuropsikologis\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,23).toString()+" (Skor : "+tabMode.getValueAt(i,24).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_neuropsikologis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,25);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi E. Gangguan Neuropsikologis : "+e);
                        }
                    }

                    //F. Indeks Masa Tubuh / Lingkar Betis
                    if(tabMode.getValueAt(i,28).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - F. Indeks Masa Tubuh / Lingkar Betis\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,26).toString()+" (Skor : "+tabMode.getValueAt(i,27).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_mna_imt=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,28);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi F. Indeks Masa Tubuh / Lingkar Betis : "+e);
                        }
                    }

                    //Total Skor MNA
                    if(tabMode.getValueAt(i,30).toString().equals("")){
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
                                                    "\"code\": \"1388824001\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Total Skor MNA\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,29).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_total=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,30);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor MNA : "+e);
                        }
                    }

                    //Hasil Skrining
                    if(tabMode.getValueAt(i,32).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Hasil Skrining\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,31).toString().equals("")?"-":tabMode.getValueAt(i,31).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_hasil=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,32);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Skrining : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(tabMode.getValueAt(i,34).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,33).toString())){
                        arrSplit = tabMode.getValueAt(i,33).toString().split("/");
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
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_td=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,34);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(tabMode.getValueAt(i,36).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,35).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,35).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,36);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(tabMode.getValueAt(i,38).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,37).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,37).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_rr=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,38);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
                    if(tabMode.getValueAt(i,40).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,39).toString()).equals("")){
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,39).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,40);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(tabMode.getValueAt(i,42).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,41).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,41).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_spo2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,42);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(tabMode.getValueAt(i,44).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,43).toString()).equals("")){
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
                                                    "\"code\": \"29463-7\"," +
                                                    "\"display\": \"Body weight\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,43).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_bb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(tabMode.getValueAt(i,46).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,45).toString()).equals("")){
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
                                                    "\"code\": \"8302-2\"," +
                                                    "\"display\": \"Body height\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggi Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,45).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_tb=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,46);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Petugas
                    if(tabMode.getValueAt(i,48).toString().equals("")){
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
                                                    "\"code\": \"223366009\"," +
                                                    "\"display\": \"Healthcare professional\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,47).toString().equals("")?"-":tabMode.getValueAt(i,47).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_observation_petugas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,48);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Skrining Nutrisi Pasien Lansia
                    if(!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&tabMode.getValueAt(i,49).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,34).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,34).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,36).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,36).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,38).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,38).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,40).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,40).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,42).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,42).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,44).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,44).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,46).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,46).toString()).append("\"},");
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"title\": \"Skrining Nutrisi Pasien Lansia\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Alergi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Skrining Gizi MNA\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,13).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,16).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Hasil Skrining\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_nutrisi_lansia","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,49);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Skrining Nutrisi Pasien Lansia : "+e);
                        }
                    }
                    masalahbuilder=null;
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
                    StringBuilder masalahbuilder = new StringBuilder();

                    //Riwayat Alergi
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"48765-2\"," +
                                                    "\"display\": \"Allergies and adverse reactions Document\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Riwayat Alergi\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,9).toString().equals("")?"-":tabMode.getValueAt(i,9).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,10).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Alergi : "+e);
                        }
                    }

                    //A. Asupan Makan Selama 3 Bulan Terakhir
                    if(!tabMode.getValueAt(i,13).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,13).toString()+"\"," +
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - A. Asupan Makan Selama 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,11).toString()+" (Skor : "+tabMode.getValueAt(i,12).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,13).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi A. Asupan Makan Selama 3 Bulan Terakhir : "+e);
                        }
                    }

                    //B. Penurunan Berat Badan Selama 3 Bulan Terakhir
                    if(!tabMode.getValueAt(i,16).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,16).toString()+"\"," +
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - B. Penurunan Berat Badan Selama 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,14).toString()+" (Skor : "+tabMode.getValueAt(i,15).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,16).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi B. Penurunan Berat Badan Selama 3 Bulan Terakhir : "+e);
                        }
                    }

                    //C. Mobilitas
                    if(!tabMode.getValueAt(i,19).toString().equals("")){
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - C. Mobilitas\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,17).toString()+" (Skor : "+tabMode.getValueAt(i,18).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi C. Mobilitas : "+e);
                        }
                    }

                    //D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir
                    if(!tabMode.getValueAt(i,22).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,22).toString()+"\"," +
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,20).toString()+" (Skor : "+tabMode.getValueAt(i,21).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,22).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi D. Tekanan Psikologis Atau Penyakit Berat Dalam 3 Bulan Terakhir : "+e);
                        }
                    }

                    //E. Gangguan Neuropsikologis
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - E. Gangguan Neuropsikologis\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,23).toString()+" (Skor : "+tabMode.getValueAt(i,24).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,25).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi E. Gangguan Neuropsikologis : "+e);
                        }
                    }

                    //F. Indeks Masa Tubuh / Lingkar Betis
                    if(!tabMode.getValueAt(i,28).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,28).toString()+"\"," +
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - F. Indeks Masa Tubuh / Lingkar Betis\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,26).toString()+" (Skor : "+tabMode.getValueAt(i,27).toString()+")").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,28).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi F. Indeks Masa Tubuh / Lingkar Betis : "+e);
                        }
                    }

                    //Total Skor MNA
                    if(!tabMode.getValueAt(i,30).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,29).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,30).toString()+"\"," +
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
                                                    "\"code\": \"1388824001\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Total Skor MNA\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,29).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,30).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor MNA : "+e);
                        }
                    }

                    //Hasil Skrining
                    if(!tabMode.getValueAt(i,32).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,32).toString()+"\"," +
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
                                                    "\"code\": \"1388823007\"," +
                                                    "\"display\": \"Mini Nutritional Assessment Short Form\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Hasil Skrining\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,31).toString().equals("")?"-":tabMode.getValueAt(i,31).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,32).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Skrining : "+e);
                        }
                    }

                    //Tekanan Darah
                    if(!tabMode.getValueAt(i,34).toString().equals("")&&SatuSehatNilai.tensi(tabMode.getValueAt(i,33).toString())){
                        arrSplit = tabMode.getValueAt(i,33).toString().split("/");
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
                                        "\"id\": \""+tabMode.getValueAt(i,34).toString()+"\"," +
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
                            json=kirimUbah("Observation",tabMode.getValueAt(i,34).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tekanan Darah : "+e);
                        }
                    }

                    //Nadi
                    if(!tabMode.getValueAt(i,36).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,35).toString()).equals("")){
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,35).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Nadi : "+e);
                        }
                    }

                    //Respirasi
                    if(!tabMode.getValueAt(i,38).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,37).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,38).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,37).toString()) + "," +
                                            "\"unit\": \"/min\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"/min\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,38).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Respirasi : "+e);
                        }
                    }

                    //Suhu
                    if(!tabMode.getValueAt(i,40).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,39).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,40).toString()+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueQuantity\": {" +
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,39).toString()) + "," +
                                            "\"unit\": \"degree Celsius\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"Cel\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,40).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Suhu : "+e);
                        }
                    }

                    //Saturasi Oksigen
                    if(!tabMode.getValueAt(i,42).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,41).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,42).toString()+"\"," +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,41).toString()) + "," +
                                            "\"unit\": \"%\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"%\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,42).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Saturasi Oksigen : "+e);
                        }
                    }

                    //Berat Badan
                    if(!tabMode.getValueAt(i,44).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,43).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,44).toString()+"\"," +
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
                                                    "\"code\": \"29463-7\"," +
                                                    "\"display\": \"Body weight\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Berat Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,43).toString()) + "," +
                                            "\"unit\": \"kg\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"kg\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,44).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan : "+e);
                        }
                    }

                    //Tinggi Badan
                    if(!tabMode.getValueAt(i,46).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,45).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,46).toString()+"\"," +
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
                                                    "\"code\": \"8302-2\"," +
                                                    "\"display\": \"Body height\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Tinggi Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,45).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,46).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tinggi Badan : "+e);
                        }
                    }

                    //Petugas
                    if(!tabMode.getValueAt(i,48).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,48).toString()+"\"," +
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
                                                    "\"code\": \"223366009\"," +
                                                    "\"display\": \"Healthcare professional\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Nutrisi Pasien Lansia - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,47).toString().equals("")?"-":tabMode.getValueAt(i,47).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,48).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Skrining Nutrisi Pasien Lansia
                    if(!tabMode.getValueAt(i,10).toString().equals("")&&!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,16).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,30).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,49).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,34).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,34).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,36).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,36).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,38).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,38).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,40).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,40).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,42).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,42).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,44).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,44).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,46).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,46).toString()).append("\"},");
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
                                        "\"id\": \""+tabMode.getValueAt(i,49).toString()+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"title\": \"Skrining Nutrisi Pasien Lansia\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Alergi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,10).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Skrining Gizi MNA\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,13).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,16).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,25).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Hasil Skrining\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,30).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,49).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Skrining Nutrisi Pasien Lansia : "+e);
                        }
                    }
                    masalahbuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
