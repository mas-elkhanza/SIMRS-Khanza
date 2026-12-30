package composition;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionRekonsiliasiObat extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("no_rekonsiliasi"),rsdata.getString("rekonsiliasi_obat_saat"),rsdata.getString("id_observation_saat"),
                        rsdata.getString("alergi_obat"),rsdata.getString("manifestasi_alergi"),rsdata.getString("dampak_alergi"),rsdata.getString("id_observation_alergi"),rsdata.getString("nip"),
                        rsdata.getString("id_observation_petugas"),rsdata.getString("id_composition"),rsdata.getString("diterima_farmasi"),rsdata.getString("id_observation_diterima"),rsdata.getString("dikonfirmasi_apoteker"),rsdata.getString("nama_apoteker"),
                        rsdata.getString("id_observation_dikonfirmasi"),rsdata.getString("diserahkan_pasien"),rsdata.getString("id_observation_diserahkan")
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
            System.out.println("Notifikasi Rekonsiliasi Obat : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder obatbuilder = new StringBuilder();
                StringBuilder konfbuilder = new StringBuilder();
                boolean detaillengkap = true;
                String idobat = "";

                //Rekonsiliasi Obat Saat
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("No.Rekonsiliasi : "+baris[9].toString()+"; Rekonsiliasi Obat Saat : "+baris[10].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_saat=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                baris[11]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rekonsiliasi Obat Saat : "+e);
                    }
                }

                //Alergi Obat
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alergi Obat : "+baris[12].toString()+"; Manifestasi Alergi : "+baris[13].toString()+"; Dampak Alergi : "+baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                baris[15]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi Obat : "+e);
                    }
                }

                //Petugas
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
                            if(simpanID("rekonsiliasi_obat","no_rekonsiliasi=?","id_observation_petugas=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                baris[17]=response.asText();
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
                    psobat.setString(1,baris[9].toString());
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"valueString\": \""+("Nama Obat : "+rsobat.getString("nama_obat")+"; Dosis : "+rsobat.getString("dosis_obat")+"; Frekuensi : "+rsobat.getString("frekuensi")+"; Cara Pemberian : "+rsobat.getString("cara_pemberian")+"; Pemberian Terakhir : "+rsobat.getString("waktu_pemberian_terakhir")+"; Tindak Lanjut : "+rsobat.getString("tindak_lanjut")+"; Perubahan Aturan Pakai : "+rsobat.getString("perubahan_aturan_pakai")).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                       "}";
                                json=kirimBaru("Observation");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    if(simpanID("rekonsiliasi_obat_detail_obat","no_rekonsiliasi=? and nama_obat=? and dosis_obat=? and frekuensi=? and cara_pemberian=? and waktu_pemberian_terakhir=?","id_observation_obat=?",7,new String[]{
                                            response.asText(),baris[9].toString(),rsobat.getString("nama_obat"),rsobat.getString("dosis_obat"),rsobat.getString("frekuensi"),rsobat.getString("cara_pemberian"),rsobat.getString("waktu_pemberian_terakhir")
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
                if(!baris[19].toString().equals("")&&baris[20].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diterima Farmasi : "+baris[19].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_diterima=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                    baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Diterima Farmasi : "+e);
                    }
                }
                if(!baris[19].toString().equals("")){
                    if(baris[20].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                    }
                }

                //Konfirmasi Farmasi - Dikonfirmasi Apoteker
                if(!baris[21].toString().equals("")&&baris[23].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[21].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[21].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Dikonfirmasi Apoteker : "+baris[21].toString()+"; Apoteker : "+baris[22].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_dikonfirmasi=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                    baris[23]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Dikonfirmasi Apoteker : "+e);
                    }
                }
                if(!baris[21].toString().equals("")){
                    if(baris[23].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[23].toString()).append("\"},");
                    }
                }

                //Konfirmasi Farmasi - Diserahkan Ke Pasien
                if(!baris[24].toString().equals("")&&baris[25].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[24].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[24].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diserahkan Ke Pasien : "+baris[24].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("rekonsiliasi_obat_konfirmasi","no_rekonsiliasi=?","id_observation_diserahkan=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                    baris[25]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Diserahkan Ke Pasien : "+e);
                    }
                }
                if(!baris[24].toString().equals("")){
                    if(baris[25].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[25].toString()).append("\"},");
                    }
                }

                //Composition Rekonsiliasi Obat
                if(!baris[11].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&baris[18].toString().equals("")&&detaillengkap){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Rekonsiliasi Obat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Rekonsiliasi Obat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Petugas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}" +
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
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[18]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder obatbuilder = new StringBuilder();
                StringBuilder konfbuilder = new StringBuilder();
                boolean detaillengkap = true;
                String idobat = "";

                //Rekonsiliasi Obat Saat
                if(!baris[11].toString().equals("")&&detaillengkap){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("No.Rekonsiliasi : "+baris[9].toString()+"; Rekonsiliasi Obat Saat : "+baris[10].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[11].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rekonsiliasi Obat Saat : "+e);
                    }
                }

                //Alergi Obat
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Alergi Obat : "+baris[12].toString()+"; Manifestasi Alergi : "+baris[13].toString()+"; Dampak Alergi : "+baris[14].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[15].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi Obat : "+e);
                    }
                }

                //Petugas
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[16].toString().equals("")?"-":baris[16].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[17].toString());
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
                    psobat.setString(1,baris[9].toString());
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
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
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
                if(!baris[19].toString().equals("")&&!baris[20].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diterima Farmasi : "+baris[19].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Diterima Farmasi : "+e);
                    }
                }
                if(!baris[19].toString().equals("")){
                    if(baris[20].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                    }
                }

                //Konfirmasi Farmasi - Dikonfirmasi Apoteker
                if(!baris[21].toString().equals("")&&!baris[23].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[21].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[21].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Dikonfirmasi Apoteker : "+baris[21].toString()+"; Apoteker : "+baris[22].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[23].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Dikonfirmasi Apoteker : "+e);
                    }
                }
                if(!baris[21].toString().equals("")){
                    if(baris[23].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[23].toString()).append("\"},");
                    }
                }

                //Konfirmasi Farmasi - Diserahkan Ke Pasien
                if(!baris[24].toString().equals("")&&!baris[25].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[24].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[24].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Diserahkan Ke Pasien : "+baris[24].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[25].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Konfirmasi Diserahkan Ke Pasien : "+e);
                    }
                }
                if(!baris[24].toString().equals("")){
                    if(baris[25].toString().equals("")){
                        detaillengkap=false;
                    }else{
                        konfbuilder.append("{\"reference\": \"Observation/").append(baris[25].toString()).append("\"},");
                    }
                }

                //Composition Rekonsiliasi Obat
                if(!baris[11].toString().equals("")&&!baris[15].toString().equals("")&&!baris[17].toString().equals("")&&!baris[18].toString().equals("")){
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
                                    "\"id\": \""+baris[18].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Rekonsiliasi Obat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Rekonsiliasi Obat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[11].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[15].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Petugas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[17].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder4.length()>0?","+iyembuilder4.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[18].toString());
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
