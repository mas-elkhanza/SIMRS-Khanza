package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionBayiBaruLahir extends Composition {
    public CompositionBayiBaruLahir() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","No.RM Ibu","Penyakit Diderita Ibu","Ket. Penyakit Diderita Ibu","ID Observation Penyakit Ibu","Obat Dikonsumsi Selama Kehamilan","ID Observation Obat Kehamilan",
                "Perawatan Antenatal","Ket. Perawatan Antenatal","Terdaftar eKohort","Ket. Terdaftar eKohort","ID Observation Antenatal","Penyulit Kehamilan","Ket. Penyulit Kehamilan","ID Observation Penyulit Kehamilan","Alergi","ID Observation Alergi","Ket. Lainnya Riwayat Maternal","ID Observation Maternal Lain",
                "Umur Kehamilan","Kehamilan","Ket. Kehamilan","Urutan Kehamilan","ID Observation Kehamilan","Jam Ketuban Pecah","Menit Ketuban Pecah","Jumlah Air Ketuban","Warna Air Ketuban","Bau Air Ketuban","Letak Bayi","ID Observation Ketuban","Macam Persalinan","Ket. Macam Persalinan","Indikasi Persalinan Operatif",
                "Ket. Indikasi Persalinan Operatif","Lama Gawat Janin","Obat Selama Persalinan","Berat Placenta","Kelainan Placenta","Ket. Lainnya Riwayat Persalinan","ID Observation Persalinan","APGAR F1","APGAR U1","APGAR T1","APGAR R1","APGAR W1","APGAR Nilai 1","ID Observation APGAR 1","APGAR F5","APGAR U5","APGAR T5","APGAR R5",
                "APGAR W5","APGAR Nilai 5","ID Observation APGAR 5","APGAR F10","APGAR U10","APGAR T10","APGAR R10","APGAR W10","APGAR Nilai 10","ID Observation APGAR 10","BB Lahir","ID Observation BB Lahir","Panjang Badan","ID Observation PB Lahir","Lingkar Kepala","ID Observation LK Lahir","Lingkar Dada","ID Observation LD Lahir",
                "Resusitasi Saat Lahir","Ket. Resusitasi Saat Lahir","Obat Diberikan Saat Lahir","Ket. Lainnya Keadaan Bayi","ID Observation Keadaan Bayi","Kondisi Umum","Ket. Kondisi Umum","Kulit","Ket. Kulit","Kepala","Ket. Kepala","Leher","Ket. Leher","Mata","Ket. Mata","Hidung","Ket. Hidung","Telinga","Ket. Telinga","ID Observation Fisik 1",
                "Dada","Ket. Dada","Paru","Ket. Paru","Jantung","Ket. Jantung","Perut","Ket. Perut","Tali Pusat","Ket. Tali Pusat","Alat Kelamin","Ket. Alat Kelamin","Ruas Tulang Belakang","Ket. Ruas Tulang Belakang","Extrimitas","Ket. Extrimitas","Anus","Ket. Anus","Refleks","Ket. Refleks","Denyut Femoral/Radial",
                "Ket. Denyut Femoral/Radial","ID Observation Fisik 2","Pemeriksaan Fisik Lainnya","ID Observation Fisik Lainnya","Pemeriksaan Penunjang","ID Observation Penunjang","Diagnosa","ID Condition Diagnosa","Tatalaksana","ID Careplan Tatalaksana","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_bayi_baru_lahir.tanggal,"+
               "penilaian_bayi_baru_lahir.no_rkm_medis_ibu,penilaian_bayi_baru_lahir.penyakit_diderita_ibu,penilaian_bayi_baru_lahir.keterangan_penyakit_diderita_ibu,penilaian_bayi_baru_lahir.id_observation_penyakit_ibu,"+
               "penilaian_bayi_baru_lahir.obat_dikonsumsi_selama_kehamilan,penilaian_bayi_baru_lahir.id_observation_obat_kehamilan,penilaian_bayi_baru_lahir.perawatan_antenatal,penilaian_bayi_baru_lahir.keterangan_perawatan_antenatal,"+
               "penilaian_bayi_baru_lahir.terdaftar_ekohort,penilaian_bayi_baru_lahir.keterangan_terdaftar_ekohort,penilaian_bayi_baru_lahir.id_observation_antenatal,penilaian_bayi_baru_lahir.penyulit_kehamilan,"+
               "penilaian_bayi_baru_lahir.keterangan_penyulit_kehamilan,penilaian_bayi_baru_lahir.id_observation_penyulit_kehamilan,penilaian_bayi_baru_lahir.alergi,penilaian_bayi_baru_lahir.id_observation_alergi,"+
               "penilaian_bayi_baru_lahir.keterangan_lainnya_riwayat_maternal,penilaian_bayi_baru_lahir.id_observation_maternal_lain,penilaian_bayi_baru_lahir.umur_kehamilan,penilaian_bayi_baru_lahir.kehamilan,"+
               "penilaian_bayi_baru_lahir.keterangan_kehamilan,penilaian_bayi_baru_lahir.urutan_kehamilan,penilaian_bayi_baru_lahir.id_observation_kehamilan,penilaian_bayi_baru_lahir.jam_ketuban_pecah,"+
               "penilaian_bayi_baru_lahir.menit_ketuban_pecah,penilaian_bayi_baru_lahir.jumlah_air_ketuban,penilaian_bayi_baru_lahir.warna_air_ketuban,penilaian_bayi_baru_lahir.bau_air_ketuban,"+
               "penilaian_bayi_baru_lahir.letak_bayi,penilaian_bayi_baru_lahir.id_observation_ketuban,penilaian_bayi_baru_lahir.macam_persalinan,penilaian_bayi_baru_lahir.keterangan_macam_persalinan,"+
               "penilaian_bayi_baru_lahir.indikasi_persalinan_operatif,penilaian_bayi_baru_lahir.keterangan_indikasi_persalinan_operatif,penilaian_bayi_baru_lahir.lama_gawat_janin,penilaian_bayi_baru_lahir.obat_selama_persalinan,"+
               "penilaian_bayi_baru_lahir.berat_placenta,penilaian_bayi_baru_lahir.kelainan_placenta,penilaian_bayi_baru_lahir.keterangan_lainnya_riwayat_persalinan,penilaian_bayi_baru_lahir.id_observation_persalinan,"+
               "penilaian_bayi_baru_lahir.f1,penilaian_bayi_baru_lahir.u1,penilaian_bayi_baru_lahir.t1,penilaian_bayi_baru_lahir.r1,penilaian_bayi_baru_lahir.w1,penilaian_bayi_baru_lahir.n1,"+
               "penilaian_bayi_baru_lahir.id_observation_apgar_1,penilaian_bayi_baru_lahir.f5,penilaian_bayi_baru_lahir.u5,penilaian_bayi_baru_lahir.t5,penilaian_bayi_baru_lahir.r5,penilaian_bayi_baru_lahir.w5,"+
               "penilaian_bayi_baru_lahir.n5,penilaian_bayi_baru_lahir.id_observation_apgar_5,penilaian_bayi_baru_lahir.f10,penilaian_bayi_baru_lahir.u10,penilaian_bayi_baru_lahir.t10,penilaian_bayi_baru_lahir.r10,"+
               "penilaian_bayi_baru_lahir.w10,penilaian_bayi_baru_lahir.n10,penilaian_bayi_baru_lahir.id_observation_apgar_10,penilaian_bayi_baru_lahir.bblahir,penilaian_bayi_baru_lahir.id_observation_bb_lahir,"+
               "penilaian_bayi_baru_lahir.panjang_badan,penilaian_bayi_baru_lahir.id_observation_pb_lahir,penilaian_bayi_baru_lahir.lingkar_kepala,penilaian_bayi_baru_lahir.id_observation_lk_lahir,penilaian_bayi_baru_lahir.lingkar_dada,"+
               "penilaian_bayi_baru_lahir.id_observation_ld_lahir,penilaian_bayi_baru_lahir.resusitasi_saat_lahir,penilaian_bayi_baru_lahir.keterangan_resusitasi_saat_lahir,penilaian_bayi_baru_lahir.obat_diberikan_saat_lahir,"+
               "penilaian_bayi_baru_lahir.keterangan_lainnya_keadaan_bayi,penilaian_bayi_baru_lahir.id_observation_keadaan_bayi,penilaian_bayi_baru_lahir.kondisi_umum,penilaian_bayi_baru_lahir.keterangan_kondisi_umum,"+
               "penilaian_bayi_baru_lahir.kulit,penilaian_bayi_baru_lahir.keterangan_kulit,penilaian_bayi_baru_lahir.kepala,penilaian_bayi_baru_lahir.keterangan_kepala,"+
               "penilaian_bayi_baru_lahir.leher,penilaian_bayi_baru_lahir.keterangan_leher,penilaian_bayi_baru_lahir.mata,penilaian_bayi_baru_lahir.keterangan_mata,"+
               "penilaian_bayi_baru_lahir.hidung,penilaian_bayi_baru_lahir.keterangan_hidung,penilaian_bayi_baru_lahir.telinga,penilaian_bayi_baru_lahir.keterangan_telinga,"+
               "penilaian_bayi_baru_lahir.id_observation_fisik_1,penilaian_bayi_baru_lahir.dada,penilaian_bayi_baru_lahir.keterangan_dada,penilaian_bayi_baru_lahir.paru,"+
               "penilaian_bayi_baru_lahir.keterangan_paru,penilaian_bayi_baru_lahir.jantung,penilaian_bayi_baru_lahir.keterangan_jantung,penilaian_bayi_baru_lahir.perut,"+
               "penilaian_bayi_baru_lahir.keterangan_perut,penilaian_bayi_baru_lahir.tali_pusat,penilaian_bayi_baru_lahir.keterangan_tali_pusat,penilaian_bayi_baru_lahir.alat_kelamin,"+
               "penilaian_bayi_baru_lahir.keterangan_alat_kelamin,penilaian_bayi_baru_lahir.ruas_tulang_belakang,penilaian_bayi_baru_lahir.keterangan_ruas_tulang_belakang,penilaian_bayi_baru_lahir.extrimitas,"+
               "penilaian_bayi_baru_lahir.keterangan_extrimitas,penilaian_bayi_baru_lahir.anus,penilaian_bayi_baru_lahir.keterangan_anus,penilaian_bayi_baru_lahir.refleks,"+
               "penilaian_bayi_baru_lahir.keterangan_refleks,penilaian_bayi_baru_lahir.denyut_femoral,penilaian_bayi_baru_lahir.keterangan_denyut_femoral,penilaian_bayi_baru_lahir.id_observation_fisik_2,"+
               "penilaian_bayi_baru_lahir.pemeriksaan_fisik_lainnya,penilaian_bayi_baru_lahir.id_observation_fisik_lainnya,penilaian_bayi_baru_lahir.pemeriksaan_penunjang,penilaian_bayi_baru_lahir.id_observation_penunjang,"+
               "penilaian_bayi_baru_lahir.diagnosa,penilaian_bayi_baru_lahir.id_condition_diagnosa,penilaian_bayi_baru_lahir.tatalaksana,penilaian_bayi_baru_lahir.id_careplan_tatalaksana,"+
               "penilaian_bayi_baru_lahir.id_composition "+
               "from reg_periksa inner join penilaian_bayi_baru_lahir on reg_periksa.no_rawat=penilaian_bayi_baru_lahir.no_rawat inner join pegawai on penilaian_bayi_baru_lahir.kd_dokter=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_bayi_baru_lahir.tanggal between ? and ? "+
               "and penilaian_bayi_baru_lahir.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),rs.getString("ktppraktisi"),
                        rs.getString("tanggal"),rs.getString("no_rkm_medis_ibu"),rs.getString("penyakit_diderita_ibu"),rs.getString("keterangan_penyakit_diderita_ibu"),rs.getString("id_observation_penyakit_ibu"),
                        rs.getString("obat_dikonsumsi_selama_kehamilan"),rs.getString("id_observation_obat_kehamilan"),rs.getString("perawatan_antenatal"),rs.getString("keterangan_perawatan_antenatal"),
                        rs.getString("terdaftar_ekohort"),rs.getString("keterangan_terdaftar_ekohort"),rs.getString("id_observation_antenatal"),rs.getString("penyulit_kehamilan"),
                        rs.getString("keterangan_penyulit_kehamilan"),rs.getString("id_observation_penyulit_kehamilan"),rs.getString("alergi"),rs.getString("id_observation_alergi"),
                        rs.getString("keterangan_lainnya_riwayat_maternal"),rs.getString("id_observation_maternal_lain"),rs.getString("umur_kehamilan"),rs.getString("kehamilan"),
                        rs.getString("keterangan_kehamilan"),rs.getString("urutan_kehamilan"),rs.getString("id_observation_kehamilan"),rs.getString("jam_ketuban_pecah"),
                        rs.getString("menit_ketuban_pecah"),rs.getString("jumlah_air_ketuban"),rs.getString("warna_air_ketuban"),rs.getString("bau_air_ketuban"),
                        rs.getString("letak_bayi"),rs.getString("id_observation_ketuban"),rs.getString("macam_persalinan"),rs.getString("keterangan_macam_persalinan"),
                        rs.getString("indikasi_persalinan_operatif"),rs.getString("keterangan_indikasi_persalinan_operatif"),rs.getString("lama_gawat_janin"),rs.getString("obat_selama_persalinan"),
                        rs.getString("berat_placenta"),rs.getString("kelainan_placenta"),rs.getString("keterangan_lainnya_riwayat_persalinan"),rs.getString("id_observation_persalinan"),
                        rs.getString("f1"),rs.getString("u1"),rs.getString("t1"),rs.getString("r1"),rs.getString("w1"),rs.getString("n1"),rs.getString("id_observation_apgar_1"),rs.getString("f5"),
                        rs.getString("u5"),rs.getString("t5"),rs.getString("r5"),rs.getString("w5"),rs.getString("n5"),rs.getString("id_observation_apgar_5"),rs.getString("f10"),rs.getString("u10"),
                        rs.getString("t10"),rs.getString("r10"),rs.getString("w10"),rs.getString("n10"),rs.getString("id_observation_apgar_10"),rs.getString("bblahir"),rs.getString("id_observation_bb_lahir"),
                        rs.getString("panjang_badan"),rs.getString("id_observation_pb_lahir"),rs.getString("lingkar_kepala"),rs.getString("id_observation_lk_lahir"),rs.getString("lingkar_dada"),
                        rs.getString("id_observation_ld_lahir"),rs.getString("resusitasi_saat_lahir"),rs.getString("keterangan_resusitasi_saat_lahir"),rs.getString("obat_diberikan_saat_lahir"),
                        rs.getString("keterangan_lainnya_keadaan_bayi"),rs.getString("id_observation_keadaan_bayi"),rs.getString("kondisi_umum"),rs.getString("keterangan_kondisi_umum"),
                        rs.getString("kulit"),rs.getString("keterangan_kulit"),rs.getString("kepala"),rs.getString("keterangan_kepala"),rs.getString("leher"),rs.getString("keterangan_leher"),
                        rs.getString("mata"),rs.getString("keterangan_mata"),rs.getString("hidung"),rs.getString("keterangan_hidung"),rs.getString("telinga"),rs.getString("keterangan_telinga"),
                        rs.getString("id_observation_fisik_1"),rs.getString("dada"),rs.getString("keterangan_dada"),rs.getString("paru"),rs.getString("keterangan_paru"),rs.getString("jantung"),
                        rs.getString("keterangan_jantung"),rs.getString("perut"),rs.getString("keterangan_perut"),rs.getString("tali_pusat"),rs.getString("keterangan_tali_pusat"),rs.getString("alat_kelamin"),
                        rs.getString("keterangan_alat_kelamin"),rs.getString("ruas_tulang_belakang"),rs.getString("keterangan_ruas_tulang_belakang"),rs.getString("extrimitas"),
                        rs.getString("keterangan_extrimitas"),rs.getString("anus"),rs.getString("keterangan_anus"),rs.getString("refleks"),rs.getString("keterangan_refleks"),rs.getString("denyut_femoral"),
                        rs.getString("keterangan_denyut_femoral"),rs.getString("id_observation_fisik_2"),rs.getString("pemeriksaan_fisik_lainnya"),rs.getString("id_observation_fisik_lainnya"),
                        rs.getString("pemeriksaan_penunjang"),rs.getString("id_observation_penunjang"),rs.getString("diagnosa"),rs.getString("id_condition_diagnosa"),rs.getString("tatalaksana"),
                        rs.getString("id_careplan_tatalaksana"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Pengkajian Bayi Baru Lahir : "+e);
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
                    StringBuilder rencanabuilder = new StringBuilder();

                    //Penyakit Ibu
                    if(tabMode.getValueAt(i,12).toString().equals("")){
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
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penyakit Yang Diderita Ibu\"" +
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
                                        "\"valueString\": \""+("No.RM Ibu : "+tabMode.getValueAt(i,9).toString()+", Penyakit Yang Diderita Ibu : "+tabMode.getValueAt(i,10).toString()+(tabMode.getValueAt(i,11).toString().equals("")?"":", "+tabMode.getValueAt(i,11).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_penyakit_ibu=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,12);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyakit Ibu : "+e);
                        }
                    }

                    //Obat Selama Kehamilan
                    if(tabMode.getValueAt(i,14).toString().equals("")){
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
                                            "\"text\": \"Obat Yang Dikonsumsi Selama Kehamilan\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,13).toString().equals("")?"-":tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_obat_kehamilan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,14);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Obat Selama Kehamilan : "+e);
                        }
                    }

                    //Antenatal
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Perawatan Antenatal dan eKohort\"" +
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
                                        "\"valueString\": \""+("Perawatan Antenatal : "+tabMode.getValueAt(i,15).toString()+(tabMode.getValueAt(i,16).toString().equals("")?"":", "+tabMode.getValueAt(i,16).toString())+", "+"Terdaftar Di EKohort : "+tabMode.getValueAt(i,17).toString()+(tabMode.getValueAt(i,18).toString().equals("")?"":", "+tabMode.getValueAt(i,18).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_antenatal=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,19);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Antenatal : "+e);
                        }
                    }

                    //Penyulit Kehamilan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penyulit Kehamilan\"" +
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
                                        "\"valueString\": \""+("Penyulit Kehamilan : "+tabMode.getValueAt(i,20).toString()+(tabMode.getValueAt(i,21).toString().equals("")?"":", "+tabMode.getValueAt(i,21).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_penyulit_kehamilan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,22);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyulit Kehamilan : "+e);
                        }
                    }

                    //Alergi
                    if(tabMode.getValueAt(i,24).toString().equals("")){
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
                                            "\"text\": \"Alergi\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,23).toString().equals("")?"-":tabMode.getValueAt(i,23).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,24);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Maternal Lainnya
                    if(tabMode.getValueAt(i,26).toString().equals("")){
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
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Keterangan Lainnya Riwayat Maternal\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,25).toString().equals("")?"-":tabMode.getValueAt(i,25).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_maternal_lain=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,26);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Maternal Lainnya : "+e);
                        }
                    }

                    //Kehamilan
                    if(tabMode.getValueAt(i,31).toString().equals("")){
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
                                                    "\"code\": \"11884-4\"," +
                                                    "\"display\": \"Gestational age Estimated\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kehamilan\"" +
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
                                        "\"valueString\": \""+("Umur Kehamilan : "+tabMode.getValueAt(i,27).toString()+", "+"Kehamilan : "+tabMode.getValueAt(i,28).toString()+(tabMode.getValueAt(i,29).toString().equals("")?"":", "+tabMode.getValueAt(i,29).toString())+", "+"Urutan Kehamilan : "+tabMode.getValueAt(i,30).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_kehamilan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,31);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kehamilan : "+e);
                        }
                    }

                    //Air Ketuban
                    if(tabMode.getValueAt(i,38).toString().equals("")){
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Air Ketuban dan Letak Bayi\"" +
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
                                        "\"valueString\": \""+("Ketuban Pecah Sebelum Lahir (Jam) : "+tabMode.getValueAt(i,32).toString()+", "+"Menit : "+tabMode.getValueAt(i,33).toString()+", "+"Jumlah : "+tabMode.getValueAt(i,34).toString()+", "+"Warna : "+tabMode.getValueAt(i,35).toString()+", "+"Bau : "+tabMode.getValueAt(i,36).toString()+", "+"Letak Bayi : "+tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_ketuban=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,38);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Air Ketuban : "+e);
                        }
                    }

                    //Riwayat Persalinan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Persalinan\"" +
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
                                        "\"valueString\": \""+("Macam Persalinan : "+tabMode.getValueAt(i,39).toString()+(tabMode.getValueAt(i,40).toString().equals("")?"":", "+tabMode.getValueAt(i,40).toString())+", "+"Indikasi Persalinan Operatif : "+tabMode.getValueAt(i,41).toString()+(tabMode.getValueAt(i,42).toString().equals("")?"":", "+tabMode.getValueAt(i,42).toString())+", "+"Lama Gawat Janin (menit) : "+tabMode.getValueAt(i,43).toString()+", "+"Obat-obatan Selama Persalinan : "+tabMode.getValueAt(i,44).toString()+", "+"Berat Placenta (gram) : "+tabMode.getValueAt(i,45).toString()+", "+"Kelainan Placenta : "+tabMode.getValueAt(i,46).toString()+", "+"Keterangan Lainnya : "+tabMode.getValueAt(i,47).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_persalinan=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,48);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Persalinan : "+e);
                        }
                    }

                    //APGAR 1 Menit
                    if(tabMode.getValueAt(i,55).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,54).toString()).equals("")){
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
                                                    "\"code\": \"9272-6\"," +
                                                    "\"display\": \"1 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 1 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,54).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,49).toString()+", U : "+tabMode.getValueAt(i,50).toString()+", T : "+tabMode.getValueAt(i,51).toString()+", R : "+tabMode.getValueAt(i,52).toString()+", W : "+tabMode.getValueAt(i,53).toString()+"\"}]" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_apgar_1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,55);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 1 Menit : "+e);
                        }
                    }

                    //APGAR 5 Menit
                    if(tabMode.getValueAt(i,62).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,61).toString()).equals("")){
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
                                                    "\"code\": \"9274-2\"," +
                                                    "\"display\": \"5 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 5 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,61).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,56).toString()+", U : "+tabMode.getValueAt(i,57).toString()+", T : "+tabMode.getValueAt(i,58).toString()+", R : "+tabMode.getValueAt(i,59).toString()+", W : "+tabMode.getValueAt(i,60).toString()+"\"}]" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_apgar_5=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,62);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 5 Menit : "+e);
                        }
                    }

                    //APGAR 10 Menit
                    if(tabMode.getValueAt(i,69).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,68).toString()).equals("")){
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
                                                    "\"code\": \"9271-8\"," +
                                                    "\"display\": \"10 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 10 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,68).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,63).toString()+", U : "+tabMode.getValueAt(i,64).toString()+", T : "+tabMode.getValueAt(i,65).toString()+", R : "+tabMode.getValueAt(i,66).toString()+", W : "+tabMode.getValueAt(i,67).toString()+"\"}]" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_apgar_10=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,69);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 10 Menit : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(tabMode.getValueAt(i,71).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,70).toString()).equals("")){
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
                                                    "\"code\": \"8339-4\"," +
                                                    "\"display\": \"Birth weight Measured\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"BB Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,70).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_bb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,71);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan
                    if(tabMode.getValueAt(i,73).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,72).toString()).equals("")){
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
                                                    "\"code\": \"89269-5\"," +
                                                    "\"display\": \"Body height Measured --at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Panjang Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,72).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_pb_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,73);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(tabMode.getValueAt(i,75).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,74).toString()).equals("")){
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
                                                    "\"code\": \"9843-4\"," +
                                                    "\"display\": \"Head Occipital-frontal circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Kepala (FO)\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,74).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_lk_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,75);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
                    if(tabMode.getValueAt(i,77).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,76).toString()).equals("")){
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
                                                    "\"code\": \"8279-2\"," +
                                                    "\"display\": \"Chest Circumference at nipple line\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Dada\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,76).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_ld_lahir=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,77);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Keadaan Bayi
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Resusitasi Saat Lahir dan Obat\"" +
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
                                        "\"valueString\": \""+("Resusitasi Saat Lahir : "+tabMode.getValueAt(i,78).toString()+(tabMode.getValueAt(i,79).toString().equals("")?"":", "+tabMode.getValueAt(i,79).toString())+", "+"Obat Yang Diberikan Saat Lahir : "+tabMode.getValueAt(i,80).toString()+", "+"Keterangan Lainnya : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_keadaan_bayi=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,82);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Bayi : "+e);
                        }
                    }

                    //Pemeriksaan Fisik 1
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Fisik : Kondisi Umum, Kulit, Kepala, Leher, Mata, Hidung, Telinga\"" +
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
                                        "\"valueString\": \""+("Kondisi Umum : "+tabMode.getValueAt(i,83).toString()+(tabMode.getValueAt(i,84).toString().equals("")?"":", "+tabMode.getValueAt(i,84).toString())+", "+"Kulit : "+tabMode.getValueAt(i,85).toString()+(tabMode.getValueAt(i,86).toString().equals("")?"":", "+tabMode.getValueAt(i,86).toString())+", "+"Kepala : "+tabMode.getValueAt(i,87).toString()+(tabMode.getValueAt(i,88).toString().equals("")?"":", "+tabMode.getValueAt(i,88).toString())+", "+"Leher : "+tabMode.getValueAt(i,89).toString()+(tabMode.getValueAt(i,90).toString().equals("")?"":", "+tabMode.getValueAt(i,90).toString())+", "+"Mata : "+tabMode.getValueAt(i,91).toString()+(tabMode.getValueAt(i,92).toString().equals("")?"":", "+tabMode.getValueAt(i,92).toString())+", "+"Hidung : "+tabMode.getValueAt(i,93).toString()+(tabMode.getValueAt(i,94).toString().equals("")?"":", "+tabMode.getValueAt(i,94).toString())+", "+"Telinga : "+tabMode.getValueAt(i,95).toString()+(tabMode.getValueAt(i,96).toString().equals("")?"":", "+tabMode.getValueAt(i,96).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_fisik_1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,97);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik 1 : "+e);
                        }
                    }

                    //Pemeriksaan Fisik 2
                    if(tabMode.getValueAt(i,120).toString().equals("")){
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Fisik : Dada, Paru, Jantung, Perut, Tali Pusat, Alat Kelamin, Tulang Belakang, Extrimitas, Anus, Refleks, Denyut Femoral/Radial\"" +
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
                                        "\"valueString\": \""+("Dada : "+tabMode.getValueAt(i,98).toString()+(tabMode.getValueAt(i,99).toString().equals("")?"":", "+tabMode.getValueAt(i,99).toString())+", "+"Paru : "+tabMode.getValueAt(i,100).toString()+(tabMode.getValueAt(i,101).toString().equals("")?"":", "+tabMode.getValueAt(i,101).toString())+", "+"Jantung : "+tabMode.getValueAt(i,102).toString()+(tabMode.getValueAt(i,103).toString().equals("")?"":", "+tabMode.getValueAt(i,103).toString())+", "+"Perut : "+tabMode.getValueAt(i,104).toString()+(tabMode.getValueAt(i,105).toString().equals("")?"":", "+tabMode.getValueAt(i,105).toString())+", "+"Tali Pusat : "+tabMode.getValueAt(i,106).toString()+(tabMode.getValueAt(i,107).toString().equals("")?"":", "+tabMode.getValueAt(i,107).toString())+", "+"Alat Kelamin : "+tabMode.getValueAt(i,108).toString()+(tabMode.getValueAt(i,109).toString().equals("")?"":", "+tabMode.getValueAt(i,109).toString())+", "+"Ruas Tulang Belakang : "+tabMode.getValueAt(i,110).toString()+(tabMode.getValueAt(i,111).toString().equals("")?"":", "+tabMode.getValueAt(i,111).toString())+", "+"Extrimitas : "+tabMode.getValueAt(i,112).toString()+(tabMode.getValueAt(i,113).toString().equals("")?"":", "+tabMode.getValueAt(i,113).toString())+", "+"Anus : "+tabMode.getValueAt(i,114).toString()+(tabMode.getValueAt(i,115).toString().equals("")?"":", "+tabMode.getValueAt(i,115).toString())+", "+"Refleks : "+tabMode.getValueAt(i,116).toString()+(tabMode.getValueAt(i,117).toString().equals("")?"":", "+tabMode.getValueAt(i,117).toString())+", "+"Denyut Femoral/Radial : "+tabMode.getValueAt(i,118).toString()+(tabMode.getValueAt(i,119).toString().equals("")?"":", "+tabMode.getValueAt(i,119).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_fisik_2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,120);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik 2 : "+e);
                        }
                    }

                    //Pemeriksaan Fisik Lainnya
                    if(tabMode.getValueAt(i,122).toString().equals("")){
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Lainnya\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,121).toString().equals("")?"-":tabMode.getValueAt(i,121).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_fisik_lainnya=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,122);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik Lainnya : "+e);
                        }
                    }

                    //Pemeriksaan Penunjang
                    if(tabMode.getValueAt(i,124).toString().equals("")){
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
                                                    "\"code\": \"30954-2\"," +
                                                    "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Penunjang\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,123).toString().equals("")?"-":tabMode.getValueAt(i,123).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_observation_penunjang=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,124);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Penunjang : "+e);
                        }
                    }

                    //Tatalaksana Bayi Baru Lahir
                    if((tabMode.getValueAt(i,128).toString().equals("")||tabMode.getValueAt(i,128).toString().equals("-"))&&(!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            statuslanjut=Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",tabMode.getValueAt(i,1).toString());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Tatalaksana Bayi Baru Lahir\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,127).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                        "\"code\": \""+(statuslanjut.equals("Ranap")?"736353004":"736271009")+"\"," +
                                                        "\"display\": \""+(statuslanjut.equals("Ranap")?"Inpatient care plan":"Outpatient care plan")+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                        "}," +
                                        "\"author\": {"+
                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                        "}," +
                                        "\"period\": {"+
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                        "}" +
                                   "}";
                            json=kirimBaru("CarePlan");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_careplan_tatalaksana=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,128);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Intervensi : "+e);
                        }
                    }

                    //Diagnosa
                    if((tabMode.getValueAt(i,126).toString().equals("")||tabMode.getValueAt(i,126).toString().equals("-"))&&(!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Condition\"," +
                                        "\"clinicalStatus\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-clinical\"," +
                                                    "\"code\": \"active\"," +
                                                    "\"display\": \"Active\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-category\"," +
                                                        "\"code\": \"problem-list-item\"," +
                                                        "\"display\": \"Problem List Item\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"text\": \""+tabMode.getValueAt(i,125).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"recordedDate\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"recorder\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                   "}";
                            json=kirimBaru("Condition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_condition_diagnosa=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,126);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))&&!tabMode.getValueAt(i,126).toString().equals("")&&!tabMode.getValueAt(i,126).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,126).toString()).append("\"},");
                    }

                    //Composition Penilaian Bayi Baru Lahir
                    if((!(!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))||(!tabMode.getValueAt(i,126).toString().equals("")&&!tabMode.getValueAt(i,126).toString().equals("-")))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,24).toString().equals("")&&!tabMode.getValueAt(i,26).toString().equals("")&&!tabMode.getValueAt(i,31).toString().equals("")&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,97).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&(!(!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))||(!tabMode.getValueAt(i,128).toString().equals("")&&!tabMode.getValueAt(i,128).toString().equals("-")))&&tabMode.getValueAt(i,129).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,55).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,55).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,62).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,62).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,69).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,69).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,71).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,71).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,73).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,73).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,75).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,75).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,77).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,77).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))&&!tabMode.getValueAt(i,128).toString().equals("")&&!tabMode.getValueAt(i,128).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,128).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                                    "\"code\": \"51848-0\"," +
                                                    "\"display\": \"Evaluation Note\"" +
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
                                        "\"title\": \"Penilaian Bayi Baru Lahir\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Riwayat Maternal\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,24).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,26).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kehamilan & Persalinan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,31).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,38).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Keadaan Bayi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,97).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,122).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("penilaian_bayi_baru_lahir","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,129);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Penilaian Bayi Baru Lahir : "+e);
                        }
                    }
                    masalahbuilder=null;
                    rencanabuilder=null;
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
                    StringBuilder rencanabuilder = new StringBuilder();

                    //Penyakit Ibu
                    if(!tabMode.getValueAt(i,12).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,12).toString()+"\"," +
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
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penyakit Yang Diderita Ibu\"" +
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
                                        "\"valueString\": \""+("No.RM Ibu : "+tabMode.getValueAt(i,9).toString()+", Penyakit Yang Diderita Ibu : "+tabMode.getValueAt(i,10).toString()+(tabMode.getValueAt(i,11).toString().equals("")?"":", "+tabMode.getValueAt(i,11).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,12).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyakit Ibu : "+e);
                        }
                    }

                    //Obat Selama Kehamilan
                    if(!tabMode.getValueAt(i,14).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,14).toString()+"\"," +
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
                                            "\"text\": \"Obat Yang Dikonsumsi Selama Kehamilan\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,13).toString().equals("")?"-":tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,14).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Obat Selama Kehamilan : "+e);
                        }
                    }

                    //Antenatal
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Perawatan Antenatal dan eKohort\"" +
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
                                        "\"valueString\": \""+("Perawatan Antenatal : "+tabMode.getValueAt(i,15).toString()+(tabMode.getValueAt(i,16).toString().equals("")?"":", "+tabMode.getValueAt(i,16).toString())+", "+"Terdaftar Di EKohort : "+tabMode.getValueAt(i,17).toString()+(tabMode.getValueAt(i,18).toString().equals("")?"":", "+tabMode.getValueAt(i,18).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,19).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Antenatal : "+e);
                        }
                    }

                    //Penyulit Kehamilan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Penyulit Kehamilan\"" +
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
                                        "\"valueString\": \""+("Penyulit Kehamilan : "+tabMode.getValueAt(i,20).toString()+(tabMode.getValueAt(i,21).toString().equals("")?"":", "+tabMode.getValueAt(i,21).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,22).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Penyulit Kehamilan : "+e);
                        }
                    }

                    //Alergi
                    if(!tabMode.getValueAt(i,24).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,24).toString()+"\"," +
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
                                            "\"text\": \"Alergi\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,23).toString().equals("")?"-":tabMode.getValueAt(i,23).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,24).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Alergi : "+e);
                        }
                    }

                    //Riwayat Maternal Lainnya
                    if(!tabMode.getValueAt(i,26).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,26).toString()+"\"," +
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
                                                    "\"code\": \"10157-6\"," +
                                                    "\"display\": \"History of family member diseases note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Keterangan Lainnya Riwayat Maternal\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,25).toString().equals("")?"-":tabMode.getValueAt(i,25).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,26).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Maternal Lainnya : "+e);
                        }
                    }

                    //Kehamilan
                    if(!tabMode.getValueAt(i,31).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,31).toString()+"\"," +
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
                                                    "\"code\": \"11884-4\"," +
                                                    "\"display\": \"Gestational age Estimated\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Kehamilan\"" +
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
                                        "\"valueString\": \""+("Umur Kehamilan : "+tabMode.getValueAt(i,27).toString()+", "+"Kehamilan : "+tabMode.getValueAt(i,28).toString()+(tabMode.getValueAt(i,29).toString().equals("")?"":", "+tabMode.getValueAt(i,29).toString())+", "+"Urutan Kehamilan : "+tabMode.getValueAt(i,30).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,31).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kehamilan : "+e);
                        }
                    }

                    //Air Ketuban
                    if(!tabMode.getValueAt(i,38).toString().equals("")){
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Air Ketuban dan Letak Bayi\"" +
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
                                        "\"valueString\": \""+("Ketuban Pecah Sebelum Lahir (Jam) : "+tabMode.getValueAt(i,32).toString()+", "+"Menit : "+tabMode.getValueAt(i,33).toString()+", "+"Jumlah : "+tabMode.getValueAt(i,34).toString()+", "+"Warna : "+tabMode.getValueAt(i,35).toString()+", "+"Bau : "+tabMode.getValueAt(i,36).toString()+", "+"Letak Bayi : "+tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,38).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Air Ketuban : "+e);
                        }
                    }

                    //Riwayat Persalinan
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Riwayat Persalinan\"" +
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
                                        "\"valueString\": \""+("Macam Persalinan : "+tabMode.getValueAt(i,39).toString()+(tabMode.getValueAt(i,40).toString().equals("")?"":", "+tabMode.getValueAt(i,40).toString())+", "+"Indikasi Persalinan Operatif : "+tabMode.getValueAt(i,41).toString()+(tabMode.getValueAt(i,42).toString().equals("")?"":", "+tabMode.getValueAt(i,42).toString())+", "+"Lama Gawat Janin (menit) : "+tabMode.getValueAt(i,43).toString()+", "+"Obat-obatan Selama Persalinan : "+tabMode.getValueAt(i,44).toString()+", "+"Berat Placenta (gram) : "+tabMode.getValueAt(i,45).toString()+", "+"Kelainan Placenta : "+tabMode.getValueAt(i,46).toString()+", "+"Keterangan Lainnya : "+tabMode.getValueAt(i,47).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,48).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Riwayat Persalinan : "+e);
                        }
                    }

                    //APGAR 1 Menit
                    if(!tabMode.getValueAt(i,55).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,54).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,55).toString()+"\"," +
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
                                                    "\"code\": \"9272-6\"," +
                                                    "\"display\": \"1 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 1 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,54).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,49).toString()+", U : "+tabMode.getValueAt(i,50).toString()+", T : "+tabMode.getValueAt(i,51).toString()+", R : "+tabMode.getValueAt(i,52).toString()+", W : "+tabMode.getValueAt(i,53).toString()+"\"}]" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,55).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 1 Menit : "+e);
                        }
                    }

                    //APGAR 5 Menit
                    if(!tabMode.getValueAt(i,62).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,61).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,62).toString()+"\"," +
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
                                                    "\"code\": \"9274-2\"," +
                                                    "\"display\": \"5 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 5 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,61).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,56).toString()+", U : "+tabMode.getValueAt(i,57).toString()+", T : "+tabMode.getValueAt(i,58).toString()+", R : "+tabMode.getValueAt(i,59).toString()+", W : "+tabMode.getValueAt(i,60).toString()+"\"}]" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,62).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 5 Menit : "+e);
                        }
                    }

                    //APGAR 10 Menit
                    if(!tabMode.getValueAt(i,69).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,68).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,69).toString()+"\"," +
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
                                                    "\"code\": \"9271-8\"," +
                                                    "\"display\": \"10 minute Apgar Score\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"APGAR Score 10 Menit\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,68).toString()) + "," +
                                        "\"note\": [{\"text\": \""+"F : "+tabMode.getValueAt(i,63).toString()+", U : "+tabMode.getValueAt(i,64).toString()+", T : "+tabMode.getValueAt(i,65).toString()+", R : "+tabMode.getValueAt(i,66).toString()+", W : "+tabMode.getValueAt(i,67).toString()+"\"}]" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,69).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi APGAR 10 Menit : "+e);
                        }
                    }

                    //Berat Badan Lahir
                    if(!tabMode.getValueAt(i,71).toString().equals("")&&!SatuSehatNilai.ribuan(tabMode.getValueAt(i,70).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,71).toString()+"\"," +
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
                                                    "\"code\": \"8339-4\"," +
                                                    "\"display\": \"Birth weight Measured\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"BB Lahir\"" +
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
                                            "\"value\": " + SatuSehatNilai.ribuan(tabMode.getValueAt(i,70).toString()) + "," +
                                            "\"unit\": \"g\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"g\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,71).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Berat Badan Lahir : "+e);
                        }
                    }

                    //Panjang Badan
                    if(!tabMode.getValueAt(i,73).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,72).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,73).toString()+"\"," +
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
                                                    "\"code\": \"89269-5\"," +
                                                    "\"display\": \"Body height Measured --at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Panjang Badan\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,72).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,73).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Panjang Badan : "+e);
                        }
                    }

                    //Lingkar Kepala
                    if(!tabMode.getValueAt(i,75).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,74).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,75).toString()+"\"," +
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
                                                    "\"code\": \"9843-4\"," +
                                                    "\"display\": \"Head Occipital-frontal circumference\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Kepala (FO)\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,74).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,75).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Kepala : "+e);
                        }
                    }

                    //Lingkar Dada
                    if(!tabMode.getValueAt(i,77).toString().equals("")&&!SatuSehatNilai.angka(tabMode.getValueAt(i,76).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,77).toString()+"\"," +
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
                                                    "\"code\": \"8279-2\"," +
                                                    "\"display\": \"Chest Circumference at nipple line\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Lingkar Dada\"" +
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
                                            "\"value\": " + SatuSehatNilai.angka(tabMode.getValueAt(i,76).toString()) + "," +
                                            "\"unit\": \"cm\"," +
                                            "\"system\": \"http://unitsofmeasure.org\"," +
                                            "\"code\": \"cm\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,77).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Lingkar Dada : "+e);
                        }
                    }

                    //Keadaan Bayi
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Resusitasi Saat Lahir dan Obat\"" +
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
                                        "\"valueString\": \""+("Resusitasi Saat Lahir : "+tabMode.getValueAt(i,78).toString()+(tabMode.getValueAt(i,79).toString().equals("")?"":", "+tabMode.getValueAt(i,79).toString())+", "+"Obat Yang Diberikan Saat Lahir : "+tabMode.getValueAt(i,80).toString()+", "+"Keterangan Lainnya : "+tabMode.getValueAt(i,81).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,82).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Keadaan Bayi : "+e);
                        }
                    }

                    //Pemeriksaan Fisik 1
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Fisik : Kondisi Umum, Kulit, Kepala, Leher, Mata, Hidung, Telinga\"" +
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
                                        "\"valueString\": \""+("Kondisi Umum : "+tabMode.getValueAt(i,83).toString()+(tabMode.getValueAt(i,84).toString().equals("")?"":", "+tabMode.getValueAt(i,84).toString())+", "+"Kulit : "+tabMode.getValueAt(i,85).toString()+(tabMode.getValueAt(i,86).toString().equals("")?"":", "+tabMode.getValueAt(i,86).toString())+", "+"Kepala : "+tabMode.getValueAt(i,87).toString()+(tabMode.getValueAt(i,88).toString().equals("")?"":", "+tabMode.getValueAt(i,88).toString())+", "+"Leher : "+tabMode.getValueAt(i,89).toString()+(tabMode.getValueAt(i,90).toString().equals("")?"":", "+tabMode.getValueAt(i,90).toString())+", "+"Mata : "+tabMode.getValueAt(i,91).toString()+(tabMode.getValueAt(i,92).toString().equals("")?"":", "+tabMode.getValueAt(i,92).toString())+", "+"Hidung : "+tabMode.getValueAt(i,93).toString()+(tabMode.getValueAt(i,94).toString().equals("")?"":", "+tabMode.getValueAt(i,94).toString())+", "+"Telinga : "+tabMode.getValueAt(i,95).toString()+(tabMode.getValueAt(i,96).toString().equals("")?"":", "+tabMode.getValueAt(i,96).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,97).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik 1 : "+e);
                        }
                    }

                    //Pemeriksaan Fisik 2
                    if(!tabMode.getValueAt(i,120).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,120).toString()+"\"," +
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Fisik : Dada, Paru, Jantung, Perut, Tali Pusat, Alat Kelamin, Tulang Belakang, Extrimitas, Anus, Refleks, Denyut Femoral/Radial\"" +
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
                                        "\"valueString\": \""+("Dada : "+tabMode.getValueAt(i,98).toString()+(tabMode.getValueAt(i,99).toString().equals("")?"":", "+tabMode.getValueAt(i,99).toString())+", "+"Paru : "+tabMode.getValueAt(i,100).toString()+(tabMode.getValueAt(i,101).toString().equals("")?"":", "+tabMode.getValueAt(i,101).toString())+", "+"Jantung : "+tabMode.getValueAt(i,102).toString()+(tabMode.getValueAt(i,103).toString().equals("")?"":", "+tabMode.getValueAt(i,103).toString())+", "+"Perut : "+tabMode.getValueAt(i,104).toString()+(tabMode.getValueAt(i,105).toString().equals("")?"":", "+tabMode.getValueAt(i,105).toString())+", "+"Tali Pusat : "+tabMode.getValueAt(i,106).toString()+(tabMode.getValueAt(i,107).toString().equals("")?"":", "+tabMode.getValueAt(i,107).toString())+", "+"Alat Kelamin : "+tabMode.getValueAt(i,108).toString()+(tabMode.getValueAt(i,109).toString().equals("")?"":", "+tabMode.getValueAt(i,109).toString())+", "+"Ruas Tulang Belakang : "+tabMode.getValueAt(i,110).toString()+(tabMode.getValueAt(i,111).toString().equals("")?"":", "+tabMode.getValueAt(i,111).toString())+", "+"Extrimitas : "+tabMode.getValueAt(i,112).toString()+(tabMode.getValueAt(i,113).toString().equals("")?"":", "+tabMode.getValueAt(i,113).toString())+", "+"Anus : "+tabMode.getValueAt(i,114).toString()+(tabMode.getValueAt(i,115).toString().equals("")?"":", "+tabMode.getValueAt(i,115).toString())+", "+"Refleks : "+tabMode.getValueAt(i,116).toString()+(tabMode.getValueAt(i,117).toString().equals("")?"":", "+tabMode.getValueAt(i,117).toString())+", "+"Denyut Femoral/Radial : "+tabMode.getValueAt(i,118).toString()+(tabMode.getValueAt(i,119).toString().equals("")?"":", "+tabMode.getValueAt(i,119).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,120).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik 2 : "+e);
                        }
                    }

                    //Pemeriksaan Fisik Lainnya
                    if(!tabMode.getValueAt(i,122).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,122).toString()+"\"," +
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
                                                    "\"code\": \"29545-1\"," +
                                                    "\"display\": \"Physical findings note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Lainnya\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,121).toString().equals("")?"-":tabMode.getValueAt(i,121).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,122).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Fisik Lainnya : "+e);
                        }
                    }

                    //Pemeriksaan Penunjang
                    if(!tabMode.getValueAt(i,124).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,124).toString()+"\"," +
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
                                                    "\"code\": \"30954-2\"," +
                                                    "\"display\": \"Relevant diagnostic tests/laboratory data note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Pemeriksaan Penunjang\"" +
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
                                        "\"valueString\": \""+(tabMode.getValueAt(i,123).toString().equals("")?"-":tabMode.getValueAt(i,123).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,124).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Pemeriksaan Penunjang : "+e);
                        }
                    }

                    //Tatalaksana Bayi Baru Lahir
                    if(!tabMode.getValueAt(i,128).toString().equals("")&&!tabMode.getValueAt(i,128).toString().equals("-")&&(!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            statuslanjut=Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",tabMode.getValueAt(i,1).toString());
                            json = "{" +
                                        "\"resourceType\": \"CarePlan\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,128).toString()+"\"," +
                                        "\"status\": \"active\"," +
                                        "\"intent\": \"plan\"," +
                                        "\"title\": \"Tatalaksana Bayi Baru Lahir\"," +
                                        "\"description\": \""+tabMode.getValueAt(i,127).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                        "\"subject\": {"+
                                            "\"reference\": \"Patient/" + idpasien + "\""+
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://snomed.info/sct\"," +
                                                        "\"code\": \""+(statuslanjut.equals("Ranap")?"736353004":"736271009")+"\"," +
                                                        "\"display\": \""+(statuslanjut.equals("Ranap")?"Inpatient care plan":"Outpatient care plan")+"\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"encounter\": {"+
                                            "\"reference\": \"Encounter/" + tabMode.getValueAt(i,5).toString() + "\""+
                                        "}," +
                                        "\"author\": {"+
                                            "\"reference\": \"Practitioner/" + iddokter + "\""+
                                        "}," +
                                        "\"period\": {"+
                                            "\"start\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\""+
                                        "}" +
                                   "}";
                            json=kirimUbah("CarePlan",tabMode.getValueAt(i,128).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Rencana Intervensi : "+e);
                        }
                    }

                    //Diagnosa
                    if(!tabMode.getValueAt(i,126).toString().equals("")&&!tabMode.getValueAt(i,126).toString().equals("-")&&(!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Condition\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,126).toString()+"\"," +
                                        "\"clinicalStatus\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-clinical\"," +
                                                    "\"code\": \"active\"," +
                                                    "\"display\": \"Active\"" +
                                                "}" +
                                            "]" +
                                        "}," +
                                        "\"category\": [" +
                                            "{" +
                                                "\"coding\": [" +
                                                    "{" +
                                                        "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-category\"," +
                                                        "\"code\": \"problem-list-item\"," +
                                                        "\"display\": \"Problem List Item\"" +
                                                    "}" +
                                                "]" +
                                            "}" +
                                        "]," +
                                        "\"code\": {" +
                                            "\"text\": \""+tabMode.getValueAt(i,125).toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                        "}," +
                                        "\"subject\": {" +
                                            "\"reference\": \"Patient/"+idpasien+"\"" +
                                        "}," +
                                        "\"encounter\": {" +
                                            "\"reference\": \"Encounter/"+tabMode.getValueAt(i,5).toString()+"\"" +
                                        "}," +
                                        "\"recordedDate\": \""+tabMode.getValueAt(i,8).toString().replace(" ", "T")+"+07:00\"," +
                                        "\"recorder\": {" +
                                            "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                        "}" +
                                   "}";
                            json=kirimUbah("Condition",tabMode.getValueAt(i,126).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Diagnosa : "+e);
                        }
                    }
                    if((!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))&&!tabMode.getValueAt(i,126).toString().equals("")&&!tabMode.getValueAt(i,126).toString().equals("-")){
                        masalahbuilder.append("{\"reference\": \"Condition/").append(tabMode.getValueAt(i,126).toString()).append("\"},");
                    }

                    //Composition Penilaian Bayi Baru Lahir
                    if((!(!tabMode.getValueAt(i,125).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("-"))||(!tabMode.getValueAt(i,126).toString().equals("")&&!tabMode.getValueAt(i,126).toString().equals("-")))&&!tabMode.getValueAt(i,12).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,19).toString().equals("")&&!tabMode.getValueAt(i,22).toString().equals("")&&!tabMode.getValueAt(i,24).toString().equals("")&&!tabMode.getValueAt(i,26).toString().equals("")&&!tabMode.getValueAt(i,31).toString().equals("")&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,48).toString().equals("")&&!tabMode.getValueAt(i,82).toString().equals("")&&!tabMode.getValueAt(i,97).toString().equals("")&&!tabMode.getValueAt(i,120).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&(!(!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))||(!tabMode.getValueAt(i,128).toString().equals("")&&!tabMode.getValueAt(i,128).toString().equals("-")))&&!tabMode.getValueAt(i,129).toString().equals("")){
                        try{
                            StringBuilder iyembuilder = new StringBuilder();
                            if(!tabMode.getValueAt(i,55).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,55).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,62).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,62).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,69).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,69).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,71).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,71).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,73).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,73).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,75).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,75).toString()).append("\"},");
                            }
                            if(!tabMode.getValueAt(i,77).toString().equals("")){
                                iyembuilder.append("{\"reference\": \"Observation/").append(tabMode.getValueAt(i,77).toString()).append("\"},");
                            }
                            if(iyembuilder.length()>0){
                                iyembuilder.setLength(iyembuilder.length()-1);
                                iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                            }
                            StringBuilder iyembuilder2 = new StringBuilder();
                            if((!tabMode.getValueAt(i,127).toString().equals("")&&!tabMode.getValueAt(i,127).toString().equals("-"))&&!tabMode.getValueAt(i,128).toString().equals("")&&!tabMode.getValueAt(i,128).toString().equals("-")){
                                rencanabuilder.append("{\"reference\": \"CarePlan/").append(tabMode.getValueAt(i,128).toString()).append("\"},");
                            }
                            if(rencanabuilder.length()>0){
                                rencanabuilder.setLength(rencanabuilder.length()-1);
                                iyembuilder2.append("{\"title\": \"Rencana Intervensi\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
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
                                        "\"id\": \""+tabMode.getValueAt(i,129).toString()+"\"," +
                                        "\"status\": \"final\"," +
                                        "\"type\": {" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"51848-0\"," +
                                                    "\"display\": \"Evaluation Note\"" +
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
                                        "\"title\": \"Penilaian Bayi Baru Lahir\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Riwayat Maternal\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,12).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,19).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,22).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,24).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,26).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            iyembuilder.toString()+
                                            "{" +
                                                "\"title\": \"Riwayat Kehamilan & Persalinan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,31).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,38).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,48).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Keadaan Bayi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,82).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Fisik\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,97).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,120).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,122).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan Penunjang\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                            (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,129).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder=null;
                            iyembuilder2=null;
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Penilaian Bayi Baru Lahir : "+e);
                        }
                    }
                    masalahbuilder=null;
                    rencanabuilder=null;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }
}
