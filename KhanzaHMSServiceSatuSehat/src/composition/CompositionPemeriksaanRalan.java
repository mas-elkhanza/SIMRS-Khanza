package composition;

import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPemeriksaanRalan extends Composition {
    public CompositionPemeriksaanRalan() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Suhu (C)","ID Observation Suhu","Tensi","ID Observation Tensi","Nadi","ID Observation Nadi","Respirasi","ID Observation Respirasi","Tinggi Badan",
                "ID Observation Tinggi Badan","Berat Badan","ID Observation Berat Badan","SpO2","ID Observation SpO2","GCS","ID Observation GCS","Kesadaran","ID Observation Kesadaran","Keluhan (Subjek)","Pemeriksaan (Objek)","Penilaian (Assesment)","ID Clinical Impression",
                "Alergi","ID Allergy Intolerance","Lingkar Perut","ID Observation Lingkar Perut","Tindak Lanjut (Plan)","ID Careplan Tindak Lanjut","Instruksi","ID CarePlan Instruksi","Evaluasi","ID Observation Evaluasi","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,concat(pemeriksaan_ralan.tgl_perawatan,' ',pemeriksaan_ralan.jam_rawat) as tanggal,"+
               "pemeriksaan_ralan.suhu_tubuh,ifnull(satu_sehat_observationttvsuhu.id_observation,'') as id_observation_suhu,pemeriksaan_ralan.tensi,"+
               "ifnull(satu_sehat_observationttvtensi.id_observation,'') as id_observation_td,pemeriksaan_ralan.nadi,ifnull(satu_sehat_observationttvnadi.id_observation,'') as id_observation_nadi,"+
               "pemeriksaan_ralan.respirasi,ifnull(satu_sehat_observationttvrespirasi.id_observation,'') as id_observation_rr,pemeriksaan_ralan.tinggi,"+
               "ifnull(satu_sehat_observationttvtb.id_observation,'') as id_observation_tb,pemeriksaan_ralan.berat,ifnull(satu_sehat_observationttvbb.id_observation,'') as id_observation_bb,pemeriksaan_ralan.spo2,"+
               "ifnull(satu_sehat_observationttvspo2.id_observation,'') as id_observation_spo2,pemeriksaan_ralan.gcs,ifnull(satu_sehat_observationttvgcs.id_observation,'') as id_observation_gcs,"+
               "pemeriksaan_ralan.kesadaran,ifnull(satu_sehat_observationttvkesadaran.id_observation,'') as id_observation_kesadaran,pemeriksaan_ralan.keluhan,pemeriksaan_ralan.pemeriksaan,"+
               "pemeriksaan_ralan.penilaian,ifnull(satu_sehat_clinicalimpression.id_clinicalimpression,'') as id_clinicalimpression,pemeriksaan_ralan.alergi,"+
               "ifnull(satu_sehat_allergy_intolerance.id_allergy_intolerance,'') as id_allergy_intolerance,pemeriksaan_ralan.lingkar_perut,"+
               "ifnull(satu_sehat_observationttvlp.id_observation,'') as id_observation_lingkar_perut,pemeriksaan_ralan.rtl,ifnull(satu_sehat_careplan.id_careplan,'') as id_careplan_rtl,pemeriksaan_ralan.instruksi,"+
               "pemeriksaan_ralan.id_careplan_instruksi,pemeriksaan_ralan.evaluasi,pemeriksaan_ralan.id_observation_evaluasi,pemeriksaan_ralan.id_composition "+
               "from reg_periksa inner join pemeriksaan_ralan on reg_periksa.no_rawat=pemeriksaan_ralan.no_rawat inner join pegawai on pemeriksaan_ralan.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat "+
               "left join satu_sehat_observationttvsuhu on satu_sehat_observationttvsuhu.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvsuhu.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvsuhu.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvsuhu.status='Ralan' "+
               "left join satu_sehat_observationttvtensi on satu_sehat_observationttvtensi.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvtensi.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvtensi.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvtensi.status='Ralan' "+
               "left join satu_sehat_observationttvnadi on satu_sehat_observationttvnadi.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvnadi.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvnadi.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvnadi.status='Ralan' "+
               "left join satu_sehat_observationttvrespirasi on satu_sehat_observationttvrespirasi.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvrespirasi.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvrespirasi.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvrespirasi.status='Ralan' "+
               "left join satu_sehat_observationttvtb on satu_sehat_observationttvtb.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvtb.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvtb.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvtb.status='Ralan' "+
               "left join satu_sehat_observationttvbb on satu_sehat_observationttvbb.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvbb.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvbb.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvbb.status='Ralan' "+
               "left join satu_sehat_observationttvspo2 on satu_sehat_observationttvspo2.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvspo2.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvspo2.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvspo2.status='Ralan' "+
               "left join satu_sehat_observationttvgcs on satu_sehat_observationttvgcs.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvgcs.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvgcs.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvgcs.status='Ralan' "+
               "left join satu_sehat_observationttvkesadaran on satu_sehat_observationttvkesadaran.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvkesadaran.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvkesadaran.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvkesadaran.status='Ralan' "+
               "left join satu_sehat_clinicalimpression on satu_sehat_clinicalimpression.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_clinicalimpression.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_clinicalimpression.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_clinicalimpression.status='Ralan' "+
               "left join satu_sehat_allergy_intolerance on satu_sehat_allergy_intolerance.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_allergy_intolerance.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_allergy_intolerance.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_allergy_intolerance.status='Ralan' "+
               "left join satu_sehat_observationttvlp on satu_sehat_observationttvlp.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_observationttvlp.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_observationttvlp.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_observationttvlp.status='Ralan' "+
               "left join satu_sehat_careplan on satu_sehat_careplan.no_rawat=pemeriksaan_ralan.no_rawat and satu_sehat_careplan.tgl_perawatan=pemeriksaan_ralan.tgl_perawatan "+
               "and satu_sehat_careplan.jam_rawat=pemeriksaan_ralan.jam_rawat and satu_sehat_careplan.status='Ralan' "+
               "where pemeriksaan_ralan.tgl_perawatan between ? and ? "+
               "and pemeriksaan_ralan.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1);
                ps.setString(2,tanggal2);
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("suhu_tubuh"),rs.getString("id_observation_suhu"),rs.getString("tensi"),rs.getString("id_observation_td"),
                        rs.getString("nadi"),rs.getString("id_observation_nadi"),rs.getString("respirasi"),rs.getString("id_observation_rr"),rs.getString("tinggi"),rs.getString("id_observation_tb"),
                        rs.getString("berat"),rs.getString("id_observation_bb"),rs.getString("spo2"),rs.getString("id_observation_spo2"),rs.getString("gcs"),rs.getString("id_observation_gcs"),
                        rs.getString("kesadaran"),rs.getString("id_observation_kesadaran"),rs.getString("keluhan"),rs.getString("pemeriksaan"),rs.getString("penilaian"),
                        rs.getString("id_clinicalimpression"),rs.getString("alergi"),rs.getString("id_allergy_intolerance"),rs.getString("lingkar_perut"),rs.getString("id_observation_lingkar_perut"),
                        rs.getString("rtl"),rs.getString("id_careplan_rtl"),rs.getString("instruksi"),rs.getString("id_careplan_instruksi"),rs.getString("evaluasi"),
                        rs.getString("id_observation_evaluasi"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pemeriksaan Rawat Jalan : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,4).toString().equals(""))&&(!tabMode.getValueAt(i,7).toString().equals(""))){
                try {
                    iddokter = cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,7).toString());
                    idpasien = cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,4).toString());

                    //Instruksi
                    if(tabMode.getValueAt(i,38).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Instruksi Medik dan Keperawatan\"," +
                                        "\"description\": \""+(tabMode.getValueAt(i,37).toString().equals("")?"-":tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"period\": {" +
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("CarePlan");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("pemeriksaan_ralan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_careplan_instruksi=?",4,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString().substring(0,10),tabMode.getValueAt(i,8).toString().substring(11,19)
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,38);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Instruksi : "+e);
                        }
                    }

                    //Evaluasi
                    if(tabMode.getValueAt(i,40).toString().equals("")){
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,39).toString().equals("")?"-":tabMode.getValueAt(i,39).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("pemeriksaan_ralan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_observation_evaluasi=?",4,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString().substring(0,10),tabMode.getValueAt(i,8).toString().substring(11,19)
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,40);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Evaluasi : "+e);
                        }
                    }

                    //Composition Pemeriksaan Rawat Jalan
                    if((tabMode.getValueAt(i,9).toString().equals("")||!tabMode.getValueAt(i,10).toString().equals(""))&&(tabMode.getValueAt(i,11).toString().equals("")||!tabMode.getValueAt(i,12).toString().equals(""))&&(tabMode.getValueAt(i,13).toString().equals("")||!tabMode.getValueAt(i,14).toString().equals(""))&&(tabMode.getValueAt(i,15).toString().equals("")||!tabMode.getValueAt(i,16).toString().equals(""))&&(tabMode.getValueAt(i,17).toString().equals("")||!tabMode.getValueAt(i,18).toString().equals(""))&&(tabMode.getValueAt(i,19).toString().equals("")||!tabMode.getValueAt(i,20).toString().equals(""))&&(tabMode.getValueAt(i,21).toString().equals("")||!tabMode.getValueAt(i,22).toString().equals(""))&&(tabMode.getValueAt(i,23).toString().equals("")||!tabMode.getValueAt(i,24).toString().equals(""))&&(tabMode.getValueAt(i,25).toString().equals("")||!tabMode.getValueAt(i,26).toString().equals(""))&&(tabMode.getValueAt(i,29).toString().equals("")||!tabMode.getValueAt(i,30).toString().equals(""))&&(tabMode.getValueAt(i,31).toString().equals("")||!tabMode.getValueAt(i,32).toString().equals(""))&&(tabMode.getValueAt(i,33).toString().equals("")||!tabMode.getValueAt(i,34).toString().equals(""))&&(tabMode.getValueAt(i,35).toString().equals("")||!tabMode.getValueAt(i,36).toString().equals(""))&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,40).toString().equals("")&&tabMode.getValueAt(i,41).toString().equals("")){
                        try{
                            StringBuilder entrybuilder = new StringBuilder();
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,10).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,10).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,12).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,12).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,14).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,14).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,16).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,16).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,18).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,18).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,20).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,22).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,22).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,34).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,34).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,24).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,24).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,26).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,26).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Pemeriksaan\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,32).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"AllergyIntolerance/").append(tabMode.getValueAt(i,32).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Alergi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,30).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"ClinicalImpression/").append(tabMode.getValueAt(i,30).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Penilaian Klinis\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,36).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,36).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,38).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,38).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,40).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,40).toString()).append("\"},");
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
                                                    "\"code\": \"34108-1\"," +
                                                    "\"display\": \"Outpatient Note\"" +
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
                                        "\"title\": \"SOAPIE Pemeriksaan Rawat Jalan\"," +
                                        "\"section\": [" +
                                            iyembuilder.toString() +
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("pemeriksaan_ralan","no_rawat=? and tgl_perawatan=? and jam_rawat=?","id_composition=?",4,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString().substring(0,10),tabMode.getValueAt(i,8).toString().substring(11,19)
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,41);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            entrybuilder=null;
                            iyembuilder=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pemeriksaan Rawat Jalan : "+e);
                        }
                    }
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

                    //Instruksi
                    if(!tabMode.getValueAt(i,38).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,38).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Instruksi Medik dan Keperawatan\"," +
                                        "\"description\": \""+(tabMode.getValueAt(i,37).toString().equals("")?"-":tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"period\": {" +
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,38).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Instruksi : "+e);
                        }
                    }

                    //Evaluasi
                    if(!tabMode.getValueAt(i,40).toString().equals("")){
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+((tabMode.getValueAt(i,39).toString().equals("")?"-":tabMode.getValueAt(i,39).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,40).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Evaluasi : "+e);
                        }
                    }

                    //Composition Pemeriksaan Rawat Jalan
                    if((tabMode.getValueAt(i,9).toString().equals("")||!tabMode.getValueAt(i,10).toString().equals(""))&&(tabMode.getValueAt(i,11).toString().equals("")||!tabMode.getValueAt(i,12).toString().equals(""))&&(tabMode.getValueAt(i,13).toString().equals("")||!tabMode.getValueAt(i,14).toString().equals(""))&&(tabMode.getValueAt(i,15).toString().equals("")||!tabMode.getValueAt(i,16).toString().equals(""))&&(tabMode.getValueAt(i,17).toString().equals("")||!tabMode.getValueAt(i,18).toString().equals(""))&&(tabMode.getValueAt(i,19).toString().equals("")||!tabMode.getValueAt(i,20).toString().equals(""))&&(tabMode.getValueAt(i,21).toString().equals("")||!tabMode.getValueAt(i,22).toString().equals(""))&&(tabMode.getValueAt(i,23).toString().equals("")||!tabMode.getValueAt(i,24).toString().equals(""))&&(tabMode.getValueAt(i,25).toString().equals("")||!tabMode.getValueAt(i,26).toString().equals(""))&&(tabMode.getValueAt(i,29).toString().equals("")||!tabMode.getValueAt(i,30).toString().equals(""))&&(tabMode.getValueAt(i,31).toString().equals("")||!tabMode.getValueAt(i,32).toString().equals(""))&&(tabMode.getValueAt(i,33).toString().equals("")||!tabMode.getValueAt(i,34).toString().equals(""))&&(tabMode.getValueAt(i,35).toString().equals("")||!tabMode.getValueAt(i,36).toString().equals(""))&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,40).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")){
                        try{
                            StringBuilder entrybuilder = new StringBuilder();
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,10).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,10).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,12).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,12).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,14).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,14).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,16).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,16).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,18).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,18).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,20).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,22).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,22).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,34).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,34).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,24).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,24).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,26).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,26).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Pemeriksaan\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,32).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"AllergyIntolerance/").append(tabMode.getValueAt(i,32).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Alergi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,30).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"ClinicalImpression/").append(tabMode.getValueAt(i,30).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Penilaian Klinis\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,36).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,36).toString()).append("\"},");
                            }
                            if(entrybuilder.length()>0){
                                entrybuilder.setLength(entrybuilder.length()-1);
                                iyembuilder.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(entrybuilder.toString()).append("]},");
                                entrybuilder.setLength(0);
                            }
                            if(!tabMode.getValueAt(i,38).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,38).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,40).toString().equals("")){
                                entrybuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,40).toString()).append("\"},");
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
                                        "\"id\": \""+tabMode.getValueAt(i,41).toString()+"\"," +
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
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"author\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        "\"date\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"title\": \"SOAPIE Pemeriksaan Rawat Jalan\"," +
                                        "\"section\": [" +
                                            iyembuilder.toString() +
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,41).toString());
                            tabMode.setValueAt(false,i,0);
                            entrybuilder=null;
                            iyembuilder=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pemeriksaan Rawat Jalan : "+e);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
