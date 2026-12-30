package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionLevelKecemasanRanapAnak extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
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
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),rsdata.getString("id_encounter"),rsdata.getString("nama"),
                        rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),rsdata.getString("cemas"),rsdata.getString("firasat_buruk"),rsdata.getString("takut_pikiran_sendiri"),rsdata.getString("mudah_tersinggung"),
                        rsdata.getString("id_observation_ansietas"),rsdata.getString("merasa_tegang"),rsdata.getString("lesu"),rsdata.getString("tak_bisa_istirahat_tenang"),rsdata.getString("mudah_terkejut"),
                        rsdata.getString("mudah_menangis"),rsdata.getString("gemetar"),rsdata.getString("gelisah"),rsdata.getString("id_observation_ketegangan"),rsdata.getString("takut_pada_gelap"),
                        rsdata.getString("takut_pada_orangasing"),rsdata.getString("takut_pada_kerumunan_banyak_orang"),rsdata.getString("takut_pada_binatang_besar"),
                        rsdata.getString("takut_pada_keramaian_lalu_lintas"),rsdata.getString("takut_ditinggal_sendiri"),rsdata.getString("id_observation_ketakutan"),rsdata.getString("sulit_tidur"),
                        rsdata.getString("terbangun_malam_hari"),rsdata.getString("tidur_tidak_nyeyak"),rsdata.getString("mimpi_buruk"),rsdata.getString("bangun_dengan_lesu"),rsdata.getString("banyak_mengalami_mimpi"),
                        rsdata.getString("mimpi_menakutkan"),rsdata.getString("id_observation_tidur"),rsdata.getString("sulit_konsentrasi"),rsdata.getString("daya_ingat_buruk"),
                        rsdata.getString("id_observation_kecerdasan"),rsdata.getString("hilangnya_minat"),rsdata.getString("berkurangnya_kesenangan_pada_hobi"),rsdata.getString("sedih"),
                        rsdata.getString("bangun_dini_hari"),rsdata.getString("perasaan_berubah"),rsdata.getString("id_observation_depresi"),rsdata.getString("sakit_nyeri_di_otot"),rsdata.getString("kaku"),
                        rsdata.getString("kedutan_otot"),rsdata.getString("gigi_gemerutuk"),rsdata.getString("suara_tidak_stabil"),rsdata.getString("id_observation_somatik_otot"),rsdata.getString("tinnitus"),
                        rsdata.getString("penglihatan_kabur"),rsdata.getString("muka_merah_gejala_somatic"),rsdata.getString("merasa_lemah"),rsdata.getString("perasaan_ditusuk"),
                        rsdata.getString("id_observation_somatik_sensorik"),rsdata.getString("takhikardia"),rsdata.getString("berdebar"),rsdata.getString("nyeri_di_dada"),rsdata.getString("denyut_nadi_mengeras"),
                        rsdata.getString("perasaan_lesu"),rsdata.getString("detak_jantung_menghilang"),rsdata.getString("id_observation_kardiovaskular"),rsdata.getString("merasa_tertekan"),
                        rsdata.getString("perasaan_tercekik"),rsdata.getString("sering_menarik_napas"),rsdata.getString("napas_pendek"),rsdata.getString("bulu_berdiri"),rsdata.getString("id_observation_respiratori"),
                        rsdata.getString("sulit_menelan"),rsdata.getString("perut_melilit"),rsdata.getString("ganguan_pencernaan"),rsdata.getString("rasa_kembung"),rsdata.getString("nyeri_makan"),
                        rsdata.getString("terbakar_perut"),rsdata.getString("sukar_bab"),rsdata.getString("muntah"),rsdata.getString("bab_lembek"),rsdata.getString("kehilangan_bb"),rsdata.getString("mual"),
                        rsdata.getString("id_observation_pencernaan"),rsdata.getString("sering_bak"),rsdata.getString("tidak_bisa_menahan_kencing"),rsdata.getString("menjadi_dingin"),rsdata.getString("manorrhagia"),
                        rsdata.getString("amenorrhoea"),rsdata.getString("ejakulasi_praecocks"),rsdata.getString("ereksi_hilang"),rsdata.getString("impotensi"),rsdata.getString("id_observation_urogenital"),
                        rsdata.getString("mulut_kering"),rsdata.getString("muka_merah_gejala_otonom"),rsdata.getString("mudah_berkeringat"),rsdata.getString("bulu_berdiri_gejala_otonom"),rsdata.getString("sakit_kepala"),
                        rsdata.getString("id_observation_otonom"),rsdata.getString("gelisah_wawancara"),rsdata.getString("napas_pendek_wawancara"),rsdata.getString("jari_gemetar"),rsdata.getString("kerut_kening"),
                        rsdata.getString("muka_tegang"),rsdata.getString("tonus_meningkat"),rsdata.getString("tidak_tenang"),rsdata.getString("muka_merah_wawancara"),rsdata.getString("id_observation_wawancara"),
                        rsdata.getString("total_skor"),rsdata.getString("id_observation_total"),rsdata.getString("keterangan_skor"),rsdata.getString("id_observation_keterangan"),rsdata.getString("nip"),
                        rsdata.getString("id_observation_petugas"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Kecemasan Rawat Inap Anak : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //1. Perasaan Ansietas (Cemas)
                if(baris[13].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Cemas : "+baris[9].toString()+"; Firasat Buruk : "+baris[10].toString()+"; Takut Akan Pikiran Sendiri : "+baris[11].toString()+"; Mudah Tersinggung : "+baris[12].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ansietas=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[13]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 1. Perasaan Ansietas (Cemas) : "+e);
                    }
                }

                //2. Ketegangan
                if(baris[21].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merasa Tegang : "+baris[14].toString()+"; Lesu : "+baris[15].toString()+"; Tak Bisa Istirahat Tenang : "+baris[16].toString()+"; Mudah Terkejut : "+baris[17].toString()+"; Mudah Menangis : "+baris[18].toString()+"; Gemetar : "+baris[19].toString()+"; Gelisah : "+baris[20].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ketegangan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[21]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 2. Ketegangan : "+e);
                    }
                }

                //3. Ketakutan
                if(baris[28].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Takut Pada Gelap : "+baris[22].toString()+"; Takut Pada Orang Asing : "+baris[23].toString()+"; Takut Pada Kerumunan Banyak Orang : "+baris[24].toString()+"; Takut Pada Binatang Besar : "+baris[25].toString()+"; Takut Pada Keramaian Lalu Lintas : "+baris[26].toString()+"; Takut Ditinggal Sendiri : "+baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_ketakutan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 3. Ketakutan : "+e);
                    }
                }

                //4. Gangguan Tidur
                if(baris[36].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Tidur : "+baris[29].toString()+"; Terbangun Malam Hari : "+baris[30].toString()+"; Tidur Tidak Nyenyak : "+baris[31].toString()+"; Mimpi Buruk : "+baris[32].toString()+"; Bangun Dengan Lesu : "+baris[33].toString()+"; Banyak Mengalami Mimpi-mimpi : "+baris[34].toString()+"; Mimpi Menakutkan : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_tidur=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 4. Gangguan Tidur : "+e);
                    }
                }

                //5. Gangguan Kecerdasan
                if(baris[39].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Konsentrasi : "+baris[37].toString()+"; Daya Ingat Buruk : "+baris[38].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_kecerdasan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 5. Gangguan Kecerdasan : "+e);
                    }
                }

                //6. Perasaan Depresi
                if(baris[45].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hilangnya Minat : "+baris[40].toString()+"; Berkurangnya Kesenangan Pada Hobi : "+baris[41].toString()+"; Sedih : "+baris[42].toString()+"; Bangun Dini Hari : "+baris[43].toString()+"; Perasaan Berubah-ubah Sepanjang Hari : "+baris[44].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_depresi=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[45]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 6. Perasaan Depresi : "+e);
                    }
                }

                //7. Gejala Somatik (Otot)
                if(baris[51].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sakit & Nyeri Di Otot-otot : "+baris[46].toString()+"; Kaku : "+baris[47].toString()+"; Kedutan Otot : "+baris[48].toString()+"; Gigi Gemerutuk : "+baris[49].toString()+"; Suara Tidak Stabil : "+baris[50].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_somatik_otot=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[51]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 7. Gejala Somatik (Otot) : "+e);
                    }
                }

                //8. Gejala Somatik (Sensorik)
                if(baris[57].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tinnitus : "+baris[52].toString()+"; Penglihatan Kabur : "+baris[53].toString()+"; Muka Merah/Pucat : "+baris[54].toString()+"; Merasa Lemah : "+baris[55].toString()+"; Perasaan Ditusuk-tusuk : "+baris[56].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_somatik_sensorik=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[57]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 8. Gejala Somatik (Sensorik) : "+e);
                    }
                }

                //9. Gejala Kardiovaskular
                if(baris[64].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Takhikardia : "+baris[58].toString()+"; Berdebar : "+baris[59].toString()+"; Nyeri Di Dada : "+baris[60].toString()+"; Denyut Nadi Mengeras : "+baris[61].toString()+"; Perasaan Lesu/Lemas Seperti Akan Pingsan : "+baris[62].toString()+"; Detak Jantung Menghilang (Berhenti Sekejap) : "+baris[63].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_kardiovaskular=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[64]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 9. Gejala Kardiovaskular : "+e);
                    }
                }

                //10. Gejala Respiratori
                if(baris[70].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merasa Tertekan/Sempit Di Dada : "+baris[65].toString()+"; Perasaan Tercekik : "+baris[66].toString()+"; Sering Menarik Napas : "+baris[67].toString()+"; Napas Pendek/Sesak : "+baris[68].toString()+"; Bulu-bulu Berdiri : "+baris[69].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_respiratori=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[70]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 10. Gejala Respiratori : "+e);
                    }
                }

                //11. Gejala Pencernaan
                if(baris[82].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Menelan : "+baris[71].toString()+"; Perut Melilit : "+baris[72].toString()+"; Gangguan Pencernaan : "+baris[73].toString()+"; Rasa Penuh & Kembung : "+baris[74].toString()+"; Nyeri Sebelum & Sesudah Makan : "+baris[75].toString()+"; Perasaan Terbakar Diperut : "+baris[76].toString()+"; Sukar Buang Air Besar : "+baris[77].toString()+"; Muntah : "+baris[78].toString()+"; Buang Air Besar Lembek : "+baris[79].toString()+"; Kehilangan Berat Badan : "+baris[80].toString()+"; Mual : "+baris[81].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_pencernaan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[82]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 11. Gejala Pencernaan : "+e);
                    }
                }

                //12. Gejala Urogenital
                if(baris[91].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sering Buang Air Kecil : "+baris[83].toString()+"; Tidak Dapat Menahan Air Seni : "+baris[84].toString()+"; Menjadi Dingin : "+baris[85].toString()+"; Manorrhagia : "+baris[86].toString()+"; Amenorrhoea : "+baris[87].toString()+"; Ejakulasi Praecocks : "+baris[88].toString()+"; Ereksi Hilang : "+baris[89].toString()+"; Impotensi : "+baris[90].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_urogenital=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[91]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 12. Gejala Urogenital : "+e);
                    }
                }

                //13. Gejala Otonom
                if(baris[97].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mulut Kering : "+baris[92].toString()+"; Muka Merah : "+baris[93].toString()+"; Mudah Berkeringat : "+baris[94].toString()+"; Bulu-bulu Berdiri : "+baris[95].toString()+"; Sakit Kepala : "+baris[96].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_otonom=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[97]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 13. Gejala Otonom : "+e);
                    }
                }

                //14. Tingkah Laku Pada Wawancara
                if(baris[106].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gelisah : "+baris[98].toString()+"; Napas Pendek/Sesak : "+baris[99].toString()+"; Jari Gemetar : "+baris[100].toString()+"; Kerut Kening : "+baris[101].toString()+"; Muka Tegang : "+baris[102].toString()+"; Tonus Otot Meningkat : "+baris[103].toString()+"; Tidak Tenang : "+baris[104].toString()+"; Muka Merah : "+baris[105].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_wawancara=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[106]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi 14. Tingkah Laku Pada Wawancara : "+e);
                    }
                }

                //Total Skor
                if(baris[108].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[107].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_total=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[108]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Total Skor : "+e);
                    }
                }

                //Keterangan Skor
                if(baris[110].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[109].toString().equals("")?"-":baris[109].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_keterangan=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[110]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keterangan Skor : "+e);
                    }
                }

                //Petugas
                if(baris[112].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[111].toString().equals("")?"-":baris[111].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_level_kecemasan_ranap_anak","no_rawat=? and tanggal=?","id_observation_petugas=?",3,new String[]{
                                    response.asText(),baris[1].toString(),baris[8].toString()
                                })==true){
                                baris[112]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Petugas : "+e);
                    }
                }

                //Composition Pengkajian Kecemasan Rawat Inap Anak
                if(!baris[13].toString().equals("")&&!baris[21].toString().equals("")&&!baris[28].toString().equals("")&&!baris[36].toString().equals("")&&!baris[39].toString().equals("")&&!baris[45].toString().equals("")&&!baris[51].toString().equals("")&&!baris[57].toString().equals("")&&!baris[64].toString().equals("")&&!baris[70].toString().equals("")&&!baris[82].toString().equals("")&&!baris[91].toString().equals("")&&!baris[97].toString().equals("")&&!baris[106].toString().equals("")&&!baris[108].toString().equals("")&&!baris[110].toString().equals("")&&!baris[112].toString().equals("")&&baris[113].toString().equals("")){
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pengkajian Kecemasan Rawat Inap Anak\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Gejala Psikis\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[45].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Gejala Somatik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[51].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[64].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[70].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[82].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[91].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Gejala Otonom dan Perilaku\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[97].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[106].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Hasil Penilaian\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[108].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[110].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Petugas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}" +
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
                                response.asText(),baris[1].toString(),baris[8].toString()
                            })==true){
                                baris[113]=response.asText();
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

    @Override
    protected void ubah(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();

                //1. Perasaan Ansietas (Cemas)
                if(!baris[13].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[13].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Cemas : "+baris[9].toString()+"; Firasat Buruk : "+baris[10].toString()+"; Takut Akan Pikiran Sendiri : "+baris[11].toString()+"; Mudah Tersinggung : "+baris[12].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[13].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 1. Perasaan Ansietas (Cemas) : "+e);
                    }
                }

                //2. Ketegangan
                if(!baris[21].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[21].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merasa Tegang : "+baris[14].toString()+"; Lesu : "+baris[15].toString()+"; Tak Bisa Istirahat Tenang : "+baris[16].toString()+"; Mudah Terkejut : "+baris[17].toString()+"; Mudah Menangis : "+baris[18].toString()+"; Gemetar : "+baris[19].toString()+"; Gelisah : "+baris[20].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[21].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 2. Ketegangan : "+e);
                    }
                }

                //3. Ketakutan
                if(!baris[28].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[28].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Takut Pada Gelap : "+baris[22].toString()+"; Takut Pada Orang Asing : "+baris[23].toString()+"; Takut Pada Kerumunan Banyak Orang : "+baris[24].toString()+"; Takut Pada Binatang Besar : "+baris[25].toString()+"; Takut Pada Keramaian Lalu Lintas : "+baris[26].toString()+"; Takut Ditinggal Sendiri : "+baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 3. Ketakutan : "+e);
                    }
                }

                //4. Gangguan Tidur
                if(!baris[36].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[36].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Tidur : "+baris[29].toString()+"; Terbangun Malam Hari : "+baris[30].toString()+"; Tidur Tidak Nyenyak : "+baris[31].toString()+"; Mimpi Buruk : "+baris[32].toString()+"; Bangun Dengan Lesu : "+baris[33].toString()+"; Banyak Mengalami Mimpi-mimpi : "+baris[34].toString()+"; Mimpi Menakutkan : "+baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 4. Gangguan Tidur : "+e);
                    }
                }

                //5. Gangguan Kecerdasan
                if(!baris[39].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[39].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Konsentrasi : "+baris[37].toString()+"; Daya Ingat Buruk : "+baris[38].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 5. Gangguan Kecerdasan : "+e);
                    }
                }

                //6. Perasaan Depresi
                if(!baris[45].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[45].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Hilangnya Minat : "+baris[40].toString()+"; Berkurangnya Kesenangan Pada Hobi : "+baris[41].toString()+"; Sedih : "+baris[42].toString()+"; Bangun Dini Hari : "+baris[43].toString()+"; Perasaan Berubah-ubah Sepanjang Hari : "+baris[44].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[45].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 6. Perasaan Depresi : "+e);
                    }
                }

                //7. Gejala Somatik (Otot)
                if(!baris[51].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[51].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sakit & Nyeri Di Otot-otot : "+baris[46].toString()+"; Kaku : "+baris[47].toString()+"; Kedutan Otot : "+baris[48].toString()+"; Gigi Gemerutuk : "+baris[49].toString()+"; Suara Tidak Stabil : "+baris[50].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[51].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 7. Gejala Somatik (Otot) : "+e);
                    }
                }

                //8. Gejala Somatik (Sensorik)
                if(!baris[57].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[57].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Tinnitus : "+baris[52].toString()+"; Penglihatan Kabur : "+baris[53].toString()+"; Muka Merah/Pucat : "+baris[54].toString()+"; Merasa Lemah : "+baris[55].toString()+"; Perasaan Ditusuk-tusuk : "+baris[56].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[57].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 8. Gejala Somatik (Sensorik) : "+e);
                    }
                }

                //9. Gejala Kardiovaskular
                if(!baris[64].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[64].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Takhikardia : "+baris[58].toString()+"; Berdebar : "+baris[59].toString()+"; Nyeri Di Dada : "+baris[60].toString()+"; Denyut Nadi Mengeras : "+baris[61].toString()+"; Perasaan Lesu/Lemas Seperti Akan Pingsan : "+baris[62].toString()+"; Detak Jantung Menghilang (Berhenti Sekejap) : "+baris[63].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[64].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 9. Gejala Kardiovaskular : "+e);
                    }
                }

                //10. Gejala Respiratori
                if(!baris[70].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[70].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Merasa Tertekan/Sempit Di Dada : "+baris[65].toString()+"; Perasaan Tercekik : "+baris[66].toString()+"; Sering Menarik Napas : "+baris[67].toString()+"; Napas Pendek/Sesak : "+baris[68].toString()+"; Bulu-bulu Berdiri : "+baris[69].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[70].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 10. Gejala Respiratori : "+e);
                    }
                }

                //11. Gejala Pencernaan
                if(!baris[82].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[82].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sulit Menelan : "+baris[71].toString()+"; Perut Melilit : "+baris[72].toString()+"; Gangguan Pencernaan : "+baris[73].toString()+"; Rasa Penuh & Kembung : "+baris[74].toString()+"; Nyeri Sebelum & Sesudah Makan : "+baris[75].toString()+"; Perasaan Terbakar Diperut : "+baris[76].toString()+"; Sukar Buang Air Besar : "+baris[77].toString()+"; Muntah : "+baris[78].toString()+"; Buang Air Besar Lembek : "+baris[79].toString()+"; Kehilangan Berat Badan : "+baris[80].toString()+"; Mual : "+baris[81].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[82].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 11. Gejala Pencernaan : "+e);
                    }
                }

                //12. Gejala Urogenital
                if(!baris[91].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[91].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Sering Buang Air Kecil : "+baris[83].toString()+"; Tidak Dapat Menahan Air Seni : "+baris[84].toString()+"; Menjadi Dingin : "+baris[85].toString()+"; Manorrhagia : "+baris[86].toString()+"; Amenorrhoea : "+baris[87].toString()+"; Ejakulasi Praecocks : "+baris[88].toString()+"; Ereksi Hilang : "+baris[89].toString()+"; Impotensi : "+baris[90].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[91].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 12. Gejala Urogenital : "+e);
                    }
                }

                //13. Gejala Otonom
                if(!baris[97].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[97].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Mulut Kering : "+baris[92].toString()+"; Muka Merah : "+baris[93].toString()+"; Mudah Berkeringat : "+baris[94].toString()+"; Bulu-bulu Berdiri : "+baris[95].toString()+"; Sakit Kepala : "+baris[96].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[97].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 13. Gejala Otonom : "+e);
                    }
                }

                //14. Tingkah Laku Pada Wawancara
                if(!baris[106].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[106].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+("Gelisah : "+baris[98].toString()+"; Napas Pendek/Sesak : "+baris[99].toString()+"; Jari Gemetar : "+baris[100].toString()+"; Kerut Kening : "+baris[101].toString()+"; Muka Tegang : "+baris[102].toString()+"; Tonus Otot Meningkat : "+baris[103].toString()+"; Tidak Tenang : "+baris[104].toString()+"; Muka Merah : "+baris[105].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[106].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi 14. Tingkah Laku Pada Wawancara : "+e);
                    }
                }

                //Total Skor
                if(!baris[108].toString().equals("")&&!SatuSehatNilai.bulat(baris[107].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[108].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueInteger\": " + SatuSehatNilai.bulat(baris[107].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[108].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Total Skor : "+e);
                    }
                }

                //Keterangan Skor
                if(!baris[110].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[110].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[109].toString().equals("")?"-":baris[109].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[110].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keterangan Skor : "+e);
                    }
                }

                //Petugas
                if(!baris[112].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[112].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+((baris[111].toString().equals("")?"-":baris[111].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[112].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Petugas : "+e);
                    }
                }

                //Composition Pengkajian Kecemasan Rawat Inap Anak
                if(!baris[13].toString().equals("")&&!baris[21].toString().equals("")&&!baris[28].toString().equals("")&&!baris[36].toString().equals("")&&!baris[39].toString().equals("")&&!baris[45].toString().equals("")&&!baris[51].toString().equals("")&&!baris[57].toString().equals("")&&!baris[64].toString().equals("")&&!baris[70].toString().equals("")&&!baris[82].toString().equals("")&&!baris[91].toString().equals("")&&!baris[97].toString().equals("")&&!baris[106].toString().equals("")&&!baris[108].toString().equals("")&&!baris[110].toString().equals("")&&!baris[112].toString().equals("")&&!baris[113].toString().equals("")){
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
                                    "\"id\": \""+baris[113].toString()+"\"," +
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"author\": [" +
                                        "{" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                    "]," +
                                    "\"date\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"title\": \"Pengkajian Kecemasan Rawat Inap Anak\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Gejala Psikis\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[13].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[21].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[45].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Gejala Somatik\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[51].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[64].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[70].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[82].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[91].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Gejala Otonom dan Perilaku\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[97].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[106].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Hasil Penilaian\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[108].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[110].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Petugas\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[113].toString());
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
