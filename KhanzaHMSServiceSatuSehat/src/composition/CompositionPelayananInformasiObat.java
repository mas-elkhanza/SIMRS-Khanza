package composition;

import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPelayananInformasiObat extends Composition {
    public CompositionPelayananInformasiObat() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","No Permintaan","Metode Permintaan","Penanya","Status Penanya","No Telp Penanya","Jenis Pertanyaan","Keterangan Jenis Pertanyaan","Uraian Pertanyaan",
                "ID Communication Pertanyaan","Metode Jawaban","Tanggal Jawab","Penyampaian Jawaban","Jawaban","Referensi","Nip","ID Communication Jawaban","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(pelayanan_informasi_obat.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "jawaban_pio_apoteker.no_permintaan,pelayanan_informasi_obat.metode as metode_permintaan,pelayanan_informasi_obat.penanya,pelayanan_informasi_obat.status_penanya,pelayanan_informasi_obat.no_telp_penanya,"+
               "pelayanan_informasi_obat.jenis_pertanyaan,pelayanan_informasi_obat.keterangan_jenis_pertanyaan,pelayanan_informasi_obat.uraian_pertanyaan,jawaban_pio_apoteker.id_communication_pertanyaan,"+
               "jawaban_pio_apoteker.metode as metode_jawaban,jawaban_pio_apoteker.tanggal_jawab,jawaban_pio_apoteker.penyampaian_jawaban,jawaban_pio_apoteker.jawaban,jawaban_pio_apoteker.referensi,"+
               "ifnull((select petugas.nama from petugas where petugas.nip=jawaban_pio_apoteker.nip),'') as nip,jawaban_pio_apoteker.id_communication_jawaban,jawaban_pio_apoteker.id_composition "+
               "from reg_periksa inner join pelayanan_informasi_obat on reg_periksa.no_rawat=pelayanan_informasi_obat.no_rawat inner join jawaban_pio_apoteker on pelayanan_informasi_obat.no_permintaan=jawaban_pio_apoteker.no_permintaan "+
               "inner join pegawai on jawaban_pio_apoteker.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where pelayanan_informasi_obat.tanggal between ? and ? "+
               "and jawaban_pio_apoteker.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("no_permintaan"),rs.getString("metode_permintaan"),rs.getString("penanya"),rs.getString("status_penanya"),
                        rs.getString("no_telp_penanya"),rs.getString("jenis_pertanyaan"),rs.getString("keterangan_jenis_pertanyaan"),rs.getString("uraian_pertanyaan"),
                        rs.getString("id_communication_pertanyaan"),rs.getString("metode_jawaban"),rs.getString("tanggal_jawab"),rs.getString("penyampaian_jawaban"),rs.getString("jawaban"),
                        rs.getString("referensi"),rs.getString("nip"),rs.getString("id_communication_jawaban"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pelayanan Informasi Obat : "+e);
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

                    //Pertanyaan
                    if(tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            String modekode="WRITTEN";
                            String modetampil="written";
                            if(tabMode.getValueAt(i,10).toString().equals("Lisan")){
                                modekode="VERBAL";
                                modetampil="verbal";
                            }else if(tabMode.getValueAt(i,10).toString().equals("Telepon")){
                                modekode="PHONE";
                                modetampil="telephone";
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Communication\"," +
                                        "\"status\": \"completed\"," +
                                        "\"medium\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/v3-ParticipationMode\"," +
                                                        "\"code\": \""+modekode+"\"," +
                                                        "\"display\": \""+modetampil+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"sent\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"recipient\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        (tabMode.getValueAt(i,12).toString().equals("Pasien")?"\"sender\": {\"reference\": \"Patient/"+idpasien+"\"},":"")+
                                        "\"topic\": {" +
                                            "\"text\": \""+(tabMode.getValueAt(i,14).toString()+" - "+tabMode.getValueAt(i,15).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}," +
                                        "\"payload\": [" +
                                            "{" +
                                                "\"contentString\": \""+("Penanya : "+tabMode.getValueAt(i,11).toString()+"; Status : "+tabMode.getValueAt(i,12).toString()+"; No.Telp : "+tabMode.getValueAt(i,13).toString()+"; Uraian Pertanyaan : "+tabMode.getValueAt(i,16).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                   "}";
                            json=kirimBaru("Communication");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("jawaban_pio_apoteker","no_permintaan=?","id_communication_pertanyaan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                        tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pertanyaan : "+e);
                        }
                    }

                    //Jawaban
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&tabMode.getValueAt(i,24).toString().equals("")){
                        try{
                            String modekode="WRITTEN";
                            String modetampil="written";
                            if(tabMode.getValueAt(i,18).toString().equals("Lisan")){
                                modekode="VERBAL";
                                modetampil="verbal";
                            }else if(tabMode.getValueAt(i,18).toString().equals("Telepon")){
                                modekode="PHONE";
                                modetampil="telephone";
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Communication\"," +
                                        "\"status\": \"completed\"," +
                                        "\"medium\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/v3-ParticipationMode\"," +
                                                        "\"code\": \""+modekode+"\"," +
                                                        "\"display\": \""+modetampil+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"sent\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"inResponseTo\": [" +
                                            "{" +
                                                "\"reference\": \"Communication/"+tabMode.getValueAt(i,17).toString()+"\"" +
                                            "}" +
                                        "]," +
                                        "\"recipient\": [" +
                                            "{" +
                                                "\"reference\": \"Patient/"+idpasien+"\"" +
                                            "}" +
                                        "]," +
                                        "\"sender\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"payload\": [" +
                                            "{" +
                                                "\"contentString\": \""+("Jawaban : "+tabMode.getValueAt(i,21).toString()+"; Referensi : "+tabMode.getValueAt(i,22).toString()+"; Penyampaian : "+tabMode.getValueAt(i,20).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                   "}";
                            json=kirimBaru("Communication");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("jawaban_pio_apoteker","no_permintaan=?","id_communication_jawaban=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,9).toString()
                                    })==true){
                                        tabMode.setValueAt(response.asText(), i,24);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Jawaban : "+e);
                        }
                    }

                    //Composition Pelayanan Informasi Obat
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,24).toString().equals("")&&tabMode.getValueAt(i,25).toString().equals("")){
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
                                                    "\"code\": \"115605-8\"," +
                                                    "\"display\": \"Clinical Pharmacy Note\"" +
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
                                        "\"title\": \"Pelayanan Informasi Obat\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Permintaan Informasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Communication/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Jawaban Apoteker\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Communication/"+tabMode.getValueAt(i,24).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("jawaban_pio_apoteker","no_permintaan=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,9).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,25);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pelayanan Informasi Obat : "+e);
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

                    //Pertanyaan
                    if(!tabMode.getValueAt(i,17).toString().equals("")){
                        try{
                            String modekode="WRITTEN";
                            String modetampil="written";
                            if(tabMode.getValueAt(i,10).toString().equals("Lisan")){
                                modekode="VERBAL";
                                modetampil="verbal";
                            }else if(tabMode.getValueAt(i,10).toString().equals("Telepon")){
                                modekode="PHONE";
                                modetampil="telephone";
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Communication\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,17).toString()+"\"," +
                                        "\"status\": \"completed\"," +
                                        "\"medium\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/v3-ParticipationMode\"," +
                                                        "\"code\": \""+modekode+"\"," +
                                                        "\"display\": \""+modetampil+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"sent\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"recipient\": [" +
                                            "{" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                        "]," +
                                        (tabMode.getValueAt(i,12).toString().equals("Pasien")?"\"sender\": {\"reference\": \"Patient/"+idpasien+"\"},":"")+
                                        "\"topic\": {" +
                                            "\"text\": \""+(tabMode.getValueAt(i,14).toString()+" - "+tabMode.getValueAt(i,15).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}," +
                                        "\"payload\": [" +
                                            "{" +
                                                "\"contentString\": \""+("Penanya : "+tabMode.getValueAt(i,11).toString()+"; Status : "+tabMode.getValueAt(i,12).toString()+"; No.Telp : "+tabMode.getValueAt(i,13).toString()+"; Uraian Pertanyaan : "+tabMode.getValueAt(i,16).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                   "}";
                            json=kirimUbah("Communication",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pertanyaan : "+e);
                        }
                    }

                    //Jawaban
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,24).toString().equals("")){
                        try{
                            String modekode="WRITTEN";
                            String modetampil="written";
                            if(tabMode.getValueAt(i,18).toString().equals("Lisan")){
                                modekode="VERBAL";
                                modetampil="verbal";
                            }else if(tabMode.getValueAt(i,18).toString().equals("Telepon")){
                                modekode="PHONE";
                                modetampil="telephone";
                            }
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Communication\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,24).toString()+"\"," +
                                        "\"status\": \"completed\"," +
                                        "\"medium\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/v3-ParticipationMode\"," +
                                                        "\"code\": \""+modekode+"\"," +
                                                        "\"display\": \""+modetampil+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"sent\": \""+tabMode.getValueAt(i,19).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"inResponseTo\": [" +
                                            "{" +
                                                "\"reference\": \"Communication/"+tabMode.getValueAt(i,17).toString()+"\"" +
                                            "}" +
                                        "]," +
                                        "\"recipient\": [" +
                                            "{" +
                                                "\"reference\": \"Patient/"+idpasien+"\"" +
                                            "}" +
                                        "]," +
                                        "\"sender\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}," +
                                        "\"payload\": [" +
                                            "{" +
                                                "\"contentString\": \""+("Jawaban : "+tabMode.getValueAt(i,21).toString()+"; Referensi : "+tabMode.getValueAt(i,22).toString()+"; Penyampaian : "+tabMode.getValueAt(i,20).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                   "}";
                            json=kirimUbah("Communication",tabMode.getValueAt(i,24).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Jawaban : "+e);
                        }
                    }

                    //Composition Pelayanan Informasi Obat
                    if(!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,24).toString().equals("")&&!tabMode.getValueAt(i,25).toString().equals("")){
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
                                        "\"id\": \""+tabMode.getValueAt(i,25).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"115605-8\"," +
                                                    "\"display\": \"Clinical Pharmacy Note\"" +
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
                                        "\"title\": \"Pelayanan Informasi Obat\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Permintaan Informasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Communication/"+tabMode.getValueAt(i,17).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Jawaban Apoteker\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Communication/"+tabMode.getValueAt(i,24).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,25).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pelayanan Informasi Obat : "+e);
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
