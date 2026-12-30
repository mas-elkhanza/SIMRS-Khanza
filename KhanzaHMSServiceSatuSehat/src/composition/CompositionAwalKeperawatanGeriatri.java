package composition;

import fungsi.SatuSehatNilai;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionAwalKeperawatanGeriatri extends Composition {
    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            psdata=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,penilaian_awal_keperawatan_ralan_geriatri.tanggal,"+
               "penilaian_awal_keperawatan_ralan_geriatri.informasi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_informasi,penilaian_awal_keperawatan_ralan_geriatri.td,penilaian_awal_keperawatan_ralan_geriatri.id_observation_td,"+
               "penilaian_awal_keperawatan_ralan_geriatri.nadi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_nadi,penilaian_awal_keperawatan_ralan_geriatri.rr,penilaian_awal_keperawatan_ralan_geriatri.id_observation_rr,"+
               "penilaian_awal_keperawatan_ralan_geriatri.suhu,penilaian_awal_keperawatan_ralan_geriatri.id_observation_suhu,penilaian_awal_keperawatan_ralan_geriatri.gcs,penilaian_awal_keperawatan_ralan_geriatri.id_observation_gcs,"+
               "penilaian_awal_keperawatan_ralan_geriatri.bb,penilaian_awal_keperawatan_ralan_geriatri.id_observation_bb,penilaian_awal_keperawatan_ralan_geriatri.tb,penilaian_awal_keperawatan_ralan_geriatri.id_observation_tb,"+
               "penilaian_awal_keperawatan_ralan_geriatri.bmi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_bmi,penilaian_awal_keperawatan_ralan_geriatri.keluhan_utama,penilaian_awal_keperawatan_ralan_geriatri.id_observation_keluhan_utama,"+
               "penilaian_awal_keperawatan_ralan_geriatri.rpd,penilaian_awal_keperawatan_ralan_geriatri.id_observation_rpd,penilaian_awal_keperawatan_ralan_geriatri.rpk,penilaian_awal_keperawatan_ralan_geriatri.id_observation_rpk,"+
               "penilaian_awal_keperawatan_ralan_geriatri.rpo,penilaian_awal_keperawatan_ralan_geriatri.id_observation_rpo,penilaian_awal_keperawatan_ralan_geriatri.alergi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_alergi,"+
               "penilaian_awal_keperawatan_ralan_geriatri.alat_bantu,penilaian_awal_keperawatan_ralan_geriatri.ket_bantu,penilaian_awal_keperawatan_ralan_geriatri.id_observation_alat_bantu,penilaian_awal_keperawatan_ralan_geriatri.prothesa,"+
               "penilaian_awal_keperawatan_ralan_geriatri.ket_pro,penilaian_awal_keperawatan_ralan_geriatri.id_observation_prothesa,penilaian_awal_keperawatan_ralan_geriatri.adl,penilaian_awal_keperawatan_ralan_geriatri.id_observation_adl,"+
               "penilaian_awal_keperawatan_ralan_geriatri.status_psiko,penilaian_awal_keperawatan_ralan_geriatri.ket_psiko,penilaian_awal_keperawatan_ralan_geriatri.id_observation_psikologis,penilaian_awal_keperawatan_ralan_geriatri.hub_keluarga,"+
               "penilaian_awal_keperawatan_ralan_geriatri.id_observation_hubungan,penilaian_awal_keperawatan_ralan_geriatri.tinggal_dengan,penilaian_awal_keperawatan_ralan_geriatri.ket_tinggal,penilaian_awal_keperawatan_ralan_geriatri.id_observation_tinggal_dengan,"+
               "penilaian_awal_keperawatan_ralan_geriatri.ekonomi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_ekonomi,penilaian_awal_keperawatan_ralan_geriatri.budaya,penilaian_awal_keperawatan_ralan_geriatri.ket_budaya,"+
               "penilaian_awal_keperawatan_ralan_geriatri.id_observation_budaya,penilaian_awal_keperawatan_ralan_geriatri.edukasi,penilaian_awal_keperawatan_ralan_geriatri.ket_edukasi,penilaian_awal_keperawatan_ralan_geriatri.id_observation_edukasi,"+
               "penilaian_awal_keperawatan_ralan_geriatri.berjalan_a,penilaian_awal_keperawatan_ralan_geriatri.berjalan_b,penilaian_awal_keperawatan_ralan_geriatri.berjalan_c,penilaian_awal_keperawatan_ralan_geriatri.hasil,"+
               "penilaian_awal_keperawatan_ralan_geriatri.lapor,penilaian_awal_keperawatan_ralan_geriatri.ket_lapor,penilaian_awal_keperawatan_ralan_geriatri.id_observation_resiko_jatuh,penilaian_awal_keperawatan_ralan_geriatri.sg1,"+
               "penilaian_awal_keperawatan_ralan_geriatri.nilai1,penilaian_awal_keperawatan_ralan_geriatri.sg2,penilaian_awal_keperawatan_ralan_geriatri.nilai2,penilaian_awal_keperawatan_ralan_geriatri.total_hasil,"+
               "penilaian_awal_keperawatan_ralan_geriatri.id_observation_skrining_gizi,penilaian_awal_keperawatan_ralan_geriatri.nyeri,penilaian_awal_keperawatan_ralan_geriatri.provokes,penilaian_awal_keperawatan_ralan_geriatri.ket_provokes,"+
               "penilaian_awal_keperawatan_ralan_geriatri.quality,penilaian_awal_keperawatan_ralan_geriatri.ket_quality,penilaian_awal_keperawatan_ralan_geriatri.lokasi,penilaian_awal_keperawatan_ralan_geriatri.menyebar,"+
               "penilaian_awal_keperawatan_ralan_geriatri.skala_nyeri,penilaian_awal_keperawatan_ralan_geriatri.durasi,penilaian_awal_keperawatan_ralan_geriatri.nyeri_hilang,penilaian_awal_keperawatan_ralan_geriatri.ket_nyeri,"+
               "penilaian_awal_keperawatan_ralan_geriatri.pada_dokter,penilaian_awal_keperawatan_ralan_geriatri.ket_dokter,penilaian_awal_keperawatan_ralan_geriatri.id_observation_nyeri,penilaian_awal_keperawatan_ralan_geriatri.edukasi_kemampuan_bacatulis,"+
               "penilaian_awal_keperawatan_ralan_geriatri.edukasi_kebutuhan_penerjemah,penilaian_awal_keperawatan_ralan_geriatri.edukasi_keterangan_kebutuhan_penerjemah,penilaian_awal_keperawatan_ralan_geriatri.edukasi_hambatan,penilaian_awal_keperawatan_ralan_geriatri.edukasi_hambatan_kategori,"+
               "penilaian_awal_keperawatan_ralan_geriatri.edukasi_keterangan_hambatan,penilaian_awal_keperawatan_ralan_geriatri.edukasi_cara_bicara,penilaian_awal_keperawatan_ralan_geriatri.edukasi_bahasa_isyarat,penilaian_awal_keperawatan_ralan_geriatri.edukasi_menerima_informasi,"+
               "penilaian_awal_keperawatan_ralan_geriatri.edukasi_keterangan_menerima_informasi,penilaian_awal_keperawatan_ralan_geriatri.edukasi_metode_belajar,penilaian_awal_keperawatan_ralan_geriatri.id_observation_edukasi_kebutuhan,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_berat_badan,"+
               "penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_berat_badan_nilai,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_aktifitas_fisik,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_aktifitas_fisik_nilai,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_kelelahan,"+
               "penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_kelelahan_nilai,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_kekuatan,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_kekuatan_nilai,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_waktu_berjalan,"+
               "penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_waktu_berjalan_nilai,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_nilai_total,penilaian_awal_keperawatan_ralan_geriatri.fraily_phenotype_status,penilaian_awal_keperawatan_ralan_geriatri.id_observation_frailty,"+
               "penilaian_awal_keperawatan_ralan_geriatri.rencana,penilaian_awal_keperawatan_ralan_geriatri.id_careplan_rencana,penilaian_awal_keperawatan_ralan_geriatri.id_composition "+
               "from reg_periksa inner join penilaian_awal_keperawatan_ralan_geriatri on reg_periksa.no_rawat=penilaian_awal_keperawatan_ralan_geriatri.no_rawat inner join pegawai on penilaian_awal_keperawatan_ralan_geriatri.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where penilaian_awal_keperawatan_ralan_geriatri.tanggal between ? and ? "+
               "and penilaian_awal_keperawatan_ralan_geriatri.id_composition"+saring+" "
            );
            try {
                psdata.setString(1,tanggal1+" 00:00:00");
                psdata.setString(2,tanggal2+" 23:59:59");
                rsdata=psdata.executeQuery();
                while(rsdata.next()){
                    proses(new Object[]{
                        true,rsdata.getString("no_rawat"),rsdata.getString("no_rkm_medis"),rsdata.getString("nm_pasien"),rsdata.getString("no_ktp"),
                        rsdata.getString("id_encounter"),rsdata.getString("nama"),rsdata.getString("ktppraktisi"),rsdata.getString("tanggal"),
                        rsdata.getString("informasi"),rsdata.getString("id_observation_informasi"),rsdata.getString("td"),rsdata.getString("id_observation_td"),
                        rsdata.getString("nadi"),rsdata.getString("id_observation_nadi"),rsdata.getString("rr"),rsdata.getString("id_observation_rr"),
                        rsdata.getString("suhu"),rsdata.getString("id_observation_suhu"),rsdata.getString("gcs"),rsdata.getString("id_observation_gcs"),
                        rsdata.getString("bb"),rsdata.getString("id_observation_bb"),rsdata.getString("tb"),rsdata.getString("id_observation_tb"),
                        rsdata.getString("bmi"),rsdata.getString("id_observation_bmi"),rsdata.getString("keluhan_utama"),rsdata.getString("id_observation_keluhan_utama"),
                        rsdata.getString("rpd"),rsdata.getString("id_observation_rpd"),rsdata.getString("rpk"),rsdata.getString("id_observation_rpk"),
                        rsdata.getString("rpo"),rsdata.getString("id_observation_rpo"),rsdata.getString("alergi"),rsdata.getString("id_observation_alergi"),
                        rsdata.getString("alat_bantu"),rsdata.getString("ket_bantu"),rsdata.getString("id_observation_alat_bantu"),rsdata.getString("prothesa"),
                        rsdata.getString("ket_pro"),rsdata.getString("id_observation_prothesa"),rsdata.getString("adl"),rsdata.getString("id_observation_adl"),
                        rsdata.getString("status_psiko"),rsdata.getString("ket_psiko"),rsdata.getString("id_observation_psikologis"),rsdata.getString("hub_keluarga"),
                        rsdata.getString("id_observation_hubungan"),rsdata.getString("tinggal_dengan"),rsdata.getString("ket_tinggal"),rsdata.getString("id_observation_tinggal_dengan"),
                        rsdata.getString("ekonomi"),rsdata.getString("id_observation_ekonomi"),rsdata.getString("budaya"),rsdata.getString("ket_budaya"),
                        rsdata.getString("id_observation_budaya"),rsdata.getString("edukasi"),rsdata.getString("ket_edukasi"),rsdata.getString("id_observation_edukasi"),
                        rsdata.getString("berjalan_a"),rsdata.getString("berjalan_b"),rsdata.getString("berjalan_c"),rsdata.getString("hasil"),
                        rsdata.getString("lapor"),rsdata.getString("ket_lapor"),rsdata.getString("id_observation_resiko_jatuh"),rsdata.getString("sg1"),
                        rsdata.getString("nilai1"),rsdata.getString("sg2"),rsdata.getString("nilai2"),rsdata.getString("total_hasil"),
                        rsdata.getString("id_observation_skrining_gizi"),rsdata.getString("nyeri"),rsdata.getString("provokes"),rsdata.getString("ket_provokes"),
                        rsdata.getString("quality"),rsdata.getString("ket_quality"),rsdata.getString("lokasi"),rsdata.getString("menyebar"),
                        rsdata.getString("skala_nyeri"),rsdata.getString("durasi"),rsdata.getString("nyeri_hilang"),rsdata.getString("ket_nyeri"),
                        rsdata.getString("pada_dokter"),rsdata.getString("ket_dokter"),rsdata.getString("id_observation_nyeri"),rsdata.getString("edukasi_kemampuan_bacatulis"),
                        rsdata.getString("edukasi_kebutuhan_penerjemah"),rsdata.getString("edukasi_keterangan_kebutuhan_penerjemah"),rsdata.getString("edukasi_hambatan"),rsdata.getString("edukasi_hambatan_kategori"),
                        rsdata.getString("edukasi_keterangan_hambatan"),rsdata.getString("edukasi_cara_bicara"),rsdata.getString("edukasi_bahasa_isyarat"),rsdata.getString("edukasi_menerima_informasi"),
                        rsdata.getString("edukasi_keterangan_menerima_informasi"),rsdata.getString("edukasi_metode_belajar"),rsdata.getString("id_observation_edukasi_kebutuhan"),rsdata.getString("fraily_phenotype_berat_badan"),
                        rsdata.getString("fraily_phenotype_berat_badan_nilai"),rsdata.getString("fraily_phenotype_aktifitas_fisik"),rsdata.getString("fraily_phenotype_aktifitas_fisik_nilai"),rsdata.getString("fraily_phenotype_kelelahan"),
                        rsdata.getString("fraily_phenotype_kelelahan_nilai"),rsdata.getString("fraily_phenotype_kekuatan"),rsdata.getString("fraily_phenotype_kekuatan_nilai"),rsdata.getString("fraily_phenotype_waktu_berjalan"),
                        rsdata.getString("fraily_phenotype_waktu_berjalan_nilai"),rsdata.getString("fraily_phenotype_nilai_total"),rsdata.getString("fraily_phenotype_status"),rsdata.getString("id_observation_frailty"),
                        rsdata.getString("rencana"),rsdata.getString("id_careplan_rencana"),rsdata.getString("id_composition")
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
            System.out.println("Notifikasi Awal Keperawatan Ralan Geriatri : "+e);
        }
    }

    @Override
    protected void kirim(Object[] baris) {
        if(baris[0].toString().equals("true")&&(!baris[4].toString().equals(""))&&(!baris[7].toString().equals(""))){
            try {
                iddokter = cekViaSatuSehat.tampilIDParktisi(baris[7].toString());
                idpasien = cekViaSatuSehat.tampilIDPasien(baris[4].toString());
                StringBuilder masalahbuilder = new StringBuilder();
                StringBuilder rencanabuilder = new StringBuilder();

                //Informasi
                if(baris[10].toString().equals("")){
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Sumber Informasi/Informasi didapat dari\"" +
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
                                    "\"valueString\": \""+("Informasi didapat dari : "+baris[9].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_informasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[10]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Tekanan Darah
                if(baris[12].toString().equals("")&&SatuSehatNilai.tensi(baris[11].toString())){
                    arrSplit = baris[11].toString().split("/");
                    sistole="0";
                    try {
                        if(!arrSplit[0].equals("")){
                            sistole=SatuSehatNilai.bulat(arrSplit[0]);
                        }
                    } catch (Exception e) {
                        sistole="0";
                    }
                    diastole="0";
                    try {
                        if(!arrSplit[1].equals("")){
                            diastole=SatuSehatNilai.bulat(arrSplit[1]);
                        }
                    } catch (Exception e) {
                        diastole="0";
                    }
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
                                                "\"code\": \"35094-2\"," +
                                                "\"display\": \"Blood pressure panel\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Darah\"" +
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
                                    "\"component\" : ["+
                                        "{" +
                                            "\"code\" : {" +
                                                "\"coding\" : ["+
                                                    "{" +
                                                        "\"system\" : \"http://loinc.org\"," +
                                                        "\"code\" : \"8480-6\"," +
                                                        "\"display\" : \"Systolic blood pressure\"" +
                                                    "}"+
                                                "]" +
                                            "}," +
                                            "\"valueQuantity\" : {" +
                                                "\"value\" : "+sistole+"," +
                                                "\"unit\" : \"mmHg\"," +
                                                "\"system\" : \"http://unitsofmeasure.org\"," +
                                                "\"code\" : \"mm[Hg]\"" +
                                            "}" +
                                        "}"+","+
                                        "{" +
                                            "\"code\" : {" +
                                                "\"coding\" : ["+
                                                    "{" +
                                                        "\"system\" : \"http://loinc.org\"," +
                                                        "\"code\" : \"8462-4\"," +
                                                        "\"display\" : \"Diastolic blood pressure\"" +
                                                    "}"+
                                                "]" +
                                            "}," +
                                            "\"valueQuantity\" : {" +
                                                "\"value\" : "+diastole+"," +
                                                "\"unit\" : \"mmHg\"," +
                                                "\"system\" : \"http://unitsofmeasure.org\"," +
                                                "\"code\" : \"mm[Hg]\"" +
                                            "}" +
                                        "}"+
                                    "]" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_td=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[12]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(baris[14].toString().equals("")&&!SatuSehatNilai.angka(baris[13].toString()).equals("")){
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
                                                "\"code\": \"8867-4\"," +
                                                "\"display\": \"Heart rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Nadi\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_nadi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[14]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(baris[16].toString().equals("")&&!SatuSehatNilai.angka(baris[15].toString()).equals("")){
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
                                                "\"code\": \"9279-1\"," +
                                                "\"display\": \"Respiratory rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Respirasi\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_rr=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[16]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
                if(baris[18].toString().equals("")&&!SatuSehatNilai.angka(baris[17].toString()).equals("")){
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
                                                "\"code\": \"8310-5\"," +
                                                "\"display\": \"Body temperature\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Suhu\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_suhu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[18]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //GCS
                if(baris[20].toString().equals("")&&!SatuSehatNilai.gcs(baris[19].toString()).equals("")){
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
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"GCS\"" +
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
                                    "\"valueInteger\": " + SatuSehatNilai.gcs(baris[19].toString()) +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_gcs=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[20]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi GCS : "+e);
                    }
                }

                //Berat Badan
                if(baris[22].toString().equals("")&&!SatuSehatNilai.angka(baris[21].toString()).equals("")){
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
                                                "\"code\": \"29463-7\"," +
                                                "\"display\": \"Body weight\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Berat Badan\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[21].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_bb=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[22]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(baris[24].toString().equals("")&&!SatuSehatNilai.angka(baris[23].toString()).equals("")){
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
                                                "\"code\": \"8302-2\"," +
                                                "\"display\": \"Body height\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tinggi Badan\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[23].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_tb=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[24]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //BMI
                if(baris[26].toString().equals("")&&!SatuSehatNilai.angka(baris[25].toString()).equals("")){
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
                                                "\"code\": \"39156-5\"," +
                                                "\"display\": \"Body mass index (BMI) [Ratio]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Indeks Massa Tubuh\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[25].toString()) + "," +
                                        "\"unit\": \"kg/m2\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg/m2\"" +
                                    "}" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_bmi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[26]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi BMI : "+e);
                    }
                }

                //Keluhan Utama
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Keluhan Utama\"" +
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
                                    "\"valueString\": \""+(baris[27].toString().equals("")?"-":baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_keluhan_utama=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[28]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
                if(baris[30].toString().equals("")){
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
                                                "\"code\": \"11348-0\"," +
                                                "\"display\": \"History of Past illness note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Dahulu\"" +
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
                                    "\"valueString\": \""+(baris[29].toString().equals("")?"-":baris[29].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_rpd=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[30]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(baris[32].toString().equals("")){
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
                                        "\"text\": \"Riwayat Penyakit Keluarga\"" +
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
                                    "\"valueString\": \""+(baris[31].toString().equals("")?"-":baris[31].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_rpk=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[32]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Riwayat Penggunaan Obat
                if(baris[34].toString().equals("")){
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
                                        "\"text\": \"Riwayat Penggunaan Obat\"" +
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
                                    "\"valueString\": \""+(baris[33].toString().equals("")?"-":baris[33].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_rpo=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[34]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                    }
                }

                //Alergi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[35].toString().equals("")?"-":baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_alergi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[36]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Alat Bantu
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"100180-9\"," +
                                                "\"display\": \"Assistive mobility devices used\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Alat Bantu\"" +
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
                                    "\"valueString\": \""+(baris[37].toString()+(baris[38].toString().equals("")?"":", "+baris[38].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_alat_bantu=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[39]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Bantu : "+e);
                    }
                }

                //Prothesa
                if(baris[42].toString().equals("")){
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"53350007\"," +
                                                "\"display\": \"Prosthesis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Prothesa\"" +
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
                                    "\"valueString\": \""+(baris[40].toString()+(baris[41].toString().equals("")?"":", "+baris[41].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_prothesa=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[42]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Prothesa : "+e);
                    }
                }

                //ADL
                if(baris[44].toString().equals("")){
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"75276-6\"," +
                                                "\"display\": \"Functional status [Interpretation]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Aktifitas Sehari-hari (ADL)\"" +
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
                                    "\"valueString\": \""+baris[43].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_adl=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[44]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi ADL : "+e);
                    }
                }

                //Status Psikologis
                if(baris[47].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"80296-7\"," +
                                                "\"display\": \"Patient Mood\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Status Psikologis\"" +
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
                                    "\"valueString\": \""+(baris[45].toString()+(baris[46].toString().equals("")?"":", "+baris[46].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_psikologis=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[47]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Psikologis : "+e);
                    }
                }

                //Hubungan Keluarga
                if(baris[49].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"22032002\"," +
                                                "\"display\": \"Family-related social factor\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Hubungan Pasien Dengan Anggota Keluarga\"" +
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
                                    "\"valueString\": \""+baris[48].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_hubungan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[49]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga : "+e);
                    }
                }

                //Tinggal Dengan
                if(baris[52].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"46468-5\"," +
                                                "\"display\": \"Current living arrangement\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tinggal Dengan\"" +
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
                                    "\"valueString\": \""+(baris[50].toString()+(baris[51].toString().equals("")?"":", "+baris[51].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_tinggal_dengan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[52]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggal Dengan : "+e);
                    }
                }

                //Ekonomi
                if(baris[54].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"365550006\"," +
                                                "\"display\": \"Financial circumstances - finding\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Status Ekonomi\"" +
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
                                    "\"valueString\": \""+baris[53].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_ekonomi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[54]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Ekonomi : "+e);
                    }
                }

                //Budaya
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"81364-2\"," +
                                                "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kepercayaan / Budaya / Nilai-nilai Khusus\"" +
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
                                    "\"valueString\": \""+(baris[55].toString()+(baris[56].toString().equals("")?"":", "+baris[56].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_budaya=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[57]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Budaya : "+e);
                    }
                }

                //Edukasi
                if(baris[60].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"311401005\"," +
                                                "\"display\": \"Patient education\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Edukasi Diberikan Kepada\"" +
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
                                    "\"valueString\": \""+(baris[58].toString()+(baris[59].toString().equals("")?"":", "+baris[59].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_edukasi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[60]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Pengkajian Resiko Jatuh
                if(baris[67].toString().equals("")){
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
                                                "\"code\": \"73830-2\"," +
                                                "\"display\": \"Fall risk assessment\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pengkajian Resiko Jatuh (Get Up And Go)\"" +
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
                                    "\"valueString\": \""+("Tidak seimbang/sempoyongan/limbung : "+baris[61].toString()+", Jalan dengan menggunakan alat bantu (kruk, tripot, kursi roda, orang lain) : "+baris[62].toString()+", Menopang saat akan duduk, tampak memegang pinggiran kursi atau meja/benda lain sebagai penopang : "+baris[63].toString()+", Hasil : "+baris[64].toString()+", Dilaporkan ke dokter? : "+baris[65].toString()+(baris[66].toString().equals("")?"":", Keterangan Lapor : "+baris[66].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_resiko_jatuh=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[67]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pengkajian Resiko Jatuh : "+e);
                    }
                }

                //Skrining Gizi
                if(baris[73].toString().equals("")){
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
                                                "\"code\": \"762447008\"," +
                                                "\"display\": \"Screening for nutritional disorder\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skrining Gizi\"" +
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
                                    "\"valueString\": \""+("Apakah ada penurunan berat badan yang tidak diinginkan dalam 6 bulan terakhir? : "+baris[68].toString()+" (Skor "+baris[69].toString()+"), Apakah asupan makan berkurang karena tidak nafsu makan? : "+baris[70].toString()+" (Skor "+baris[71].toString()+"), Total Skor : "+baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_skrining_gizi=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[73]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Pengkajian Nyeri
                if(baris[87].toString().equals("")){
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
                                                "\"code\": \"98137-3\"," +
                                                "\"display\": \"Pain Assessment Report\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pengkajian Nyeri\"" +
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
                                    "\"valueString\": \""+("Nyeri : "+baris[74].toString()+", Provokes : "+baris[75].toString()+(baris[76].toString().equals("")?"":" "+baris[76].toString())+", Kualitas : "+baris[77].toString()+(baris[78].toString().equals("")?"":" "+baris[78].toString())+", Lokasi : "+baris[79].toString()+", Menyebar : "+baris[80].toString()+", Skala Nyeri : "+baris[81].toString()+", Durasi : "+baris[82].toString()+", Nyeri Hilang : "+baris[83].toString()+(baris[84].toString().equals("")?"":" "+baris[84].toString())+", Lapor Ke Dokter : "+baris[85].toString()+(baris[86].toString().equals("")?"":", "+baris[86].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_nyeri=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[87]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                    }
                }

                //Kebutuhan Edukasi
                if(baris[99].toString().equals("")){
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"311401005\"," +
                                                "\"display\": \"Patient education\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kebutuhan Edukasi\"" +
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
                                    "\"valueString\": \""+("Kemampuan Baca Tulis : "+baris[88].toString()+", Kebutuhan Penerjemah : "+baris[89].toString()+(baris[90].toString().equals("")?"":", "+baris[90].toString())+", Hambatan : "+baris[91].toString()+(baris[92].toString().equals("")||baris[92].toString().equals("-")?"":" "+baris[92].toString())+(baris[93].toString().equals("")?"":", "+baris[93].toString())+", Cara Bicara : "+baris[94].toString()+", Bahasa Isyarat : "+baris[95].toString()+", Menerima Informasi : "+baris[96].toString()+(baris[97].toString().equals("")?"":", "+baris[97].toString())+", Metode Belajar : "+baris[98].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_edukasi_kebutuhan=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[99]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Edukasi : "+e);
                    }
                }

                //Frailty Phenotype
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
                                                "\"code\": \"248279007\"," +
                                                "\"display\": \"Frailty\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Frailty Phenotype\"" +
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
                                    "\"valueString\": \""+("Penurunan Berat Badan : "+baris[100].toString()+" (Nilai "+baris[101].toString()+"), Aktifitas Fisik : "+baris[102].toString()+" (Nilai "+baris[103].toString()+"), Kelelahan : "+baris[104].toString()+" (Nilai "+baris[105].toString()+"), Kekuatan : "+baris[106].toString()+" (Nilai "+baris[107].toString()+"), Waktu Berjalan : "+baris[108].toString()+" (Nilai "+baris[109].toString()+"), Nilai Total : "+baris[110].toString()+", Status : "+baris[111].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimBaru("Observation");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_observation_frailty=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[112]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Frailty Phenotype : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if((baris[114].toString().equals("")||baris[114].toString().equals("-"))&&(!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[113].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {"+
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"author\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"period\": {"+
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                    "}" +
                               "}";
                        json=kirimBaru("CarePlan");
                        root = mapper.readTree(json);
                        response = root.path("id");
                        if(!response.asText().equals("")){
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_careplan_rencana=?",2,new String[]{
                                    response.asText(),baris[1].toString()
                                })==true){
                                baris[114]=response.asText();
                            }
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_geriatri.kode_masalah,master_masalah_keperawatan_geriatri.nama_masalah,penilaian_awal_keperawatan_ralan_masalah_geriatri.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_ralan_masalah_geriatri inner join master_masalah_keperawatan_geriatri on penilaian_awal_keperawatan_ralan_masalah_geriatri.kode_masalah=master_masalah_keperawatan_geriatri.kode_masalah "+
                    "where penilaian_awal_keperawatan_ralan_masalah_geriatri.no_rawat=? order by penilaian_awal_keperawatan_ralan_masalah_geriatri.kode_masalah"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        if(rs.getString("id_condition_masalah").equals("")||rs.getString("id_condition_masalah").equals("-")){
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
                                                "\"text\": \""+rs.getString("nama_masalah").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}," +
                                            "\"subject\": {" +
                                                "\"reference\": \"Patient/"+idpasien+"\"" +
                                            "}," +
                                            "\"encounter\": {" +
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"recorder\": {" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                       "}";
                                json=kirimBaru("Condition");
                                root = mapper.readTree(json);
                                response = root.path("id");
                                if(!response.asText().equals("")){
                                    simpanID("penilaian_awal_keperawatan_ralan_masalah_geriatri","no_rawat=? AND kode_masalah=?","id_condition_masalah=?",3,new String[]{
                                        response.asText(),baris[1].toString(),rs.getString("kode_masalah")
                                    });
                                    masalahbuilder.append("{\"reference\": \"Condition/").append(response.asText()).append("\"},");
                                }
                            }catch(Exception e){
                                System.out.println("Notifikasi Masalah Keperawatan : "+e);
                            }
                        }else{
                            masalahbuilder.append("{\"reference\": \"Condition/").append(rs.getString("id_condition_masalah")).append("\"},");
                        }

                        //Rencana Keperawatan per Masalah
                        ps2=koneksi.prepareStatement(
                            "select penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana,master_rencana_keperawatan_geriatri.rencana_keperawatan,penilaian_awal_keperawatan_ralan_rencana_geriatri.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_ralan_rencana_geriatri inner join master_rencana_keperawatan_geriatri on penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana=master_rencana_keperawatan_geriatri.kode_rencana "+
                            "where master_rencana_keperawatan_geriatri.kode_masalah=? and penilaian_awal_keperawatan_ralan_rencana_geriatri.no_rawat=? order by penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana"
                        );
                        try {
                            ps2.setString(1,rs.getString("kode_masalah"));
                            ps2.setString(2,baris[1].toString());
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                if(rs2.getString("id_careplan_rencana").equals("")||rs2.getString("id_careplan_rencana").equals("-")){
                                    try{
                                        headers = new HttpHeaders();
                                        headers.setContentType(MediaType.APPLICATION_JSON);
                                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                        json = "{" +
                                                    "\"resourceType\": \"CarePlan\"," +
                                                    "\"status\": \"active\"," +
                                                    "\"intent\": \"plan\"," +
                                                    "\"title\": \"Rencana Keperawatan\"," +
                                                    "\"description\": \""+rs2.getString("rencana_keperawatan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"subject\": {"+
                                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                                    "}," +
                                                    "\"category\": [" +
                                                        "{" +
                                                            "\"coding\": [" +
                                                                "{" +
                                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                                    "\"code\": \"736271009\"," +
                                                                    "\"display\": \"Outpatient care plan\"" +
                                                                "}" +
                                                            "]" +
                                                        "}" +
                                                    "]," +
                                                    "\"encounter\": {"+
                                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                    "}," +
                                                    "\"author\": {"+
                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                    "}," +
                                                    "\"period\": {"+
                                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                                    "}" +
                                               "}";
                                        json=kirimBaru("CarePlan");
                                        root = mapper.readTree(json);
                                        response = root.path("id");
                                        if(!response.asText().equals("")){
                                            simpanID("penilaian_awal_keperawatan_ralan_rencana_geriatri","no_rawat=? AND kode_rencana=?","id_careplan_rencana=?",3,new String[]{
                                                response.asText(),baris[1].toString(),rs2.getString("kode_rencana")
                                            });
                                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(response.asText()).append("\"},");
                                        }
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                                    }
                                }else{
                                    rencanabuilder.append("{\"reference\": \"CarePlan/").append(rs2.getString("id_careplan_rencana")).append("\"},");
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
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

                //Composition Awal Keperawatan Rawat Jalan Geriatri
                if(!baris[10].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&!baris[36].toString().equals("")&&!baris[39].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[47].toString().equals("")&&!baris[49].toString().equals("")&&!baris[52].toString().equals("")&&!baris[54].toString().equals("")&&!baris[57].toString().equals("")&&!baris[60].toString().equals("")&&!baris[67].toString().equals("")&&!baris[73].toString().equals("")&&!baris[87].toString().equals("")&&!baris[99].toString().equals("")&&!baris[112].toString().equals("")&&(!(!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))||(!baris[114].toString().equals("")&&!baris[114].toString().equals("-")))&&baris[115].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                        }
                        if(!baris[22].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[22].toString()).append("\"},");
                        }
                        if(!baris[24].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[24].toString()).append("\"},");
                        }
                        if(!baris[26].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))&&!baris[114].toString().equals("")&&!baris[114].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[114].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                        }
                        StringBuilder iyembuilder3 = new StringBuilder();
                        if(masalahbuilder.length()>0){
                            masalahbuilder.setLength(masalahbuilder.length()-1);
                            iyembuilder3.append("{\"title\": \"Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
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
                                    "\"title\": \"Penilaian Awal Keperawatan Rawat Jalan Geriatri\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Status Fungsional\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[47].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[49].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[52].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[60].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[67].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pengkajian Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[87].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[99].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Frailty Phenotype\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}" +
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
                            if(simpanID("penilaian_awal_keperawatan_ralan_geriatri","no_rawat=?","id_composition=?",2,new String[]{
                                response.asText(),baris[1].toString()
                            })==true){
                                baris[115]=response.asText();
                            }
                        }
                        iyembuilder=null;
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Awal Keperawatan Rawat Jalan Geriatri : "+e);
                    }
                }
                masalahbuilder=null;
                rencanabuilder=null;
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
                StringBuilder rencanabuilder = new StringBuilder();

                //Informasi
                if(!baris[10].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[10].toString()+"\"," +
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
                                                "\"code\": \"8674-4\"," +
                                                "\"display\": \"History source\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Sumber Informasi/Informasi didapat dari\"" +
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
                                    "\"valueString\": \""+("Informasi didapat dari : "+baris[9].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[10].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Informasi : "+e);
                    }
                }

                //Tekanan Darah
                if(!baris[12].toString().equals("")&&SatuSehatNilai.tensi(baris[11].toString())){
                    arrSplit = baris[11].toString().split("/");
                    sistole="0";
                    try {
                        if(!arrSplit[0].equals("")){
                            sistole=SatuSehatNilai.bulat(arrSplit[0]);
                        }
                    } catch (Exception e) {
                        sistole="0";
                    }
                    diastole="0";
                    try {
                        if(!arrSplit[1].equals("")){
                            diastole=SatuSehatNilai.bulat(arrSplit[1]);
                        }
                    } catch (Exception e) {
                        diastole="0";
                    }
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[12].toString()+"\"," +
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
                                                "\"code\": \"35094-2\"," +
                                                "\"display\": \"Blood pressure panel\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tekanan Darah\"" +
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
                                    "\"component\" : ["+
                                        "{" +
                                            "\"code\" : {" +
                                                "\"coding\" : ["+
                                                    "{" +
                                                        "\"system\" : \"http://loinc.org\"," +
                                                        "\"code\" : \"8480-6\"," +
                                                        "\"display\" : \"Systolic blood pressure\"" +
                                                    "}"+
                                                "]" +
                                            "}," +
                                            "\"valueQuantity\" : {" +
                                                "\"value\" : "+sistole+"," +
                                                "\"unit\" : \"mmHg\"," +
                                                "\"system\" : \"http://unitsofmeasure.org\"," +
                                                "\"code\" : \"mm[Hg]\"" +
                                            "}" +
                                        "}"+","+
                                        "{" +
                                            "\"code\" : {" +
                                                "\"coding\" : ["+
                                                    "{" +
                                                        "\"system\" : \"http://loinc.org\"," +
                                                        "\"code\" : \"8462-4\"," +
                                                        "\"display\" : \"Diastolic blood pressure\"" +
                                                    "}"+
                                                "]" +
                                            "}," +
                                            "\"valueQuantity\" : {" +
                                                "\"value\" : "+diastole+"," +
                                                "\"unit\" : \"mmHg\"," +
                                                "\"system\" : \"http://unitsofmeasure.org\"," +
                                                "\"code\" : \"mm[Hg]\"" +
                                            "}" +
                                        "}"+
                                    "]" +
                               "}";
                        json=kirimUbah("Observation",baris[12].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tekanan Darah : "+e);
                    }
                }

                //Nadi
                if(!baris[14].toString().equals("")&&!SatuSehatNilai.angka(baris[13].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[14].toString()+"\"," +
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
                                                "\"code\": \"8867-4\"," +
                                                "\"display\": \"Heart rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Nadi\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[13].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[14].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Nadi : "+e);
                    }
                }

                //Respirasi
                if(!baris[16].toString().equals("")&&!SatuSehatNilai.angka(baris[15].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[16].toString()+"\"," +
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
                                                "\"code\": \"9279-1\"," +
                                                "\"display\": \"Respiratory rate\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Respirasi\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[15].toString()) + "," +
                                        "\"unit\": \"/min\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"/min\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[16].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Respirasi : "+e);
                    }
                }

                //Suhu
                if(!baris[18].toString().equals("")&&!SatuSehatNilai.angka(baris[17].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[18].toString()+"\"," +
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
                                                "\"code\": \"8310-5\"," +
                                                "\"display\": \"Body temperature\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Suhu\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[17].toString()) + "," +
                                        "\"unit\": \"degree Celsius\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"Cel\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[18].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Suhu : "+e);
                    }
                }

                //GCS
                if(!baris[20].toString().equals("")&&!SatuSehatNilai.gcs(baris[19].toString()).equals("")){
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
                                                "\"code\": \"9269-2\"," +
                                                "\"display\": \"Glasgow coma score total\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"GCS\"" +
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
                                    "\"valueInteger\": " + SatuSehatNilai.gcs(baris[19].toString()) +
                               "}";
                        json=kirimUbah("Observation",baris[20].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi GCS : "+e);
                    }
                }

                //Berat Badan
                if(!baris[22].toString().equals("")&&!SatuSehatNilai.angka(baris[21].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[22].toString()+"\"," +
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
                                                "\"code\": \"29463-7\"," +
                                                "\"display\": \"Body weight\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Berat Badan\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[21].toString()) + "," +
                                        "\"unit\": \"kg\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[22].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Berat Badan : "+e);
                    }
                }

                //Tinggi Badan
                if(!baris[24].toString().equals("")&&!SatuSehatNilai.angka(baris[23].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[24].toString()+"\"," +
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
                                                "\"code\": \"8302-2\"," +
                                                "\"display\": \"Body height\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tinggi Badan\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[23].toString()) + "," +
                                        "\"unit\": \"cm\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"cm\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[24].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggi Badan : "+e);
                    }
                }

                //BMI
                if(!baris[26].toString().equals("")&&!SatuSehatNilai.angka(baris[25].toString()).equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[26].toString()+"\"," +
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
                                                "\"code\": \"39156-5\"," +
                                                "\"display\": \"Body mass index (BMI) [Ratio]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Indeks Massa Tubuh\"" +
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
                                    "\"valueQuantity\": {" +
                                        "\"value\": " + SatuSehatNilai.angka(baris[25].toString()) + "," +
                                        "\"unit\": \"kg/m2\"," +
                                        "\"system\": \"http://unitsofmeasure.org\"," +
                                        "\"code\": \"kg/m2\"" +
                                    "}" +
                               "}";
                        json=kirimUbah("Observation",baris[26].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi BMI : "+e);
                    }
                }

                //Keluhan Utama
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
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"10154-3\"," +
                                                "\"display\": \"Chief complaint Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Keluhan Utama\"" +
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
                                    "\"valueString\": \""+(baris[27].toString().equals("")?"-":baris[27].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[28].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Keluhan Utama : "+e);
                    }
                }

                //Riwayat Penyakit Dahulu
                if(!baris[30].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[30].toString()+"\"," +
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
                                                "\"code\": \"11348-0\"," +
                                                "\"display\": \"History of Past illness note\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Riwayat Penyakit Dahulu\"" +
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
                                    "\"valueString\": \""+(baris[29].toString().equals("")?"-":baris[29].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[30].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Dahulu : "+e);
                    }
                }

                //Riwayat Penyakit Keluarga
                if(!baris[32].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[32].toString()+"\"," +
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
                                        "\"text\": \"Riwayat Penyakit Keluarga\"" +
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
                                    "\"valueString\": \""+(baris[31].toString().equals("")?"-":baris[31].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[32].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penyakit Keluarga : "+e);
                    }
                }

                //Riwayat Penggunaan Obat
                if(!baris[34].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[34].toString()+"\"," +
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
                                        "\"text\": \"Riwayat Penggunaan Obat\"" +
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
                                    "\"valueString\": \""+(baris[33].toString().equals("")?"-":baris[33].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[34].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Riwayat Penggunaan Obat : "+e);
                    }
                }

                //Alergi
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
                                        "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                    "}," +
                                    "\"effectiveDateTime\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"issued\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                    "\"valueString\": \""+(baris[35].toString().equals("")?"-":baris[35].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[36].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alergi : "+e);
                    }
                }

                //Alat Bantu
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
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"100180-9\"," +
                                                "\"display\": \"Assistive mobility devices used\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Alat Bantu\"" +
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
                                    "\"valueString\": \""+(baris[37].toString()+(baris[38].toString().equals("")?"":", "+baris[38].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[39].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Alat Bantu : "+e);
                    }
                }

                //Prothesa
                if(!baris[42].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[42].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"53350007\"," +
                                                "\"display\": \"Prosthesis\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Prothesa\"" +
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
                                    "\"valueString\": \""+(baris[40].toString()+(baris[41].toString().equals("")?"":", "+baris[41].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[42].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Prothesa : "+e);
                    }
                }

                //ADL
                if(!baris[44].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[44].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"activity\"," +
                                                    "\"display\": \"Activity\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"75276-6\"," +
                                                "\"display\": \"Functional status [Interpretation]\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Aktifitas Sehari-hari (ADL)\"" +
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
                                    "\"valueString\": \""+baris[43].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[44].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi ADL : "+e);
                    }
                }

                //Status Psikologis
                if(!baris[47].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[47].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"80296-7\"," +
                                                "\"display\": \"Patient Mood\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Status Psikologis\"" +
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
                                    "\"valueString\": \""+(baris[45].toString()+(baris[46].toString().equals("")?"":", "+baris[46].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[47].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Status Psikologis : "+e);
                    }
                }

                //Hubungan Keluarga
                if(!baris[49].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[49].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"22032002\"," +
                                                "\"display\": \"Family-related social factor\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Hubungan Pasien Dengan Anggota Keluarga\"" +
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
                                    "\"valueString\": \""+baris[48].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[49].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Hubungan Keluarga : "+e);
                    }
                }

                //Tinggal Dengan
                if(!baris[52].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[52].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"46468-5\"," +
                                                "\"display\": \"Current living arrangement\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Tinggal Dengan\"" +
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
                                    "\"valueString\": \""+(baris[50].toString()+(baris[51].toString().equals("")?"":", "+baris[51].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[52].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Tinggal Dengan : "+e);
                    }
                }

                //Ekonomi
                if(!baris[54].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[54].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"365550006\"," +
                                                "\"display\": \"Financial circumstances - finding\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Status Ekonomi\"" +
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
                                    "\"valueString\": \""+baris[53].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[54].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Ekonomi : "+e);
                    }
                }

                //Budaya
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
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://loinc.org\"," +
                                                "\"code\": \"81364-2\"," +
                                                "\"display\": \"Religious or cultural beliefs Narrative - Reported\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kepercayaan / Budaya / Nilai-nilai Khusus\"" +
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
                                    "\"valueString\": \""+(baris[55].toString()+(baris[56].toString().equals("")?"":", "+baris[56].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[57].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Budaya : "+e);
                    }
                }

                //Edukasi
                if(!baris[60].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[60].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"311401005\"," +
                                                "\"display\": \"Patient education\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Edukasi Diberikan Kepada\"" +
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
                                    "\"valueString\": \""+(baris[58].toString()+(baris[59].toString().equals("")?"":", "+baris[59].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[60].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Edukasi : "+e);
                    }
                }

                //Pengkajian Resiko Jatuh
                if(!baris[67].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[67].toString()+"\"," +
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
                                                "\"code\": \"73830-2\"," +
                                                "\"display\": \"Fall risk assessment\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pengkajian Resiko Jatuh (Get Up And Go)\"" +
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
                                    "\"valueString\": \""+("Tidak seimbang/sempoyongan/limbung : "+baris[61].toString()+", Jalan dengan menggunakan alat bantu (kruk, tripot, kursi roda, orang lain) : "+baris[62].toString()+", Menopang saat akan duduk, tampak memegang pinggiran kursi atau meja/benda lain sebagai penopang : "+baris[63].toString()+", Hasil : "+baris[64].toString()+", Dilaporkan ke dokter? : "+baris[65].toString()+(baris[66].toString().equals("")?"":", Keterangan Lapor : "+baris[66].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[67].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pengkajian Resiko Jatuh : "+e);
                    }
                }

                //Skrining Gizi
                if(!baris[73].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[73].toString()+"\"," +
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
                                                "\"code\": \"762447008\"," +
                                                "\"display\": \"Screening for nutritional disorder\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Skrining Gizi\"" +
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
                                    "\"valueString\": \""+("Apakah ada penurunan berat badan yang tidak diinginkan dalam 6 bulan terakhir? : "+baris[68].toString()+" (Skor "+baris[69].toString()+"), Apakah asupan makan berkurang karena tidak nafsu makan? : "+baris[70].toString()+" (Skor "+baris[71].toString()+"), Total Skor : "+baris[72].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[73].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Skrining Gizi : "+e);
                    }
                }

                //Pengkajian Nyeri
                if(!baris[87].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[87].toString()+"\"," +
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
                                                "\"code\": \"98137-3\"," +
                                                "\"display\": \"Pain Assessment Report\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Pengkajian Nyeri\"" +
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
                                    "\"valueString\": \""+("Nyeri : "+baris[74].toString()+", Provokes : "+baris[75].toString()+(baris[76].toString().equals("")?"":" "+baris[76].toString())+", Kualitas : "+baris[77].toString()+(baris[78].toString().equals("")?"":" "+baris[78].toString())+", Lokasi : "+baris[79].toString()+", Menyebar : "+baris[80].toString()+", Skala Nyeri : "+baris[81].toString()+", Durasi : "+baris[82].toString()+", Nyeri Hilang : "+baris[83].toString()+(baris[84].toString().equals("")?"":" "+baris[84].toString())+", Lapor Ke Dokter : "+baris[85].toString()+(baris[86].toString().equals("")?"":", "+baris[86].toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[87].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Pengkajian Nyeri : "+e);
                    }
                }

                //Kebutuhan Edukasi
                if(!baris[99].toString().equals("")){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Observation\"," +
                                    "\"id\": \""+baris[99].toString()+"\"," +
                                    "\"status\": \"final\"," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://terminology.hl7.org/CodeSystem/observation-category\"," +
                                                    "\"code\": \"social-history\"," +
                                                    "\"display\": \"Social History\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://snomed.info/sct\"," +
                                                "\"code\": \"311401005\"," +
                                                "\"display\": \"Patient education\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Kebutuhan Edukasi\"" +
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
                                    "\"valueString\": \""+("Kemampuan Baca Tulis : "+baris[88].toString()+", Kebutuhan Penerjemah : "+baris[89].toString()+(baris[90].toString().equals("")?"":", "+baris[90].toString())+", Hambatan : "+baris[91].toString()+(baris[92].toString().equals("")||baris[92].toString().equals("-")?"":" "+baris[92].toString())+(baris[93].toString().equals("")?"":", "+baris[93].toString())+", Cara Bicara : "+baris[94].toString()+", Bahasa Isyarat : "+baris[95].toString()+", Menerima Informasi : "+baris[96].toString()+(baris[97].toString().equals("")?"":", "+baris[97].toString())+", Metode Belajar : "+baris[98].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[99].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Kebutuhan Edukasi : "+e);
                    }
                }

                //Frailty Phenotype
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
                                                "\"code\": \"248279007\"," +
                                                "\"display\": \"Frailty\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Frailty Phenotype\"" +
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
                                    "\"valueString\": \""+("Penurunan Berat Badan : "+baris[100].toString()+" (Nilai "+baris[101].toString()+"), Aktifitas Fisik : "+baris[102].toString()+" (Nilai "+baris[103].toString()+"), Kelelahan : "+baris[104].toString()+" (Nilai "+baris[105].toString()+"), Kekuatan : "+baris[106].toString()+" (Nilai "+baris[107].toString()+"), Waktu Berjalan : "+baris[108].toString()+" (Nilai "+baris[109].toString()+"), Nilai Total : "+baris[110].toString()+", Status : "+baris[111].toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                               "}";
                        json=kirimUbah("Observation",baris[112].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Frailty Phenotype : "+e);
                    }
                }

                //Rencana Keperawatan Lainnya
                if(!baris[114].toString().equals("")&&!baris[114].toString().equals("-")&&(!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))){
                    try{
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"CarePlan\"," +
                                    "\"id\": \""+baris[114].toString()+"\"," +
                                    "\"status\": \"active\"," +
                                    "\"intent\": \"plan\"," +
                                    "\"title\": \"Rencana Keperawatan Lainnya\"," +
                                    "\"description\": \""+baris[113].toString().replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                    "\"subject\": {"+
                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                    "}," +
                                    "\"category\": [" +
                                        "{" +
                                            "\"coding\": [" +
                                                "{" +
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"736271009\"," +
                                                    "\"display\": \"Outpatient care plan\"" +
                                                "}" +
                                            "]" +
                                        "}" +
                                    "]," +
                                    "\"encounter\": {"+
                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                    "}," +
                                    "\"author\": {"+
                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                    "}," +
                                    "\"period\": {"+
                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                    "}" +
                               "}";
                        json=kirimUbah("CarePlan",baris[114].toString());
                    }catch(Exception e){
                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                    }
                }

                //Masalah Keperawatan
                ps=koneksi.prepareStatement(
                    "select master_masalah_keperawatan_geriatri.kode_masalah,master_masalah_keperawatan_geriatri.nama_masalah,penilaian_awal_keperawatan_ralan_masalah_geriatri.id_condition_masalah "+
                    "from penilaian_awal_keperawatan_ralan_masalah_geriatri inner join master_masalah_keperawatan_geriatri on penilaian_awal_keperawatan_ralan_masalah_geriatri.kode_masalah=master_masalah_keperawatan_geriatri.kode_masalah "+
                    "where penilaian_awal_keperawatan_ralan_masalah_geriatri.no_rawat=? order by penilaian_awal_keperawatan_ralan_masalah_geriatri.kode_masalah"
                );
                try {
                    ps.setString(1,baris[1].toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        if(!rs.getString("id_condition_masalah").equals("")&&!rs.getString("id_condition_masalah").equals("-")){
                            try{
                                headers = new HttpHeaders();
                                headers.setContentType(MediaType.APPLICATION_JSON);
                                headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                json = "{" +
                                            "\"resourceType\": \"Condition\"," +
                                            "\"id\": \""+rs.getString("id_condition_masalah")+"\"," +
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
                                                "\"text\": \""+rs.getString("nama_masalah").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                            "}," +
                                            "\"subject\": {" +
                                                "\"reference\": \"Patient/"+idpasien+"\"" +
                                            "}," +
                                            "\"encounter\": {" +
                                                "\"reference\": \"Encounter/"+baris[5].toString()+"\"" +
                                            "}," +
                                            "\"recordedDate\": \""+baris[8].toString().replace(" ", "T")+"+07:00\"," +
                                            "\"recorder\": {" +
                                                "\"reference\": \"Practitioner/"+iddokter+"\"" +
                                            "}" +
                                       "}";
                                json=kirimUbah("Condition",rs.getString("id_condition_masalah"));
                                masalahbuilder.append("{\"reference\": \"Condition/").append(rs.getString("id_condition_masalah")).append("\"},");
                            }catch(Exception e){
                                System.out.println("Notifikasi Masalah Keperawatan : "+e);
                            }
                        }

                        //Rencana Keperawatan per Masalah
                        ps2=koneksi.prepareStatement(
                            "select penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana,master_rencana_keperawatan_geriatri.rencana_keperawatan,penilaian_awal_keperawatan_ralan_rencana_geriatri.id_careplan_rencana "+
                            "from penilaian_awal_keperawatan_ralan_rencana_geriatri inner join master_rencana_keperawatan_geriatri on penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana=master_rencana_keperawatan_geriatri.kode_rencana "+
                            "where master_rencana_keperawatan_geriatri.kode_masalah=? and penilaian_awal_keperawatan_ralan_rencana_geriatri.no_rawat=? order by penilaian_awal_keperawatan_ralan_rencana_geriatri.kode_rencana"
                        );
                        try {
                            ps2.setString(1,rs.getString("kode_masalah"));
                            ps2.setString(2,baris[1].toString());
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                if(!rs2.getString("id_careplan_rencana").equals("")&&!rs2.getString("id_careplan_rencana").equals("-")){
                                    try{
                                        headers = new HttpHeaders();
                                        headers.setContentType(MediaType.APPLICATION_JSON);
                                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                                        json = "{" +
                                                    "\"resourceType\": \"CarePlan\"," +
                                                    "\"id\": \""+rs2.getString("id_careplan_rencana")+"\"," +
                                                    "\"status\": \"active\"," +
                                                    "\"intent\": \"plan\"," +
                                                    "\"title\": \"Rencana Keperawatan\"," +
                                                    "\"description\": \""+rs2.getString("rencana_keperawatan").replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"," +
                                                    "\"subject\": {"+
                                                        "\"reference\": \"Patient/" + idpasien + "\""+
                                                    "}," +
                                                    "\"category\": [" +
                                                        "{" +
                                                            "\"coding\": [" +
                                                                "{" +
                                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                                    "\"code\": \"736271009\"," +
                                                                    "\"display\": \"Outpatient care plan\"" +
                                                                "}" +
                                                            "]" +
                                                        "}" +
                                                    "]," +
                                                    "\"encounter\": {"+
                                                        "\"reference\": \"Encounter/" + baris[5].toString() + "\""+
                                                    "}," +
                                                    "\"author\": {"+
                                                        "\"reference\": \"Practitioner/" + iddokter + "\""+
                                                    "}," +
                                                    "\"period\": {"+
                                                        "\"start\": \""+baris[8].toString().replace(" ", "T")+"+07:00\""+
                                                    "}" +
                                               "}";
                                        json=kirimUbah("CarePlan",rs2.getString("id_careplan_rencana"));
                                        rencanabuilder.append("{\"reference\": \"CarePlan/").append(rs2.getString("id_careplan_rencana")).append("\"},");
                                    }catch(Exception e){
                                        System.out.println("Notifikasi Rencana Keperawatan : "+e);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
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

                //Composition Awal Keperawatan Rawat Jalan Geriatri
                if(!baris[10].toString().equals("")&&!baris[28].toString().equals("")&&!baris[30].toString().equals("")&&!baris[32].toString().equals("")&&!baris[34].toString().equals("")&&!baris[36].toString().equals("")&&!baris[39].toString().equals("")&&!baris[42].toString().equals("")&&!baris[44].toString().equals("")&&!baris[47].toString().equals("")&&!baris[49].toString().equals("")&&!baris[52].toString().equals("")&&!baris[54].toString().equals("")&&!baris[57].toString().equals("")&&!baris[60].toString().equals("")&&!baris[67].toString().equals("")&&!baris[73].toString().equals("")&&!baris[87].toString().equals("")&&!baris[99].toString().equals("")&&!baris[112].toString().equals("")&&(!(!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))||(!baris[114].toString().equals("")&&!baris[114].toString().equals("-")))&&!baris[115].toString().equals("")){
                    try{
                        StringBuilder iyembuilder = new StringBuilder();
                        if(!baris[12].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[12].toString()).append("\"},");
                        }
                        if(!baris[14].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[14].toString()).append("\"},");
                        }
                        if(!baris[16].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[16].toString()).append("\"},");
                        }
                        if(!baris[18].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[18].toString()).append("\"},");
                        }
                        if(!baris[20].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[20].toString()).append("\"},");
                        }
                        if(!baris[22].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[22].toString()).append("\"},");
                        }
                        if(!baris[24].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[24].toString()).append("\"},");
                        }
                        if(!baris[26].toString().equals("")){
                            iyembuilder.append("{\"reference\": \"Observation/").append(baris[26].toString()).append("\"},");
                        }
                        if(iyembuilder.length()>0){
                            iyembuilder.setLength(iyembuilder.length()-1);
                            iyembuilder.insert(0,"{\"title\": \"Tanda Vital\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"8716-3\",\"display\": \"Vital signs note\"}]},\"entry\": [").append("]},");
                        }
                        StringBuilder iyembuilder2 = new StringBuilder();
                        if((!baris[113].toString().equals("")&&!baris[113].toString().equals("-"))&&!baris[114].toString().equals("")&&!baris[114].toString().equals("-")){
                            rencanabuilder.append("{\"reference\": \"CarePlan/").append(baris[114].toString()).append("\"},");
                        }
                        if(rencanabuilder.length()>0){
                            rencanabuilder.setLength(rencanabuilder.length()-1);
                            iyembuilder2.append("{\"title\": \"Rencana Keperawatan\",\"entry\": [").append(rencanabuilder.toString()).append("]}");
                        }
                        StringBuilder iyembuilder3 = new StringBuilder();
                        if(masalahbuilder.length()>0){
                            masalahbuilder.setLength(masalahbuilder.length()-1);
                            iyembuilder3.append("{\"title\": \"Masalah Keperawatan\",\"code\": {\"coding\": [{\"system\": \"http://loinc.org\",\"code\": \"11450-4\",\"display\": \"Problem list - Reported\"}]},\"entry\": [").append(masalahbuilder.toString()).append("]}");
                        }
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                        json = "{" +
                                    "\"resourceType\": \"Composition\"," +
                                    "\"id\": \""+baris[115].toString()+"\"," +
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
                                    "\"title\": \"Penilaian Awal Keperawatan Rawat Jalan Geriatri\"," +
                                    "\"section\": [" +
                                        "{" +
                                            "\"title\": \"Anamnesa & Riwayat\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[10].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[28].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[30].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[32].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[34].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[36].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        iyembuilder.toString()+
                                        "{" +
                                            "\"title\": \"Status Fungsional\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[39].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[42].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[44].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Psikososial\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[47].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[49].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[52].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[54].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[57].toString()+"\"}," +
                                                "{\"reference\": \"Observation/"+baris[60].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Risiko Jatuh\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[67].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Skrining Gizi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[73].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Pengkajian Nyeri\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[87].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Kebutuhan Edukasi\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[99].toString()+"\"}" +
                                            "]" +
                                        "}" + "," +
                                        "{" +
                                            "\"title\": \"Frailty Phenotype\"," +
                                            "\"entry\": [" +
                                                "{\"reference\": \"Observation/"+baris[112].toString()+"\"}" +
                                            "]" +
                                        "}"+
                                        (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        (iyembuilder2.length()>0?","+iyembuilder2.toString():"")+
                                    "]" +
                               "}";
                        json=kirimUbah("Composition",baris[115].toString());
                        iyembuilder=null;
                        iyembuilder2=null;
                        iyembuilder3=null;
                    }catch(Exception e){
                        System.out.println("Notifikasi Composition Awal Keperawatan Rawat Jalan Geriatri : "+e);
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
