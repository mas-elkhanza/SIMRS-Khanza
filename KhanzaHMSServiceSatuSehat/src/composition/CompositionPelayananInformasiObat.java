package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPelayananInformasiObat extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("no_permintaan"),rsdata.getString("metode_permintaan"),rsdata.getString("penanya"),rsdata.getString("status_penanya"),
                        rsdata.getString("no_telp_penanya"),rsdata.getString("jenis_pertanyaan"),rsdata.getString("keterangan_jenis_pertanyaan"),rsdata.getString("uraian_pertanyaan"),
                        rsdata.getString("id_communication_pertanyaan"),rsdata.getString("metode_jawaban"),rsdata.getString("tanggal_jawab"),rsdata.getString("penyampaian_jawaban"),rsdata.getString("jawaban"),
                        rsdata.getString("referensi"),rsdata.getString("nip"),rsdata.getString("id_communication_jawaban"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pelayanan Informasi Obat : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //Pertanyaan
                if(baris[17].toString().equals("")){
                    try{
                        String modekode="WRITTEN";
                        String modetampil="written";
                        if(baris[10].toString().equals("Lisan")){
                            modekode="VERBAL";
                            modetampil="verbal";
                        }else if(baris[10].toString().equals("Telepon")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recipient\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    (baris[12].toString().equals("Pasien")?"\"sender\": {\"reference\": \"Patient/"+idpasien+"\"},":"")+
                                    "\"topic\": {" +
                                        "\"text\": \""+(baris[14].toString()+" - "+baris[15].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"payload\": [" +
                                        "{" +
                                            "\"contentString\": \""+("Penanya : "+baris[11].toString()+"; Status : "+baris[12].toString()+"; No.Telp : "+baris[13].toString()+"; Uraian Pertanyaan : "+baris[16].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimBaru("Communication");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("jawaban_pio_apoteker","no_permintaan=?","id_communication_pertanyaan=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                    baris[17]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pertanyaan : "+e);
                    }
                }

                //Jawaban
                if(!baris[17].toString().equals("")&&baris[24].toString().equals("")){
                    try{
                        String modekode="WRITTEN";
                        String modetampil="written";
                        if(baris[18].toString().equals("Lisan")){
                            modekode="VERBAL";
                            modetampil="verbal";
                        }else if(baris[18].toString().equals("Telepon")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"inResponseTo\": [" +
                                        "{" +
                                            "\"reference\": \"Communication/"+baris[17].toString()+"\"" +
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
                                            "\"contentString\": \""+("Jawaban : "+baris[21].toString()+"; Referensi : "+baris[22].toString()+"; Penyampaian : "+baris[20].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimBaru("Communication");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("jawaban_pio_apoteker","no_permintaan=?","id_communication_jawaban=?",2,new String[]{
                                    response.asText(),baris[9].toString()
                                })==true){
                                    baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Jawaban : "+e);
                    }
                }

                //Composition Pelayanan Informasi Obat
                if(!baris[17].toString().equals("")&&!baris[24].toString().equals("")&&baris[25].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pelayanan Informasi Obat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Informasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Communication/"+baris[17].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Jawaban Apoteker\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Communication/"+baris[24].toString()+"\"}" +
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
                                response.asText(),baris[9].toString()
                            })==true){
                                baris[25]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //Pertanyaan
                if(!baris[17].toString().equals("")){
                    try{
                        String modekode="WRITTEN";
                        String modetampil="written";
                        if(baris[10].toString().equals("Lisan")){
                            modekode="VERBAL";
                            modetampil="verbal";
                        }else if(baris[10].toString().equals("Telepon")){
                            modekode="PHONE";
                            modetampil="telephone";
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Communication\"," +
                                    "\"id\": \""+baris[17].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"recipient\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    (baris[12].toString().equals("Pasien")?"\"sender\": {\"reference\": \"Patient/"+idpasien+"\"},":"")+
                                    "\"topic\": {" +
                                        "\"text\": \""+(baris[14].toString()+" - "+baris[15].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                    "}," +
                                    "\"payload\": [" +
                                        "{" +
                                            "\"contentString\": \""+("Penanya : "+baris[11].toString()+"; Status : "+baris[12].toString()+"; No.Telp : "+baris[13].toString()+"; Uraian Pertanyaan : "+baris[16].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimUbah("Communication",baris[17].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pertanyaan : "+e);
                    }
                }

                //Jawaban
                if(!baris[17].toString().equals("")&&!baris[24].toString().equals("")){
                    try{
                        String modekode="WRITTEN";
                        String modetampil="written";
                        if(baris[18].toString().equals("Lisan")){
                            modekode="VERBAL";
                            modetampil="verbal";
                        }else if(baris[18].toString().equals("Telepon")){
                            modekode="PHONE";
                            modetampil="telephone";
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Communication\"," +
                                    "\"id\": \""+baris[24].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"sent\": \""+baris[19].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"inResponseTo\": [" +
                                        "{" +
                                            "\"reference\": \"Communication/"+baris[17].toString()+"\"" +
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
                                            "\"contentString\": \""+("Jawaban : "+baris[21].toString()+"; Referensi : "+baris[22].toString()+"; Penyampaian : "+baris[20].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimUbah("Communication",baris[24].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Jawaban : "+e);
                    }
                }

                //Composition Pelayanan Informasi Obat
                if(!baris[17].toString().equals("")&&!baris[24].toString().equals("")&&!baris[25].toString().equals("")){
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
                                    "\"id\": \""+baris[25].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pelayanan Informasi Obat\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Permintaan Informasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Communication/"+baris[17].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Jawaban Apoteker\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Communication/"+baris[24].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[25].toString());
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
