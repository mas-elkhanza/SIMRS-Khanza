package composition;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionRekonsiliasiObat extends Composition {
    public CompositionRekonsiliasiObat() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","No Rekonsiliasi","Rekonsiliasi Obat Saat","ID Observation Rekonsiliasi Obat Saat","Alergi Obat","Manifestasi Alergi","Dampak Alergi",
                "ID Observation Alergi Obat","Nip","ID Observation Petugas","ID Composition","Diterima Farmasi","ID Observation Diterima Farmasi","Dikonfirmasi Apoteker","Apoteker","ID Observation Dikonfirmasi Apoteker","Diserahkan Ke Pasien",
                "ID Observation Diserahkan Ke Pasien"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(rekonsiliasi_obat.tanggal_wawancara,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "rekonsiliasi_obat.no_rekonsiliasi,rekonsiliasi_obat.rekonsiliasi_obat_saat,rekonsiliasi_obat.id_observation_saat,rekonsiliasi_obat.alergi_obat,rekonsiliasi_obat.manifestasi_alergi,"+
               "rekonsiliasi_obat.dampak_alergi,rekonsiliasi_obat.id_observation_alergi,ifnull((select petugas.nama from petugas where petugas.nip=rekonsiliasi_obat.nip),'') as nip,rekonsiliasi_obat.id_observation_petugas,rekonsiliasi_obat.id_composition,"+
               "ifnull(date_format(rekonsiliasi_obat_konfirmasi.diterima_farmasi,'%Y-%m-%d %H:%i:%s'),'') as diterima_farmasi,ifnull(rekonsiliasi_obat_konfirmasi.id_observation_diterima,'') as id_observation_diterima,ifnull(date_format(rekonsiliasi_obat_konfirmasi.dikonfirmasi_apoteker,'%Y-%m-%d %H:%i:%s'),'') as dikonfirmasi_apoteker,"+
               "ifnull((select petugas.nama from petugas where petugas.nip=rekonsiliasi_obat_konfirmasi.nip),'') as nama_apoteker,ifnull(rekonsiliasi_obat_konfirmasi.id_observation_dikonfirmasi,'') as id_observation_dikonfirmasi,"+
               "ifnull(date_format(rekonsiliasi_obat_konfirmasi.diserahkan_pasien,'%Y-%m-%d %H:%i:%s'),'') as diserahkan_pasien,ifnull(rekonsiliasi_obat_konfirmasi.id_observation_diserahkan,'') as id_observation_diserahkan "+
               "from reg_periksa inner join rekonsiliasi_obat on reg_periksa.no_rawat=rekonsiliasi_obat.no_rawat inner join pegawai on rekonsiliasi_obat.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat left join rekonsiliasi_obat_konfirmasi on rekonsiliasi_obat.no_rekonsiliasi=rekonsiliasi_obat_konfirmasi.no_rekonsiliasi where rekonsiliasi_obat.tanggal_wawancara between ? and ? "+
               "and rekonsiliasi_obat.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("no_rekonsiliasi"),rs.getString("rekonsiliasi_obat_saat"),rs.getString("id_observation_saat"),
                        rs.getString("alergi_obat"),rs.getString("manifestasi_alergi"),rs.getString("dampak_alergi"),rs.getString("id_observation_alergi"),rs.getString("nip"),
                        rs.getString("id_observation_petugas"),rs.getString("id_composition"),rs.getString("diterima_farmasi"),rs.getString("id_observation_diterima"),rs.getString("dikonfirmasi_apoteker"),rs.getString("nama_apoteker"),
                        rs.getString("id_observation_dikonfirmasi"),rs.getString("diserahkan_pasien"),rs.getString("id_observation_diserahkan")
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
            System.out.println("Notifikasi Rekonsiliasi Obat : "+e);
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
                    StringBuilder obatbuilder = new StringBuilder();
                    StringBuilder konfbuilder = new StringBuilder();
                    boolean detaillengkap = true;
                    String idobat = "";

                    //Rekonsiliasi Obat Saat
                    if(tabMode.getValueAt(i,11).toString().equals("")){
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
                                            "\"text\": \"Rekonsiliasi Obat - Rekonsiliasi Obat Saat\"" +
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
                                        "\"valueString\": \""+("No.Rekonsiliasi : "+tabMode.getValueAt(i,9).toString()+"; Rekonsiliasi Obat Saat : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_saat=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,11);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rekonsiliasi Obat Saat : "+e);
                        }
                    }

                    //Alergi Obat
                    if(tabMode.getValueAt(i,15).toString().equals("")){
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
                                                    "\"code\": \"609328004\"," +
                                                    "\"display\": \"Allergic disposition\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Rekonsiliasi Obat - Alergi Obat\"" +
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
                                        "\"valueString\": \""+("Alergi Obat : "+tabMode.getValueAt(i,12).toString()+"; Manifestasi Alergi : "+tabMode.getValueAt(i,13).toString()+"; Dampak Alergi : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,15);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi Obat : "+e);
                        }
                    }

                    //Petugas
                    if(tabMode.getValueAt(i,17).toString().equals("")){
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
                                            "\"text\": \"Rekonsiliasi Obat - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,16).toString().equals("")?"-":tabMode.getValueAt(i,16).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_petugas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Obat Rekonsiliasi
                    PreparedStatement psobat=null;
                    ResultSet rsobat=null;
                    try{
                        psobat=koneksi.prepareStatement(
                            "select rekonsiliasi_obat_detail_obat.nama_obat,rekonsiliasi_obat_detail_obat.dosis_obat,rekonsiliasi_obat_detail_obat.frekuensi,rekonsiliasi_obat_detail_obat.cara_pemberian,"+
                            "rekonsiliasi_obat_detail_obat.waktu_pemberian_terakhir,rekonsiliasi_obat_detail_obat.tindak_lanjut,rekonsiliasi_obat_detail_obat.perubahan_aturan_pakai,"+
                            "rekonsiliasi_obat_detail_obat.id_observation_obat from rekonsiliasi_obat_detail_obat where rekonsiliasi_obat_detail_obat.no_rekonsiliasi=?"
                        );
                        psobat.setString(1,tabMode.getValueAt(i,9).toString());
                        rsobat=psobat.executeQuery();
                        while(rsobat.next()){
                            idobat = rsobat.getString("id_observation_obat");
                            if(idobat.equals("")){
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
                                                    "\"text\": \"Rekonsiliasi Obat - Obat\"" +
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
                                                "\"valueString\": \""+("Nama Obat : "+rsobat.getString("nama_obat")+"; Dosis : "+rsobat.getString("dosis_obat")+"; Frekuensi : "+rsobat.getString("frekuensi")+"; Cara Pemberian : "+rsobat.getString("cara_pemberian")+"; Pemberian Terakhir : "+rsobat.getString("waktu_pemberian_terakhir")+"; Tindak Lanjut : "+rsobat.getString("tindak_lanjut")+"; Perubahan Aturan Pakai : "+rsobat.getString("perubahan_aturan_pakai")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                           "}";
                                    json=kirimBaru("Observation");
                                    root = mapper.readTree(json);
                                    response = root.path("id");
                                    if(!response.asText().equals("")){
                                        if(simpanID("rekonsiliasi_obat_detail_obat","no_rekonsiliasi=? and nama_obat=? and dosis_obat=? and frekuensi=? and cara_pemberian=? and waktu_pemberian_terakhir=?","id_observation_obat=?",7,new String[]{
                                                response.asText(),tabMode.getValueAt(i,9).toString(),rsobat.getString("nama_obat"),rsobat.getString("dosis_obat"),rsobat.getString("frekuensi"),rsobat.getString("cara_pemberian"),rsobat.getString("waktu_pemberian_terakhir")
                                            })==true){
                                                idobat=response.asText();
                                        }
                                    }
                                }catch(Exception e){
                                    System.out.println("Notifikasi Obat Rekonsiliasi : "+e);
                                }
                            }
                            if(idobat.equals("")){
                                detaillengkap=false;
                            }else{
                                obatbuilder.append("{\"reference\": \"Observation/").append(idobat).append("\"},");
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Obat Rekonsiliasi : "+e);
                        detaillengkap=false;
                    }finally{
                        if(rsobat!=null){
                            rsobat.close();
                        }
                        if(psobat!=null){
                            psobat.close();
                        }
                    }

                    //Konfirmasi Farmasi - Diterima Farmasi
                    if(!tabMode.getValueAt(i,19).toString().equals("")&&tabMode.getValueAt(i,20).toString().equals("")){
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
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Diterima Farmasi\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diterima Farmasi : "+tabMode.getValueAt(i,19).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_diterima=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                        tabMode.setValueAt(response.asText(), i,20);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Diterima Farmasi : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,19).toString().equals("")){
                        if(tabMode.getValueAt(i,20).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                        }
                    }

                    //Konfirmasi Farmasi - Dikonfirmasi Apoteker
                    if(!tabMode.getValueAt(i,21).toString().equals("")&&tabMode.getValueAt(i,23).toString().equals("")){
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
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Dikonfirmasi Apoteker\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,21).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,21).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Dikonfirmasi Apoteker : "+tabMode.getValueAt(i,21).toString()+"; Apoteker : "+tabMode.getValueAt(i,22).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_dikonfirmasi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                        tabMode.setValueAt(response.asText(), i,23);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Dikonfirmasi Apoteker : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,21).toString().equals("")){
                        if(tabMode.getValueAt(i,23).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,23).toString()).append("\"},");
                        }
                    }

                    //Konfirmasi Farmasi - Diserahkan Ke Pasien
                    if(!tabMode.getValueAt(i,24).toString().equals("")&&tabMode.getValueAt(i,25).toString().equals("")){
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
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Diserahkan Ke Pasien\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,24).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,24).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diserahkan Ke Pasien : "+tabMode.getValueAt(i,24).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_diserahkan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                        tabMode.setValueAt(response.asText(), i,25);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Diserahkan Ke Pasien : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,24).toString().equals("")){
                        if(tabMode.getValueAt(i,25).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,25).toString()).append("\"},");
                        }
                    }

                    //Composition Rekonsiliasi Obat
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&tabMode.getValueAt(i,18).toString().equals("")&&detaillengkap){
                        try{
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosa\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder4 = new StringBuilder();
                            if(obatbuilder.length()>0){
                                obatbuilder.setLength(obatbuilder.length()-1);
                                iyembuilder4.append("{\"title\": \"Obat Rekonsiliasi\",\"entry\": [").append(obatbuilder.toString()).append("]}");
                            }
                            if(konfbuilder.length()>0){
                                konfbuilder.setLength(konfbuilder.length()-1);
                                if(iyembuilder4.length()>0){
                                    iyembuilder4.append(",");
                                }
                                iyembuilder4.append("{\"title\": \"Konfirmasi Farmasi\",\"entry\": [").append(konfbuilder.toString()).append("]}");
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
                                                    "\"code\": \"115619-9\"," +
                                                    "\"display\": \"Clinical Pharmacy Medication Management Note\"" +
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
                                        "\"title\": \"Rekonsiliasi Obat\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Rekonsiliasi Obat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder4.length()>0?","+iyembuilder4.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,18);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder3=null;
                            iyembuilder4=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Rekonsiliasi Obat : "+e);
                        }
                    }
                    masalahbuilder=null;
                    obatbuilder=null;
                    konfbuilder=null;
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
                    StringBuilder obatbuilder = new StringBuilder();
                    StringBuilder konfbuilder = new StringBuilder();
                    boolean detaillengkap = true;
                    String idobat = "";

                    //Rekonsiliasi Obat Saat
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&detaillengkap){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,11).toString()+"\"," +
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
                                            "\"text\": \"Rekonsiliasi Obat - Rekonsiliasi Obat Saat\"" +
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
                                        "\"valueString\": \""+("No.Rekonsiliasi : "+tabMode.getValueAt(i,9).toString()+"; Rekonsiliasi Obat Saat : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,11).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rekonsiliasi Obat Saat : "+e);
                        }
                    }

                    //Alergi Obat
                    if(!tabMode.getValueAt(i,15).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,15).toString()+"\"," +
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
                                                    "\"code\": \"609328004\"," +
                                                    "\"display\": \"Allergic disposition\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Rekonsiliasi Obat - Alergi Obat\"" +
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
                                        "\"valueString\": \""+("Alergi Obat : "+tabMode.getValueAt(i,12).toString()+"; Manifestasi Alergi : "+tabMode.getValueAt(i,13).toString()+"; Dampak Alergi : "+tabMode.getValueAt(i,14).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,15).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi Obat : "+e);
                        }
                    }

                    //Petugas
                    if(!tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,17).toString()+"\"," +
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
                                            "\"text\": \"Rekonsiliasi Obat - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,16).toString().equals("")?"-":tabMode.getValueAt(i,16).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Obat Rekonsiliasi
                    PreparedStatement psobat=null;
                    ResultSet rsobat=null;
                    try{
                        psobat=koneksi.prepareStatement(
                            "select rekonsiliasi_obat_detail_obat.nama_obat,rekonsiliasi_obat_detail_obat.dosis_obat,rekonsiliasi_obat_detail_obat.frekuensi,rekonsiliasi_obat_detail_obat.cara_pemberian,"+
                            "rekonsiliasi_obat_detail_obat.waktu_pemberian_terakhir,rekonsiliasi_obat_detail_obat.tindak_lanjut,rekonsiliasi_obat_detail_obat.perubahan_aturan_pakai,"+
                            "rekonsiliasi_obat_detail_obat.id_observation_obat from rekonsiliasi_obat_detail_obat where rekonsiliasi_obat_detail_obat.no_rekonsiliasi=?"
                        );
                        psobat.setString(1,tabMode.getValueAt(i,9).toString());
                        rsobat=psobat.executeQuery();
                        while(rsobat.next()){
                            idobat = rsobat.getString("id_observation_obat");
                            if(!idobat.equals("")){
                                try{
                                    headers = new HttpHeaders();
                                    headers.setContentType(MediaType.APPLICATION_JSON);
                                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                    json = "{" +
                                                "\"resourceType\": \"Observation\"," +
                                                "\"id\": \""+idobat+"\"," +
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
                                                    "\"text\": \"Rekonsiliasi Obat - Obat\"" +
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
                                                "\"valueString\": \""+("Nama Obat : "+rsobat.getString("nama_obat")+"; Dosis : "+rsobat.getString("dosis_obat")+"; Frekuensi : "+rsobat.getString("frekuensi")+"; Cara Pemberian : "+rsobat.getString("cara_pemberian")+"; Pemberian Terakhir : "+rsobat.getString("waktu_pemberian_terakhir")+"; Tindak Lanjut : "+rsobat.getString("tindak_lanjut")+"; Perubahan Aturan Pakai : "+rsobat.getString("perubahan_aturan_pakai")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                           "}";
                                    json=kirimUbah("Observation",idobat);
                                }catch(Exception e){
                                    System.out.println("Notifikasi Obat Rekonsiliasi : "+e);
                                }
                            }
                            if(idobat.equals("")){
                                detaillengkap=false;
                            }else{
                                obatbuilder.append("{\"reference\": \"Observation/").append(idobat).append("\"},");
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Obat Rekonsiliasi : "+e);
                        detaillengkap=false;
                    }finally{
                        if(rsobat!=null){
                            rsobat.close();
                        }
                        if(psobat!=null){
                            psobat.close();
                        }
                    }

                    //Konfirmasi Farmasi - Diterima Farmasi
                    if(!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,20).toString()+"\"," +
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
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Diterima Farmasi\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diterima Farmasi : "+tabMode.getValueAt(i,19).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,20).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Diterima Farmasi : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,19).toString().equals("")){
                        if(tabMode.getValueAt(i,20).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,20).toString()).append("\"},");
                        }
                    }

                    //Konfirmasi Farmasi - Dikonfirmasi Apoteker
                    if(!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,23).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,23).toString()+"\"," +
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
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Dikonfirmasi Apoteker\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,21).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,21).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Dikonfirmasi Apoteker : "+tabMode.getValueAt(i,21).toString()+"; Apoteker : "+tabMode.getValueAt(i,22).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,23).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Dikonfirmasi Apoteker : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,21).toString().equals("")){
                        if(tabMode.getValueAt(i,23).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,23).toString()).append("\"},");
                        }
                    }

                    //Konfirmasi Farmasi - Diserahkan Ke Pasien
                    if(!tabMode.getValueAt(i,24).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")){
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"34109-9\"," +
                                                    "\"display\": \"Note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Rekonsiliasi Obat - Konfirmasi Diserahkan Ke Pasien\"" +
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
                                        "\"effectiveDateTime\": \""+tabMode.getValueAt(i,24).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"issued\": \""+tabMode.getValueAt(i,24).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"valueString\": \""+("Diserahkan Ke Pasien : "+tabMode.getValueAt(i,24).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,25).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Konfirmasi Diserahkan Ke Pasien : "+e);
                        }
                    }
                    if(!tabMode.getValueAt(i,24).toString().equals("")){
                        if(tabMode.getValueAt(i,25).toString().equals("")){
                            detaillengkap=false;
                        }else{
                            konfbuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,25).toString()).append("\"},");
                        }
                    }

                    //Composition Rekonsiliasi Obat
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,15).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,18).toString().equals("")){
                        try{
                            StringBuilder iyembuilder3 = new StringBuilder();
                            if(masalahbuilder.length()>0){
                                masalahbuilder.setLength(masalahbuilder.length()-1);
                                iyembuilder3.append("{\"title\": \"Diagnosa\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                            }
                            StringBuilder iyembuilder4 = new StringBuilder();
                            if(obatbuilder.length()>0){
                                obatbuilder.setLength(obatbuilder.length()-1);
                                iyembuilder4.append("{\"title\": \"Obat Rekonsiliasi\",\"entry\": [").append(obatbuilder.toString()).append("]}");
                            }
                            if(konfbuilder.length()>0){
                                konfbuilder.setLength(konfbuilder.length()-1);
                                if(iyembuilder4.length()>0){
                                    iyembuilder4.append(",");
                                }
                                iyembuilder4.append("{\"title\": \"Konfirmasi Farmasi\",\"entry\": [").append(konfbuilder.toString()).append("]}");
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Composition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,18).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"115619-9\"," +
                                                    "\"display\": \"Clinical Pharmacy Medication Management Note\"" +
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
                                        "\"title\": \"Rekonsiliasi Obat\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Rekonsiliasi Obat\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,15).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder4.length()>0?","+iyembuilder4.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,18).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder3=null;
                            iyembuilder4=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Rekonsiliasi Obat : "+e);
                        }
                    }
                    masalahbuilder=null;
                    obatbuilder=null;
                    konfbuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
