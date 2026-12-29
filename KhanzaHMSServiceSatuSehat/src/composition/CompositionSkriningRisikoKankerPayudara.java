package composition;

import fungsi.SatuSehatNilai;
import javax.swing.table.DefaultTableModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

/**
 *
 * @author khanzasoft
 */
public class CompositionSkriningRisikoKankerPayudara extends Composition {
    public CompositionSkriningRisikoKankerPayudara() {
        tabMode=new DefaultTableModel(null,new String[]{
                "P","No.Rawat","No.RM","Nama Pasien","No.KTP Pasien","ID Encounter","Petugas","No.KTP Praktisi","Tanggal","Faktor Risiko Awal1","Nilai Risiko Awal1","ID Observation Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara","Faktor Risiko Awal2",
                "Nilai Risiko Awal2","ID Observation Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara","Faktor Risiko Awal3","Nilai Risiko Awal3","ID Observation Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun",
                "Faktor Risiko Awal4","Nilai Risiko Awal4","ID Observation Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok","Faktor Risiko Awal5","Nilai Risiko Awal5","ID Observation Faktor Awal 5 - Mengkonsumsi Alkohol","Faktor Risiko Awal6","Nilai Risiko Awal6",
                "ID Observation Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi","Faktor Risiko Awal7","Nilai Risiko Awal7","ID Observation Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji",
                "Faktor Risiko Awal8","Nilai Risiko Awal8","ID Observation Faktor Awal 8 - Menarche Di Usia Sangat Muda","Faktor Risiko Awal9","Nilai Risiko Awal9","ID Observation Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun",
                "Faktor Risiko Awal10","Nilai Risiko Awal10","ID Observation Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun","Faktor Risiko Awal11","Nilai Risiko Awal11","ID Observation Faktor Awal 11 - Ras Kulit Putih (Kaukasia)",
                "Faktor Risiko Awal12","Nilai Risiko Awal12","ID Observation Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2","Faktor Risiko Awal13","Nilai Risiko Awal13","ID Observation Faktor Awal 13 - Berjenis Kelamin Perempuan","Faktor Risiko Awal14",
                "Nilai Risiko Awal14","ID Observation Faktor Awal 14 - Obesitas","Faktor Risiko Tinggi1","Nilai Risiko Tinggi1","ID Observation Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak","Faktor Risiko Tinggi2","Nilai Risiko Tinggi2",
                "ID Observation Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan","Faktor Risiko Tinggi3","Nilai Risiko Tinggi3","ID Observation Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon",
                "Faktor Risiko Tinggi4","Nilai Risiko Tinggi4","ID Observation Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun","Faktor Risiko Tinggi5","Nilai Risiko Tinggi5",
                "ID Observation Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara","Faktor Risiko Tinggi6","Nilai Risiko Tinggi6","ID Observation Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan",
                "Faktor Risiko Tinggi7","Nilai Risiko Tinggi7","ID Observation Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat","Faktor Risiko Tinggi8","Nilai Risiko Tinggi8",
                "ID Observation Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun","Faktor Risiko Tinggi9","Nilai Risiko Tinggi9","ID Observation Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara","Faktor Risiko Tinggi10","Nilai Risiko Tinggi10",
                "ID Observation Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara","Faktor Risiko Tinggi11","Nilai Risiko Tinggi11","ID Observation Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium","Faktor Risiko Tinggi12",
                "Nilai Risiko Tinggi12","ID Observation Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi","Faktor Risiko Tinggi13","Nilai Risiko Tinggi13","ID Observation Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker",
                "Faktor Kecurigaan Ganas1","Nilai Kecurigaan Ganas1","ID Observation Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara","Faktor Kecurigaan Ganas2","Nilai Kecurigaan Ganas2","ID Observation Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam",
                "Faktor Kecurigaan Ganas3","Nilai Kecurigaan Ganas3","ID Observation Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus","Faktor Kecurigaan Ganas4","Nilai Kecurigaan Ganas4",
                "ID Observation Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah","Faktor Kecurigaan Ganas5","Nilai Kecurigaan Ganas5","ID Observation Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm",
                "Faktor Kecurigaan Ganas6","Nilai Kecurigaan Ganas6","ID Observation Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat","Faktor Kecurigaan Ganas7","Nilai Kecurigaan Ganas7","ID Observation Kecurigaan Keganasan 7 - Lengan Bengkak",
                "Faktor Kecurigaan Ganas8","Nilai Kecurigaan Ganas8","ID Observation Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu","Total Skor","ID Observation Total Skor","Hasil Sadanis",
                "ID Observation Hasil Pemeriksaan SADANIS","Tindak Lanjut Sadanis","ID Observation Tindak Lanjut SADANIS","Hasil Skrining","Keterangan","ID Observation Hasil Skrining","Nip","ID Observation Petugas","ID Composition"
        });
    }

