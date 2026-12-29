package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionLevelKecemasanRanapAnak extends Composition {
    public CompositionLevelKecemasanRanapAnak() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Cemas","Firasat Buruk","Takut Pikiran Sendiri","Mudah Tersinggung","ID Observation Perasaan Ansietas (Cemas)","Merasa Tegang","Lesu",
                "Tak Bisa Istirahat Tenang","Mudah Terkejut","Mudah Menangis","Gemetar","Gelisah","ID Observation Ketegangan","Takut Pada Gelap","Takut Pada Orangasing","Takut Pada Kerumunan Banyak Orang","Takut Pada Binatang Besar","Takut Pada Keramaian Lalu Lintas",
                "Takut Ditinggal Sendiri","ID Observation Ketakutan","Sulit Tidur","Terbangun Malam Hari","Tidur Tidak Nyeyak","Mimpi Buruk","Bangun Dengan Lesu","Banyak Mengalami Mimpi","Mimpi Menakutkan","ID Observation Gangguan Tidur","Sulit Konsentrasi",
                "Daya Ingat Buruk","ID Observation Gangguan Kecerdasan","Hilangnya Minat","Berkurangnya Kesenangan Pada Hobi","Sedih","Bangun Dini Hari","Perasaan Berubah","ID Observation Perasaan Depresi","Sakit Nyeri Di Otot","Kaku","Kedutan Otot","Gigi Gemerutuk",
                "Suara Tidak Stabil","ID Observation Gejala Somatik (Otot)","Tinnitus","Penglihatan Kabur","Muka Merah Gejala Somatic","Merasa Lemah","Perasaan Ditusuk","ID Observation Gejala Somatik (Sensorik)","Takhikardia","Berdebar","Nyeri Di Dada","Denyut Nadi Mengeras",
                "Perasaan Lesu","Detak Jantung Menghilang","ID Observation Gejala Kardiovaskular","Merasa Tertekan","Perasaan Tercekik","Sering Menarik Napas","Napas Pendek","Bulu Berdiri","ID Observation Gejala Respiratori","Sulit Menelan","Perut Melilit",
                "Ganguan Pencernaan","Rasa Kembung","Nyeri Makan","Terbakar Perut","Sukar Bab","Muntah","Bab Lembek","Kehilangan Bb","Mual","ID Observation Gejala Pencernaan","Sering Bak","Tidak Bisa Menahan Kencing","Menjadi Dingin","Manorrhagia","Amenorrhoea",
                "Ejakulasi Praecocks","Ereksi Hilang","Impotensi","ID Observation Gejala Urogenital","Mulut Kering","Muka Merah Gejala Otonom","Mudah Berkeringat","Bulu Berdiri Gejala Otonom","Sakit Kepala","ID Observation Gejala Otonom","Gelisah Wawancara",
                "Napas Pendek Wawancara","Jari Gemetar","Kerut Kening","Muka Tegang","Tonus Meningkat","Tidak Tenang","Muka Merah Wawancara","ID Observation Tingkah Laku Pada Wawancara","Total Skor","ID Observation Total Skor","Keterangan Skor",
                "ID Observation Keterangan Skor","Nip","ID Observation Petugas","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(penilaian_level_kecemasan_ranap_anak.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "penilaian_level_kecemasan_ranap_anak.cemas,penilaian_level_kecemasan_ranap_anak.firasat_buruk,penilaian_level_kecemasan_ranap_anak.takut_pikiran_sendiri,"+
               "penilaian_level_kecemasan_ranap_anak.mudah_tersinggung,penilaian_level_kecemasan_ranap_anak.id_observation_ansietas,penilaian_level_kecemasan_ranap_anak.merasa_tegang,"+
               "penilaian_level_kecemasan_ranap_anak.lesu,penilaian_level_kecemasan_ranap_anak.tak_bisa_istirahat_tenang,penilaian_level_kecemasan_ranap_anak.mudah_terkejut,"+
               "penilaian_level_kecemasan_ranap_anak.mudah_menangis,penilaian_level_kecemasan_ranap_anak.gemetar,penilaian_level_kecemasan_ranap_anak.gelisah,"+
               "penilaian_level_kecemasan_ranap_anak.id_observation_ketegangan,penilaian_level_kecemasan_ranap_anak.takut_pada_gelap,penilaian_level_kecemasan_ranap_anak.takut_pada_orangasing,"+
               "penilaian_level_kecemasan_ranap_anak.takut_pada_kerumunan_banyak_orang,penilaian_level_kecemasan_ranap_anak.takut_pada_binatang_besar,"+
               "penilaian_level_kecemasan_ranap_anak.takut_pada_keramaian_lalu_lintas,penilaian_level_kecemasan_ranap_anak.takut_ditinggal_sendiri,"+
               "penilaian_level_kecemasan_ranap_anak.id_observation_ketakutan,penilaian_level_kecemasan_ranap_anak.sulit_tidur,penilaian_level_kecemasan_ranap_anak.terbangun_malam_hari,"+
               "penilaian_level_kecemasan_ranap_anak.tidur_tidak_nyeyak,penilaian_level_kecemasan_ranap_anak.mimpi_buruk,penilaian_level_kecemasan_ranap_anak.bangun_dengan_lesu,"+
               "penilaian_level_kecemasan_ranap_anak.banyak_mengalami_mimpi,penilaian_level_kecemasan_ranap_anak.mimpi_menakutkan,penilaian_level_kecemasan_ranap_anak.id_observation_tidur,"+
               "penilaian_level_kecemasan_ranap_anak.sulit_konsentrasi,penilaian_level_kecemasan_ranap_anak.daya_ingat_buruk,penilaian_level_kecemasan_ranap_anak.id_observation_kecerdasan,"+
               "penilaian_level_kecemasan_ranap_anak.hilangnya_minat,penilaian_level_kecemasan_ranap_anak.berkurangnya_kesenangan_pada_hobi,penilaian_level_kecemasan_ranap_anak.sedih,"+
               "penilaian_level_kecemasan_ranap_anak.bangun_dini_hari,penilaian_level_kecemasan_ranap_anak.perasaan_berubah,penilaian_level_kecemasan_ranap_anak.id_observation_depresi,"+
               "penilaian_level_kecemasan_ranap_anak.sakit_nyeri_di_otot,penilaian_level_kecemasan_ranap_anak.kaku,penilaian_level_kecemasan_ranap_anak.kedutan_otot,"+
               "penilaian_level_kecemasan_ranap_anak.gigi_gemerutuk,penilaian_level_kecemasan_ranap_anak.suara_tidak_stabil,penilaian_level_kecemasan_ranap_anak.id_observation_somatik_otot,"+
               "penilaian_level_kecemasan_ranap_anak.tinnitus,penilaian_level_kecemasan_ranap_anak.penglihatan_kabur,penilaian_level_kecemasan_ranap_anak.muka_merah_gejala_somatic,"+
               "penilaian_level_kecemasan_ranap_anak.merasa_lemah,penilaian_level_kecemasan_ranap_anak.perasaan_ditusuk,penilaian_level_kecemasan_ranap_anak.id_observation_somatik_sensorik,"+
               "penilaian_level_kecemasan_ranap_anak.takhikardia,penilaian_level_kecemasan_ranap_anak.berdebar,penilaian_level_kecemasan_ranap_anak.nyeri_di_dada,"+
               "penilaian_level_kecemasan_ranap_anak.denyut_nadi_mengeras,penilaian_level_kecemasan_ranap_anak.perasaan_lesu,penilaian_level_kecemasan_ranap_anak.detak_jantung_menghilang,"+
               "penilaian_level_kecemasan_ranap_anak.id_observation_kardiovaskular,penilaian_level_kecemasan_ranap_anak.merasa_tertekan,penilaian_level_kecemasan_ranap_anak.perasaan_tercekik,"+
               "penilaian_level_kecemasan_ranap_anak.sering_menarik_napas,penilaian_level_kecemasan_ranap_anak.napas_pendek,penilaian_level_kecemasan_ranap_anak.bulu_berdiri,"+
               "penilaian_level_kecemasan_ranap_anak.id_observation_respiratori,penilaian_level_kecemasan_ranap_anak.sulit_menelan,penilaian_level_kecemasan_ranap_anak.perut_melilit,"+
               "penilaian_level_kecemasan_ranap_anak.ganguan_pencernaan,penilaian_level_kecemasan_ranap_anak.rasa_kembung,penilaian_level_kecemasan_ranap_anak.nyeri_makan,"+
               "penilaian_level_kecemasan_ranap_anak.terbakar_perut,penilaian_level_kecemasan_ranap_anak.sukar_bab,penilaian_level_kecemasan_ranap_anak.muntah,penilaian_level_kecemasan_ranap_anak.bab_lembek,"+
               "penilaian_level_kecemasan_ranap_anak.kehilangan_bb,penilaian_level_kecemasan_ranap_anak.mual,penilaian_level_kecemasan_ranap_anak.id_observation_pencernaan,"+
               "penilaian_level_kecemasan_ranap_anak.sering_bak,penilaian_level_kecemasan_ranap_anak.tidak_bisa_menahan_kencing,penilaian_level_kecemasan_ranap_anak.menjadi_dingin,"+
               "penilaian_level_kecemasan_ranap_anak.manorrhagia,penilaian_level_kecemasan_ranap_anak.amenorrhoea,penilaian_level_kecemasan_ranap_anak.ejakulasi_praecocks,"+
               "penilaian_level_kecemasan_ranap_anak.ereksi_hilang,penilaian_level_kecemasan_ranap_anak.impotensi,penilaian_level_kecemasan_ranap_anak.id_observation_urogenital,"+
               "penilaian_level_kecemasan_ranap_anak.mulut_kering,penilaian_level_kecemasan_ranap_anak.muka_merah_gejala_otonom,penilaian_level_kecemasan_ranap_anak.mudah_berkeringat,"+
               "penilaian_level_kecemasan_ranap_anak.bulu_berdiri_gejala_otonom,penilaian_level_kecemasan_ranap_anak.sakit_kepala,penilaian_level_kecemasan_ranap_anak.id_observation_otonom,"+
               "penilaian_level_kecemasan_ranap_anak.gelisah_wawancara,penilaian_level_kecemasan_ranap_anak.napas_pendek_wawancara,penilaian_level_kecemasan_ranap_anak.jari_gemetar,"+
               "penilaian_level_kecemasan_ranap_anak.kerut_kening,penilaian_level_kecemasan_ranap_anak.muka_tegang,penilaian_level_kecemasan_ranap_anak.tonus_meningkat,"+
               "penilaian_level_kecemasan_ranap_anak.tidak_tenang,penilaian_level_kecemasan_ranap_anak.muka_merah_wawancara,penilaian_level_kecemasan_ranap_anak.id_observation_wawancara,"+
               "penilaian_level_kecemasan_ranap_anak.total_skor,penilaian_level_kecemasan_ranap_anak.id_observation_total,penilaian_level_kecemasan_ranap_anak.keterangan_skor,"+
               "penilaian_level_kecemasan_ranap_anak.id_observation_keterangan,ifnull((select petugas.nama from petugas where petugas.nip=penilaian_level_kecemasan_ranap_anak.nip),'') as nip,penilaian_level_kecemasan_ranap_anak.id_observation_petugas,"+
               "penilaian_level_kecemasan_ranap_anak.id_composition "+
               "from reg_periksa inner join penilaian_level_kecemasan_ranap_anak on reg_periksa.no_rawat=penilaian_level_kecemasan_ranap_anak.no_rawat inner join pegawai on penilaian_level_kecemasan_ranap_anak.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_level_kecemasan_ranap_anak.tanggal between ? and ? "+
               "and penilaian_level_kecemasan_ranap_anak.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("cemas"),rs.getString("firasat_buruk"),rs.getString("takut_pikiran_sendiri"),rs.getString("mudah_tersinggung"),
                        rs.getString("id_observation_ansietas"),rs.getString("merasa_tegang"),rs.getString("lesu"),rs.getString("tak_bisa_istirahat_tenang"),rs.getString("mudah_terkejut"),
                        rs.getString("mudah_menangis"),rs.getString("gemetar"),rs.getString("gelisah"),rs.getString("id_observation_ketegangan"),rs.getString("takut_pada_gelap"),
                        rs.getString("takut_pada_orangasing"),rs.getString("takut_pada_kerumunan_banyak_orang"),rs.getString("takut_pada_binatang_besar"),
                        rs.getString("takut_pada_keramaian_lalu_lintas"),rs.getString("takut_ditinggal_sendiri"),rs.getString("id_observation_ketakutan"),rs.getString("sulit_tidur"),
                        rs.getString("terbangun_malam_hari"),rs.getString("tidur_tidak_nyeyak"),rs.getString("mimpi_buruk"),rs.getString("bangun_dengan_lesu"),rs.getString("banyak_mengalami_mimpi"),
                        rs.getString("mimpi_menakutkan"),rs.getString("id_observation_tidur"),rs.getString("sulit_konsentrasi"),rs.getString("daya_ingat_buruk"),
                        rs.getString("id_observation_kecerdasan"),rs.getString("hilangnya_minat"),rs.getString("berkurangnya_kesenangan_pada_hobi"),rs.getString("sedih"),
                        rs.getString("bangun_dini_hari"),rs.getString("perasaan_berubah"),rs.getString("id_observation_depresi"),rs.getString("sakit_nyeri_di_otot"),rs.getString("kaku"),
                        rs.getString("kedutan_otot"),rs.getString("gigi_gemerutuk"),rs.getString("suara_tidak_stabil"),rs.getString("id_observation_somatik_otot"),rs.getString("tinnitus"),
                        rs.getString("penglihatan_kabur"),rs.getString("muka_merah_gejala_somatic"),rs.getString("merasa_lemah"),rs.getString("perasaan_ditusuk"),
                        rs.getString("id_observation_somatik_sensorik"),rs.getString("takhikardia"),rs.getString("berdebar"),rs.getString("nyeri_di_dada"),rs.getString("denyut_nadi_mengeras"),
                        rs.getString("perasaan_lesu"),rs.getString("detak_jantung_menghilang"),rs.getString("id_observation_kardiovaskular"),rs.getString("merasa_tertekan"),
                        rs.getString("perasaan_tercekik"),rs.getString("sering_menarik_napas"),rs.getString("napas_pendek"),rs.getString("bulu_berdiri"),rs.getString("id_observation_respiratori"),
                        rs.getString("sulit_menelan"),rs.getString("perut_melilit"),rs.getString("ganguan_pencernaan"),rs.getString("rasa_kembung"),rs.getString("nyeri_makan"),
                        rs.getString("terbakar_perut"),rs.getString("sukar_bab"),rs.getString("muntah"),rs.getString("bab_lembek"),rs.getString("kehilangan_bb"),rs.getString("mual"),
                        rs.getString("id_observation_pencernaan"),rs.getString("sering_bak"),rs.getString("tidak_bisa_menahan_kencing"),rs.getString("menjadi_dingin"),rs.getString("manorrhagia"),
                        rs.getString("amenorrhoea"),rs.getString("ejakulasi_praecocks"),rs.getString("ereksi_hilang"),rs.getString("impotensi"),rs.getString("id_observation_urogenital"),
                        rs.getString("mulut_kering"),rs.getString("muka_merah_gejala_otonom"),rs.getString("mudah_berkeringat"),rs.getString("bulu_berdiri_gejala_otonom"),rs.getString("sakit_kepala"),
                        rs.getString("id_observation_otonom"),rs.getString("gelisah_wawancara"),rs.getString("napas_pendek_wawancara"),rs.getString("jari_gemetar"),rs.getString("kerut_kening"),
                        rs.getString("muka_tegang"),rs.getString("tonus_meningkat"),rs.getString("tidak_tenang"),rs.getString("muka_merah_wawancara"),rs.getString("id_observation_wawancara"),
                        rs.getString("total_skor"),rs.getString("id_observation_total"),rs.getString("keterangan_skor"),rs.getString("id_observation_keterangan"),rs.getString("nip"),
                        rs.getString("id_observation_petugas"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Kecemasan Rawat Inap Anak : "+e);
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

                    //1. Perasaan Ansietas (Cemas)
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Perasaan Ansietas (Cemas)\"" +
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
                                        "\"valueString\": \""+("Cemas : "+tabMode.getValueAt(i,9).toString()+"; Firasat Buruk : "+tabMode.getValueAt(i,10).toString()+"; Takut Akan Pikiran Sendiri : "+tabMode.getValueAt(i,11).toString()+"; Mudah Tersinggung : "+tabMode.getValueAt(i,12).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ansietas=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,13);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 1. Perasaan Ansietas (Cemas) : "+e);
                        }
                    }

                    //2. Ketegangan
                    if(tabMode.getValueAt(i,21).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Ketegangan\"" +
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
                                        "\"valueString\": \""+("Merasa Tegang : "+tabMode.getValueAt(i,14).toString()+"; Lesu : "+tabMode.getValueAt(i,15).toString()+"; Tak Bisa Istirahat Tenang : "+tabMode.getValueAt(i,16).toString()+"; Mudah Terkejut : "+tabMode.getValueAt(i,17).toString()+"; Mudah Menangis : "+tabMode.getValueAt(i,18).toString()+"; Gemetar : "+tabMode.getValueAt(i,19).toString()+"; Gelisah : "+tabMode.getValueAt(i,20).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ketegangan=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,21);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 2. Ketegangan : "+e);
                        }
                    }

                    //3. Ketakutan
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Ketakutan\"" +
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
                                        "\"valueString\": \""+("Takut Pada Gelap : "+tabMode.getValueAt(i,22).toString()+"; Takut Pada Orang Asing : "+tabMode.getValueAt(i,23).toString()+"; Takut Pada Kerumunan Banyak Orang : "+tabMode.getValueAt(i,24).toString()+"; Takut Pada Binatang Besar : "+tabMode.getValueAt(i,25).toString()+"; Takut Pada Keramaian Lalu Lintas : "+tabMode.getValueAt(i,26).toString()+"; Takut Ditinggal Sendiri : "+tabMode.getValueAt(i,27).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ketakutan=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,28);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 3. Ketakutan : "+e);
                        }
                    }

                    //4. Gangguan Tidur
                    if(tabMode.getValueAt(i,36).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gangguan Tidur\"" +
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
                                        "\"valueString\": \""+("Sulit Tidur : "+tabMode.getValueAt(i,29).toString()+"; Terbangun Malam Hari : "+tabMode.getValueAt(i,30).toString()+"; Tidur Tidak Nyenyak : "+tabMode.getValueAt(i,31).toString()+"; Mimpi Buruk : "+tabMode.getValueAt(i,32).toString()+"; Bangun Dengan Lesu : "+tabMode.getValueAt(i,33).toString()+"; Banyak Mengalami Mimpi-mimpi : "+tabMode.getValueAt(i,34).toString()+"; Mimpi Menakutkan : "+tabMode.getValueAt(i,35).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_tidur=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,36);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 4. Gangguan Tidur : "+e);
                        }
                    }

                    //5. Gangguan Kecerdasan
                    if(tabMode.getValueAt(i,39).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gangguan Kecerdasan\"" +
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
                                        "\"valueString\": \""+("Sulit Konsentrasi : "+tabMode.getValueAt(i,37).toString()+"; Daya Ingat Buruk : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_kecerdasan=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,39);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 5. Gangguan Kecerdasan : "+e);
                        }
                    }

                    //6. Perasaan Depresi
                    if(tabMode.getValueAt(i,45).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Perasaan Depresi\"" +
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
                                        "\"valueString\": \""+("Hilangnya Minat : "+tabMode.getValueAt(i,40).toString()+"; Berkurangnya Kesenangan Pada Hobi : "+tabMode.getValueAt(i,41).toString()+"; Sedih : "+tabMode.getValueAt(i,42).toString()+"; Bangun Dini Hari : "+tabMode.getValueAt(i,43).toString()+"; Perasaan Berubah-ubah Sepanjang Hari : "+tabMode.getValueAt(i,44).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_depresi=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,45);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 6. Perasaan Depresi : "+e);
                        }
                    }

                    //7. Gejala Somatik (Otot)
                    if(tabMode.getValueAt(i,51).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Somatik (Otot)\"" +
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
                                        "\"valueString\": \""+("Sakit & Nyeri Di Otot-otot : "+tabMode.getValueAt(i,46).toString()+"; Kaku : "+tabMode.getValueAt(i,47).toString()+"; Kedutan Otot : "+tabMode.getValueAt(i,48).toString()+"; Gigi Gemerutuk : "+tabMode.getValueAt(i,49).toString()+"; Suara Tidak Stabil : "+tabMode.getValueAt(i,50).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_somatik_otot=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,51);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 7. Gejala Somatik (Otot) : "+e);
                        }
                    }

                    //8. Gejala Somatik (Sensorik)
                    if(tabMode.getValueAt(i,57).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Somatik (Sensorik)\"" +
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
                                        "\"valueString\": \""+("Tinnitus : "+tabMode.getValueAt(i,52).toString()+"; Penglihatan Kabur : "+tabMode.getValueAt(i,53).toString()+"; Muka Merah/Pucat : "+tabMode.getValueAt(i,54).toString()+"; Merasa Lemah : "+tabMode.getValueAt(i,55).toString()+"; Perasaan Ditusuk-tusuk : "+tabMode.getValueAt(i,56).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_somatik_sensorik=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,57);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 8. Gejala Somatik (Sensorik) : "+e);
                        }
                    }

                    //9. Gejala Kardiovaskular
                    if(tabMode.getValueAt(i,64).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Kardiovaskular\"" +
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
                                        "\"valueString\": \""+("Takhikardia : "+tabMode.getValueAt(i,58).toString()+"; Berdebar : "+tabMode.getValueAt(i,59).toString()+"; Nyeri Di Dada : "+tabMode.getValueAt(i,60).toString()+"; Denyut Nadi Mengeras : "+tabMode.getValueAt(i,61).toString()+"; Perasaan Lesu/Lemas Seperti Akan Pingsan : "+tabMode.getValueAt(i,62).toString()+"; Detak Jantung Menghilang (Berhenti Sekejap) : "+tabMode.getValueAt(i,63).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_kardiovaskular=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,64);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 9. Gejala Kardiovaskular : "+e);
                        }
                    }

                    //10. Gejala Respiratori
                    if(tabMode.getValueAt(i,70).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Respiratori\"" +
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
                                        "\"valueString\": \""+("Merasa Tertekan/Sempit Di Dada : "+tabMode.getValueAt(i,65).toString()+"; Perasaan Tercekik : "+tabMode.getValueAt(i,66).toString()+"; Sering Menarik Napas : "+tabMode.getValueAt(i,67).toString()+"; Napas Pendek/Sesak : "+tabMode.getValueAt(i,68).toString()+"; Bulu-bulu Berdiri : "+tabMode.getValueAt(i,69).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_respiratori=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,70);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 10. Gejala Respiratori : "+e);
                        }
                    }

                    //11. Gejala Pencernaan
                    if(tabMode.getValueAt(i,82).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Pencernaan\"" +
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
                                        "\"valueString\": \""+("Sulit Menelan : "+tabMode.getValueAt(i,71).toString()+"; Perut Melilit : "+tabMode.getValueAt(i,72).toString()+"; Gangguan Pencernaan : "+tabMode.getValueAt(i,73).toString()+"; Rasa Penuh & Kembung : "+tabMode.getValueAt(i,74).toString()+"; Nyeri Sebelum & Sesudah Makan : "+tabMode.getValueAt(i,75).toString()+"; Perasaan Terbakar Diperut : "+tabMode.getValueAt(i,76).toString()+"; Sukar Buang Air Besar : "+tabMode.getValueAt(i,77).toString()+"; Muntah : "+tabMode.getValueAt(i,78).toString()+"; Buang Air Besar Lembek : "+tabMode.getValueAt(i,79).toString()+"; Kehilangan Berat Badan : "+tabMode.getValueAt(i,80).toString()+"; Mual : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_pencernaan=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,82);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 11. Gejala Pencernaan : "+e);
                        }
                    }

                    //12. Gejala Urogenital
                    if(tabMode.getValueAt(i,91).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Urogenital\"" +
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
                                        "\"valueString\": \""+("Sering Buang Air Kecil : "+tabMode.getValueAt(i,83).toString()+"; Tidak Dapat Menahan Air Seni : "+tabMode.getValueAt(i,84).toString()+"; Menjadi Dingin : "+tabMode.getValueAt(i,85).toString()+"; Manorrhagia : "+tabMode.getValueAt(i,86).toString()+"; Amenorrhoea : "+tabMode.getValueAt(i,87).toString()+"; Ejakulasi Praecocks : "+tabMode.getValueAt(i,88).toString()+"; Ereksi Hilang : "+tabMode.getValueAt(i,89).toString()+"; Impotensi : "+tabMode.getValueAt(i,90).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_urogenital=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,91);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 12. Gejala Urogenital : "+e);
                        }
                    }

                    //13. Gejala Otonom
                    if(tabMode.getValueAt(i,97).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Otonom\"" +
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
                                        "\"valueString\": \""+("Mulut Kering : "+tabMode.getValueAt(i,92).toString()+"; Muka Merah : "+tabMode.getValueAt(i,93).toString()+"; Mudah Berkeringat : "+tabMode.getValueAt(i,94).toString()+"; Bulu-bulu Berdiri : "+tabMode.getValueAt(i,95).toString()+"; Sakit Kepala : "+tabMode.getValueAt(i,96).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_otonom=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,97);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 13. Gejala Otonom : "+e);
                        }
                    }

                    //14. Tingkah Laku Pada Wawancara
                    if(tabMode.getValueAt(i,106).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Tingkah Laku Pada Wawancara\"" +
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
                                        "\"valueString\": \""+("Gelisah : "+tabMode.getValueAt(i,98).toString()+"; Napas Pendek/Sesak : "+tabMode.getValueAt(i,99).toString()+"; Jari Gemetar : "+tabMode.getValueAt(i,100).toString()+"; Kerut Kening : "+tabMode.getValueAt(i,101).toString()+"; Muka Tegang : "+tabMode.getValueAt(i,102).toString()+"; Tonus Otot Meningkat : "+tabMode.getValueAt(i,103).toString()+"; Tidak Tenang : "+tabMode.getValueAt(i,104).toString()+"; Muka Merah : "+tabMode.getValueAt(i,105).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_wawancara=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,106);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi 14. Tingkah Laku Pada Wawancara : "+e);
                        }
                    }

                    //Total Skor
                    if(tabMode.getValueAt(i,108).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Total Skor\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,107).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_total=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,108);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor : "+e);
                        }
                    }

                    //Keterangan Skor
                    if(tabMode.getValueAt(i,110).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Keterangan Skor\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,109).toString().equals("")?"-":tabMode.getValueAt(i,109).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_keterangan=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,110);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keterangan Skor : "+e);
                        }
                    }

                    //Petugas
                    if(tabMode.getValueAt(i,112).toString().equals("")){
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
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,111).toString().equals("")?"-":tabMode.getValueAt(i,111).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_petugas=?",3,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,112);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Pengkajian Kecemasan Rawat Inap Anak
                    if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,36).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,45).toString().equals("")&&!tabMode.getValueAt(i,51).toString().equals("")&&!tabMode.getValueAt(i,57).toString().equals("")&&!tabMode.getValueAt(i,64).toString().equals("")&&!tabMode.getValueAt(i,70).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,91).toString().equals("")&&!tabMode.getValueAt(i,97).toString().equals("")&&!tabMode.getValueAt(i,106).toString().equals("")&&!tabMode.getValueAt(i,108).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,112).toString().equals("")&&tabMode.getValueAt(i,113).toString().equals("")){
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
                                        "\"title\": \"Pengkajian Kecemasan Rawat Inap Anak\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Gejala Psikis\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,13).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,45).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Gejala Somatik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,51).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,57).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,64).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,70).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,91).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Gejala Otonom dan Perilaku\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,97).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,106).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Hasil Penilaian\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,108).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,112).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_composition=?",3,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString(),tabMode.getValueAt(i,8).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,113);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Kecemasan Rawat Inap Anak : "+e);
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

                    //1. Perasaan Ansietas (Cemas)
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Perasaan Ansietas (Cemas)\"" +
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
                                        "\"valueString\": \""+("Cemas : "+tabMode.getValueAt(i,9).toString()+"; Firasat Buruk : "+tabMode.getValueAt(i,10).toString()+"; Takut Akan Pikiran Sendiri : "+tabMode.getValueAt(i,11).toString()+"; Mudah Tersinggung : "+tabMode.getValueAt(i,12).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,13).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 1. Perasaan Ansietas (Cemas) : "+e);
                        }
                    }

                    //2. Ketegangan
                    if(!tabMode.getValueAt(i,21).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,21).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Ketegangan\"" +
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
                                        "\"valueString\": \""+("Merasa Tegang : "+tabMode.getValueAt(i,14).toString()+"; Lesu : "+tabMode.getValueAt(i,15).toString()+"; Tak Bisa Istirahat Tenang : "+tabMode.getValueAt(i,16).toString()+"; Mudah Terkejut : "+tabMode.getValueAt(i,17).toString()+"; Mudah Menangis : "+tabMode.getValueAt(i,18).toString()+"; Gemetar : "+tabMode.getValueAt(i,19).toString()+"; Gelisah : "+tabMode.getValueAt(i,20).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,21).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 2. Ketegangan : "+e);
                        }
                    }

                    //3. Ketakutan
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Ketakutan\"" +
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
                                        "\"valueString\": \""+("Takut Pada Gelap : "+tabMode.getValueAt(i,22).toString()+"; Takut Pada Orang Asing : "+tabMode.getValueAt(i,23).toString()+"; Takut Pada Kerumunan Banyak Orang : "+tabMode.getValueAt(i,24).toString()+"; Takut Pada Binatang Besar : "+tabMode.getValueAt(i,25).toString()+"; Takut Pada Keramaian Lalu Lintas : "+tabMode.getValueAt(i,26).toString()+"; Takut Ditinggal Sendiri : "+tabMode.getValueAt(i,27).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,28).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 3. Ketakutan : "+e);
                        }
                    }

                    //4. Gangguan Tidur
                    if(!tabMode.getValueAt(i,36).toString().equals("")){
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gangguan Tidur\"" +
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
                                        "\"valueString\": \""+("Sulit Tidur : "+tabMode.getValueAt(i,29).toString()+"; Terbangun Malam Hari : "+tabMode.getValueAt(i,30).toString()+"; Tidur Tidak Nyenyak : "+tabMode.getValueAt(i,31).toString()+"; Mimpi Buruk : "+tabMode.getValueAt(i,32).toString()+"; Bangun Dengan Lesu : "+tabMode.getValueAt(i,33).toString()+"; Banyak Mengalami Mimpi-mimpi : "+tabMode.getValueAt(i,34).toString()+"; Mimpi Menakutkan : "+tabMode.getValueAt(i,35).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,36).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 4. Gangguan Tidur : "+e);
                        }
                    }

                    //5. Gangguan Kecerdasan
                    if(!tabMode.getValueAt(i,39).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,39).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gangguan Kecerdasan\"" +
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
                                        "\"valueString\": \""+("Sulit Konsentrasi : "+tabMode.getValueAt(i,37).toString()+"; Daya Ingat Buruk : "+tabMode.getValueAt(i,38).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,39).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 5. Gangguan Kecerdasan : "+e);
                        }
                    }

                    //6. Perasaan Depresi
                    if(!tabMode.getValueAt(i,45).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,45).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Perasaan Depresi\"" +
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
                                        "\"valueString\": \""+("Hilangnya Minat : "+tabMode.getValueAt(i,40).toString()+"; Berkurangnya Kesenangan Pada Hobi : "+tabMode.getValueAt(i,41).toString()+"; Sedih : "+tabMode.getValueAt(i,42).toString()+"; Bangun Dini Hari : "+tabMode.getValueAt(i,43).toString()+"; Perasaan Berubah-ubah Sepanjang Hari : "+tabMode.getValueAt(i,44).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,45).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 6. Perasaan Depresi : "+e);
                        }
                    }

                    //7. Gejala Somatik (Otot)
                    if(!tabMode.getValueAt(i,51).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,51).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Somatik (Otot)\"" +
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
                                        "\"valueString\": \""+("Sakit & Nyeri Di Otot-otot : "+tabMode.getValueAt(i,46).toString()+"; Kaku : "+tabMode.getValueAt(i,47).toString()+"; Kedutan Otot : "+tabMode.getValueAt(i,48).toString()+"; Gigi Gemerutuk : "+tabMode.getValueAt(i,49).toString()+"; Suara Tidak Stabil : "+tabMode.getValueAt(i,50).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,51).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 7. Gejala Somatik (Otot) : "+e);
                        }
                    }

                    //8. Gejala Somatik (Sensorik)
                    if(!tabMode.getValueAt(i,57).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,57).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Somatik (Sensorik)\"" +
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
                                        "\"valueString\": \""+("Tinnitus : "+tabMode.getValueAt(i,52).toString()+"; Penglihatan Kabur : "+tabMode.getValueAt(i,53).toString()+"; Muka Merah/Pucat : "+tabMode.getValueAt(i,54).toString()+"; Merasa Lemah : "+tabMode.getValueAt(i,55).toString()+"; Perasaan Ditusuk-tusuk : "+tabMode.getValueAt(i,56).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,57).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 8. Gejala Somatik (Sensorik) : "+e);
                        }
                    }

                    //9. Gejala Kardiovaskular
                    if(!tabMode.getValueAt(i,64).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,64).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Kardiovaskular\"" +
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
                                        "\"valueString\": \""+("Takhikardia : "+tabMode.getValueAt(i,58).toString()+"; Berdebar : "+tabMode.getValueAt(i,59).toString()+"; Nyeri Di Dada : "+tabMode.getValueAt(i,60).toString()+"; Denyut Nadi Mengeras : "+tabMode.getValueAt(i,61).toString()+"; Perasaan Lesu/Lemas Seperti Akan Pingsan : "+tabMode.getValueAt(i,62).toString()+"; Detak Jantung Menghilang (Berhenti Sekejap) : "+tabMode.getValueAt(i,63).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,64).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 9. Gejala Kardiovaskular : "+e);
                        }
                    }

                    //10. Gejala Respiratori
                    if(!tabMode.getValueAt(i,70).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,70).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Respiratori\"" +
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
                                        "\"valueString\": \""+("Merasa Tertekan/Sempit Di Dada : "+tabMode.getValueAt(i,65).toString()+"; Perasaan Tercekik : "+tabMode.getValueAt(i,66).toString()+"; Sering Menarik Napas : "+tabMode.getValueAt(i,67).toString()+"; Napas Pendek/Sesak : "+tabMode.getValueAt(i,68).toString()+"; Bulu-bulu Berdiri : "+tabMode.getValueAt(i,69).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,70).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 10. Gejala Respiratori : "+e);
                        }
                    }

                    //11. Gejala Pencernaan
                    if(!tabMode.getValueAt(i,82).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,82).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Pencernaan\"" +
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
                                        "\"valueString\": \""+("Sulit Menelan : "+tabMode.getValueAt(i,71).toString()+"; Perut Melilit : "+tabMode.getValueAt(i,72).toString()+"; Gangguan Pencernaan : "+tabMode.getValueAt(i,73).toString()+"; Rasa Penuh & Kembung : "+tabMode.getValueAt(i,74).toString()+"; Nyeri Sebelum & Sesudah Makan : "+tabMode.getValueAt(i,75).toString()+"; Perasaan Terbakar Diperut : "+tabMode.getValueAt(i,76).toString()+"; Sukar Buang Air Besar : "+tabMode.getValueAt(i,77).toString()+"; Muntah : "+tabMode.getValueAt(i,78).toString()+"; Buang Air Besar Lembek : "+tabMode.getValueAt(i,79).toString()+"; Kehilangan Berat Badan : "+tabMode.getValueAt(i,80).toString()+"; Mual : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,82).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 11. Gejala Pencernaan : "+e);
                        }
                    }

                    //12. Gejala Urogenital
                    if(!tabMode.getValueAt(i,91).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,91).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Urogenital\"" +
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
                                        "\"valueString\": \""+("Sering Buang Air Kecil : "+tabMode.getValueAt(i,83).toString()+"; Tidak Dapat Menahan Air Seni : "+tabMode.getValueAt(i,84).toString()+"; Menjadi Dingin : "+tabMode.getValueAt(i,85).toString()+"; Manorrhagia : "+tabMode.getValueAt(i,86).toString()+"; Amenorrhoea : "+tabMode.getValueAt(i,87).toString()+"; Ejakulasi Praecocks : "+tabMode.getValueAt(i,88).toString()+"; Ereksi Hilang : "+tabMode.getValueAt(i,89).toString()+"; Impotensi : "+tabMode.getValueAt(i,90).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,91).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 12. Gejala Urogenital : "+e);
                        }
                    }

                    //13. Gejala Otonom
                    if(!tabMode.getValueAt(i,97).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,97).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Gejala Otonom\"" +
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
                                        "\"valueString\": \""+("Mulut Kering : "+tabMode.getValueAt(i,92).toString()+"; Muka Merah : "+tabMode.getValueAt(i,93).toString()+"; Mudah Berkeringat : "+tabMode.getValueAt(i,94).toString()+"; Bulu-bulu Berdiri : "+tabMode.getValueAt(i,95).toString()+"; Sakit Kepala : "+tabMode.getValueAt(i,96).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,97).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 13. Gejala Otonom : "+e);
                        }
                    }

                    //14. Tingkah Laku Pada Wawancara
                    if(!tabMode.getValueAt(i,106).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,106).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Tingkah Laku Pada Wawancara\"" +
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
                                        "\"valueString\": \""+("Gelisah : "+tabMode.getValueAt(i,98).toString()+"; Napas Pendek/Sesak : "+tabMode.getValueAt(i,99).toString()+"; Jari Gemetar : "+tabMode.getValueAt(i,100).toString()+"; Kerut Kening : "+tabMode.getValueAt(i,101).toString()+"; Muka Tegang : "+tabMode.getValueAt(i,102).toString()+"; Tonus Otot Meningkat : "+tabMode.getValueAt(i,103).toString()+"; Tidak Tenang : "+tabMode.getValueAt(i,104).toString()+"; Muka Merah : "+tabMode.getValueAt(i,105).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,106).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi 14. Tingkah Laku Pada Wawancara : "+e);
                        }
                    }

                    //Total Skor
                    if(!tabMode.getValueAt(i,108).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,107).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,108).toString()+"\"," +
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
                                                    "\"code\": \"1231454007\"," +
                                                    "\"display\": \"Hamilton Anxiety Rating Scale\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Total Skor\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,107).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,108).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor : "+e);
                        }
                    }

                    //Keterangan Skor
                    if(!tabMode.getValueAt(i,110).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,110).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Keterangan Skor\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,109).toString().equals("")?"-":tabMode.getValueAt(i,109).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,110).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keterangan Skor : "+e);
                        }
                    }

                    //Petugas
                    if(!tabMode.getValueAt(i,112).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,112).toString()+"\"," +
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
                                            "\"text\": \"Pengkajian Kecemasan Rawat Inap Anak - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,111).toString().equals("")?"-":tabMode.getValueAt(i,111).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,112).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Pengkajian Kecemasan Rawat Inap Anak
                    if(!tabMode.getValueAt(i,13).toString().equals("")&&!tabMode.getValueAt(i,21).toString().equals("")&&!tabMode.getValueAt(i,28).toString().equals("")&&!tabMode.getValueAt(i,36).toString().equals("")&&!tabMode.getValueAt(i,39).toString().equals("")&&!tabMode.getValueAt(i,45).toString().equals("")&&!tabMode.getValueAt(i,51).toString().equals("")&&!tabMode.getValueAt(i,57).toString().equals("")&&!tabMode.getValueAt(i,64).toString().equals("")&&!tabMode.getValueAt(i,70).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,91).toString().equals("")&&!tabMode.getValueAt(i,97).toString().equals("")&&!tabMode.getValueAt(i,106).toString().equals("")&&!tabMode.getValueAt(i,108).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,112).toString().equals("")&&!tabMode.getValueAt(i,113).toString().equals("")){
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
                                        "\"id\": \""+tabMode.getValueAt(i,113).toString()+"\"," +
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
                                        "\"title\": \"Pengkajian Kecemasan Rawat Inap Anak\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Gejala Psikis\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,13).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,21).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,28).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,36).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,39).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,45).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Gejala Somatik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,51).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,57).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,64).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,70).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,91).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Gejala Otonom dan Perilaku\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,97).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,106).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Hasil Penilaian\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,108).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,112).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,113).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Pengkajian Kecemasan Rawat Inap Anak : "+e);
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
