package composition;

import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionPermintaanDiet extends Composition {
    public CompositionPermintaanDiet() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","Tanggal Registrasi","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Kd.Kamar","Kamar","Tanggal Diet",
                "Waktu","Jam","Kd.Diet","Nama Diet","Kode Terminologi","System Terminologi","Display Terminologi","DPJP/Praktisi",
                "No.KTP Praktisi","ID Nutrition Order"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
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
                ps.setString(1,tanggal1);
                ps.setString(2,tanggal2);
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"),rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("kd_kamar"),rs.getString("kamar"),rs.getString("tanggal"),rs.getString("waktu"),
                        rs.getString("jam"),rs.getString("kd_diet"),rs.getString("nama_diet"),rs.getString("code"),rs.getString("system"),rs.getString("display"),
                        rs.getString("nama"),rs.getString("ktppraktisi"),rs.getString("id_nutritionorder")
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
            System.out.println("Notifikasi : "+e);
        }
    }

    @Override
    protected void kirim() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,6).toString().equals(""))&&(!tabMode.getValueAt(i,14).toString().equals(""))&&(!tabMode.getValueAt(i,15).toString().equals(""))&&(!tabMode.getValueAt(i,18).toString().equals(""))&&tabMode.getValueAt(i,19).toString().equals("")){
                try {
                    iddokter=cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,18).toString());
                    idpasien=cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,5).toString());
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
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,6).toString()+"\"" +
                                    "}," +
                                    "\"dateTime\": \""+tabMode.getValueAt(i,9).toString()+"T"+tabMode.getValueAt(i,11).toString()+":00+07:00\"," +
                                    "\"orderer\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"oralDiet\": {" +
                                        "\"type\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \""+tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"code\": \""+tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"display\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                    "}" +
                                                "]," +
                                                "\"text\": \""+tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "\"note\": [" +
                                        "{" +
                                            "\"text\": \"Kamar : "+tabMode.getValueAt(i,8).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"; Waktu Diet : "+tabMode.getValueAt(i,10).toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimBaru("NutritionOrder");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("detail_beri_diet","no_rawat=? and kd_kamar=? and tanggal=? and waktu=? and kd_diet=?","id_nutritionorder=?",6,new String[]{
                                response.asText(),tabMode.getValueAt(i,2).toString(),tabMode.getValueAt(i,7).toString(),tabMode.getValueAt(i,9).toString(),tabMode.getValueAt(i,10).toString(),tabMode.getValueAt(i,12).toString()
                            })==true){
                                tabMode.setValueAt(response.asText(),i,19);
                                tabMode.setValueAt(false,i,0);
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
    }

    @Override
    protected void ubah() {
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals("true")&&(!tabMode.getValueAt(i,5).toString().equals(""))&&(!tabMode.getValueAt(i,6).toString().equals(""))&&(!tabMode.getValueAt(i,14).toString().equals(""))&&(!tabMode.getValueAt(i,15).toString().equals(""))&&(!tabMode.getValueAt(i,18).toString().equals(""))&&!tabMode.getValueAt(i,19).toString().equals("")){
                try {
                    iddokter=cekViaSatuSehat.tampilIDParktisi(tabMode.getValueAt(i,18).toString());
                    idpasien=cekViaSatuSehat.tampilIDPasien(tabMode.getValueAt(i,5).toString());
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"NutritionOrder\"," +
                                    "\"id\": \""+tabMode.getValueAt(i,19).toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"proposal\"," +
                                    "\"patient\": {" +
                                        "\"reference\": \"Patient/"+idpasien+"\"" +
                                    "}," +
                                    "\"encounter\": {" +
                                        "\"reference\": \"Encounter/"+tabMode.getValueAt(i,6).toString()+"\"" +
                                    "}," +
                                    "\"dateTime\": \""+tabMode.getValueAt(i,9).toString()+"T"+tabMode.getValueAt(i,11).toString()+":00+07:00\"," +
                                    "\"orderer\": {" +
                                        "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                    "}," +
                                    "\"oralDiet\": {" +
                                        "\"type\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \""+tabMode.getValueAt(i,15).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"code\": \""+tabMode.getValueAt(i,14).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                        "\"display\": \""+tabMode.getValueAt(i,16).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                                    "}" +
                                                "]," +
                                                "\"text\": \""+tabMode.getValueAt(i,13).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "\"note\": [" +
                                        "{" +
                                            "\"text\": \"Kamar : "+tabMode.getValueAt(i,8).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"; Waktu Diet : "+tabMode.getValueAt(i,10).toString().replace("\\", "/").replace("\"", "'")+"\"" +
                                        "}" +
                                    "]" +
                               "}";
                        json=kirimUbah("NutritionOrder",tabMode.getValueAt(i,19).toString());
                        tabMode.setValueAt(false,i,0);
                    }catch(Exception e){
                        System.out.println("Notifikasi Bridging : "+e);
                    }
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
