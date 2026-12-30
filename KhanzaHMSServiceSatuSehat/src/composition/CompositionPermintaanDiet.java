package composition;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPermintaanDiet extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,"+
               "satu_sehat_encounter.id_encounter,detail_beri_diet.kd_kamar,concat(detail_beri_diet.kd_kamar,', ',bangsal.nm_bangsal) as kamar,"+
               "detail_beri_diet.tanggal,detail_beri_diet.waktu,jam_diet_pasien.jam,detail_beri_diet.kd_diet,diet.nama_diet,satu_sehat_mapping_diet.code,"+
               "satu_sehat_mapping_diet.system,satu_sehat_mapping_diet.display,pegawai.nama,pegawai.no_ktp as ktppraktisi,detail_beri_diet.id_nutritionorder "+
               "from detail_beri_diet inner join reg_periksa on detail_beri_diet.no_rawat=reg_periksa.no_rawat "+
               "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat "+
               "inner join kamar on detail_beri_diet.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
               "inner join diet on detail_beri_diet.kd_diet=diet.kd_diet inner join jam_diet_pasien on detail_beri_diet.waktu=jam_diet_pasien.waktu "+
               "inner join satu_sehat_mapping_diet on satu_sehat_mapping_diet.kd_diet=detail_beri_diet.kd_diet "+
               "inner join pegawai on pegawai.nik=(select dpjp_ranap.kd_dokter from dpjp_ranap where dpjp_ranap.no_rawat=detail_beri_diet.no_rawat order by dpjp_ranap.kd_dokter limit 1) "+
               "where detail_beri_diet.tanggal between ? and ? "+"and detail_beri_diet.id_nutritionorder"+saring+" "+"order by detail_beri_diet.tanggal,detail_beri_diet.waktu,reg_periksa.no_rawat"
            );
            try {
                psdata.setString(1,tanggal1);
                psdata.setString(2,tanggal2);
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("tgl_registrasi")+" "+rsdata.getString("jam_reg"),rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),
                        rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("kd_kamar"),rsdata.getString("kamar"),rsdata.getString("tanggal"),rsdata.getString("waktu"),
                        rsdata.getString("jam"),rsdata.getString("kd_diet"),rsdata.getString("nama_diet"),rsdata.getString("code"),rsdata.getString("system"),rsdata.getString("display"),
                        rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("id_nutritionorder")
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
            System.out.println("Notifikasi : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[6].toString().equals(""))&&(!baris[14].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[18].toString().equals(""))&&baris[19].toString().equals("")){
            try {
                iddokter=cekViaSatuSehat.tampilIDParktisi(baris[18].toString());
                idpasien=cekViaSatuSehat.tampilIDPasien(baris[5].toString());
                try{
                    headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                    json = "{" +
                                "\"resourceType\": \"NutritionOrder\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"proposal\"," +
                                "\"patient\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[6].toString()+"\"" +
                                "}," +
                                "\"dateTime\": \""+baris[9].toString()+"T"+baris[11].toString()+":00+07:00\"," +
                                "\"orderer\": {" +
                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                "}," +
                                "\"oralDiet\": {" +
                                    "\"type\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \""+baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"code\": \""+baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"display\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \""+baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Kamar : "+baris[8].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"; Waktu Diet : "+baris[10].toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                    "}" +
                                "]" +
                           "}";
                    json=kirimBaru("NutritionOrder");
                    root = mapper.readTree(json);
                    response = root.path("id");
                    if(!response.asText().equals("")){
                        if(simpanID("detail_beri_diet","no_rawat=? and kd_kamar=? and tanggal=? and waktu=? and kd_diet=?","id_nutritionorder=?",6,new String[]{
                            response.asText(),baris[2].toString(),baris[7].toString(),baris[9].toString(),baris[10].toString(),baris[12].toString()
                        })==true){
                            baris[19]=response.asText();
                        }
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi Bridging : "+e);
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[5].toString().equals(""))&&(!baris[6].toString().equals(""))&&(!baris[14].toString().equals(""))&&(!baris[15].toString().equals(""))&&(!baris[18].toString().equals(""))&&!baris[19].toString().equals("")){
            try {
                iddokter=cekViaSatuSehat.tampilIDParktisi(baris[18].toString());
                idpasien=cekViaSatuSehat.tampilIDPasien(baris[5].toString());
                try{
                    headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                    json = "{" +
                                "\"resourceType\": \"NutritionOrder\"," +
                                "\"id\": \""+baris[19].toString()+"\"," +
                                "\"status\": \"active\"," +
                                "\"intent\": \"proposal\"," +
                                "\"patient\": {" +
                                    "\"reference\": \"Patient/"+idpasien+"\"" +
                                "}," +
                                "\"encounter\": {" +
                                    "\"reference\": \"Encounter/"+baris[6].toString()+"\"" +
                                "}," +
                                "\"dateTime\": \""+baris[9].toString()+"T"+baris[11].toString()+":00+07:00\"," +
                                "\"orderer\": {" +
                                    "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                "}," +
                                "\"oralDiet\": {" +
                                    "\"type\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \""+baris[15].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"code\": \""+baris[14].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"display\": \""+baris[16].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \""+baris[13].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}" +
                                    "]" +
                                "}," +
                                "\"note\": [" +
                                    "{" +
                                        "\"text\": \"Kamar : "+baris[8].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"; Waktu Diet : "+baris[10].toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                    "}" +
                                "]" +
                           "}";
                    json=kirimUbah("NutritionOrder",baris[19].toString());
                }catch(Exception e){
                    System.out.println("Notifikasi Bridging : "+e);
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
        }
    }
}