    @Override
    protected void tampil(String tanggal1,String tanggal2) {
        try{
            ps=koneksi.prepareStatement(
               "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_encounter.id_encounter,pegawai.nama,pegawai.no_ktp as ktppraktisi,date_format(skrining_risiko_kanker_payudara.tanggal,'%Y-%m-%d %H:%i:%s') as tanggal,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal1,skrining_risiko_kanker_payudara.nilai_risiko_awal1,skrining_risiko_kanker_payudara.id_observation_risiko_awal1,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal2,skrining_risiko_kanker_payudara.nilai_risiko_awal2,skrining_risiko_kanker_payudara.id_observation_risiko_awal2,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal3,skrining_risiko_kanker_payudara.nilai_risiko_awal3,skrining_risiko_kanker_payudara.id_observation_risiko_awal3,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal4,skrining_risiko_kanker_payudara.nilai_risiko_awal4,skrining_risiko_kanker_payudara.id_observation_risiko_awal4,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal5,skrining_risiko_kanker_payudara.nilai_risiko_awal5,skrining_risiko_kanker_payudara.id_observation_risiko_awal5,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal6,skrining_risiko_kanker_payudara.nilai_risiko_awal6,skrining_risiko_kanker_payudara.id_observation_risiko_awal6,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal7,skrining_risiko_kanker_payudara.nilai_risiko_awal7,skrining_risiko_kanker_payudara.id_observation_risiko_awal7,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal8,skrining_risiko_kanker_payudara.nilai_risiko_awal8,skrining_risiko_kanker_payudara.id_observation_risiko_awal8,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal9,skrining_risiko_kanker_payudara.nilai_risiko_awal9,skrining_risiko_kanker_payudara.id_observation_risiko_awal9,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal10,skrining_risiko_kanker_payudara.nilai_risiko_awal10,skrining_risiko_kanker_payudara.id_observation_risiko_awal10,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal11,skrining_risiko_kanker_payudara.nilai_risiko_awal11,skrining_risiko_kanker_payudara.id_observation_risiko_awal11,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal12,skrining_risiko_kanker_payudara.nilai_risiko_awal12,skrining_risiko_kanker_payudara.id_observation_risiko_awal12,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal13,skrining_risiko_kanker_payudara.nilai_risiko_awal13,skrining_risiko_kanker_payudara.id_observation_risiko_awal13,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_awal14,skrining_risiko_kanker_payudara.nilai_risiko_awal14,skrining_risiko_kanker_payudara.id_observation_risiko_awal14,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi1,skrining_risiko_kanker_payudara.nilai_risiko_tinggi1,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi1,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi2,skrining_risiko_kanker_payudara.nilai_risiko_tinggi2,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi2,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi3,skrining_risiko_kanker_payudara.nilai_risiko_tinggi3,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi3,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi4,skrining_risiko_kanker_payudara.nilai_risiko_tinggi4,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi4,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi5,skrining_risiko_kanker_payudara.nilai_risiko_tinggi5,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi5,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi6,skrining_risiko_kanker_payudara.nilai_risiko_tinggi6,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi6,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi7,skrining_risiko_kanker_payudara.nilai_risiko_tinggi7,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi7,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi8,skrining_risiko_kanker_payudara.nilai_risiko_tinggi8,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi8,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi9,skrining_risiko_kanker_payudara.nilai_risiko_tinggi9,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi9,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi10,skrining_risiko_kanker_payudara.nilai_risiko_tinggi10,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi10,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi11,skrining_risiko_kanker_payudara.nilai_risiko_tinggi11,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi11,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi12,skrining_risiko_kanker_payudara.nilai_risiko_tinggi12,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi12,"+
               "skrining_risiko_kanker_payudara.faktor_risiko_tinggi13,skrining_risiko_kanker_payudara.nilai_risiko_tinggi13,skrining_risiko_kanker_payudara.id_observation_risiko_tinggi13,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas1,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas1,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas1,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas2,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas2,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas2,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas3,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas3,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas3,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas4,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas4,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas4,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas5,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas5,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas5,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas6,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas6,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas6,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas7,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas7,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas7,"+
               "skrining_risiko_kanker_payudara.faktor_kecurigaan_ganas8,skrining_risiko_kanker_payudara.nilai_kecurigaan_ganas8,skrining_risiko_kanker_payudara.id_observation_kecurigaan_ganas8,"+
               "skrining_risiko_kanker_payudara.total_skor,skrining_risiko_kanker_payudara.id_observation_total,skrining_risiko_kanker_payudara.hasil_sadanis,"+
               "skrining_risiko_kanker_payudara.id_observation_hasil_sadanis,skrining_risiko_kanker_payudara.tindak_lanjut_sadanis,skrining_risiko_kanker_payudara.id_observation_tindak_lanjut_sadanis,"+
               "skrining_risiko_kanker_payudara.hasil_skrining,skrining_risiko_kanker_payudara.keterangan,skrining_risiko_kanker_payudara.id_observation_hasil,ifnull((select petugas.nama from petugas where petugas.nip=skrining_risiko_kanker_payudara.nip),'') as nip,"+
               "skrining_risiko_kanker_payudara.id_observation_petugas,skrining_risiko_kanker_payudara.id_composition "+
               "from reg_periksa inner join skrining_risiko_kanker_payudara on reg_periksa.no_rawat=skrining_risiko_kanker_payudara.no_rawat inner join pegawai on skrining_risiko_kanker_payudara.nip=pegawai.nik "+
               "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where skrining_risiko_kanker_payudara.tanggal between ? and ? "+
               "and skrining_risiko_kanker_payudara.id_composition"+saring+" "
            );
            try {
                ps.setString(1,tanggal1+" 00:00:00");
                ps.setString(2,tanggal2+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        true,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("id_encounter"),rs.getString("nama"),
                        rs.getString("ktppraktisi"),rs.getString("tanggal"),rs.getString("faktor_risiko_awal1"),rs.getString("nilai_risiko_awal1"),rs.getString("id_observation_risiko_awal1"),
                        rs.getString("faktor_risiko_awal2"),rs.getString("nilai_risiko_awal2"),rs.getString("id_observation_risiko_awal2"),rs.getString("faktor_risiko_awal3"),
                        rs.getString("nilai_risiko_awal3"),rs.getString("id_observation_risiko_awal3"),rs.getString("faktor_risiko_awal4"),rs.getString("nilai_risiko_awal4"),
                        rs.getString("id_observation_risiko_awal4"),rs.getString("faktor_risiko_awal5"),rs.getString("nilai_risiko_awal5"),rs.getString("id_observation_risiko_awal5"),
                        rs.getString("faktor_risiko_awal6"),rs.getString("nilai_risiko_awal6"),rs.getString("id_observation_risiko_awal6"),rs.getString("faktor_risiko_awal7"),
                        rs.getString("nilai_risiko_awal7"),rs.getString("id_observation_risiko_awal7"),rs.getString("faktor_risiko_awal8"),rs.getString("nilai_risiko_awal8"),
                        rs.getString("id_observation_risiko_awal8"),rs.getString("faktor_risiko_awal9"),rs.getString("nilai_risiko_awal9"),rs.getString("id_observation_risiko_awal9"),
                        rs.getString("faktor_risiko_awal10"),rs.getString("nilai_risiko_awal10"),rs.getString("id_observation_risiko_awal10"),rs.getString("faktor_risiko_awal11"),
                        rs.getString("nilai_risiko_awal11"),rs.getString("id_observation_risiko_awal11"),rs.getString("faktor_risiko_awal12"),rs.getString("nilai_risiko_awal12"),
                        rs.getString("id_observation_risiko_awal12"),rs.getString("faktor_risiko_awal13"),rs.getString("nilai_risiko_awal13"),rs.getString("id_observation_risiko_awal13"),
                        rs.getString("faktor_risiko_awal14"),rs.getString("nilai_risiko_awal14"),rs.getString("id_observation_risiko_awal14"),rs.getString("faktor_risiko_tinggi1"),
                        rs.getString("nilai_risiko_tinggi1"),rs.getString("id_observation_risiko_tinggi1"),rs.getString("faktor_risiko_tinggi2"),rs.getString("nilai_risiko_tinggi2"),
                        rs.getString("id_observation_risiko_tinggi2"),rs.getString("faktor_risiko_tinggi3"),rs.getString("nilai_risiko_tinggi3"),rs.getString("id_observation_risiko_tinggi3"),
                        rs.getString("faktor_risiko_tinggi4"),rs.getString("nilai_risiko_tinggi4"),rs.getString("id_observation_risiko_tinggi4"),rs.getString("faktor_risiko_tinggi5"),
                        rs.getString("nilai_risiko_tinggi5"),rs.getString("id_observation_risiko_tinggi5"),rs.getString("faktor_risiko_tinggi6"),rs.getString("nilai_risiko_tinggi6"),
                        rs.getString("id_observation_risiko_tinggi6"),rs.getString("faktor_risiko_tinggi7"),rs.getString("nilai_risiko_tinggi7"),rs.getString("id_observation_risiko_tinggi7"),
                        rs.getString("faktor_risiko_tinggi8"),rs.getString("nilai_risiko_tinggi8"),rs.getString("id_observation_risiko_tinggi8"),rs.getString("faktor_risiko_tinggi9"),
                        rs.getString("nilai_risiko_tinggi9"),rs.getString("id_observation_risiko_tinggi9"),rs.getString("faktor_risiko_tinggi10"),rs.getString("nilai_risiko_tinggi10"),
                        rs.getString("id_observation_risiko_tinggi10"),rs.getString("faktor_risiko_tinggi11"),rs.getString("nilai_risiko_tinggi11"),rs.getString("id_observation_risiko_tinggi11"),
                        rs.getString("faktor_risiko_tinggi12"),rs.getString("nilai_risiko_tinggi12"),rs.getString("id_observation_risiko_tinggi12"),rs.getString("faktor_risiko_tinggi13"),
                        rs.getString("nilai_risiko_tinggi13"),rs.getString("id_observation_risiko_tinggi13"),rs.getString("faktor_kecurigaan_ganas1"),rs.getString("nilai_kecurigaan_ganas1"),
                        rs.getString("id_observation_kecurigaan_ganas1"),rs.getString("faktor_kecurigaan_ganas2"),rs.getString("nilai_kecurigaan_ganas2"),
                        rs.getString("id_observation_kecurigaan_ganas2"),rs.getString("faktor_kecurigaan_ganas3"),rs.getString("nilai_kecurigaan_ganas3"),
                        rs.getString("id_observation_kecurigaan_ganas3"),rs.getString("faktor_kecurigaan_ganas4"),rs.getString("nilai_kecurigaan_ganas4"),
                        rs.getString("id_observation_kecurigaan_ganas4"),rs.getString("faktor_kecurigaan_ganas5"),rs.getString("nilai_kecurigaan_ganas5"),
                        rs.getString("id_observation_kecurigaan_ganas5"),rs.getString("faktor_kecurigaan_ganas6"),rs.getString("nilai_kecurigaan_ganas6"),
                        rs.getString("id_observation_kecurigaan_ganas6"),rs.getString("faktor_kecurigaan_ganas7"),rs.getString("nilai_kecurigaan_ganas7"),
                        rs.getString("id_observation_kecurigaan_ganas7"),rs.getString("faktor_kecurigaan_ganas8"),rs.getString("nilai_kecurigaan_ganas8"),
                        rs.getString("id_observation_kecurigaan_ganas8"),rs.getString("total_skor"),rs.getString("id_observation_total"),rs.getString("hasil_sadanis"),
                        rs.getString("id_observation_hasil_sadanis"),rs.getString("tindak_lanjut_sadanis"),rs.getString("id_observation_tindak_lanjut_sadanis"),rs.getString("hasil_skrining"),
                        rs.getString("keterangan"),rs.getString("id_observation_hasil"),rs.getString("nip"),rs.getString("id_observation_petugas"),rs.getString("id_composition")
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
            System.out.println("Notifikasi Skrining Risiko Kanker Payudara : "+e);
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

                    //Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"23623005\"," +
                                                    "\"display\": \"Infective mastitis\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,9).toString()+"; Nilai : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,11);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara : "+e);
                        }
                    }

                    //Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,12).toString()+"; Nilai : "+tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,14);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara : "+e);
                        }
                    }

                    //Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,15).toString()+"; Nilai : "+tabMode.getValueAt(i,16).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal3=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,17);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok
                    if(tabMode.getValueAt(i,20).toString().equals("")){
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
                                                    "\"code\": \"72166-2\"," +
                                                    "\"display\": \"Tobacco smoking status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,18).toString()+"; Nilai : "+tabMode.getValueAt(i,19).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal4=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,20);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok : "+e);
                        }
                    }

                    //Faktor Awal 5 - Mengkonsumsi Alkohol
                    if(tabMode.getValueAt(i,23).toString().equals("")){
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
                                                    "\"code\": \"11331-6\"," +
                                                    "\"display\": \"History of Alcohol use\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 5 - Mengkonsumsi Alkohol\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,21).toString()+"; Nilai : "+tabMode.getValueAt(i,22).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal5=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,23);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 5 - Mengkonsumsi Alkohol : "+e);
                        }
                    }

                    //Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,24).toString()+"; Nilai : "+tabMode.getValueAt(i,25).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal6=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,26);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi : "+e);
                        }
                    }

                    //Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji
                    if(tabMode.getValueAt(i,29).toString().equals("")){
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,27).toString()+"; Nilai : "+tabMode.getValueAt(i,28).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal7=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,29);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji : "+e);
                        }
                    }

                    //Faktor Awal 8 - Menarche Di Usia Sangat Muda
                    if(tabMode.getValueAt(i,32).toString().equals("")){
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
                                                    "\"code\": \"44062003\"," +
                                                    "\"display\": \"Early menarche\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 8 - Menarche Di Usia Sangat Muda\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,30).toString()+"; Nilai : "+tabMode.getValueAt(i,31).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal8=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,32);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 8 - Menarche Di Usia Sangat Muda : "+e);
                        }
                    }

                    //Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun
                    if(tabMode.getValueAt(i,35).toString().equals("")){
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,33).toString()+"; Nilai : "+tabMode.getValueAt(i,34).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal9=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,35);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"161712005\"," +
                                                    "\"display\": \"Menopause\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,36).toString()+"; Nilai : "+tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal10=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,38);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 11 - Ras Kulit Putih (Kaukasia)
                    if(tabMode.getValueAt(i,41).toString().equals("")){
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
                                                    "\"code\": \"32624-9\"," +
                                                    "\"display\": \"Race\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 11 - Ras Kulit Putih (Kaukasia)\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,39).toString()+"; Nilai : "+tabMode.getValueAt(i,40).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal11=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,41);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 11 - Ras Kulit Putih (Kaukasia) : "+e);
                        }
                    }

                    //Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2
                    if(tabMode.getValueAt(i,44).toString().equals("")){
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
                                                    "\"code\": \"718220008\"," +
                                                    "\"display\": \"Hereditary breast and ovarian cancer syndrome\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,42).toString()+"; Nilai : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal12=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,44);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2 : "+e);
                        }
                    }

                    //Faktor Awal 13 - Berjenis Kelamin Perempuan
                    if(tabMode.getValueAt(i,47).toString().equals("")){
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
                                                    "\"code\": \"76689-9\"," +
                                                    "\"display\": \"Sex assigned at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 13 - Berjenis Kelamin Perempuan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,45).toString()+"; Nilai : "+tabMode.getValueAt(i,46).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal13=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,47);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 13 - Berjenis Kelamin Perempuan : "+e);
                        }
                    }

                    //Faktor Awal 14 - Obesitas
                    if(tabMode.getValueAt(i,50).toString().equals("")){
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
                                                    "\"code\": \"414916001\"," +
                                                    "\"display\": \"Obesity\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 14 - Obesitas\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,48).toString()+"; Nilai : "+tabMode.getValueAt(i,49).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_awal14=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,50);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 14 - Obesitas : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak
                    if(tabMode.getValueAt(i,53).toString().equals("")){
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
                                                    "\"code\": \"102877006\"," +
                                                    "\"display\": \"Nulliparous\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,51).toString()+"; Nilai : "+tabMode.getValueAt(i,52).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,53);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan
                    if(tabMode.getValueAt(i,56).toString().equals("")){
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
                                                    "\"code\": \"63895-7\"," +
                                                    "\"display\": \"Breastfeeding status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,54).toString()+"; Nilai : "+tabMode.getValueAt(i,55).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,56);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon
                    if(tabMode.getValueAt(i,59).toString().equals("")){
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
                                                    "\"code\": \"266717002\"," +
                                                    "\"display\": \"Hormone replacement therapy\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,57).toString()+"; Nilai : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi3=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,59);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun
                    if(tabMode.getValueAt(i,62).toString().equals("")){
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
                                                    "\"code\": \"218190002\"," +
                                                    "\"display\": \"Exposure to radiation\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,60).toString()+"; Nilai : "+tabMode.getValueAt(i,61).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi4=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,62);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara
                    if(tabMode.getValueAt(i,65).toString().equals("")){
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
                                                    "\"code\": \"71661000210109\"," +
                                                    "\"display\": \"History of operation on breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,63).toString()+"; Nilai : "+tabMode.getValueAt(i,64).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi5=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,65);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan
                    if(tabMode.getValueAt(i,68).toString().equals("")){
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
                                                    "\"code\": \"62112002\"," +
                                                    "\"display\": \"Injury of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,66).toString()+"; Nilai : "+tabMode.getValueAt(i,67).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi6=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,68);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat
                    if(tabMode.getValueAt(i,71).toString().equals("")){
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,69).toString()+"; Nilai : "+tabMode.getValueAt(i,70).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi7=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,71);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun
                    if(tabMode.getValueAt(i,74).toString().equals("")){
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
                                                    "\"code\": \"30525-0\"," +
                                                    "\"display\": \"Age\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,72).toString()+"; Nilai : "+tabMode.getValueAt(i,73).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi8=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,74);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara
                    if(tabMode.getValueAt(i,77).toString().equals("")){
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
                                                    "\"code\": \"89164003\"," +
                                                    "\"display\": \"Breast lump\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,75).toString()+"; Nilai : "+tabMode.getValueAt(i,76).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi9=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,77);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara
                    if(tabMode.getValueAt(i,80).toString().equals("")){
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
                                                    "\"code\": \"415076002\"," +
                                                    "\"display\": \"Personal history of primary malignant neoplasm of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,78).toString()+"; Nilai : "+tabMode.getValueAt(i,79).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi10=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,80);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium
                    if(tabMode.getValueAt(i,83).toString().equals("")){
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
                                                    "\"code\": \"429089000\"," +
                                                    "\"display\": \"History of malignant neoplasm of endometrium\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,81).toString()+"; Nilai : "+tabMode.getValueAt(i,82).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi11=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,83);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi
                    if(tabMode.getValueAt(i,86).toString().equals("")){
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
                                                    "\"code\": \"129793001\"," +
                                                    "\"display\": \"Mammographic breast density\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,84).toString()+"; Nilai : "+tabMode.getValueAt(i,85).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi12=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,86);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker
                    if(tabMode.getValueAt(i,89).toString().equals("")){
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
                                                    "\"code\": \"275937001\"," +
                                                    "\"display\": \"Family history of malignant neoplasm\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,87).toString()+"; Nilai : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_risiko_tinggi13=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,89);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara
                    if(tabMode.getValueAt(i,92).toString().equals("")){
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
                                                    "\"code\": \"89164003\"," +
                                                    "\"display\": \"Breast lump\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,90).toString()+"; Nilai : "+tabMode.getValueAt(i,91).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas1=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,92);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam
                    if(tabMode.getValueAt(i,95).toString().equals("")){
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
                                                    "\"code\": \"271955004\"," +
                                                    "\"display\": \"Retraction of nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,93).toString()+"; Nilai : "+tabMode.getValueAt(i,94).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas2=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,95);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus
                    if(tabMode.getValueAt(i,98).toString().equals("")){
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
                                                    "\"code\": \"87386002\"," +
                                                    "\"display\": \"Peau d'orange surface of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,96).toString()+"; Nilai : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas3=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,98);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah
                    if(tabMode.getValueAt(i,101).toString().equals("")){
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
                                                    "\"code\": \"54302000\"," +
                                                    "\"display\": \"Discharge from nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,99).toString()+"; Nilai : "+tabMode.getValueAt(i,100).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas4=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,101);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm
                    if(tabMode.getValueAt(i,104).toString().equals("")){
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,102).toString()+"; Nilai : "+tabMode.getValueAt(i,103).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas5=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,104);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat
                    if(tabMode.getValueAt(i,107).toString().equals("")){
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,105).toString()+"; Nilai : "+tabMode.getValueAt(i,106).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas6=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,107);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 7 - Lengan Bengkak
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"449619004\"," +
                                                    "\"display\": \"Swelling of upper arm\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 7 - Lengan Bengkak\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,108).toString()+"; Nilai : "+tabMode.getValueAt(i,109).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas7=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,110);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 7 - Lengan Bengkak : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu
                    if(tabMode.getValueAt(i,113).toString().equals("")){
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
                                                    "\"code\": \"95604008\"," +
                                                    "\"display\": \"Ulcer of nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,111).toString()+"; Nilai : "+tabMode.getValueAt(i,112).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_kecurigaan_ganas8=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,113);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu : "+e);
                        }
                    }

                    //Total Skor
                    if(tabMode.getValueAt(i,115).toString().equals("")){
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Total Skor\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,114).toString()) +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_total=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,115);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor : "+e);
                        }
                    }

                    //Hasil Pemeriksaan SADANIS
                    if(tabMode.getValueAt(i,117).toString().equals("")){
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
                                                    "\"code\": \"10193-1\"," +
                                                    "\"display\": \"Physical findings of Breasts Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Hasil Pemeriksaan SADANIS\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,116).toString().equals("")?"-":tabMode.getValueAt(i,116).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_hasil_sadanis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,117);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Pemeriksaan SADANIS : "+e);
                        }
                    }

                    //Tindak Lanjut SADANIS
                    if(tabMode.getValueAt(i,119).toString().equals("")){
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
                                                    "\"code\": \"3457005\"," +
                                                    "\"display\": \"Patient referral\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Tindak Lanjut SADANIS\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,118).toString().equals("")?"-":tabMode.getValueAt(i,118).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_tindak_lanjut_sadanis=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,119);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Tindak Lanjut SADANIS : "+e);
                        }
                    }

                    //Hasil Skrining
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
                                                    "\"code\": \"75321-0\"," +
                                                    "\"display\": \"Clinical finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Hasil Skrining\"" +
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
                                        "\"valueString\": \""+("Hasil : "+tabMode.getValueAt(i,120).toString()+"; Keterangan : "+tabMode.getValueAt(i,121).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_hasil=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,122);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Skrining : "+e);
                        }
                    }

                    //Petugas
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"223366009\"," +
                                                    "\"display\": \"Healthcare professional\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,123).toString().equals("")?"-":tabMode.getValueAt(i,123).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimBaru("Observation");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_observation_petugas=?",2,new String[]{
                                        response.asText(),tabMode.getValueAt(i,1).toString()
                                    })==true){
                                    tabMode.setValueAt(response.asText(), i,124);
                                }
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Skrining Risiko Kanker Payudara
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,23).toString().equals("")&&!tabMode.getValueAt(i,26).toString().equals("")&&!tabMode.getValueAt(i,29).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,35).toString().equals("")&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,47).toString().equals("")&&!tabMode.getValueAt(i,50).toString().equals("")&&!tabMode.getValueAt(i,53).toString().equals("")&&!tabMode.getValueAt(i,56).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,62).toString().equals("")&&!tabMode.getValueAt(i,65).toString().equals("")&&!tabMode.getValueAt(i,68).toString().equals("")&&!tabMode.getValueAt(i,71).toString().equals("")&&!tabMode.getValueAt(i,74).toString().equals("")&&!tabMode.getValueAt(i,77).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,83).toString().equals("")&&!tabMode.getValueAt(i,86).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,92).toString().equals("")&&!tabMode.getValueAt(i,95).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,101).toString().equals("")&&!tabMode.getValueAt(i,104).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,113).toString().equals("")&&!tabMode.getValueAt(i,115).toString().equals("")&&!tabMode.getValueAt(i,117).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&tabMode.getValueAt(i,125).toString().equals("")){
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
                                        "\"title\": \"Skrining Risiko Kanker Payudara\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Faktor Awal\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,20).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,26).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,35).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,38).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,47).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,50).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Faktor Risiko Tinggi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,53).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,56).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,62).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,65).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,68).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,71).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,74).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,77).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,83).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,86).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kecurigaan Keganasan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,92).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,95).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,101).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,104).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,113).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skor\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,115).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan SADANIS\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,117).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,119).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Interpretasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,122).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimBaru("Composition");
                            root = mapper.readTree(json);
                            response = root.path("id");
                            if(!response.asText().equals("")){
                                if(simpanID("skrining_risiko_kanker_payudara","no_rawat=?","id_composition=?",2,new String[]{
                                    response.asText(),tabMode.getValueAt(i,1).toString()
                                })==true){
                                    tabMode.setValueAt(response.asText(),i,125);
                                    tabMode.setValueAt(false,i,0);
                                }
                            }
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Skrining Risiko Kanker Payudara : "+e);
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

                    //Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara
                    if(!tabMode.getValueAt(i,11).toString().equals("")){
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"23623005\"," +
                                                    "\"display\": \"Infective mastitis\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,9).toString()+"; Nilai : "+tabMode.getValueAt(i,10).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,11).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 1 - Infeksi Puting Susu, Areola, Atau Kulit Payudara : "+e);
                        }
                    }

                    //Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,12).toString()+"; Nilai : "+tabMode.getValueAt(i,13).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,14).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 2 - Tidak Memperhatikan Kebersihan Puting Susu, Areola, Atau Kulit Payudara : "+e);
                        }
                    }

                    //Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun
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
                                                    "\"system\": \"http://loinc.org\"," +
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,15).toString()+"; Nilai : "+tabMode.getValueAt(i,16).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,17).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 3 - Melahirkan Anak Pertama Usia Lebih Dari 25 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok
                    if(!tabMode.getValueAt(i,20).toString().equals("")){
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
                                                    "\"code\": \"72166-2\"," +
                                                    "\"display\": \"Tobacco smoking status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,18).toString()+"; Nilai : "+tabMode.getValueAt(i,19).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,20).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 4 - Merokok Atau Terpapar Asap Rokok : "+e);
                        }
                    }

                    //Faktor Awal 5 - Mengkonsumsi Alkohol
                    if(!tabMode.getValueAt(i,23).toString().equals("")){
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
                                                    "\"code\": \"11331-6\"," +
                                                    "\"display\": \"History of Alcohol use\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 5 - Mengkonsumsi Alkohol\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,21).toString()+"; Nilai : "+tabMode.getValueAt(i,22).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,23).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 5 - Mengkonsumsi Alkohol : "+e);
                        }
                    }

                    //Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,24).toString()+"; Nilai : "+tabMode.getValueAt(i,25).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,26).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 6 - Tinggal Di Daerah Tinggi Polusi : "+e);
                        }
                    }

                    //Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji
                    if(!tabMode.getValueAt(i,29).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,29).toString()+"\"," +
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
                                                    "\"code\": \"29762-2\"," +
                                                    "\"display\": \"Social history note\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,27).toString()+"; Nilai : "+tabMode.getValueAt(i,28).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,29).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 7 - Sering Mengkonsumsi Makanan Dibakar, Digoreng, Diasap, Diasinkan, Diawetkan, Berlemak Dan Cepat Saji : "+e);
                        }
                    }

                    //Faktor Awal 8 - Menarche Di Usia Sangat Muda
                    if(!tabMode.getValueAt(i,32).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,32).toString()+"\"," +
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
                                                    "\"code\": \"44062003\"," +
                                                    "\"display\": \"Early menarche\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 8 - Menarche Di Usia Sangat Muda\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,30).toString()+"; Nilai : "+tabMode.getValueAt(i,31).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,32).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 8 - Menarche Di Usia Sangat Muda : "+e);
                        }
                    }

                    //Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun
                    if(!tabMode.getValueAt(i,35).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,35).toString()+"\"," +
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
                                                    "\"code\": \"10162-6\"," +
                                                    "\"display\": \"History of pregnancies Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,33).toString()+"; Nilai : "+tabMode.getValueAt(i,34).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,35).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 9 - Selisih Kehamilan Pertama Dengan Haid Pertama Lebih Dari 15 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"161712005\"," +
                                                    "\"display\": \"Menopause\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,36).toString()+"; Nilai : "+tabMode.getValueAt(i,37).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,38).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 10 - Menopause Di Usia Lebih Dari 50 Tahun : "+e);
                        }
                    }

                    //Faktor Awal 11 - Ras Kulit Putih (Kaukasia)
                    if(!tabMode.getValueAt(i,41).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,41).toString()+"\"," +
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
                                                    "\"code\": \"32624-9\"," +
                                                    "\"display\": \"Race\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 11 - Ras Kulit Putih (Kaukasia)\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,39).toString()+"; Nilai : "+tabMode.getValueAt(i,40).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,41).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 11 - Ras Kulit Putih (Kaukasia) : "+e);
                        }
                    }

                    //Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2
                    if(!tabMode.getValueAt(i,44).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,44).toString()+"\"," +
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
                                                    "\"code\": \"718220008\"," +
                                                    "\"display\": \"Hereditary breast and ovarian cancer syndrome\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,42).toString()+"; Nilai : "+tabMode.getValueAt(i,43).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,44).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 12 - Mutasi Gen BRCA 1 Dan BRCA 2 : "+e);
                        }
                    }

                    //Faktor Awal 13 - Berjenis Kelamin Perempuan
                    if(!tabMode.getValueAt(i,47).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,47).toString()+"\"," +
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
                                                    "\"code\": \"76689-9\"," +
                                                    "\"display\": \"Sex assigned at birth\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 13 - Berjenis Kelamin Perempuan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,45).toString()+"; Nilai : "+tabMode.getValueAt(i,46).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,47).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 13 - Berjenis Kelamin Perempuan : "+e);
                        }
                    }

                    //Faktor Awal 14 - Obesitas
                    if(!tabMode.getValueAt(i,50).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,50).toString()+"\"," +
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
                                                    "\"code\": \"414916001\"," +
                                                    "\"display\": \"Obesity\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Awal 14 - Obesitas\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,48).toString()+"; Nilai : "+tabMode.getValueAt(i,49).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,50).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Awal 14 - Obesitas : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak
                    if(!tabMode.getValueAt(i,53).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,53).toString()+"\"," +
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
                                                    "\"code\": \"102877006\"," +
                                                    "\"display\": \"Nulliparous\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,51).toString()+"; Nilai : "+tabMode.getValueAt(i,52).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,53).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 1 - Tidak Mempunyai Anak : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan
                    if(!tabMode.getValueAt(i,56).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,56).toString()+"\"," +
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
                                                    "\"code\": \"63895-7\"," +
                                                    "\"display\": \"Breastfeeding status\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,54).toString()+"; Nilai : "+tabMode.getValueAt(i,55).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,56).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 2 - Menyusui Anak Kurang Dari 6 Bulan : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon
                    if(!tabMode.getValueAt(i,59).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,59).toString()+"\"," +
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
                                                    "\"code\": \"266717002\"," +
                                                    "\"display\": \"Hormone replacement therapy\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,57).toString()+"; Nilai : "+tabMode.getValueAt(i,58).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,59).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 3 - Memakai Hormonal Kontrasepsi Atau Terapi Sulih Hormon : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun
                    if(!tabMode.getValueAt(i,62).toString().equals("")){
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"218190002\"," +
                                                    "\"display\": \"Exposure to radiation\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,60).toString()+"; Nilai : "+tabMode.getValueAt(i,61).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,62).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 4 - Terkena Radiasi Sinar-X Lebih Dari 1 Kali Dalam Setahun : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara
                    if(!tabMode.getValueAt(i,65).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,65).toString()+"\"," +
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
                                                    "\"code\": \"71661000210109\"," +
                                                    "\"display\": \"History of operation on breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,63).toString()+"; Nilai : "+tabMode.getValueAt(i,64).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,65).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 5 - Pernah Menjalani Pembedahan Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan
                    if(!tabMode.getValueAt(i,68).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,68).toString()+"\"," +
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
                                                    "\"code\": \"62112002\"," +
                                                    "\"display\": \"Injury of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,66).toString()+"; Nilai : "+tabMode.getValueAt(i,67).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,68).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 6 - Trauma Payudara Akibat Aktifitas Seksual Berlebihan : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat
                    if(!tabMode.getValueAt(i,71).toString().equals("")){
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,69).toString()+"; Nilai : "+tabMode.getValueAt(i,70).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,71).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 7 - Sakit Tidak Kontrol Atau Tidak Tuntas Berobat : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun
                    if(!tabMode.getValueAt(i,74).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,74).toString()+"\"," +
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
                                                    "\"code\": \"30525-0\"," +
                                                    "\"display\": \"Age\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,72).toString()+"; Nilai : "+tabMode.getValueAt(i,73).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,74).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 8 - Berusia Di Atas 25 Tahun : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara
                    if(!tabMode.getValueAt(i,77).toString().equals("")){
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
                                                    "\"code\": \"89164003\"," +
                                                    "\"display\": \"Breast lump\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,75).toString()+"; Nilai : "+tabMode.getValueAt(i,76).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,77).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 9 - Pernah Memiliki Tumor (Benjolan) Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara
                    if(!tabMode.getValueAt(i,80).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,80).toString()+"\"," +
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
                                                    "\"code\": \"415076002\"," +
                                                    "\"display\": \"Personal history of primary malignant neoplasm of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,78).toString()+"; Nilai : "+tabMode.getValueAt(i,79).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,80).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 10 - Menderita Kanker Pada Salah Satu Payudara : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium
                    if(!tabMode.getValueAt(i,83).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,83).toString()+"\"," +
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
                                                    "\"code\": \"429089000\"," +
                                                    "\"display\": \"History of malignant neoplasm of endometrium\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,81).toString()+"; Nilai : "+tabMode.getValueAt(i,82).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,83).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 11 - Riwayat Kanker Endometrium : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi
                    if(!tabMode.getValueAt(i,86).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,86).toString()+"\"," +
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
                                                    "\"code\": \"129793001\"," +
                                                    "\"display\": \"Mammographic breast density\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,84).toString()+"; Nilai : "+tabMode.getValueAt(i,85).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,86).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 12 - Hasil Radiologis Densitas Sangat Tinggi : "+e);
                        }
                    }

                    //Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker
                    if(!tabMode.getValueAt(i,89).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,89).toString()+"\"," +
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
                                                    "\"code\": \"275937001\"," +
                                                    "\"display\": \"Family history of malignant neoplasm\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,87).toString()+"; Nilai : "+tabMode.getValueAt(i,88).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,89).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Faktor Risiko Tinggi 13 - Silsilah Keluarga Menderita Kanker : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara
                    if(!tabMode.getValueAt(i,92).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,92).toString()+"\"," +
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
                                                    "\"code\": \"89164003\"," +
                                                    "\"display\": \"Breast lump\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,90).toString()+"; Nilai : "+tabMode.getValueAt(i,91).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,92).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 1 - Benjolan/Tumor Di Payudara : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam
                    if(!tabMode.getValueAt(i,95).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,95).toString()+"\"," +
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
                                                    "\"code\": \"271955004\"," +
                                                    "\"display\": \"Retraction of nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,93).toString()+"; Nilai : "+tabMode.getValueAt(i,94).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,95).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 2 - Kulit/Puting Susu Tertarik Ke Dalam : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus
                    if(!tabMode.getValueAt(i,98).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,98).toString()+"\"," +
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
                                                    "\"code\": \"87386002\"," +
                                                    "\"display\": \"Peau d'orange surface of breast\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,96).toString()+"; Nilai : "+tabMode.getValueAt(i,97).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,98).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 3 - Areola Merah Muda/Kecoklatan, Oedema, Kulit Jeruk, Mengkerut Atau Ulkus : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah
                    if(!tabMode.getValueAt(i,101).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,101).toString()+"\"," +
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
                                                    "\"code\": \"54302000\"," +
                                                    "\"display\": \"Discharge from nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,99).toString()+"; Nilai : "+tabMode.getValueAt(i,100).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,101).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 4 - Puting Susu Mengeluarkan Cairan Tidak Normal, Darah Atau Nanah : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm
                    if(!tabMode.getValueAt(i,104).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,104).toString()+"\"," +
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,102).toString()+"; Nilai : "+tabMode.getValueAt(i,103).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,104).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 5 - Benjolan Di Ketiak Diameter Lebih Dari 2,5 cm : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat
                    if(!tabMode.getValueAt(i,107).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,107).toString()+"\"," +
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,105).toString()+"; Nilai : "+tabMode.getValueAt(i,106).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,107).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 6 - Benjolan Di Sekitar Tulang Belikat : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 7 - Lengan Bengkak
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"449619004\"," +
                                                    "\"display\": \"Swelling of upper arm\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 7 - Lengan Bengkak\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,108).toString()+"; Nilai : "+tabMode.getValueAt(i,109).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,110).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 7 - Lengan Bengkak : "+e);
                        }
                    }

                    //Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu
                    if(!tabMode.getValueAt(i,113).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,113).toString()+"\"," +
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
                                                    "\"code\": \"95604008\"," +
                                                    "\"display\": \"Ulcer of nipple\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu\"" +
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
                                        "\"valueString\": \""+("Jawaban : "+tabMode.getValueAt(i,111).toString()+"; Nilai : "+tabMode.getValueAt(i,112).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,113).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Kecurigaan Keganasan 8 - Erosi Atau Luka Tidak Sembuh Pada Puting Susu : "+e);
                        }
                    }

                    //Total Skor
                    if(!tabMode.getValueAt(i,115).toString().equals("")&&!SatuSehatNilai.bulat(tabMode.getValueAt(i,114).toString()).equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,115).toString()+"\"," +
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
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Total Skor\"" +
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
                                        "\"valueInteger\": " + SatuSehatNilai.bulat(tabMode.getValueAt(i,114).toString()) +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,115).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Total Skor : "+e);
                        }
                    }

                    //Hasil Pemeriksaan SADANIS
                    if(!tabMode.getValueAt(i,117).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,117).toString()+"\"," +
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
                                                    "\"code\": \"10193-1\"," +
                                                    "\"display\": \"Physical findings of Breasts Narrative\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Hasil Pemeriksaan SADANIS\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,116).toString().equals("")?"-":tabMode.getValueAt(i,116).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,117).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Pemeriksaan SADANIS : "+e);
                        }
                    }

                    //Tindak Lanjut SADANIS
                    if(!tabMode.getValueAt(i,119).toString().equals("")){
                        try{
                            headers = new HttpHeaders();
                            headers.setContentType(MediaType.APPLICATION_JSON);
                            headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                            json = "{" +
                                        "\"resourceType\": \"Observation\"," +
                                        "\"id\": \""+tabMode.getValueAt(i,119).toString()+"\"," +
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
                                                    "\"code\": \"3457005\"," +
                                                    "\"display\": \"Patient referral\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Tindak Lanjut SADANIS\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,118).toString().equals("")?"-":tabMode.getValueAt(i,118).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,119).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Tindak Lanjut SADANIS : "+e);
                        }
                    }

                    //Hasil Skrining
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
                                                    "\"code\": \"75321-0\"," +
                                                    "\"display\": \"Clinical finding\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Hasil Skrining\"" +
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
                                        "\"valueString\": \""+("Hasil : "+tabMode.getValueAt(i,120).toString()+"; Keterangan : "+tabMode.getValueAt(i,121).toString()).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,122).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Hasil Skrining : "+e);
                        }
                    }

                    //Petugas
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
                                                    "\"system\": \"http://snomed.info/sct\"," +
                                                    "\"code\": \"223366009\"," +
                                                    "\"display\": \"Healthcare professional\"" +
                                                "}" +
                                            "]," +
                                            "\"text\": \"Skrining Risiko Kanker Payudara - Petugas\"" +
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
                                        "\"valueString\": \""+((tabMode.getValueAt(i,123).toString().equals("")?"-":tabMode.getValueAt(i,123).toString())).replace("\\", "/").replace("\"", "'").replace("\n", " ").replace("\r", "").replace("\t", " ")+"\"" +
                                   "}";
                            json=kirimUbah("Observation",tabMode.getValueAt(i,124).toString());
                        }catch(Exception e){
                            System.out.println("Notifikasi Petugas : "+e);
                        }
                    }

                    //Composition Skrining Risiko Kanker Payudara
                    if(!tabMode.getValueAt(i,11).toString().equals("")&&!tabMode.getValueAt(i,14).toString().equals("")&&!tabMode.getValueAt(i,17).toString().equals("")&&!tabMode.getValueAt(i,20).toString().equals("")&&!tabMode.getValueAt(i,23).toString().equals("")&&!tabMode.getValueAt(i,26).toString().equals("")&&!tabMode.getValueAt(i,29).toString().equals("")&&!tabMode.getValueAt(i,32).toString().equals("")&&!tabMode.getValueAt(i,35).toString().equals("")&&!tabMode.getValueAt(i,38).toString().equals("")&&!tabMode.getValueAt(i,41).toString().equals("")&&!tabMode.getValueAt(i,44).toString().equals("")&&!tabMode.getValueAt(i,47).toString().equals("")&&!tabMode.getValueAt(i,50).toString().equals("")&&!tabMode.getValueAt(i,53).toString().equals("")&&!tabMode.getValueAt(i,56).toString().equals("")&&!tabMode.getValueAt(i,59).toString().equals("")&&!tabMode.getValueAt(i,62).toString().equals("")&&!tabMode.getValueAt(i,65).toString().equals("")&&!tabMode.getValueAt(i,68).toString().equals("")&&!tabMode.getValueAt(i,71).toString().equals("")&&!tabMode.getValueAt(i,74).toString().equals("")&&!tabMode.getValueAt(i,77).toString().equals("")&&!tabMode.getValueAt(i,80).toString().equals("")&&!tabMode.getValueAt(i,83).toString().equals("")&&!tabMode.getValueAt(i,86).toString().equals("")&&!tabMode.getValueAt(i,89).toString().equals("")&&!tabMode.getValueAt(i,92).toString().equals("")&&!tabMode.getValueAt(i,95).toString().equals("")&&!tabMode.getValueAt(i,98).toString().equals("")&&!tabMode.getValueAt(i,101).toString().equals("")&&!tabMode.getValueAt(i,104).toString().equals("")&&!tabMode.getValueAt(i,107).toString().equals("")&&!tabMode.getValueAt(i,110).toString().equals("")&&!tabMode.getValueAt(i,113).toString().equals("")&&!tabMode.getValueAt(i,115).toString().equals("")&&!tabMode.getValueAt(i,117).toString().equals("")&&!tabMode.getValueAt(i,119).toString().equals("")&&!tabMode.getValueAt(i,122).toString().equals("")&&!tabMode.getValueAt(i,124).toString().equals("")&&!tabMode.getValueAt(i,125).toString().equals("")){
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
                                        "\"id\": \""+tabMode.getValueAt(i,125).toString()+"\"," +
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
                                        "\"title\": \"Skrining Risiko Kanker Payudara\"," +
                                        "\"section\": [" +
                                            "{" +
                                                "\"title\": \"Faktor Awal\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,11).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,14).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,17).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,20).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,23).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,26).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,29).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,32).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,35).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,38).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,41).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,44).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,47).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,50).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Faktor Risiko Tinggi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,53).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,56).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,59).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,62).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,65).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,68).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,71).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,74).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,77).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,80).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,83).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,86).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,89).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Kecurigaan Keganasan\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,92).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,95).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,98).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,101).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,104).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,107).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,110).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,113).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Skor\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,115).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Pemeriksaan SADANIS\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,117).toString()+"\"}," +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,119).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Interpretasi\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,122).toString()+"\"}" +
                                                "]" +
                                            "}" + "," +
                                            "{" +
                                                "\"title\": \"Petugas\"," +
                                                "\"entry\": [" +
                                                    "{\"reference\": \"Observation/"+tabMode.getValueAt(i,124).toString()+"\"}" +
                                                "]" +
                                            "}"+
                                            (iyembuilder3.length()>0?","+iyembuilder3.toString():"")+
                                        "]" +
                                   "}";
                            json=kirimUbah("Composition",tabMode.getValueAt(i,125).toString());
                            tabMode.setValueAt(false,i,0);
                            iyembuilder3=null;
                        }catch(Exception e){
                            System.out.println("Notifikasi Composition Skrining Risiko Kanker Payudara : "+e);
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
